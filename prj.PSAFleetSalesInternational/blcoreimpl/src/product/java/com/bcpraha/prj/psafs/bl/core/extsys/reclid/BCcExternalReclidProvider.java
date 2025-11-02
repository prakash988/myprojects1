package com.bcpraha.prj.psafs.bl.core.extsys.reclid;

import java.util.List;
import java.util.Set;
import java.util.function.Function;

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
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;

/**
 * <p>
 * Title: {@link BCcExternalReclidProvider}
 * </p>
 * <p>
 * Description: External RECLID provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.10.2020 10:15
 */
@Service
public class BCcExternalReclidProvider extends BCcExternalCommonProvider implements BCiExternalReclidProvider {

	@Autowired
	private BCiExternalReclidExportProvider externalReclidExportProvider;

	private BCiExternalReclidExportScheduler deltaExportScheduler;

	@Override
	protected void initializeProvider() {
		super.initializeProvider();

		BCcDataId externalSystemId = getExternalSystemId();
		deltaExportScheduler = getApplicationContext().getBean(
				BCiExternalReclidExportScheduler.class,
				externalSystemId,
				true,
				null);

	}

	@Override
	protected BCnExternalSystemType getExternalSystemType() {
		return BCnExternalSystemType.RECLID;
	}

	@Override
	public BCnExternalSystemDataExportType[] getSupportedDataExportTypes() {
		return new BCnExternalSystemDataExportType[] {
				BCnExternalSystemDataExportType.RECLID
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
				BCnExternalSystemNotificationType.PROTOCOL_LEASER_UPDATE);
	}

	@Override
	public void importExternalData(
			BCiSessionUser aSessionUser, BCcProcessTask<BCcDataId> aProcessTask) {
		throw new UnsupportedOperationException("Import operation is not supported");
	}

	@Override
	public void exportInternalData(BCiSessionUser aSessionUser, BCcDataId aMarketMandantId) {

		exportData(
				aSessionUser,
				true,
				BCcExternalReclidConfiguration.getOutputPath(),
				BCnExternalSystemDataExportType.RECLID,
				(aExportLogCommand, aDataExportType) -> externalReclidExportProvider.exportData(
						aSessionUser,
						aMarketMandantId,
						getExternalSystemId(),
						aDataExportType,
						aExportLogCommand,
						false),
				BCcExternalReclidConfiguration.getArchiveDirectoryPath());

	}

	@Override
	public void exportInternalOptimizedData(BCiSessionUser aSessionUser, BCcDataId aMarketMandantId) {

		exportData(
				aSessionUser,
				true,
				BCcExternalReclidConfiguration.getOutputPath(),
				BCnExternalSystemDataExportType.RECLID,
				(aExportLogCommand, aDataExportType) -> externalReclidExportProvider.exportData(
						aSessionUser,
						aMarketMandantId,
						getExternalSystemId(),
						aDataExportType,
						aExportLogCommand,
						true),
				BCcExternalReclidConfiguration.getArchiveDirectoryPath());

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
		else {
			throw new IllegalArgumentException("Unsupporrted notification type [" + aNotificationType + "]");
		}
	}

	@Override
	public void scheduleInternalDataExport(
			BCiSessionUser aSessionUser,
			List<BCcDataId> aMarketMandantIdList,
			boolean aOnlyActiveOrApprovedProtocolsIncluded, BCcProcessTask<BCcDataId> aProcessTask) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCiProgressHolder progressHolder;
		if (aProcessTask != null) {
			Long customerCount = getTransactionalConcurrencyMediator().execute(
					() -> protocolDAO.getProtocolCount(null, aMarketMandantIdList, null, null, null),
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Count protocols");
			progressHolder = new BCcProgressHolder(aProcessTask, customerCount);
		}
		else {
			progressHolder = null;
		}

		BCiExternalReclidExportScheduler fullExportScheduler = createFullExportScheduler(aOnlyActiveOrApprovedProtocolsIncluded);

		BCsConcurrencyUtils.executeInPagedBatch(
				(BCcDataId aLastId, Integer aRecordCount) -> protocolDAO.getProtocolIdList(
						null,
						aMarketMandantIdList,
						null,
						null,
						null,
						aLastId,
						aRecordCount),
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

	private BCiExternalReclidExportScheduler createFullExportScheduler(boolean aOnlyActiveOrApprovedProtocolsIncluded) {

		Function<BCnProtocolState, Boolean> protocolStateRestriction = null;
		if (aOnlyActiveOrApprovedProtocolsIncluded) {
			protocolStateRestriction = aProtocolState -> BCnProtocolState.ACTIVE.equals(aProtocolState) || BCnProtocolState.RELEASED.equals(
					aProtocolState);
		}

		BCiExternalReclidExportScheduler externalReclidExportScheduler = getApplicationContext().getBean(
				BCiExternalReclidExportScheduler.class,
				getExternalSystemId(),
				false,
				protocolStateRestriction);

		return externalReclidExportScheduler;
	}
}
