package com.bcpraha.prj.sdbp.bl.facade.planning.monetary;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.export.BCiExportDataCommand;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnExternalBankActionGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnExternalIncentiveActionGridViewType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionVersionState;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.extsys.BCnExternalActionType;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.extsys.BCiExternalBankActionItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.extsys.BCiExternalIncentiveActionItemOTO;
import com.bcpraha.prj.sdbp.bl.core.extsys.vkf.BCiExternalVkfProvider;
import com.bcpraha.prj.sdbp.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdbp.bl.core.planning.monetary.action.extsys.BCiExternalActionSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.extsys.BCcExternalActionTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.extsys.BCcgdExternalBankActionBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.extsys.BCcgdExternalIncentiveActionBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.extsys.BCiExternalBankActionBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.extsys.BCiExternalIncentiveActionBrowseViewOTO;
import com.bcpraha.prj.sdbp.dal.dao.planning.monetary.BCiPromoteActionDAO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionEO;

/**
 * <p>
 * Title: {@link BCcExternalActionFacade}
 * </p>
 * <p>
 * Description: External system facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.04.2020 17:10
 */
@Service
public class BCcExternalActionFacade extends BCcCommonFacade implements BCiExternalActionFacade {

	private static final String PROMOTE_ACTION_ID_PARAM_NAME = "aPromoteActionId";

	@Autowired
	private BCiExternalActionSecurityResolver externalActionSecurityResolver;

	@Autowired
	private BCcExternalActionTOHelper externalActionTOHelper;

