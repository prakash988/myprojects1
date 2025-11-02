package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Stream;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.util.BCsConcurrencyUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCcProgressHolder;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCnIfdbDataType;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.derivative.BCiExternalIfdbDerivedProvider;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemDataConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;

/**
 * <p>
 * Title: {@link BCcExternalIfdbProvider}
 * </p>
 * <p>
 * Description: External IFDB provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.11.2020 11:54
 */
@Service
public class BCcExternalIfdbProvider extends BCcExternalCommonProvider implements BCiExternalIfdbProvider {

	@Autowired
	private BCiExternalIfdbExportProvider exportProvider;

	@Autowired
	private List<BCiExternalIfdbDerivedProvider> ifdbDerivedProviderList;

	private BCiExternalIfdbExportScheduler deltaExportScheduler;

	private static final String DEFAULT_EXTERNAL_DS_CODE = "DS";

	@Override
	protected void initializeProvider() {
		super.initializeProvider();

		BCcDataId externalSystemId = getExternalSystemId();
		deltaExportScheduler = getApplicationContext().getBean(
				BCcExternalIfdbExportScheduler.class,
				externalSystemId);
	}

	@Override
	protected BCnExternalSystemType getExternalSystemType() {
		return BCnExternalSystemType.IFDB;
	}

	@Override
	public BCnExternalSystemDataExportType[] getSupportedDataExportTypes() {
		return new BCnExternalSystemDataExportType[] {
				BCnExternalSystemDataExportType.IFDB
		};
	}

	@Override
	public Set<BCnExternalSystemNotificationType> getSupportedNotificationTypeSet() {
		return Set.of(
				BCnExternalSystemNotificationType.CUSTOMER_UPDATE,
				BCnExternalSystemNotificationType.CUSTOMER_RRDI_NUMBER_UPDATE,
				BCnExternalSystemNotificationType.EXTERNAL_CUSTOMER_UPDATE,
				BCnExternalSystemNotificationType.PROTOCOL_UPDATE,
				BCnExternalSystemNotificationType.PROTOCOL_FORCED_UPDATE,
				BCnExternalSystemNotificationType.PROTOCOL_CONFIDENTIAL_FLAG_UPDATE,
				BCnExternalSystemNotificationType.PROTOCOL_LEASER_UPDATE,
				BCnExternalSystemNotificationType.PROTOCOL_PROMO_CODE_UPDATE,
				BCnExternalSystemNotificationType.PROTOCOL_CAR_MODEL_UPDATE,
				BCnExternalSystemNotificationType.PROTOCOL_DEALER_ACCESS_UPDATE,
				BCnExternalSystemNotificationType.PROTOCOL_BASE_CONDITION_UPDATE,
				BCnExternalSystemNotificationType.CAR_MODEL_UPDATE,
				BCnExternalSystemNotificationType.CAR_MODEL_VERSION_UPDATE,
				BCnExternalSystemNotificationType.BONUS_UPDATE,
				BCnExternalSystemNotificationType.BONUS_CAR_MODEL_UPDATE,
				BCnExternalSystemNotificationType.BONUS_EXCLUDED_CAR_MODEL_UPDATE,
				BCnExternalSystemNotificationType.BONUS_EXCLUDED_CUSTOMER_UPDATE);
	}

	@Override
	public void exportInternalData(BCiSessionUser aSessionUser, BCcDataId aMarketMandantId) {
		if (ifdbDerivedProviderList == null || ifdbDerivedProviderList.isEmpty()) {
			getLogger().warn("No IFDB derived provider available!");
		}

		exportData(
				aSessionUser,
				false,
				null,
				BCnExternalSystemDataExportType.IFDB,
				(aExportLogCommand, aDataExportType) -> {
					BCiExternalIfdbExportResult externalIfdbExportResult = exportProvider.exportData(
							aSessionUser,
							aMarketMandantId,
							getExternalSystemId(),
							aDataExportType, aExportLogCommand);
					processExportResult(aSessionUser, aMarketMandantId, externalIfdbExportResult);
					return externalIfdbExportResult;
				},
				BCcExternalIfdbConfiguration.getArchiveDirectoryPath());
	}

