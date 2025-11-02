package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.grid.BCnScoringKpiValueGridViewType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringKpiType;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.scoring.BCiScoringKpiValueItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.protocol.scoring.BCcScoringKpiTOHelper;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi.BCcgdScoringKpiValueBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi.BCcgdScoringKpiValueDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi.BCcgdScoringKpiValueValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi.BCiChangedScoringKpiValueITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi.BCiNewScoringKpiValueITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi.BCiScoringKpiValueBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi.BCiScoringKpiValueDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi.BCiScoringKpiValueValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi.BCigdScoringKpiValueValidationResultOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringKpiEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringKpiValueEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcScoringKpiVersionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;

/**
 * <p>
 * Title: {@link BCcScoringKpiFacade}
 * </p>
 * <p>
 * Description: Scoring Kpi Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 11-08-2023 12:18
 */
@Service
public class BCcScoringKpiFacade extends BCcCommonFacade implements BCiScoringKpiFacade {

	private static final String SCORING_KPI_VALUE_ID_PARAM_NAME = "aScoringKpiValueId";

	@Autowired
	private BCiProtocolSecurityResolver protocolSecurityResolver;

	@Autowired
	private BCcScoringKpiTOHelper scoringKpiTOHelper;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_SCORING_KPI_VALUE_LIST)
	public BCiScoringKpiValueBrowseViewOTO getScoringKpiValueBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCiGeneralMarketSecurityCondition marketSecurityCondition = protocolSecurityResolver.resolveScoringKpiValueSecurityCondition(
				sessionUser,
				false);

		List<BCiScoringKpiValueItemOTO> scoringKpiValueItemOTOList = protocolDAO.getScoringKpiValueItemList(
				marketSecurityCondition.getMarketCondition(),
				aDataFilter);
		Long scoringKpiValueItemCount = protocolDAO.getScoringKpiValueItemCount(marketSecurityCondition.getMarketCondition(), aDataFilter);

		BCnPermissionLevel scoringKpiValueCreationPermissionLevel = protocolSecurityResolver.resolveScoringKpiValueCreationPermissionLevel(
				sessionUser);
		BCnPermissionLevel scoringKpiValueExportPermissionLevel = protocolSecurityResolver.resolveScoringKpiValueListExportPermissionLevel(
				sessionUser);

		BCiScoringKpiValueBrowseViewOTO scoringKpiValueBrowseViewOTO = scoringKpiTOHelper.fillScoringKpiValueBrowseViewOTO(
				new BCcgdScoringKpiValueBrowseViewOTO(),
				scoringKpiValueItemOTOList,
				scoringKpiValueItemCount,
				scoringKpiValueCreationPermissionLevel,
				scoringKpiValueExportPermissionLevel);

		return scoringKpiValueBrowseViewOTO;

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_SCORING_KPI_VALUE_LIST)
	public BCiGridConfigurationOTO modifyScoringKpiValueGridConfiguration(
			BCnScoringKpiValueGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		BCiSessionUser sessionUser = getSessionUser();
		Set<String> hiddenFieldNameSet = appendHiddenMarketAndMandantGridFields(
				sessionUser,
				null,
				BCcgTOMetadata.PROTOCOL_SCORING_SCORING_KPI_VALUE_ITEM_OTO.MARKET_NAME,
				null);
		modifyGridConfiguration(aGridConfiguration, null, null, hiddenFieldNameSet);

		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.EXPORT_SCORING_KPI_VALUE_LIST)
	public String getScoringKpiValueBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createScoringKpiValueBrowseExport(
				aFilter,
				aProcessTask));
		return pId;
	}

	private BCcDataId createScoringKpiValueBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCiGeneralMarketSecurityCondition marketSecurityCondition = protocolSecurityResolver.resolveScoringKpiValueSecurityCondition(
				sessionUser,
				false);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> protocolDAO.getScoringKpiValueItemList(
						marketSecurityCondition.getMarketCondition(),
						filter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_SCORING_KPI_VALUE, paramName = SCORING_KPI_VALUE_ID_PARAM_NAME)
	public BCiScoringKpiValueDetailOTO getScoringKpiValueDetail(BCcDataId aScoringKpiValueId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcScoringKpiValueEO existingScoringKpiValueEO = protocolDAO.getScoringKpiValue(aScoringKpiValueId, LockMode.NONE);

		BCcScoringKpiEO scoringKpiEO = existingScoringKpiValueEO.getScoringKpiVersion().getScoringKpi();
		BCcScoringKpiVersionEO currentScoringKpiVersionEO = scoringKpiEO.getCurrentScoringKpiVersion();

		boolean isCurrentVersion = BCsObjectUtils.objectsEqual(existingScoringKpiValueEO, scoringKpiEO.getCurrentScoringKpiVersion());

		BCcDataId scoringKpiValueId = aScoringKpiValueId;
		BCcScoringKpiValueEO scoringKpiValueEO;
		scoringKpiValueEO = existingScoringKpiValueEO;
		if (!isCurrentVersion) {
			Optional<BCcScoringKpiValueEO> scoringKpiValue = currentScoringKpiVersionEO.getScoringKpiValueCollection().stream()
					.filter(x -> x.getVolumeFrom().equals(existingScoringKpiValueEO.getVolumeFrom()))
					.findFirst();
			if (scoringKpiValue.isEmpty()) {
				throw new BCxDataNotFoundException();
			}
			scoringKpiValueEO = scoringKpiValue.get();
			scoringKpiValueId = scoringKpiValueEO.getScoringKpiValueId();
		}

		BCnPermissionLevel marketFieldPermissionLevel = protocolSecurityResolver.resolveScoringKpiValueMarketFieldPermissionLevel(
				sessionUser,
				scoringKpiValueId);

		BCnPermissionLevel modificationPermissionLevel = protocolSecurityResolver.resolveScoringKpiValueModificationPermissionLevel(
				sessionUser,
				scoringKpiValueId);

		BCnPermissionLevel deletionPermissionLevel = protocolSecurityResolver.resolveScoringKpiValueDeletionPermissionLevel(
				sessionUser,
				scoringKpiValueId);

		BCiScoringKpiValueDetailOTO scoringKpiValueDetailOTO = scoringKpiTOHelper.fillScoringKpiValueDetailOTO(
				new BCcgdScoringKpiValueDetailOTO(),
				scoringKpiValueEO,
				marketFieldPermissionLevel,
				modificationPermissionLevel,
				deletionPermissionLevel);

		return scoringKpiValueDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_SCORING_KPI_VALUE)
	public BCiScoringKpiValueDetailOTO getScoringKpiValueDetailForNew() {

		BCiSessionUser sessionUser = getSessionUser();

		BCiGeneralMarketSecurityCondition marketSecurityCondition = protocolSecurityResolver.resolveScoringKpiValueSecurityCondition(
				sessionUser,
				true);
		BCcMarketEO marketEO = resolveDefaultMarket(sessionUser, marketSecurityCondition.getMarketCondition());

		BCnPermissionLevel marketFieldPermissionLevel = protocolSecurityResolver.resolveScoringKpiValueMarketFieldPermissionLevel(
				sessionUser,
				null);

		BCnPermissionLevel scoringKpiValueModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel scoringKpiValueDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCiScoringKpiValueDetailOTO scoringKpiValueDetailOTO = scoringKpiTOHelper.fillScoringKpiValueDetailForNewOTO(
				new BCcgdScoringKpiValueDetailOTO(),
				marketEO,
				marketFieldPermissionLevel,
				scoringKpiValueModificationPermissionLevel,
				scoringKpiValueDeletionPermissionLevel);

		return scoringKpiValueDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_SCORING_KPI_VALUE, paramName = SCORING_KPI_VALUE_ID_PARAM_NAME)
	public BCcDataId createScoringKpiValue(BCiNewScoringKpiValueITO aNewScoringKpiValueITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCiGeneralMarketSecurityCondition marketSecurityCondition = protocolSecurityResolver.resolveScoringKpiValueSecurityCondition(
				sessionUser,
				true);

		BCcMarketEO marketEO = systemDAO.getMarket(aNewScoringKpiValueITO.getMarketId());

		validateMarket(marketSecurityCondition.getMarketCondition(), marketEO);

		BCcScoringKpiEO scoringKpiEO = protocolDAO.findScoringKpi(
				aNewScoringKpiValueITO.getMarketId(),
				aNewScoringKpiValueITO.getScoringKpiType());

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);
		if (scoringKpiEO == null) {
			scoringKpiEO = new BCcScoringKpiEO();
			scoringKpiEO.setMarket(marketEO);
			scoringKpiEO.setScoringKpiType(aNewScoringKpiValueITO.getScoringKpiType());
			scoringKpiEO.setCreatedAt(modificationContext.getModificationDate());
			scoringKpiEO.setCreatedBy(modificationContext.getModificationUser());
			scoringKpiEO.setChangedBy(modificationContext.getModificationUser());
			scoringKpiEO.setChangedAt(modificationContext.getModificationDate());

			scoringKpiEO = protocolDAO.insertScoringKpi(scoringKpiEO);
		}

		List<BCcScoringKpiValueEO> newScoringKpiValueList = updateScoringKpiValueData(
				modificationContext,
				scoringKpiEO, aKpiValueDataMap -> aKpiValueDataMap.put(aNewScoringKpiValueITO.getVolumeFrom(), aNewScoringKpiValueITO.getPoints()));

		Optional<BCcScoringKpiValueEO> result = newScoringKpiValueList.stream().filter(x -> x.getVolumeFrom().equals(aNewScoringKpiValueITO.getVolumeFrom())).findFirst();
		return result.map(BCcScoringKpiValueEO::getScoringKpiValueId).orElse(null);

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_SCORING_KPI_VALUE, paramName = "aChangedScoringKpiValueITO.scoringKpiValueId")
	@EntityLock(entityClass =BCcScoringKpiValueEO.class, idParamName= "aChangedScoringKpiValueITO.scoringKpiValueId")
	public BCcDataId modifyScoringKpiValue(BCiChangedScoringKpiValueITO aChangedScoringKpiValueITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcScoringKpiValueEO existingKpiValueEO = protocolDAO.getScoringKpiValue(
				aChangedScoringKpiValueITO.getScoringKpiValueId(),
				LockMode.PESSIMISTIC_WRITE);
		existingKpiValueEO.setChangeTimestamp(aChangedScoringKpiValueITO.getChangeTimestamp());

		if (!isKpiValueModified(existingKpiValueEO, aChangedScoringKpiValueITO)) {
			return aChangedScoringKpiValueITO.getScoringKpiValueId();
		}

		List<BCcScoringKpiValueEO> newScoringKpiValueList = updateScoringKpiValueData(
				createModificationContext(sessionUser),
				existingKpiValueEO.getScoringKpiVersion().getScoringKpi(),
				aKpiValueDataMap -> {
					if (!BCsObjectUtils.objectsEqual(existingKpiValueEO.getVolumeFrom(), aChangedScoringKpiValueITO.getVolumeFrom())) {
						aKpiValueDataMap.remove(existingKpiValueEO.getVolumeFrom());
					}
					aKpiValueDataMap.put(aChangedScoringKpiValueITO.getVolumeFrom(), aChangedScoringKpiValueITO.getPoints());
				});

		Optional<BCcScoringKpiValueEO> result = newScoringKpiValueList.stream().filter(x -> x.getVolumeFrom().equals(aChangedScoringKpiValueITO.getVolumeFrom())).findFirst();
		return result.map(BCcScoringKpiValueEO::getScoringKpiValueId).orElse(null);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.DELETE_SCORING_KPI_VALUE, paramName = SCORING_KPI_VALUE_ID_PARAM_NAME)
	public void deleteScoringKpiValue(BCcDataId aScoringKpiValueId, Long aChangeTimestamp) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcScoringKpiValueEO existingKpiValueEO = protocolDAO.getScoringKpiValue(
				aScoringKpiValueId,
				LockMode.PESSIMISTIC_WRITE);

		updateScoringKpiValueData(
				createModificationContext(sessionUser),
				existingKpiValueEO.getScoringKpiVersion().getScoringKpi(),
				aKpiValueDataMap -> aKpiValueDataMap.remove(existingKpiValueEO.getVolumeFrom()));
	}

	private List<BCcScoringKpiValueEO> updateScoringKpiValueData(
			BCcDataModificationContext aModificationContext,
			BCcScoringKpiEO aScoringKpiEO,
			Consumer<Map<Integer, BigDecimal>> aVolumeDataUpdater) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		Collection<BCcScoringKpiValueEO> scoringKpiValueCollection = aScoringKpiEO.getCurrentScoringKpiVersion() != null
				? aScoringKpiEO.getCurrentScoringKpiVersion().getScoringKpiValueCollection()
				: Collections.emptyList();

		TreeMap<Integer, BigDecimal> kpiValueData = scoringKpiValueCollection.stream()
				.collect(Collectors.toMap(BCcScoringKpiValueEO::getVolumeFrom, BCcScoringKpiValueEO::getPoints, (aBigDecimal, aBigDecimal2) -> {
							throw new IllegalStateException();
						},
						() -> new TreeMap<>(Comparator.comparing(aPoints -> aPoints))));
		aVolumeDataUpdater.accept(kpiValueData);

		BCcScoringKpiVersionEO newScoringKpiVersionEO = createScoringKpiVersion(aModificationContext, aScoringKpiEO);

		int iIndex = 0;
		int prevVolumeFrom = -1;
		List<BCcScoringKpiValueEO> scoringKpiValueList = new ArrayList<>();
		for (Map.Entry<Integer, BigDecimal> entry : kpiValueData.entrySet()) {

			if (prevVolumeFrom >= 0 && prevVolumeFrom >= entry.getKey()) {
				throw new IllegalStateException("No two kpi values can have same volumeFrom");
			}

			prevVolumeFrom = entry.getKey();

			BCcScoringKpiValueEO newKpiValueEO = new BCcScoringKpiValueEO();
			newKpiValueEO.setVolumeFrom(entry.getKey());
			newKpiValueEO.setPoints(entry.getValue());
			newKpiValueEO.setScoringKpiVersion(newScoringKpiVersionEO);
			if (iIndex < kpiValueData.size() - 1) {
				Map.Entry<Integer, BigDecimal> nextEntry = kpiValueData.higherEntry(entry.getKey());
				newKpiValueEO.setVolumeTo(nextEntry.getKey() - 1);
			}
			else {
				newKpiValueEO.setVolumeTo(BCsCommonConsts.MAXIMAL_SCORING_KPI_VOLUME_TO);
			}

			iIndex++;

			BCcScoringKpiValueEO newScoringKpiValueEO = protocolDAO.insertScoringKpiValue(newKpiValueEO);
			scoringKpiValueList.add(newScoringKpiValueEO);
		}

		aScoringKpiEO.setCurrentScoringKpiVersion(newScoringKpiVersionEO);
		aScoringKpiEO.setChangedAt(aModificationContext.getModificationDate());
		aScoringKpiEO.setChangedBy(aModificationContext.getModificationUser());

		return scoringKpiValueList;
	}

	private boolean isKpiValueModified(BCcScoringKpiValueEO aKpiValueEO, BCiChangedScoringKpiValueITO aScoringKpiValueITO) {
		return !aKpiValueEO.getVolumeFrom().equals(aScoringKpiValueITO.getVolumeFrom())
				|| !aKpiValueEO.getPoints().equals(aScoringKpiValueITO.getPoints());
	}

	private BCcScoringKpiVersionEO createScoringKpiVersion(
			BCcDataModificationContext aModificationContext,
			BCcScoringKpiEO aScoringKpiEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcScoringKpiVersionEO newScoringKpiVersionEO = new BCcScoringKpiVersionEO();
		newScoringKpiVersionEO.setScoringKpi(aScoringKpiEO);
		newScoringKpiVersionEO.setCreatedBy(aModificationContext.getModificationUser());
		newScoringKpiVersionEO.setCreatedAt(aModificationContext.getModificationDate());
		newScoringKpiVersionEO.setChangedBy(aModificationContext.getModificationUser());
		newScoringKpiVersionEO.setChangedAt(aModificationContext.getModificationDate());
		protocolDAO.insertScoringKpiVersion(newScoringKpiVersionEO);
		return newScoringKpiVersionEO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiScoringKpiValueValidationResultOTO validateScoringKpiValueAttributes(
			BCcDataId aMarketId, BCnScoringKpiType aScoringKpiType, BCcDataId aScoringKpiValueId,
			Integer aVolumeFrom) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcScoringKpiEO scoringKpiEO;
		if (aScoringKpiValueId != null) {
			BCcScoringKpiValueEO scoringKpiValueEO = protocolDAO.getScoringKpiValue(aScoringKpiValueId, LockMode.NONE);
			scoringKpiEO = scoringKpiValueEO.getScoringKpiVersion().getScoringKpi();
		}
		else {
			scoringKpiEO = protocolDAO.findScoringKpi(aMarketId, aScoringKpiType);
		}

		int volumeFrom = BCsCommonUtils.coalesce(aVolumeFrom, 0);
		int volumeTo = BCsCommonConsts.MAXIMAL_SCORING_KPI_VOLUME_TO;
		if (scoringKpiEO != null) {
			volumeTo = scoringKpiEO.getCurrentScoringKpiVersion().getScoringKpiValueCollection().stream()
					.mapToInt(BCcScoringKpiValueEO::getVolumeFrom)
					.sorted()
					.filter(e -> e > volumeFrom + 1)
					.map(e -> e - 1)
					.min()
					.orElse(volumeTo);
		}

		BCigdScoringKpiValueValidationResultOTO scoringKpiValueValidationResultOTO = scoringKpiTOHelper.fillScoringKpiValueValidationResultOTO(
				new BCcgdScoringKpiValueValidationResultOTO(),
				volumeFrom,
				volumeTo);
		return scoringKpiValueValidationResultOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList() {
		BCiGeneralMarketSecurityCondition marketSecurityCondition = protocolSecurityResolver.resolveScoringKpiValueSecurityCondition(
				getSessionUser(),
				true);

		List<BCiKeyValueOTO<BCcDataId, String>> marketList = systemTOResolver.getAvailableMarketKeyValueList(
				marketSecurityCondition.getMarketCondition(),
				true);
		return marketList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList() {
		BCiSessionUser sessionUser = getSessionUser();
		BCiGeneralMarketSecurityCondition scoringKpiValueSecurityCondition = protocolSecurityResolver.resolveScoringKpiValueSecurityCondition(
				sessionUser,
				false);
		List<BCiKeyValueOTO<String, String>> availableMarketNameList = systemTOResolver.getAvailableMarketNameList(
				scoringKpiValueSecurityCondition.getMarketCondition(),
				true);
		return availableMarketNameList;
	}

}