	@Autowired
	private BCiExternalVkfProvider externalVkfProvider;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_ACTION_SECURITY_ACTION.VIEW_EXTERNAL_INCENTIVE_ACTION_LIST, paramName = PROMOTE_ACTION_ID_PARAM_NAME)
	public BCiExternalIncentiveActionBrowseViewOTO getExternalIncentiveActionBrowseView(
			BCcDataId aPromoteActionId, BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();

		List<BCiExternalIncentiveActionItemOTO> externalIncentiveActionItemList = promoteActionDAO.getExternalIncentiveActionItemList(
				aPromoteActionId,
				aDataFilter);
		BCiExternalIncentiveActionItemOTO externalIncentiveActionSummaryItemOTO = promoteActionDAO.getExternalIncentiveActionSummaryItem(
				aPromoteActionId,
				aDataFilter);
		Long count = promoteActionDAO.getExternalIncentiveActionItemCount(
				aPromoteActionId,
				aDataFilter);

		BCnPermissionLevel externalIncentiveActionExportListPermissionLevel = externalActionSecurityResolver.resolveExternalIncentiveActionListExportPermissionLevel(
				sessionUser,
				aPromoteActionId);
		BCnPermissionLevel externalActionDataUpdatingPermissionLevel = externalActionSecurityResolver.resolveExternalActionDataUpdatingPermissionLevel(
				sessionUser,
				aPromoteActionId);

		BCiExternalIncentiveActionBrowseViewOTO externalIncentiveActionBrowseViewOTO = externalActionTOHelper.fillExternalIncentiveActionBrowseViewOTO(
				new BCcgdExternalIncentiveActionBrowseViewOTO(),
				externalIncentiveActionItemList,
				externalIncentiveActionSummaryItemOTO,
				count,
				externalIncentiveActionExportListPermissionLevel,
				externalActionDataUpdatingPermissionLevel);

		return externalIncentiveActionBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_ACTION_SECURITY_ACTION.VIEW_EXTERNAL_INCENTIVE_ACTION_LIST, paramName = PROMOTE_ACTION_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyExternalIncentiveActionGridConfiguration(
			BCcDataId aPromoteActionId,
			BCnExternalIncentiveActionGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_ACTION_SECURITY_ACTION.EXPORT_EXTERNAL_INCENTIVE_ACTION_LIST, paramName = PROMOTE_ACTION_ID_PARAM_NAME)
	public String getExternalIncentiveActionBrowseExportAsyncProcess(
			BCcDataId aPromoteActionId, BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createExternalIncentiveActionBrowseExport(
				aPromoteActionId,
				aFilter,
				aProcessTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_ACTION_SECURITY_ACTION.EXPORT_EXTERNAL_INCENTIVE_ACTION_LIST, paramName = PROMOTE_ACTION_ID_PARAM_NAME)
	public BCcDataId getExternalIncentiveActionBrowseExport(
			BCcDataId aPromoteActionId, BCiExportDataFilterITO<?> aFilter) {
		return createExternalIncentiveActionBrowseExport(aPromoteActionId, aFilter, null);
	}

	private BCcDataId createExternalIncentiveActionBrowseExport(
			BCcDataId aPromoteActionId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				new BCiExportDataCommand<>() {
					@Override
					public List<? extends BCiOutputDataObject> getData(BCiExportDataFilterITO<?> aFilter) {
						return promoteActionDAO.getExternalIncentiveActionItemList(aPromoteActionId, aFilter);
					}

					@Override
					public Long getCount(BCiExportDataFilterITO<?> aFilter) {
						return promoteActionDAO.getExternalIncentiveActionItemCount(
								aPromoteActionId,
								aFilter);
					}
				});

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_ACTION_SECURITY_ACTION.VIEW_EXTERNAL_BANK_ACTION_LIST, paramName = PROMOTE_ACTION_ID_PARAM_NAME)
	public BCiExternalBankActionBrowseViewOTO getExternalBankActionBrowseView(
			BCcDataId aPromoteActionId, BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();

		List<BCiExternalBankActionItemOTO> externalBankActionItemList = promoteActionDAO.getExternalBankActionItemList(
				aPromoteActionId,
				aDataFilter);
		BCiExternalBankActionItemOTO externalBankActionSummaryItemOTO = promoteActionDAO.getExternalBankActionSummaryItem(
				aPromoteActionId,
				aDataFilter);
		Long count = promoteActionDAO.getExternalBankActionItemCount(
				aPromoteActionId,
				aDataFilter);

		BCnPermissionLevel externalBankActionExportListPermissionLevel = externalActionSecurityResolver.resolveExternalBankActionListExportPermissionLevel(
				sessionUser,
				aPromoteActionId);
		BCnPermissionLevel externalActionDataUpdatingPermissionLevel = externalActionSecurityResolver.resolveExternalActionDataUpdatingPermissionLevel(
				sessionUser,
				aPromoteActionId);

		BCiExternalBankActionBrowseViewOTO externalBankActionBrowseViewOTO = externalActionTOHelper.fillExternalBankActionBrowseViewOTO(
				new BCcgdExternalBankActionBrowseViewOTO(),
				externalBankActionItemList,
				externalBankActionSummaryItemOTO,
				count,
				externalBankActionExportListPermissionLevel,
				externalActionDataUpdatingPermissionLevel);

		return externalBankActionBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_ACTION_SECURITY_ACTION.VIEW_EXTERNAL_BANK_ACTION_LIST, paramName = PROMOTE_ACTION_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyExternalBankActionGridConfiguration(
			BCcDataId aPromoteActionId,
			BCnExternalBankActionGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_ACTION_SECURITY_ACTION.EXPORT_EXTERNAL_BANK_ACTION_LIST, paramName = PROMOTE_ACTION_ID_PARAM_NAME)
	public String getExternalBankActionBrowseExportAsyncProcess(
			BCcDataId aPromoteActionId, BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createExternalBankActionBrowseExport(
				aPromoteActionId,
				aFilter,
				aProcessTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_ACTION_SECURITY_ACTION.EXPORT_EXTERNAL_BANK_ACTION_LIST, paramName = PROMOTE_ACTION_ID_PARAM_NAME)
	public BCcDataId getExternalBankActionBrowseExport(
			BCcDataId aPromoteActionId, BCiExportDataFilterITO<?> aFilter) {
		return createExternalBankActionBrowseExport(aPromoteActionId, aFilter, null);
	}

	private BCcDataId createExternalBankActionBrowseExport(
			BCcDataId aPromoteActionId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				new BCiExportDataCommand<>() {

					@Override
					public List<? extends BCiOutputDataObject> getData(BCiExportDataFilterITO<?> aFilter) {
						return promoteActionDAO.getExternalBankActionItemList(
								aPromoteActionId,
								aFilter);
					}

					@Override
					public Long getCount(BCiExportDataFilterITO<?> aFilter) {
						return promoteActionDAO.getExternalBankActionItemCount(
								aPromoteActionId,
								aFilter);
					}
				});

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_ACTION_SECURITY_ACTION.UPDATE_EXTERNAL_ACTION_DATA, paramName = PROMOTE_ACTION_ID_PARAM_NAME)
	public String getUpdateExternalActionDataAsyncProcess(BCcDataId aPromoteActionId) {
		String pId = getAsyncProcessExecutor().<Void>createAsyncProcessTask(
				aProcessTask -> updateExternalActionData(getSessionUser(), aPromoteActionId));
		return pId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_ACTION_SECURITY_ACTION.UPDATE_EXTERNAL_ACTION_DATA, paramName = PROMOTE_ACTION_ID_PARAM_NAME)
	public void updateExternalActionData(BCcDataId aPromoteActionId) {
		updateExternalActionData(getSessionUser(), aPromoteActionId);
	}

	private void updateExternalActionData(
			BCiSessionUser aSessionUser,
			final BCcDataId aPromoteActionId) {
		externalVkfProvider.importPromoteActionData(aSessionUser, aPromoteActionId);
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_ACTION_SECURITY_ACTION.UPDATE_ALL_EXTERNAL_ACTION_DATA)
	public void updateAllExternalActionData() {
		BCiSessionUser sessionUser = getSessionUser();

		Calendar cal = BCsCalendarUtils.getCalendarInstance(sessionUser.getCurrentTimeZone(), sessionUser.getCurrentLocale());
		cal.set(cal.get(Calendar.YEAR) - 1, Calendar.DECEMBER, 1, 0, 0, 0);
		Date validUntilStart = cal.getTime();
		BCcDateRange validUntil = BCcDateRange.of(validUntilStart, null);

		updateExternalActionData(sessionUser, BCnExternalActionType.INCENTIVE_ACTION, validUntil);
		updateExternalActionData(sessionUser, BCnExternalActionType.BANK_ACTION, validUntil);
	}

	private void updateExternalActionData(BCiSessionUser aSessionUser, BCnExternalActionType aExternalActionType, BCcDateRange aValidUntil) {

		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();

		List<BCcDataId> promoteActionIdList = getTransactionalConcurrencyMediator().execute(
				() -> {
					List<BCcPromoteActionEO> validPromoteActionList = promoteActionDAO.getPromoteActionList(
							aExternalActionType == null ? null : Set.of(aExternalActionType),
							Set.of(
									BCnPromoteActionVersionState.NOT_PUBLISHED,
									BCnPromoteActionVersionState.PUBLISHED,
									BCnPromoteActionVersionState.PREVIOUSLY_PUBLISHED),
							null,
							null,
							null,
							aValidUntil);

					List<BCcDataId> validPromoteActionIdList = validPromoteActionList.stream()
							.map(BCcPromoteActionEO::getPromoteActionId)
							.collect(Collectors.toList());

					return validPromoteActionIdList;

				},
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Promote action data import for action type [" + aExternalActionType + "]");

		externalVkfProvider.importPromoteActionData(aSessionUser, promoteActionIdList);
	}

}