	private void processExportResult(BCiSessionUser aSessionUser, BCcDataId aMarketMandantId, BCiExternalIfdbExportResult aExportResult) {

		if (aExportResult == null) {
			return;
		}

		Map<BCiExternalIfdbExportMetadata, File> fileMap = aExportResult.getFileMap();

		for (BCiExternalIfdbDerivedProvider ifdbDerivedProvider : ifdbDerivedProviderList) {
			exportIfdbDerivedData(aSessionUser, ifdbDerivedProvider, aMarketMandantId, fileMap);
		}

		for (File file : fileMap.values()) {
			FileUtils.deleteQuietly(file);
		}

	}

	private void exportIfdbDerivedData(
			BCiSessionUser aSessionUser,
			BCiExternalIfdbDerivedProvider aIfdbDerivedProvider,
			BCcDataId aMarketMandantId,
			Map<BCiExternalIfdbExportMetadata, File> aFileMap) {

		try {
			aIfdbDerivedProvider.exportInternalData(aSessionUser, aMarketMandantId, aFileMap);
		}
		catch (Throwable aException) {
			getLogger().error("Ifdb derived export failed! [" + aIfdbDerivedProvider.getExternalSystemId() + "]", aException);
		}

	}

	@Override
	public void importExternalData(BCiSessionUser aSessionUser, BCcProcessTask<BCcDataId> aProcessTask) {
		throw new UnsupportedOperationException("Import operation is not supported");
	}

	@Override
	public void notifyExternalSystem(BCnExternalSystemNotificationType aNotificationType, BCcDataId aDataId) {
		if (BCnExternalSystemNotificationType.CUSTOMER_UPDATE.equals(aNotificationType)) {
			deltaExportScheduler.scheduleCustomerExport(aDataId);
		}
		else if (BCnExternalSystemNotificationType.CUSTOMER_RRDI_NUMBER_UPDATE.equals(aNotificationType)) {
			deltaExportScheduler.scheduleCustomerRrdiNumberExport(aDataId);
		}
		else if (BCnExternalSystemNotificationType.EXTERNAL_CUSTOMER_UPDATE.equals(aNotificationType)) {
			deltaExportScheduler.scheduleExternalCustomerExport(aDataId);
		}
		else if (BCnExternalSystemNotificationType.PROTOCOL_UPDATE.equals(aNotificationType)) {
			deltaExportScheduler.scheduleProtocolExport(aDataId);
		}
		else if (BCnExternalSystemNotificationType.PROTOCOL_FORCED_UPDATE.equals(aNotificationType)) {
			deltaExportScheduler.scheduleForcedProtocolExport(aDataId);
		}
		else if (BCnExternalSystemNotificationType.PROTOCOL_CONFIDENTIAL_FLAG_UPDATE.equals(aNotificationType)) {
			deltaExportScheduler.scheduleProtocolConfidentialFlagExport(aDataId);
		}
		else if (BCnExternalSystemNotificationType.PROTOCOL_LEASER_UPDATE.equals(aNotificationType)) {
			deltaExportScheduler.scheduleProtocolLeaserExport(aDataId);
		}
		else if (BCnExternalSystemNotificationType.PROTOCOL_CAR_MODEL_UPDATE.equals(aNotificationType)) {
			deltaExportScheduler.scheduleProtocolCarModelExport(aDataId);
		}
		else if (BCnExternalSystemNotificationType.PROTOCOL_PROMO_CODE_UPDATE.equals(aNotificationType)) {
			deltaExportScheduler.scheduleProtocolPromoCodeExport(aDataId);
		}
		else if (BCnExternalSystemNotificationType.PROTOCOL_DEALER_ACCESS_UPDATE.equals(aNotificationType)) {
			deltaExportScheduler.scheduleProtocolDealerAccessExport(aDataId);
		}
		else if (BCnExternalSystemNotificationType.PROTOCOL_BASE_CONDITION_UPDATE.equals(aNotificationType)) {
			deltaExportScheduler.scheduleProtocolBaseConditionExport(aDataId);
		}
		else if (BCnExternalSystemNotificationType.CAR_MODEL_UPDATE.equals(aNotificationType)) {
			deltaExportScheduler.scheduleCarModelExport(aDataId);
		}
		else if (BCnExternalSystemNotificationType.CAR_MODEL_VERSION_UPDATE.equals(aNotificationType)) {
			deltaExportScheduler.scheduleCarModelVersionExport(aDataId);
		}
		else if (BCnExternalSystemNotificationType.BONUS_UPDATE.equals(aNotificationType)) {
			deltaExportScheduler.scheduleBonusExport(aDataId);
		}
		else if (BCnExternalSystemNotificationType.BONUS_CAR_MODEL_UPDATE.equals(aNotificationType)) {
			deltaExportScheduler.scheduleBonusCarModelExport(aDataId);
		}
		else if (BCnExternalSystemNotificationType.BONUS_EXCLUDED_CAR_MODEL_UPDATE.equals(aNotificationType)) {
			deltaExportScheduler.scheduleBonusExcludedCarModelExport(aDataId);
		}
		else if (BCnExternalSystemNotificationType.BONUS_EXCLUDED_CUSTOMER_UPDATE.equals(aNotificationType)) {
			deltaExportScheduler.scheduleBonusExcludedCustomerExport(aDataId);
		}
		else {
			throw new IllegalArgumentException("Unsupporrted notification type [" + aNotificationType + "]");
		}
	}

	@Override
	public void scheduleInternalDataExport(
			BCiSessionUser aSessionUser,
			List<BCcDataId> aMarketMandantIdList,
			boolean aOnlyActiveOrApprovedProtocolsIncluded,
			boolean aExportFullCustomerHierarchy,
			boolean aIncludeHistoricCustomerRelations,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCiExternalIfdbExportScheduler fullExportScheduler = createFullExportScheduler(
				aOnlyActiveOrApprovedProtocolsIncluded,
				aExportFullCustomerHierarchy,
				aIncludeHistoricCustomerRelations);

		BCiProgressHolder progressHolder;
		if (aProcessTask != null) {
			Long count = getTransactionalConcurrencyMediator().execute(
					() -> {
						Long protocolBaseConditionCount = protocolDAO.getProtocolBaseConditionCount(aMarketMandantIdList);
						Long protocolCount = protocolDAO.getProtocolCount(null, aMarketMandantIdList, null, null, null);
						Long sum = Stream.of(protocolCount, protocolBaseConditionCount).filter(Objects::nonNull).reduce(Long::sum).orElse(0L);
						return sum;
					},
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Count data");
			progressHolder = new BCcProgressHolder(aProcessTask, count);
		}
		else {
			progressHolder = null;
		}

		BCsConcurrencyUtils.executeInPagedBatch(
				(BCcDataId aLastId, Integer aRecordCount) -> protocolDAO.getProtocolBaseConditionIdList(
						aMarketMandantIdList,
						aLastId,
						aRecordCount),
				aProtocolBaseConditionId -> {
					fullExportScheduler.scheduleProtocolBaseConditionExport(aProtocolBaseConditionId);
					getLogger().debug("Protocol base condition export scheduling : [" + aProtocolBaseConditionId + "]!");
					if (progressHolder != null) {
						progressHolder.update();
					}
				},
				500,
				50,
				getTransactionalOptimisticConcurrencyMediator(), BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND);
		BCsConcurrencyUtils.executeInPagedBatch(
				(BCcDataId aLastId, Integer aRecordCount) -> protocolDAO.getProtocolIdList(
						null,
						aMarketMandantIdList, null, null, null, aLastId, aRecordCount),
				aProtocolId -> {
					fullExportScheduler.scheduleProtocolExport(aProtocolId);
					getLogger().debug("Protocol export scheduling : [" + aProtocolId + "]!");
					if (progressHolder != null) {
						progressHolder.update();
					}
				},
				500,
				50,
				getTransactionalOptimisticConcurrencyMediator(), BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND);

	}

	private BCiExternalIfdbExportScheduler createFullExportScheduler(
			boolean aOnlyActiveOrApprovedProtocolsIncluded,
			boolean aForceCustomerExportForAllMandants,
			boolean aIncludeHistoricCustomerRelations) {

		Function<BCnProtocolState, Boolean> protocolStateRestriction = null;
		if (aOnlyActiveOrApprovedProtocolsIncluded) {
			protocolStateRestriction = aProtocolState -> BCnProtocolState.ACTIVE.equals(aProtocolState) || BCnProtocolState.RELEASED.equals(
					aProtocolState);
		}

		BCiExternalIfdbExportScheduler externalIfdbExportScheduler = getApplicationContext().getBean(
				BCcExternalIfdbInitExportScheduler.class,
				getExternalSystemId(),
				protocolStateRestriction,
				aForceCustomerExportForAllMandants,
				aIncludeHistoricCustomerRelations);

		return externalIfdbExportScheduler;
	}

	@Override
	public boolean resolveIsProtocolAccountingDefinitionDsMandantCodeIndependentOnConfigurable(BCcDataId aMarketId) {
		Pair<BCcExternalSystemConfigurationEO, BCcExternalSystemConfigurationEO> citroenDsExternalSystemConfiguration = resolveCitroenDsExternalSystemConfiguration(
				aMarketId);
		BCcExternalSystemConfigurationEO citroenExternalSystemConfigurationEO = citroenDsExternalSystemConfiguration.getLeft();
		BCcExternalSystemConfigurationEO dsExternalSystemConfigurationEO = citroenDsExternalSystemConfiguration.getRight();

		boolean isIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroenConfigurable = resolveIsIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroenConfigurable(
				citroenExternalSystemConfigurationEO,
				dsExternalSystemConfigurationEO);
		return isIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroenConfigurable;
	}

	private boolean resolveIsIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroenConfigurable(
			BCcExternalSystemConfigurationEO aCitroenExternalSystemConfigurationEO,
			BCcExternalSystemConfigurationEO aDsExternalSystemConfigurationEO) {
		if (aCitroenExternalSystemConfigurationEO == null || aDsExternalSystemConfigurationEO == null
				|| !aCitroenExternalSystemConfigurationEO.isExternalSystemSupported()
				|| !aDsExternalSystemConfigurationEO.isExternalSystemSupported()
				|| !aCitroenExternalSystemConfigurationEO.isExportSupported() || !aDsExternalSystemConfigurationEO.isExportSupported()
				|| StringUtils.isEmpty(aCitroenExternalSystemConfigurationEO.getExternalMandantSubsidiaryCode())) {
			return false;
		}
		return true;
	}

	@Override
	public boolean resolveIsIProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroen(BCcDataId aMarketId) {

		Pair<BCcExternalSystemConfigurationEO, BCcExternalSystemConfigurationEO> citroenDsExternalSystemConfiguration = resolveCitroenDsExternalSystemConfiguration(
				aMarketId);
		BCcExternalSystemConfigurationEO citroenExternalSystemConfigurationEO = citroenDsExternalSystemConfiguration.getLeft();
		BCcExternalSystemConfigurationEO dsExternalSystemConfigurationEO = citroenDsExternalSystemConfiguration.getRight();

		boolean isIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroenConfigurable = resolveIsIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroenConfigurable(
				citroenExternalSystemConfigurationEO,
				dsExternalSystemConfigurationEO);
		if (!isIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroenConfigurable) {
			return false;
		}

		String citroenMandantCode = resolveProtocolAccountingDefinitionMandantCode(citroenExternalSystemConfigurationEO);
		String dsMandantCode = resolveProtocolAccountingDefinitionMandantCode(dsExternalSystemConfigurationEO);

		return !StringUtils.equals(citroenMandantCode, dsMandantCode);
	}

	private Pair<BCcExternalSystemConfigurationEO, BCcExternalSystemConfigurationEO> resolveCitroenDsExternalSystemConfiguration(BCcDataId aMarketId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		BCcMarketMandantEO citroenMarketMandantEO = systemDAO.findMarketMandant(aMarketId, BCnMandant.CITROEN);
		BCcMarketMandantEO dsMarketMandantEO = systemDAO.findMarketMandant(aMarketId, BCnMandant.DS);

		BCcExternalSystemConfigurationEO citroenExternalSystemConfigurationEO = null;
		BCcExternalSystemConfigurationEO dsExternalSystemConfigurationEO = null;

		if (citroenMarketMandantEO != null) {
			citroenExternalSystemConfigurationEO = externalSystemDAO.findExternalSystemConfiguration(
					getExternalSystemId(),
					citroenMarketMandantEO.getMarketMandantId());
		}
		if (dsMarketMandantEO != null) {
			dsExternalSystemConfigurationEO = externalSystemDAO.findExternalSystemConfiguration(
					getExternalSystemId(),
					dsMarketMandantEO.getMarketMandantId());
		}

		return Pair.of(citroenExternalSystemConfigurationEO, dsExternalSystemConfigurationEO);
	}

	private BCcExternalSystemDataConfigurationEO resolveExternalProtocolAccountingDefinitionConfiguration(BCcExternalSystemConfigurationEO aExternalSystemConfigurationEO) {
		BCcExternalSystemDataConfigurationEO externalSystemDataConfigurationEO = aExternalSystemConfigurationEO.getExternalSystemDataConfigurationCollection().stream()
				.filter(e -> BCnIfdbDataType.PROTOCOL_ACCOUNTING_DEFINITION.getItemCode().equals(e.getDataContextCode())).findAny().orElse(null);
		return externalSystemDataConfigurationEO;
	}

	private String resolveProtocolAccountingDefinitionMandantCode(BCcExternalSystemConfigurationEO aExternalSystemConfigurationEO) {
		BCcExternalSystemDataConfigurationEO externalSystemDataConfigurationEO = resolveExternalProtocolAccountingDefinitionConfiguration(
				aExternalSystemConfigurationEO);
		return resolveProtocolAccountingDefinitionMandantCode(aExternalSystemConfigurationEO, externalSystemDataConfigurationEO);
	}

	private String resolveProtocolAccountingDefinitionMandantCode(
			BCcExternalSystemConfigurationEO aExternalSystemConfigurationEO,
			BCcExternalSystemDataConfigurationEO aExternalSystemDataConfigurationEO) {
		return aExternalSystemDataConfigurationEO != null
				? aExternalSystemDataConfigurationEO.getExternalMandantCode()
				: aExternalSystemConfigurationEO.getExternalMandantCode();
	}

	@Override
	public boolean updateIsProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroen(
			BCcDataId aMarketId,
			boolean aIsIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroen) {

		Pair<BCcExternalSystemConfigurationEO, BCcExternalSystemConfigurationEO> citroenDsExternalSystemConfiguration = resolveCitroenDsExternalSystemConfiguration(
				aMarketId);
		BCcExternalSystemConfigurationEO citroenExternalSystemConfigurationEO = citroenDsExternalSystemConfiguration.getLeft();
		BCcExternalSystemConfigurationEO dsExternalSystemConfigurationEO = citroenDsExternalSystemConfiguration.getRight();

		boolean isIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroenConfigurable = resolveIsIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroenConfigurable(
				citroenExternalSystemConfigurationEO,
				dsExternalSystemConfigurationEO);
		if (!isIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroenConfigurable) {
			throw new IllegalStateException("Ifdb protocol accounting definition ds mandant code sharing for ds/citroen is not possible!");
		}

		BCcExternalSystemDataConfigurationEO dsExternalSystemDataConfigurationEO = resolveExternalProtocolAccountingDefinitionConfiguration(
				dsExternalSystemConfigurationEO);

		String oldDsMandantCode = resolveProtocolAccountingDefinitionMandantCode(
				dsExternalSystemConfigurationEO,
				dsExternalSystemDataConfigurationEO);
		String citroenMandantCode = resolveProtocolAccountingDefinitionMandantCode(citroenExternalSystemConfigurationEO);

		String newDsMandantCode = aIsIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroen
				? DEFAULT_EXTERNAL_DS_CODE
				: citroenMandantCode;

		if (StringUtils.equals(oldDsMandantCode, newDsMandantCode)) {
			return false;
		}

		if (dsExternalSystemDataConfigurationEO == null) {
			dsExternalSystemDataConfigurationEO = new BCcExternalSystemDataConfigurationEO();
			dsExternalSystemDataConfigurationEO.setExternalSystemConfiguration(dsExternalSystemConfigurationEO);
			dsExternalSystemDataConfigurationEO.setDataContextCode(BCnIfdbDataType.PROTOCOL_ACCOUNTING_DEFINITION.getItemCode());
		}
		dsExternalSystemDataConfigurationEO.setExternalMandantCode(newDsMandantCode);

		if (dsExternalSystemDataConfigurationEO.getExternalSystemDataConfigurationId() == null) {
			BCiExternalSystemDAO externalSystemDAO = getDaoManager().getExternalSystemDAO();
			externalSystemDAO.insertExternalSystemDataConfiguration(dsExternalSystemDataConfigurationEO);
		}

		return true;
	}
}
