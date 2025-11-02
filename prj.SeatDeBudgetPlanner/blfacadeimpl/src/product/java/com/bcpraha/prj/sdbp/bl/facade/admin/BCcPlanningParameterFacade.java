package com.bcpraha.prj.sdbp.bl.facade.admin;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiFieldDescriptorOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.sdbp.bl.common.car.BCiCarBrandCondition;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnCorrectionPlanningParameterGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnStockPlanningParameterGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnTransportPlanningParameterGridViewType;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDefinitionType;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDiscriminator;
import com.bcpraha.prj.sdbp.bl.common.to.admin.planning.BCiCorrectionPlanningParameterItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.admin.planning.BCiStockPlanningParameterItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.admin.planning.BCiTransportPlanningParameterItemOTO;
import com.bcpraha.prj.sdbp.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.sdbp.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.admin.BCiCorrectionPlanningParameterFieldSecurityCondition;
import com.bcpraha.prj.sdbp.bl.core.admin.BCiStockPlanningParameterFieldSecurityCondition;
import com.bcpraha.prj.sdbp.bl.core.admin.BCiTransportPlanningParameterFieldSecurityCondition;
import com.bcpraha.prj.sdbp.bl.core.admin.BCnCorrectionPlanningParameterField;
import com.bcpraha.prj.sdbp.bl.core.admin.BCnStockPlanningParameterField;
import com.bcpraha.prj.sdbp.bl.core.admin.BCnTransportPlanningParameterField;
import com.bcpraha.prj.sdbp.bl.core.common.BCiGeneralCarBrandSecurityCondition;
import com.bcpraha.prj.sdbp.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdbp.bl.core.planning.parameter.BCiPlanningParameterResolver;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.bl.facade.admin.planning.BCcPlanningParameterTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.admin.planning.BCiPlanningParameterTOResolver;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdbp.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.sdbp.bl.facade.customer.BCiCustomerCategoryTOResolver;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCcgdCorrectionPlanningParameterBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCcgdCorrectionPlanningParameterCarModelConditionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCcgdCorrectionPlanningParameterDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCcgdCorrectionPlanningParameterHistoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCcgdNadinActionKeyValueOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCcgdPlanningParameterManagementOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCcgdPlanningParameterOperationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCcgdPlanningParametersStatisticsOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCcgdStockPlanningParameterBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCcgdStockPlanningParameterDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCcgdStockPlanningParameterHistoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCcgdTransportPlanningParameterBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCcgdTransportPlanningParameterDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCcgdTransportPlanningParameterHistoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiChangedCorrectionPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiChangedStockPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiChangedTransportPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiCorrectionPlanningParameterBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiCorrectionPlanningParameterCarModelConditionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiCorrectionPlanningParameterDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiCorrectionPlanningParameterHistoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiCorrectionPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiCorrectionPlanningParameterNadinActionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiNadinActionKeyValueOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiNewCorrectionPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiNewStockPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiNewTransportPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiPlanningParameterManagementOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiPlanningParameterOperationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiPlanningParametersStatisticsOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiStockPlanningParameterBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiStockPlanningParameterDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiStockPlanningParameterHistoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiStockPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiTransportPlanningParameterBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiTransportPlanningParameterDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiTransportPlanningParameterHistoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.BCiTransportPlanningParameterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.sdbp.bl.facade.to.customer.BCiCustomerCategorySelectableTreeItemOTO;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.sdbp.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.monetary.BCiPromoteActionDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.parameter.BCiPlanningParameterDAO;
import com.bcpraha.prj.sdbp.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcExternalNadinActionDefinitionEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterCarModelHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterCustomerCategoryHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterNadinActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterNadinActionHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterPrCodeEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterPrCodeHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcStockPlanningParameterCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcStockPlanningParameterCarModelHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcStockPlanningParameterCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcStockPlanningParameterCustomerCategoryHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcStockPlanningParameterEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcStockPlanningParameterHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcTransportPlanningParameterCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcTransportPlanningParameterCarModelHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcTransportPlanningParameterEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcTransportPlanningParameterHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcTransshipPointEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPlanningParameterFacade}
 * </p>
 * <p>
 * Descriptor: Planning parameter facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.05.2021 13:21
 */
@Service
public class BCcPlanningParameterFacade extends BCcCommonFacade implements BCiPlanningParameterFacade {

	private static final String TRANSPORT_PLANNING_PARAMETER_ID_PARAM_NAME = "aTransportPlanningParameterId";
	private static final String STOCK_PLANNING_PARAMETER_ID_PARAM_NAME = "aStockPlanningParameterId";
	private static final String CORRECTION_PLANNING_PARAMETER_ID_PARAM_NAME = "aCorrectionPlanningParameterId";

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCcPlanningParameterTOHelper planningParameterTOHelper;

	@Autowired
	private BCiCustomerCategoryTOResolver customerCategoryTOResolver;

	@Autowired
	private BCiPlanningParameterTOResolver planningParameterTOResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiPlanningParameterManagementOTO getPlanningParameterManagement() {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel transportPlanningParameterListViewingPermissionLevel = adminSecurityResolver.resolveTransportPlanningParameterListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel stockPlanningParameterListViewingPermissionLevel = adminSecurityResolver.resolveStockPlanningParameterListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel correctionPlanningParameterListViewingPermissionLevel = adminSecurityResolver.resolveCorrectionPlanningParameterListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel planningParametersStatisticsViewingPermissionLevel = adminSecurityResolver.resolvePlanningParametersStatisticsViewingPermissionLevel(
				sessionUser);

		BCiPlanningParameterManagementOTO planningParameterManagementOTO = planningParameterTOHelper.fillPlanningParameterManagementOTO(
				new BCcgdPlanningParameterManagementOTO(),
				transportPlanningParameterListViewingPermissionLevel,
				stockPlanningParameterListViewingPermissionLevel,
				correctionPlanningParameterListViewingPermissionLevel,
				planningParametersStatisticsViewingPermissionLevel);

		return planningParameterManagementOTO;
	}

	/* Transport planning parameter */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_STOCK_PLANNING_PARAMETER_LIST)
	public BCiTransportPlanningParameterBrowseViewOTO getTransportPlanningParameterBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiPlanningParameterDAO planningParameterDAO = getDaoManager().getPlanningParameterDAO();

		List<BCiTransportPlanningParameterItemOTO> list = planningParameterDAO.getTransportPlanningParameterItemList(aDataFilter);
		Long count = planningParameterDAO.getTransportPlanningParameterCount(aDataFilter);

		BCnPermissionLevel transportPlanningParameterCreationPermissionLevel =
				adminSecurityResolver.resolveTransportPlanningParameterCreationPermissionLevel(sessionUser, null);
		BCnPermissionLevel transportPlanningParameterListExportPermissionLevel =
				adminSecurityResolver.resolveTransportPlanningParameterListExportPermissionLevel(sessionUser);

		BCiTransportPlanningParameterBrowseViewOTO transportPlanningParameterBrowseViewOTO =
				planningParameterTOHelper.fillTransportPlanningParameterBrowseViewOTO(
						new BCcgdTransportPlanningParameterBrowseViewOTO(),
						list,
						count,
						transportPlanningParameterListExportPermissionLevel,
						transportPlanningParameterCreationPermissionLevel);

		return transportPlanningParameterBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_STOCK_PLANNING_PARAMETER_LIST)
	public BCiGridConfigurationOTO modifyTransportPlanningParameterGridConfiguration(
			BCnTransportPlanningParameterGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_TRANSPORT_PLANNING_PARAMETER_LIST)
	public String getTransportPlanningParameterBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> createTransportPlanningParameterBrowseExport(aFilter, processTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_TRANSPORT_PLANNING_PARAMETER_LIST)
	public BCcDataId getTransportPlanningParameterBrowseExport(BCiExportDataFilterITO<?> aFilter) {
		return createTransportPlanningParameterBrowseExport(aFilter, null);
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createTransportPlanningParameterBrowseExport(
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {
		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> getDaoManager().getPlanningParameterDAO().getTransportPlanningParameterItemList(filter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_TRANSPORT_PLANNING_PARAMETER, paramName = TRANSPORT_PLANNING_PARAMETER_ID_PARAM_NAME)
	public BCiTransportPlanningParameterDetailOTO getTransportPlanningParameterDetail(BCcDataId aTransportPlanningParameterId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiPlanningParameterDAO planningParameterDAO = getDaoManager().getPlanningParameterDAO();

		BCcTransportPlanningParameterEO transportPlanningParameterEO = planningParameterDAO.getTransportPlanningParameter(
				aTransportPlanningParameterId,
				LockMode.NONE);

		BCiTransportPlanningParameterFieldSecurityCondition transportPlanningParameterFieldSecurityCondition = adminSecurityResolver.resolveTransportPlanningParameterFieldSecurityCondition(
				sessionUser,
				aTransportPlanningParameterId);
		List<BCiFieldDescriptorOTO> fieldDescriptorList = resolveTransportPlanningParameterFieldDescriptorList(
				transportPlanningParameterFieldSecurityCondition);

		BCnPermissionLevel carModelListFieldPermissionLevel = adminSecurityResolver.resolveTransportPlanningParameterCarModelListFieldPermissionLevel(
				sessionUser,
				aTransportPlanningParameterId);
		BCnPermissionLevel transshipPointFieldPermissionLevel = adminSecurityResolver.resolveTransportPlanningParameterTransshipPointFieldPermissionLevel(
				sessionUser,
				aTransportPlanningParameterId);
		BCnPermissionLevel validSinceFieldPermissionLevel = adminSecurityResolver.resolveTransportPlanningParameterValidSinceFieldPermissionLevel(
				sessionUser,
				aTransportPlanningParameterId);
		BCnPermissionLevel validUntilFieldPermissionLevel = adminSecurityResolver.resolveTransportPlanningParameterValidUntilFieldPermissionLevel(
				sessionUser,
				aTransportPlanningParameterId);
		BCnPermissionLevel activeFieldPermissionLevel = adminSecurityResolver.resolveTransportPlanningParameterActiveFieldPermissionLevel(
				sessionUser,
				aTransportPlanningParameterId);

		BCnPermissionLevel transportPlanningParameterCreationPermissionLevel =
				adminSecurityResolver.resolveTransportPlanningParameterCreationPermissionLevel(sessionUser, aTransportPlanningParameterId);
		BCnPermissionLevel transportPlanningParameterModificationPermissionLevel =
				adminSecurityResolver.resolveTransportPlanningParameterModificationPermissionLevel(sessionUser, aTransportPlanningParameterId);
		BCnPermissionLevel transportPlanningParameterDeletionPermissionLevel =
				adminSecurityResolver.resolveTransportPlanningParameterDeletionPermissionLevel(sessionUser, aTransportPlanningParameterId);

		BCiTransportPlanningParameterDetailOTO transportPlanningParameterDetailOTO = planningParameterTOHelper.fillTransportPlanningParameterDetailOTO(
				new BCcgdTransportPlanningParameterDetailOTO(),
				transportPlanningParameterEO,
				fieldDescriptorList,
				carModelListFieldPermissionLevel,
				transshipPointFieldPermissionLevel,
				validSinceFieldPermissionLevel,
				validUntilFieldPermissionLevel,
				activeFieldPermissionLevel,
				transportPlanningParameterCreationPermissionLevel,
				transportPlanningParameterModificationPermissionLevel,
				transportPlanningParameterDeletionPermissionLevel);

		return transportPlanningParameterDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_TRANSPORT_PLANNING_PARAMETER)
	public BCiTransportPlanningParameterDetailOTO getTransportPlanningParameterDetailForNew(BCcDataId aSourceTransportPlanningParameterId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningParameterDAO planningParameterDAO = daoManager.getPlanningParameterDAO();

		BCnPermissionLevel transportPlanningParameterCreationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel transportPlanningParameterModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel transportPlanningParameterDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCcTransportPlanningParameterEO sourceTransportPlanningParameterEO;
		if (aSourceTransportPlanningParameterId != null) {
			sourceTransportPlanningParameterEO = planningParameterDAO.getTransportPlanningParameter(
					aSourceTransportPlanningParameterId, LockMode.NONE);
		}
		else {
			sourceTransportPlanningParameterEO = null;
		}

		BCiTransportPlanningParameterFieldSecurityCondition transportPlanningParameterFieldSecurityCondition = adminSecurityResolver.resolveTransportPlanningParameterFieldSecurityCondition(
				sessionUser,
				null);
		List<BCiFieldDescriptorOTO> fieldDescriptorList = resolveTransportPlanningParameterFieldDescriptorList(
				transportPlanningParameterFieldSecurityCondition);

		BCnPermissionLevel carModelListFieldPermissionLevel = adminSecurityResolver.resolveTransportPlanningParameterCarModelListFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel transshipPointFieldPermissionLevel = adminSecurityResolver.resolveTransportPlanningParameterTransshipPointFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel validSinceFieldPermissionLevel = adminSecurityResolver.resolveTransportPlanningParameterValidSinceFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel validUntilFieldPermissionLevel = adminSecurityResolver.resolveTransportPlanningParameterValidUntilFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel activeFieldPermissionLevel = adminSecurityResolver.resolveTransportPlanningParameterActiveFieldPermissionLevel(
				sessionUser,
				null);

		BCiTransportPlanningParameterDetailOTO transportPlanningParameterDetailOTO = planningParameterTOHelper.fillTransportPlanningParameterDetailOTOForNew(
				new BCcgdTransportPlanningParameterDetailOTO(),
				sourceTransportPlanningParameterEO,
				fieldDescriptorList,
				carModelListFieldPermissionLevel,
				transshipPointFieldPermissionLevel,
				validSinceFieldPermissionLevel,
				validUntilFieldPermissionLevel,
				activeFieldPermissionLevel,
				transportPlanningParameterCreationPermissionLevel,
				transportPlanningParameterModificationPermissionLevel,
				transportPlanningParameterDeletionPermissionLevel);

		return transportPlanningParameterDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_TRANSPORT_PLANNING_PARAMETER, paramName = TRANSPORT_PLANNING_PARAMETER_ID_PARAM_NAME)
	public List<BCiTransportPlanningParameterHistoryItemOTO> getTransportPlanningParameterHistoryList(BCcDataId aTransportPlanningParameterId) {

		BCiPlanningParameterDAO planningParameterDAO = getDaoManager().getPlanningParameterDAO();

		BCcTransportPlanningParameterEO transportPlanningParameterEO = planningParameterDAO.getTransportPlanningParameter(
				aTransportPlanningParameterId,
				LockMode.NONE);

		List<BCiTransportPlanningParameterHistoryItemOTO> transportPlanningParameterHistoryList =
				transportPlanningParameterEO.getTransportPlanningParameterHistoryCollection().stream()
						.map(e -> planningParameterTOHelper.fillTransportPlanningParameterHistoryItemOTO(
								new BCcgdTransportPlanningParameterHistoryItemOTO(),
								e))
						.collect(Collectors.toList());

		return transportPlanningParameterHistoryList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_TRANSPORT_PLANNING_PARAMETER)
	public BCiPlanningParameterOperationResultOTO createTransportPlanningParameter(BCiNewTransportPlanningParameterITO aNewTransportPlanningParameterITO) {

		BCiPlanningParameterOperationResultOTO planningParameterOperationResultOTO = updateTransportPlanningParameter(
				getSessionUser(),
				aNewTransportPlanningParameterITO,
				new BCcTransportPlanningParameterEO());

		return planningParameterOperationResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_TRANSPORT_PLANNING_PARAMETER, paramName = "aChangedTransportPlanningParameterITO.transportPlanningParameterId")
	public BCiPlanningParameterOperationResultOTO modifyTransportPlanningParameter(BCiChangedTransportPlanningParameterITO aChangedTransportPlanningParameterITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiPlanningParameterDAO planningParameterDAO = getDaoManager().getPlanningParameterDAO();

		BCcTransportPlanningParameterEO transportPlanningParameterEO = planningParameterDAO.getTransportPlanningParameter(
				aChangedTransportPlanningParameterITO.getTransportPlanningParameterId(),
				LockMode.PESSIMISTIC_WRITE);

		transportPlanningParameterEO.setChangeTimestamp(aChangedTransportPlanningParameterITO.getChangeTimestamp());
		BCiPlanningParameterOperationResultOTO planningParameterOperationResultOTO = updateTransportPlanningParameter(
				sessionUser,
				aChangedTransportPlanningParameterITO,
				transportPlanningParameterEO);

		return planningParameterOperationResultOTO;

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_TRANSPORT_PLANNING_PARAMETER, paramName = TRANSPORT_PLANNING_PARAMETER_ID_PARAM_NAME)
	public BCiPlanningParameterOperationResultOTO deleteTransportPlanningParameter(
			BCcDataId aTransportPlanningParameterId,
			Long aChangeTimestamp) {

		BCiPlanningParameterDAO planningParameterDAO = getDaoManager().getPlanningParameterDAO();

		BCcTransportPlanningParameterEO transportPlanningParameterEO = planningParameterDAO.getTransportPlanningParameter(
				aTransportPlanningParameterId,
				LockMode.PESSIMISTIC_WRITE);
		boolean active = transportPlanningParameterEO.isActive();

		transportPlanningParameterEO.setChangeTimestamp(aChangeTimestamp);

		planningParameterDAO.deleteTransportPlanningParameter(transportPlanningParameterEO);

		BCiPlanningParameterOperationResultOTO planningParameterOperationResultOTO = planningParameterTOHelper.fillPlanningParameterOperationResultOTO(
				new BCcgdPlanningParameterOperationResultOTO(),
				true,
				null,
				active,
				null);
		return planningParameterOperationResultOTO;
	}

	private BCiPlanningParameterOperationResultOTO updateTransportPlanningParameter(
			BCiSessionUser aSessionUser,
			BCiTransportPlanningParameterITO aTransportPlanningParameterITO,
			BCcTransportPlanningParameterEO aTransportPlanningParameterEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiPlanningParameterDAO planningParameterDAO = daoManager.getPlanningParameterDAO();

		/* Data loading */
		BCcTransshipPointEO transshipPointEO = aTransportPlanningParameterITO.getTransshipPointId() != null
				? systemDAO.getTransshipPoint(aTransportPlanningParameterITO.getTransshipPointId())
				: null;

		/* Data normalization */
		Date validSince = normalizeValidSince(aSessionUser, aTransportPlanningParameterITO.getValidSince());
		Date validUntil = normalizeValidUntil(aSessionUser, aTransportPlanningParameterITO.getValidUntil());

		/* Data validation */

		List<String> duplicatedParameterList = validateTransportPlanningParameterPeriod(
				aTransportPlanningParameterEO,
				aTransportPlanningParameterITO.getCarModelList(),
				transshipPointEO,
				validSince,
				validUntil,
				aTransportPlanningParameterITO.isActive());

		if (duplicatedParameterList != null && !duplicatedParameterList.isEmpty()) {
			BCiPlanningParameterOperationResultOTO planningParameterOperationResultOTO = planningParameterTOHelper.fillPlanningParameterOperationResultOTO(
					new BCcgdPlanningParameterOperationResultOTO(),
					false,
					aTransportPlanningParameterEO.getTransportPlanningParameterId(),
					false,
					duplicatedParameterList);

			return planningParameterOperationResultOTO;
		}

		BCiTransportPlanningParameterFieldSecurityCondition transportPlanningParameterFieldSecurityCondition = adminSecurityResolver.resolveTransportPlanningParameterFieldSecurityCondition(
				aSessionUser,
				aTransportPlanningParameterEO.getTransportPlanningParameterId());
		List<String> mandatoryFieldNameList = resolveTransportPlanningParameterFieldNameList(
				transportPlanningParameterFieldSecurityCondition.getMandatoryFieldList(),
				false);

		validateMandatoryFields(aTransportPlanningParameterITO, mandatoryFieldNameList);

		boolean dataChanged = validateAndUpdateValue(
				transshipPointEO,
				aTransportPlanningParameterEO.getTransshipPoint(),
				!BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.TRANSSHIP_POINT_ID_NULLABLE,
				() -> adminSecurityResolver.resolveTransportPlanningParameterTransshipPointFieldPermissionLevel(
						aSessionUser,
						aTransportPlanningParameterEO.getTransportPlanningParameterId()),
				BCcgFacadeTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITO.TRANSSHIP_POINT_ID,
				aTransportPlanningParameterEO::setTransshipPoint,
				false);
		dataChanged = validateAndUpdateValue(
				validSince,
				aTransportPlanningParameterEO.getValidSince(),
				!BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.VALID_SINCE_NULLABLE,
				() -> adminSecurityResolver.resolveTransportPlanningParameterValidSinceFieldPermissionLevel(
						aSessionUser,
						aTransportPlanningParameterEO.getTransportPlanningParameterId()),
				BCcgFacadeTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITO.VALID_SINCE,
				aTransportPlanningParameterEO::setValidSince,
				dataChanged);
		dataChanged = validateAndUpdateValue(
				validUntil,
				aTransportPlanningParameterEO.getValidUntil(),
				!BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.VALID_UNTIL_NULLABLE,
				() -> adminSecurityResolver.resolveTransportPlanningParameterValidUntilFieldPermissionLevel(
						aSessionUser,
						aTransportPlanningParameterEO.getTransportPlanningParameterId()),
				BCcgFacadeTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITO.VALID_UNTIL,
				aTransportPlanningParameterEO::setValidUntil,
				dataChanged);
		dataChanged = updateValue(
				aTransportPlanningParameterITO.getTransitInDays(),
				aTransportPlanningParameterEO.getTransitInDays(),
				aTransportPlanningParameterEO::setTransitInDays,
				dataChanged);
		dataChanged = updateValue(
				aTransportPlanningParameterITO.getTransshipInDays(),
				aTransportPlanningParameterEO.getTransshipInDays(),
				aTransportPlanningParameterEO::setTransshipInDays,
				dataChanged);
		dataChanged = updateValue(
				aTransportPlanningParameterITO.getTransitToDealerInDays(),
				aTransportPlanningParameterEO.getTransitToDealerInDays(),
				aTransportPlanningParameterEO::setTransitToDealerInDays,
				dataChanged);
		dataChanged = validateAndUpdateValue(
				aTransportPlanningParameterITO.isActive(),
				aTransportPlanningParameterEO.isActive(),
				!BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.ACTIVE_NULLABLE,
				() -> adminSecurityResolver.resolveTransportPlanningParameterActiveFieldPermissionLevel(
						aSessionUser,
						aTransportPlanningParameterEO.getTransportPlanningParameterId()),
				BCcgFacadeTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITO.ACTIVE,
				aTransportPlanningParameterEO::setActive,
				dataChanged);

		if (aTransportPlanningParameterEO.getTransportPlanningParameterId() == null) {
			String transportPlanningParameterCode = planningParameterDAO.generateTransportPlanningParameterCode();
			aTransportPlanningParameterEO.setTransportPlanningParameterCode(transportPlanningParameterCode);

			planningParameterDAO.insertTransportPlanningParameter(aTransportPlanningParameterEO);
		}

		dataChanged = updateCarModels(
				aSessionUser,
				transportPlanningParameterFieldSecurityCondition,
				aTransportPlanningParameterEO,
				aTransportPlanningParameterITO.getCarModelList()) || dataChanged;
		if (dataChanged) {
			insertTransportPlanningParameterHistory(aSessionUser, aTransportPlanningParameterEO);
		}

		BCiPlanningParameterOperationResultOTO planningParameterOperationResultOTO = planningParameterTOHelper.fillPlanningParameterOperationResultOTO(
				new BCcgdPlanningParameterOperationResultOTO(),
				true,
				aTransportPlanningParameterEO.getTransportPlanningParameterId(),
				dataChanged,
				duplicatedParameterList);

		return planningParameterOperationResultOTO;
	}

	private boolean updateCarModels(
			BCiSessionUser aSessionUser,
			BCiTransportPlanningParameterFieldSecurityCondition aTransportPlanningParameterFieldSecurityCondition,
			BCcTransportPlanningParameterEO aTransportPlanningParameterEO,
			List<BCcDataId> aCarModelIdList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiPlanningParameterDAO planningParameterDAO = daoManager.getPlanningParameterDAO();

		List<BCnTransportPlanningParameterField> mandatoryFieldList = aTransportPlanningParameterFieldSecurityCondition.getMandatoryFieldList();
		if (aCarModelIdList.isEmpty() && mandatoryFieldList.contains(BCnTransportPlanningParameterField.CAR_MODEL_LIST)) {
			throw new IllegalArgumentException("Car model list can not be empty!");
		}

		BCiGeneralCarBrandSecurityCondition planningParameterSecurityCondition = adminSecurityResolver.resolvePlanningParameterSecurityCondition(
				aSessionUser,
				true);
		BCiCarBrandCondition carBrandCondition = planningParameterSecurityCondition.getCarBrandCondition();

		Map<BCcDataId, BCcTransportPlanningParameterCarModelEO> carModelMap = aTransportPlanningParameterEO.getTransportPlanningParameterCarModelCollection().stream()
				.collect(Collectors.toMap(e -> e.getCarModel().getCarModelId(), e -> e));

		boolean dataChanged = false;
		for (BCcDataId carModelId : aCarModelIdList) {
			if (carModelMap.remove(carModelId) != null) {
				continue;
			}
			dataChanged = true;

			BCcCarModelEO carModelEO = carDAO.getCarModel(carModelId, LockMode.NONE);

			BCsFacadeValidationUtils.validateCarBrandContext(carBrandCondition, carModelEO);

			BCcTransportPlanningParameterCarModelEO transportPlanningParameterCarModelEO = new BCcTransportPlanningParameterCarModelEO();
			transportPlanningParameterCarModelEO.setCarModel(carModelEO);
			transportPlanningParameterCarModelEO.setTransportPlanningParameter(aTransportPlanningParameterEO);

			planningParameterDAO.insertTransportPlanningParameterCarModel(transportPlanningParameterCarModelEO);
		}

		for (BCcTransportPlanningParameterCarModelEO transportPlanningParameterCarModelEO : carModelMap.values()) {
			dataChanged = true;
			planningParameterDAO.deleteTransportPlanningParameterCarModel(transportPlanningParameterCarModelEO);
		}

		if (dataChanged) {
			BCnPermissionLevel permissionLevel = adminSecurityResolver.resolveTransportPlanningParameterCarModelListFieldPermissionLevel(
					aSessionUser,
					aTransportPlanningParameterEO.getTransportPlanningParameterId());
			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				throw new IllegalArgumentException("Car model list can not be changed!");
			}
		}

		return dataChanged;
	}

	private List<String> validateTransportPlanningParameterPeriod(
			BCcTransportPlanningParameterEO aTransportPlanningParameterEO,
			List<BCcDataId> aCarModelIdList,
			BCcTransshipPointEO aTransshipPointEO,
			Date aValidSince,
			Date aValidUntil,
			boolean aIsActive) {

		if (aValidSince != null && aValidUntil != null && !aValidSince.before(aValidUntil)) {
			throw new BCxInvalidDataException("Invalid time period [" + aValidSince + ", " + aValidUntil + "]!");
		}

		if (!aIsActive) {
			return Collections.emptyList();
		}
		BCiPlanningParameterDAO planningParameterDAO = getDaoManager().getPlanningParameterDAO();
		List<BCcTransportPlanningParameterEO> transportPlanningParameterList = planningParameterDAO.getTransportPlanningParameterListInTimePeriod(
				aCarModelIdList,
				aTransshipPointEO != null ? aTransshipPointEO.getTransshipPointId() : null,
				aValidSince,
				aValidUntil,
				true);

		List<String> duplicatedParameterCodeList = transportPlanningParameterList.stream()
				.filter(e -> !BCsObjectUtils.objectsEqual(
						e.getTransportPlanningParameterId(),
						aTransportPlanningParameterEO.getTransportPlanningParameterId()))
				.map(BCcTransportPlanningParameterEO::getTransportPlanningParameterCode)
				.collect(Collectors.toList());

		return duplicatedParameterCodeList;
	}

	private void insertTransportPlanningParameterHistory(
			BCiSessionUser aSessionUser,
			BCcTransportPlanningParameterEO aTransportPlanningParameterEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiPlanningParameterDAO planningParameterDAO = daoManager.getPlanningParameterDAO();

		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCcTransportPlanningParameterHistoryEO transportPlanningParameterHistoryEO = new BCcTransportPlanningParameterHistoryEO();
		transportPlanningParameterHistoryEO.setTransportPlanningParameter(aTransportPlanningParameterEO);
		transportPlanningParameterHistoryEO.setTransshipPoint(aTransportPlanningParameterEO.getTransshipPoint());
		transportPlanningParameterHistoryEO.setValidSince(aTransportPlanningParameterEO.getValidSince());
		transportPlanningParameterHistoryEO.setValidUntil(aTransportPlanningParameterEO.getValidUntil());
		transportPlanningParameterHistoryEO.setTransitInDays(aTransportPlanningParameterEO.getTransitInDays());
		transportPlanningParameterHistoryEO.setTransshipInDays(aTransportPlanningParameterEO.getTransshipInDays());
		transportPlanningParameterHistoryEO.setTransitToDealerInDays(aTransportPlanningParameterEO.getTransitToDealerInDays());
		transportPlanningParameterHistoryEO.setActive(aTransportPlanningParameterEO.isActive());
		transportPlanningParameterHistoryEO.setChangedBy(userEO);
		transportPlanningParameterHistoryEO.setChangedAt(currentDate);

		/* HPTASK simon.kohout 14.05.2021 15:52  */
		transportPlanningParameterHistoryEO.setStockOfferDelayInDays(0);

		planningParameterDAO.insertTransportPlanningParameterHistory(transportPlanningParameterHistoryEO);

		aTransportPlanningParameterEO.getTransportPlanningParameterCarModelCollection().forEach(e -> {

			BCcTransportPlanningParameterCarModelHistoryEO transportPlanningParameterCarModelHistoryEO = new BCcTransportPlanningParameterCarModelHistoryEO();
			transportPlanningParameterCarModelHistoryEO.setTransportPlanningParameterHistory(transportPlanningParameterHistoryEO);
			transportPlanningParameterCarModelHistoryEO.setCarModel(e.getCarModel());

			planningParameterDAO.insertTransportPlanningParameterCarModelHistory(transportPlanningParameterCarModelHistoryEO);
		});

	}

	private List<BCiFieldDescriptorOTO> resolveTransportPlanningParameterFieldDescriptorList(
			BCiTransportPlanningParameterFieldSecurityCondition aTransportPlanningParameterFieldSecurityCondition) {

		List<String> mandatoryFieldNameList = resolveTransportPlanningParameterFieldNameList(
				aTransportPlanningParameterFieldSecurityCondition.getMandatoryFieldList(),
				true);
		List<String> recommendedFieldNameList = resolveTransportPlanningParameterFieldNameList(
				aTransportPlanningParameterFieldSecurityCondition.getRecommendedFieldList(),
				true);
		List<String> optionalFieldNameList = resolveTransportPlanningParameterFieldNameList(
				aTransportPlanningParameterFieldSecurityCondition.getOptionalFieldList(),
				true);

		List<BCiFieldDescriptorOTO> fieldDescriptorList = planningParameterTOHelper.createFieldDescriptorList(
				mandatoryFieldNameList,
				recommendedFieldNameList,
				optionalFieldNameList);

		return fieldDescriptorList;
	}

	private List<String> resolveTransportPlanningParameterFieldNameList(
			List<BCnTransportPlanningParameterField> aTransportPlanningParameterFields,
			boolean aOutputFields) {

		List<String> fieldNameList = new ArrayList<>();
		for (BCnTransportPlanningParameterField customerField : aTransportPlanningParameterFields) {
			String fieldName;

			if (BCnTransportPlanningParameterField.VALID_SINCE.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_DETAIL_OTO.VALID_SINCE
						: BCcgFacadeTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITO.VALID_SINCE;
			}
			else if (BCnTransportPlanningParameterField.VALID_UNTIL.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_DETAIL_OTO.VALID_UNTIL
						: BCcgFacadeTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITO.VALID_UNTIL;
			}
			else if (BCnTransportPlanningParameterField.CAR_MODEL_LIST.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_DETAIL_OTO.CAR_MODEL_LIST
						: BCcgFacadeTOMetadata.ADMIN_PLANNING_TRANSPORT_PLANNING_PARAMETER_ITO.CAR_MODEL_LIST;
			}
			else {
				continue;
			}

			fieldNameList.add(fieldName);
		}

		return fieldNameList;
	}


	/* Stock planning parameter */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_STOCK_PLANNING_PARAMETER_LIST)
	public BCiStockPlanningParameterBrowseViewOTO getStockPlanningParameterBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningParameterDAO planningParameterDAO = daoManager.getPlanningParameterDAO();

		List<BCiStockPlanningParameterItemOTO> list = planningParameterDAO.getStockPlanningParameterItemList(aDataFilter);
		Long count = planningParameterDAO.getStockPlanningParameterCount(aDataFilter);

		BCnPermissionLevel stockPlanningParameterCreationPermissionLevel =
				adminSecurityResolver.resolveStockPlanningParameterCreationPermissionLevel(sessionUser, null);
		BCnPermissionLevel stockPlanningParameterListExportPermissionLevel =
				adminSecurityResolver.resolveStockPlanningParameterListExportPermissionLevel(sessionUser);

		BCiStockPlanningParameterBrowseViewOTO stockPlanningParameterBrowseViewOTO =
				planningParameterTOHelper.fillStockPlanningParameterBrowseViewOTO(
						new BCcgdStockPlanningParameterBrowseViewOTO(),
						list,
						count,
						stockPlanningParameterListExportPermissionLevel,
						stockPlanningParameterCreationPermissionLevel);

		return stockPlanningParameterBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_STOCK_PLANNING_PARAMETER_LIST)
	public BCiGridConfigurationOTO modifyStockPlanningParameterGridConfiguration(
			BCnStockPlanningParameterGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_STOCK_PLANNING_PARAMETER_LIST)
	public String getStockPlanningParameterBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> createStockPlanningParameterBrowseExport(aFilter, processTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_STOCK_PLANNING_PARAMETER_LIST)
	public BCcDataId getStockPlanningParameterBrowseExport(BCiExportDataFilterITO<?> aFilter) {
		return createStockPlanningParameterBrowseExport(aFilter, null);
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createStockPlanningParameterBrowseExport(
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningParameterDAO planningParameterDAO = daoManager.getPlanningParameterDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> planningParameterDAO.getStockPlanningParameterItemList(aFilter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_STOCK_PLANNING_PARAMETER, paramName = STOCK_PLANNING_PARAMETER_ID_PARAM_NAME)
	public BCiStockPlanningParameterDetailOTO getStockPlanningParameterDetail(BCcDataId aStockPlanningParameterId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningParameterDAO planningParameterDAO = daoManager.getPlanningParameterDAO();

		BCcStockPlanningParameterEO stockPlanningParameterEO = planningParameterDAO.getStockPlanningParameter(
				aStockPlanningParameterId,
				LockMode.NONE);

		BCiStockPlanningParameterFieldSecurityCondition stockPlanningParameterFieldSecurityCondition = adminSecurityResolver.resolveStockPlanningParameterFieldSecurityCondition(
				sessionUser,
				aStockPlanningParameterId);
		List<BCiFieldDescriptorOTO> fieldDescriptorList = resolveStockPlanningParameterFieldDescriptorList(
				stockPlanningParameterFieldSecurityCondition);

		List<BCiKeyValueOTO<BCcDataId, String>> customerCategoryKeyValueList = customerCategoryTOResolver.getCustomerCategoryKeyValueList(
				stockPlanningParameterEO.getStockPlanningParameterCustomerCategoryCollection(),
				BCcStockPlanningParameterCustomerCategoryEO::getCustomerCategory);

		BCnPermissionLevel carModelListFieldPermissionLevel = adminSecurityResolver.resolveStockPlanningParameterCarModelListFieldPermissionLevel(
				sessionUser,
				aStockPlanningParameterId);
		BCnPermissionLevel customerCategoryListFieldPermissionLevel = adminSecurityResolver.resolveStockPlanningParameterCustomerCategoryListFieldPermissionLevel(
				sessionUser,
				aStockPlanningParameterId);
		BCnPermissionLevel validSinceFieldPermissionLevel = adminSecurityResolver.resolveStockPlanningParameterValidSinceFieldPermissionLevel(
				sessionUser,
				aStockPlanningParameterId);
		BCnPermissionLevel validUntilFieldPermissionLevel = adminSecurityResolver.resolveStockPlanningParameterValidUntilFieldPermissionLevel(
				sessionUser,
				aStockPlanningParameterId);
		BCnPermissionLevel activeFieldPermissionLevel = adminSecurityResolver.resolveStockPlanningParameterActiveFieldPermissionLevel(
				sessionUser,
				aStockPlanningParameterId);

		BCnPermissionLevel stockPlanningParameterCreationPermissionLevel =
				adminSecurityResolver.resolveStockPlanningParameterCreationPermissionLevel(sessionUser, aStockPlanningParameterId);
		BCnPermissionLevel stockPlanningParameterModificationPermissionLevel =
				adminSecurityResolver.resolveStockPlanningParameterModificationPermissionLevel(sessionUser, aStockPlanningParameterId);
		BCnPermissionLevel stockPlanningParameterDeletionPermissionLevel =
				adminSecurityResolver.resolveStockPlanningParameterDeletionPermissionLevel(sessionUser, aStockPlanningParameterId);

		BCiStockPlanningParameterDetailOTO stockPlanningParameterDetailOTO = planningParameterTOHelper.fillStockPlanningParameterDetailOTO(
				new BCcgdStockPlanningParameterDetailOTO(),
				stockPlanningParameterEO,
				fieldDescriptorList,
				customerCategoryKeyValueList,
				carModelListFieldPermissionLevel,
				customerCategoryListFieldPermissionLevel,
				validSinceFieldPermissionLevel,
				validUntilFieldPermissionLevel,
				activeFieldPermissionLevel,
				stockPlanningParameterCreationPermissionLevel,
				stockPlanningParameterModificationPermissionLevel,
				stockPlanningParameterDeletionPermissionLevel);

		return stockPlanningParameterDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_STOCK_PLANNING_PARAMETER)
	public BCiStockPlanningParameterDetailOTO getStockPlanningParameterDetailForNew(BCcDataId aSourceStockPlanningParameterId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningParameterDAO planningParameterDAO = daoManager.getPlanningParameterDAO();

		BCnPermissionLevel stockPlanningParameterCreationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel stockPlanningParameterModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel stockPlanningParameterDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCcStockPlanningParameterEO sourceStockPlanningParameterEO;
		List<BCiKeyValueOTO<BCcDataId, String>> customerCategoryKeyValueList;
		if (aSourceStockPlanningParameterId != null) {
			sourceStockPlanningParameterEO = planningParameterDAO.getStockPlanningParameter(aSourceStockPlanningParameterId, LockMode.NONE);
			customerCategoryKeyValueList = customerCategoryTOResolver.getCustomerCategoryKeyValueList(
					sourceStockPlanningParameterEO.getStockPlanningParameterCustomerCategoryCollection(),
					BCcStockPlanningParameterCustomerCategoryEO::getCustomerCategory);
		}
		else {
			sourceStockPlanningParameterEO = null;
			customerCategoryKeyValueList = null;
		}

		BCiStockPlanningParameterFieldSecurityCondition stockPlanningParameterFieldSecurityCondition = adminSecurityResolver.resolveStockPlanningParameterFieldSecurityCondition(
				sessionUser,
				null);
		List<BCiFieldDescriptorOTO> fieldDescriptorList = resolveStockPlanningParameterFieldDescriptorList(
				stockPlanningParameterFieldSecurityCondition);

		BCnPermissionLevel carModelListFieldPermissionLevel = adminSecurityResolver.resolveStockPlanningParameterCarModelListFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel customerCategoryListFieldPermissionLevel = adminSecurityResolver.resolveStockPlanningParameterCustomerCategoryListFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel validSinceFieldPermissionLevel = adminSecurityResolver.resolveStockPlanningParameterValidSinceFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel validUntilFieldPermissionLevel = adminSecurityResolver.resolveStockPlanningParameterValidUntilFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel activeFieldPermissionLevel = adminSecurityResolver.resolveStockPlanningParameterActiveFieldPermissionLevel(
				sessionUser,
				null);

		BCiStockPlanningParameterDetailOTO stockPlanningParameterDetailOTO = planningParameterTOHelper.fillStockPlanningParameterDetailOTOForNew(
				new BCcgdStockPlanningParameterDetailOTO(),
				sourceStockPlanningParameterEO,
				fieldDescriptorList,
				customerCategoryKeyValueList,
				carModelListFieldPermissionLevel,
				customerCategoryListFieldPermissionLevel,
				validSinceFieldPermissionLevel,
				validUntilFieldPermissionLevel,
				activeFieldPermissionLevel,
				stockPlanningParameterCreationPermissionLevel,
				stockPlanningParameterModificationPermissionLevel,
				stockPlanningParameterDeletionPermissionLevel);

		return stockPlanningParameterDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_STOCK_PLANNING_PARAMETER, paramName = STOCK_PLANNING_PARAMETER_ID_PARAM_NAME)
	public List<BCiStockPlanningParameterHistoryItemOTO> getStockPlanningParameterHistoryList(BCcDataId aStockPlanningParameterId) {

		BCiPlanningParameterDAO planningParameterDAO = getDaoManager().getPlanningParameterDAO();

		BCcStockPlanningParameterEO stockPlanningParameterEO = planningParameterDAO.getStockPlanningParameter(
				aStockPlanningParameterId,
				LockMode.NONE);

		List<BCiStockPlanningParameterHistoryItemOTO> stockPlanningParameterHistoryList = stockPlanningParameterEO.getStockPlanningParameterHistoryCollection().stream()
				.map(e -> planningParameterTOHelper.fillStockPlanningParameterHistoryItemOTO(
						new BCcgdStockPlanningParameterHistoryItemOTO(),
						e))
				.collect(Collectors.toList());

		return stockPlanningParameterHistoryList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_STOCK_PLANNING_PARAMETER)
	public BCiPlanningParameterOperationResultOTO createStockPlanningParameter(BCiNewStockPlanningParameterITO aNewStockPlanningParameterITO) {

		BCiPlanningParameterOperationResultOTO planningParameterOperationResultOTO = updateStockPlanningParameter(
				getSessionUser(),
				aNewStockPlanningParameterITO,
				new BCcStockPlanningParameterEO());

		return planningParameterOperationResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_STOCK_PLANNING_PARAMETER, paramName = "aChangedStockPlanningParameterITO.stockPlanningParameterId")
	public BCiPlanningParameterOperationResultOTO modifyStockPlanningParameter(BCiChangedStockPlanningParameterITO aChangedStockPlanningParameterITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiPlanningParameterDAO planningParameterDAO = getDaoManager().getPlanningParameterDAO();

		BCcStockPlanningParameterEO stockPlanningParameterEO = planningParameterDAO.getStockPlanningParameter(
				aChangedStockPlanningParameterITO.getStockPlanningParameterId(),
				LockMode.PESSIMISTIC_WRITE);

		stockPlanningParameterEO.setChangeTimestamp(aChangedStockPlanningParameterITO.getChangeTimestamp());
		BCiPlanningParameterOperationResultOTO planningParameterOperationResultOTO = updateStockPlanningParameter(
				sessionUser,
				aChangedStockPlanningParameterITO,
				stockPlanningParameterEO);

		return planningParameterOperationResultOTO;
	}

	private BCiPlanningParameterOperationResultOTO updateStockPlanningParameter(
			BCiSessionUser aSessionUser,
			BCiStockPlanningParameterITO aStockPlanningParameterITO,
			BCcStockPlanningParameterEO aStockPlanningParameterEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningParameterDAO planningParameterDAO = daoManager.getPlanningParameterDAO();

		/* Data normalization */
		Date validSince = normalizeValidSince(aSessionUser, aStockPlanningParameterITO.getValidSince());
		Date validUntil = normalizeValidUntil(aSessionUser, aStockPlanningParameterITO.getValidUntil());

		/* Data validation */

		List<String> duplicatedParameterList = validateStockPlanningParameterPeriod(
				aStockPlanningParameterEO,
				aStockPlanningParameterITO.getCarModelList(),
				aStockPlanningParameterITO.getCustomerCategoryList(),
				validSince,
				validUntil,
				aStockPlanningParameterITO.isActive());

		Set<BCcDataId> originalCustomerCategoryIdSet = aStockPlanningParameterEO.getStockPlanningParameterCustomerCategoryCollection().stream()
				.map(e -> e.getCustomerCategory().getCustomerCategoryId())
				.collect(Collectors.toSet());
		validateCustomerCategorySelection(
				aStockPlanningParameterITO.getCustomerCategoryList(),
				originalCustomerCategoryIdSet);

		if (duplicatedParameterList != null && !duplicatedParameterList.isEmpty()) {
			BCiPlanningParameterOperationResultOTO planningParameterOperationResultOTO = planningParameterTOHelper.fillPlanningParameterOperationResultOTO(
					new BCcgdPlanningParameterOperationResultOTO(),
					false,
					aStockPlanningParameterEO.getStockPlanningParameterId(),
					false,
					duplicatedParameterList);

			return planningParameterOperationResultOTO;
		}

		BCiStockPlanningParameterFieldSecurityCondition stockPlanningParameterFieldSecurityCondition = adminSecurityResolver.resolveStockPlanningParameterFieldSecurityCondition(
				aSessionUser,
				aStockPlanningParameterEO.getStockPlanningParameterId());
		List<String> mandatoryFieldNameList = resolveStockPlanningParameterFieldNameList(
				stockPlanningParameterFieldSecurityCondition.getMandatoryFieldList(),
				false);

		validateMandatoryFields(aStockPlanningParameterITO, mandatoryFieldNameList);

		boolean dataChanged = validateAndUpdateValue(
				validSince,
				aStockPlanningParameterEO.getValidSince(),
				!BCcgMetadata.DPL_STOCK_PP_ENTITY.VALID_SINCE_NULLABLE,
				() -> adminSecurityResolver.resolveStockPlanningParameterValidSinceFieldPermissionLevel(
						aSessionUser,
						aStockPlanningParameterEO.getStockPlanningParameterId()),
				BCcgFacadeTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_DETAIL_OTO.VALID_SINCE,
				aStockPlanningParameterEO::setValidSince,
				false);
		dataChanged = validateAndUpdateValue(
				validUntil,
				aStockPlanningParameterEO.getValidUntil(),
				!BCcgMetadata.DPL_STOCK_PP_ENTITY.VALID_UNTIL_NULLABLE,
				() -> adminSecurityResolver.resolveStockPlanningParameterValidUntilFieldPermissionLevel(
						aSessionUser,
						aStockPlanningParameterEO.getStockPlanningParameterId()),
				BCcgFacadeTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_DETAIL_OTO.VALID_UNTIL,
				aStockPlanningParameterEO::setValidUntil,
				dataChanged);
		dataChanged = updateValue(
				aStockPlanningParameterITO.getStockInDays(),
				aStockPlanningParameterEO.getStockInDays(),
				aStockPlanningParameterEO::setStockInDays,
				dataChanged);
		dataChanged = validateAndUpdateValue(
				aStockPlanningParameterITO.isActive(),
				aStockPlanningParameterEO.isActive(),
				!BCcgMetadata.DPL_STOCK_PP_ENTITY.ACTIVE_NULLABLE,
				() -> adminSecurityResolver.resolveStockPlanningParameterActiveFieldPermissionLevel(
						aSessionUser,
						aStockPlanningParameterEO.getStockPlanningParameterId()),
				BCcgFacadeTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_DETAIL_OTO.ACTIVE,
				aStockPlanningParameterEO::setActive,
				dataChanged);

		if (aStockPlanningParameterEO.getStockPlanningParameterId() == null) {
			String stockPlanningParameterCode = planningParameterDAO.generateStockPlanningParameterCode();
			aStockPlanningParameterEO.setStockPlanningParameterCode(stockPlanningParameterCode);

			planningParameterDAO.insertStockPlanningParameter(aStockPlanningParameterEO);
		}

		dataChanged = updateCarModels(
				aSessionUser,
				stockPlanningParameterFieldSecurityCondition,
				aStockPlanningParameterEO,
				aStockPlanningParameterITO.getCarModelList()) || dataChanged;
		dataChanged = updateCustomerCategories(
				aSessionUser,
				stockPlanningParameterFieldSecurityCondition,
				aStockPlanningParameterEO,
				aStockPlanningParameterITO.getCustomerCategoryList()) || dataChanged;
		if (dataChanged) {
			insertStockPlanningParameterHistory(aSessionUser, aStockPlanningParameterEO);
		}

		BCiPlanningParameterOperationResultOTO planningParameterOperationResultOTO = planningParameterTOHelper.fillPlanningParameterOperationResultOTO(
				new BCcgdPlanningParameterOperationResultOTO(),
				true,
				aStockPlanningParameterEO.getStockPlanningParameterId(),
				dataChanged,
				duplicatedParameterList);

		return planningParameterOperationResultOTO;
	}

	private boolean updateCarModels(
			BCiSessionUser aSessionUser,
			BCiStockPlanningParameterFieldSecurityCondition aStockPlanningParameterFieldSecurityCondition,
			BCcStockPlanningParameterEO aStockPlanningParameterEO,
			List<BCcDataId> aCarModelIdList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiPlanningParameterDAO planningParameterDAO = daoManager.getPlanningParameterDAO();

		List<BCnStockPlanningParameterField> mandatoryFieldList = aStockPlanningParameterFieldSecurityCondition.getMandatoryFieldList();
		if (aCarModelIdList.isEmpty() && mandatoryFieldList.contains(BCnStockPlanningParameterField.CAR_MODEL_LIST)) {
			throw new IllegalArgumentException("Car model list can not be empty!");
		}

		BCiGeneralCarBrandSecurityCondition planningParameterSecurityCondition = adminSecurityResolver.resolvePlanningParameterSecurityCondition(
				aSessionUser,
				true);
		BCiCarBrandCondition carBrandCondition = planningParameterSecurityCondition.getCarBrandCondition();

		Map<BCcDataId, BCcStockPlanningParameterCarModelEO> carModelMap = aStockPlanningParameterEO.getStockPlanningParameterCarModelCollection().stream()
				.collect(Collectors.toMap(e -> e.getCarModel().getCarModelId(), e -> e));

		boolean dataChanged = false;
		for (BCcDataId carModelId : aCarModelIdList) {
			if (carModelMap.remove(carModelId) != null) {
				continue;
			}
			dataChanged = true;

			BCcCarModelEO carModelEO = carDAO.getCarModel(carModelId, LockMode.NONE);

			BCsFacadeValidationUtils.validateCarBrandContext(carBrandCondition, carModelEO);

			BCcStockPlanningParameterCarModelEO stockPlanningParameterCarModelEO = new BCcStockPlanningParameterCarModelEO();
			stockPlanningParameterCarModelEO.setCarModel(carModelEO);
			stockPlanningParameterCarModelEO.setStockPlanningParameter(aStockPlanningParameterEO);

			planningParameterDAO.insertStockPlanningParameterCarModel(stockPlanningParameterCarModelEO);
		}

		for (BCcStockPlanningParameterCarModelEO stockPlanningParameterCarModelEO : carModelMap.values()) {
			dataChanged = true;
			planningParameterDAO.deleteStockPlanningParameterCarModel(stockPlanningParameterCarModelEO);
		}

		if (dataChanged) {
			BCnPermissionLevel permissionLevel = adminSecurityResolver.resolveStockPlanningParameterCarModelListFieldPermissionLevel(
					aSessionUser,
					aStockPlanningParameterEO.getStockPlanningParameterId());
			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				throw new IllegalArgumentException("Car model list can not be changed!");
			}
		}

		return dataChanged;
	}

	private boolean updateCustomerCategories(
			BCiSessionUser aSessionUser,
			BCiStockPlanningParameterFieldSecurityCondition aStockPlanningParameterFieldSecurityCondition,
			BCcStockPlanningParameterEO aStockPlanningParameterEO,
			List<BCcDataId> aCustomerCategoryList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiPlanningParameterDAO planningParameterDAO = daoManager.getPlanningParameterDAO();

		List<BCnStockPlanningParameterField> mandatoryFieldList = aStockPlanningParameterFieldSecurityCondition.getMandatoryFieldList();
		if (aCustomerCategoryList.isEmpty() && mandatoryFieldList.contains(BCnStockPlanningParameterField.CUSTOMER_CATEGORY_LIST)) {
			throw new IllegalArgumentException("Customer category list can not be empty!");
		}

		Map<BCcDataId, BCcStockPlanningParameterCustomerCategoryEO> customerCategoryMap = aStockPlanningParameterEO.getStockPlanningParameterCustomerCategoryCollection().stream()
				.collect(Collectors.toMap(e -> e.getCustomerCategory().getCustomerCategoryId(), e -> e));

		boolean dataChanged = false;
		for (BCcDataId customerCategoryId : aCustomerCategoryList) {
			if (customerCategoryMap.remove(customerCategoryId) != null) {
				continue;
			}
			dataChanged = true;

			BCcCustomerCategoryEO customerCategoryEO = customerDAO.getCustomerCategory(customerCategoryId, LockMode.NONE);

			BCcStockPlanningParameterCustomerCategoryEO stockPlanningParameterCustomerCategoryEO = new BCcStockPlanningParameterCustomerCategoryEO();
			stockPlanningParameterCustomerCategoryEO.setCustomerCategory(customerCategoryEO);
			stockPlanningParameterCustomerCategoryEO.setStockPlanningParameter(aStockPlanningParameterEO);

			planningParameterDAO.insertStockPlanningParameterCustomerCategory(stockPlanningParameterCustomerCategoryEO);
		}

		for (BCcStockPlanningParameterCustomerCategoryEO stockPlanningParameterCustomerCategoryEO : customerCategoryMap.values()) {
			dataChanged = true;
			planningParameterDAO.deleteStockPlanningParameterCustomerCategory(stockPlanningParameterCustomerCategoryEO);
		}

		if (dataChanged) {
			BCnPermissionLevel permissionLevel = adminSecurityResolver.resolveStockPlanningParameterCustomerCategoryListFieldPermissionLevel(
					aSessionUser,
					aStockPlanningParameterEO.getStockPlanningParameterId());
			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				throw new IllegalArgumentException("Customer category list can not be changed!");
			}
		}

		return dataChanged;
	}

	private List<String> validateStockPlanningParameterPeriod(
			BCcStockPlanningParameterEO aStockPlanningParameterEO,
			List<BCcDataId> aCarModelIdList,
			List<BCcDataId> aCustomerCategoryIdList,
			Date aValidSince,
			Date aValidUntil,
			boolean aIsActive) {

		if (aValidSince != null && aValidUntil != null && !aValidSince.before(aValidUntil)) {
			throw new BCxInvalidDataException("Invalid time period [" + aValidSince + ", " + aValidUntil + "]!");
		}

		if (!aIsActive) {
			return Collections.emptyList();
		}

		BCiPlanningParameterDAO planningParameterDAO = getDaoManager().getPlanningParameterDAO();
		List<BCcStockPlanningParameterEO> stockPlanningParameterList = planningParameterDAO.getStockPlanningParameterListInTimePeriod(
				aCarModelIdList,
				aCustomerCategoryIdList,
				aValidSince,
				aValidUntil,
				true);

		List<String> duplicatedParameterCodeList = stockPlanningParameterList.stream()
				.filter(e -> !BCsObjectUtils.objectsEqual(
						e.getStockPlanningParameterId(),
						aStockPlanningParameterEO.getStockPlanningParameterId()))
				.map(BCcStockPlanningParameterEO::getStockPlanningParameterCode)
				.collect(Collectors.toList());

		return duplicatedParameterCodeList;
	}

	private void insertStockPlanningParameterHistory(
			BCiSessionUser aSessionUser,
			BCcStockPlanningParameterEO aStockPlanningParameterEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiPlanningParameterDAO planningParameterDAO = daoManager.getPlanningParameterDAO();

		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCcStockPlanningParameterHistoryEO stockPlanningParameterHistoryEO = new BCcStockPlanningParameterHistoryEO();
		stockPlanningParameterHistoryEO.setStockPlanningParameter(aStockPlanningParameterEO);
		stockPlanningParameterHistoryEO.setValidSince(aStockPlanningParameterEO.getValidSince());
		stockPlanningParameterHistoryEO.setValidUntil(aStockPlanningParameterEO.getValidUntil());
		stockPlanningParameterHistoryEO.setStockInDays(aStockPlanningParameterEO.getStockInDays());
		stockPlanningParameterHistoryEO.setActive(aStockPlanningParameterEO.isActive());
		stockPlanningParameterHistoryEO.setChangedBy(userEO);
		stockPlanningParameterHistoryEO.setChangedAt(currentDate);

		planningParameterDAO.insertStockPlanningParameterHistory(stockPlanningParameterHistoryEO);

		for (BCcStockPlanningParameterCarModelEO e : aStockPlanningParameterEO.getStockPlanningParameterCarModelCollection()) {
			BCcStockPlanningParameterCarModelHistoryEO stockPlanningParameterCarModelHistoryEO = new BCcStockPlanningParameterCarModelHistoryEO();
			stockPlanningParameterCarModelHistoryEO.setStockPlanningParameterHistory(stockPlanningParameterHistoryEO);
			stockPlanningParameterCarModelHistoryEO.setCarModel(e.getCarModel());
			planningParameterDAO.insertStockPlanningParameterCarModelHistory(stockPlanningParameterCarModelHistoryEO);
		}

		for (BCcStockPlanningParameterCustomerCategoryEO e : aStockPlanningParameterEO.getStockPlanningParameterCustomerCategoryCollection()) {
			BCcStockPlanningParameterCustomerCategoryHistoryEO stockPlanningParameterCustomerCategoryHistoryEO = new BCcStockPlanningParameterCustomerCategoryHistoryEO();
			stockPlanningParameterCustomerCategoryHistoryEO.setStockPlanningParameterHistory(stockPlanningParameterHistoryEO);
			stockPlanningParameterCustomerCategoryHistoryEO.setCustomerCategory(e.getCustomerCategory());
			planningParameterDAO.insertStockPlanningParameterCustomerCategoryHistory(stockPlanningParameterCustomerCategoryHistoryEO);
		}

	}

	private List<BCiFieldDescriptorOTO> resolveStockPlanningParameterFieldDescriptorList(
			BCiStockPlanningParameterFieldSecurityCondition aStockPlanningParameterFieldSecurityCondition) {

		List<String> mandatoryFieldNameList = resolveStockPlanningParameterFieldNameList(
				aStockPlanningParameterFieldSecurityCondition.getMandatoryFieldList(),
				true);
		List<String> recommendedFieldNameList = resolveStockPlanningParameterFieldNameList(
				aStockPlanningParameterFieldSecurityCondition.getRecommendedFieldList(),
				true);
		List<String> optionalFieldNameList = resolveStockPlanningParameterFieldNameList(
				aStockPlanningParameterFieldSecurityCondition.getOptionalFieldList(),
				true);

		List<BCiFieldDescriptorOTO> fieldDescriptorList = planningParameterTOHelper.createFieldDescriptorList(
				mandatoryFieldNameList,
				recommendedFieldNameList,
				optionalFieldNameList);

		return fieldDescriptorList;
	}

	private List<String> resolveStockPlanningParameterFieldNameList(
			List<BCnStockPlanningParameterField> aStockPlanningParameterFields,
			boolean aOutputFields) {

		List<String> fieldNameList = new ArrayList<>();
		for (BCnStockPlanningParameterField customerField : aStockPlanningParameterFields) {
			String fieldName;

			if (BCnStockPlanningParameterField.VALID_SINCE.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_DETAIL_OTO.VALID_SINCE
						: BCcgFacadeTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_ITO.VALID_SINCE;
			}
			else if (BCnStockPlanningParameterField.VALID_UNTIL.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_DETAIL_OTO.VALID_UNTIL
						: BCcgFacadeTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_ITO.VALID_UNTIL;
			}
			else if (BCnStockPlanningParameterField.CAR_MODEL_LIST.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_DETAIL_OTO.CAR_MODEL_LIST
						: BCcgFacadeTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_ITO.CAR_MODEL_LIST;
			}
			else if (BCnStockPlanningParameterField.CUSTOMER_CATEGORY_LIST.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_DETAIL_OTO.CUSTOMER_CATEGORY_LIST
						: BCcgFacadeTOMetadata.ADMIN_PLANNING_STOCK_PLANNING_PARAMETER_ITO.CUSTOMER_CATEGORY_LIST;
			}
			else {
				continue;
			}

			fieldNameList.add(fieldName);
		}

		return fieldNameList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_STOCK_PLANNING_PARAMETER, paramName = STOCK_PLANNING_PARAMETER_ID_PARAM_NAME)
	public BCiPlanningParameterOperationResultOTO deleteStockPlanningParameter(BCcDataId aStockPlanningParameterId, Long aChangeTimestamp) {

		BCiPlanningParameterDAO planningParameterDAO = getDaoManager().getPlanningParameterDAO();

		BCcStockPlanningParameterEO stockPlanningParameterEO = planningParameterDAO.getStockPlanningParameter(
				aStockPlanningParameterId,
				LockMode.PESSIMISTIC_WRITE);
		boolean active = stockPlanningParameterEO.isActive();

		stockPlanningParameterEO.setChangeTimestamp(aChangeTimestamp);

		planningParameterDAO.deleteStockPlanningParameter(stockPlanningParameterEO);

		BCiPlanningParameterOperationResultOTO planningParameterOperationResultOTO = planningParameterTOHelper.fillPlanningParameterOperationResultOTO(
				new BCcgdPlanningParameterOperationResultOTO(),
				true,
				null,
				active,
				null);
		return planningParameterOperationResultOTO;
	}

	/* Correction planning parameter */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CORRECTION_PLANNING_PARAMETER_LIST)
	public BCiCorrectionPlanningParameterBrowseViewOTO getCorrectionPlanningParameterBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiPlanningParameterDAO planningParameterDAO = getDaoManager().getPlanningParameterDAO();

		List<BCiCorrectionPlanningParameterItemOTO> list = planningParameterDAO.getCorrectionPlanningParameterItemList(aDataFilter);
		Long count = planningParameterDAO.getCorrectionPlanningParameterCount(aDataFilter);

		BCnPermissionLevel correctionPlanningParameterCreationPermissionLevel =
				adminSecurityResolver.resolveCorrectionPlanningParameterCreationPermissionLevel(sessionUser, null);
		BCnPermissionLevel correctionPlanningParameterListExportPermissionLevel =
				adminSecurityResolver.resolveCorrectionPlanningParameterListExportPermissionLevel(sessionUser);

		BCiCorrectionPlanningParameterBrowseViewOTO correctionPlanningParameterBrowseViewOTO =
				planningParameterTOHelper.fillCorrectionPlanningParameterBrowseViewOTO(
						new BCcgdCorrectionPlanningParameterBrowseViewOTO(),
						list,
						count,
						correctionPlanningParameterListExportPermissionLevel,
						correctionPlanningParameterCreationPermissionLevel);

		return correctionPlanningParameterBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CORRECTION_PLANNING_PARAMETER_LIST)
	public BCiGridConfigurationOTO modifyCorrectionPlanningParameterGridConfiguration(
			BCnCorrectionPlanningParameterGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_CORRECTION_PLANNING_PARAMETER_LIST)
	public String getCorrectionPlanningParameterBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> createCorrectionPlanningParameterBrowseExport(aFilter, processTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_CORRECTION_PLANNING_PARAMETER_LIST)
	public BCcDataId getCorrectionPlanningParameterBrowseExport(BCiExportDataFilterITO<?> aFilter) {
		return createCorrectionPlanningParameterBrowseExport(aFilter, null);
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createCorrectionPlanningParameterBrowseExport(
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiPlanningParameterDAO planningParameterDAO = getDaoManager().getPlanningParameterDAO();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> planningParameterDAO.getCorrectionPlanningParameterItemList(aFilter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CORRECTION_PLANNING_PARAMETER, paramName = CORRECTION_PLANNING_PARAMETER_ID_PARAM_NAME)
	public BCiCorrectionPlanningParameterDetailOTO getCorrectionPlanningParameterDetail(BCcDataId aCorrectionPlanningParameterId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiPlanningParameterDAO planningParameterDAO = daoManager.getPlanningParameterDAO();

		BCiCorrectionPlanningParameterFieldSecurityCondition correctionPlanningParameterFieldSecurityCondition = adminSecurityResolver.resolveCorrectionPlanningParameterFieldSecurityCondition(
				sessionUser,
				aCorrectionPlanningParameterId);
		List<BCiFieldDescriptorOTO> fieldDescriptorList = resolveCorrectionPlanningParameterFieldDescriptorList(
				correctionPlanningParameterFieldSecurityCondition);

		BCcCorrectionPlanningParameterEO correctionPlanningParameterEO = planningParameterDAO.getCorrectionPlanningParameter(
				aCorrectionPlanningParameterId,
				LockMode.NONE);

		List<BCiKeyValueOTO<BCcDataId, String>> nadinActionList = null;
		List<String> prCodeList = null;
		List<BCiKeyValueOTO<BCcDataId, String>> customerCategoryKeyValueList = null;
		BCiCorrectionPlanningParameterCarModelConditionOTO carModelConditionOTO = null;

		switch (correctionPlanningParameterEO.getPlanningParameterDiscriminator()) {
		case NADIN_ACTION:
			nadinActionList = correctionPlanningParameterEO.getCorrectionPlanningParameterNadinActionCollection().stream()
					.map(BCcCorrectionPlanningParameterNadinActionEO::getExternalNadinActionDefinition)
					.map(nadinAction -> planningParameterTOHelper.fillKeyValueOTO(
							new BCcgdKeyValueOTO<>(),
							nadinAction.getNadinActionDefinitionId(),
							nadinAction.getNadinActionCode()))
					.collect(Collectors.toList());
			break;
		case PR_CODE:
			prCodeList = correctionPlanningParameterEO.getCorrectionPlanningParameterPrCodeCollection().stream()
					.map(BCcCorrectionPlanningParameterPrCodeEO::getPrCode)
					.collect(Collectors.toList());
			break;
		case CUSTOMER_CATEGORY:
			customerCategoryKeyValueList = customerCategoryTOResolver.getCustomerCategoryKeyValueList(
					correctionPlanningParameterEO.getCorrectionPlanningParameterCustomerCategoryCollection(),
					BCcCorrectionPlanningParameterCustomerCategoryEO::getCustomerCategory);
			break;
		case CAR_MODEL:
			carModelConditionOTO = planningParameterTOHelper.fillCorrectionPlanningParameterCarModelConditionOTO(
					new BCcgdCorrectionPlanningParameterCarModelConditionOTO(),
					correctionPlanningParameterEO);
			break;
		default:
			throw new IllegalStateException("Unknown planning parameter discriminator");
		}

		BCnPermissionLevel correctionPlanningParameterCreationPermissionLevel =
				adminSecurityResolver.resolveCorrectionPlanningParameterCreationPermissionLevel(sessionUser, aCorrectionPlanningParameterId);
		BCnPermissionLevel correctionPlanningParameterModificationPermissionLevel =
				adminSecurityResolver.resolveCorrectionPlanningParameterModificationPermissionLevel(sessionUser, aCorrectionPlanningParameterId);
		BCnPermissionLevel correctionPlanningParameterDeletionPermissionLevel =
				adminSecurityResolver.resolveCorrectionPlanningParameterDeletionPermissionLevel(sessionUser, aCorrectionPlanningParameterId);

		BCiCorrectionPlanningParameterDetailOTO correctionPlanningParameterDetailOTO = planningParameterTOHelper.fillCorrectionPlanningParameterDetailOTO(
				new BCcgdCorrectionPlanningParameterDetailOTO(),
				correctionPlanningParameterEO,
				fieldDescriptorList,
				nadinActionList,
				prCodeList,
				customerCategoryKeyValueList,
				carModelConditionOTO,
				correctionPlanningParameterCreationPermissionLevel,
				correctionPlanningParameterModificationPermissionLevel,
				correctionPlanningParameterDeletionPermissionLevel);

		return correctionPlanningParameterDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_CORRECTION_PLANNING_PARAMETER)
	public BCiCorrectionPlanningParameterDetailOTO getCorrectionPlanningParameterDetailForNew(BCcDataId aSourceCorrectionPlanningParameterId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningParameterDAO planningParameterDAO = daoManager.getPlanningParameterDAO();

		BCnPermissionLevel correctionPlanningParameterCreationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel correctionPlanningParameterModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel correctionPlanningParameterDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCcCorrectionPlanningParameterEO sourceCorrectionPlanningParameterEO = null;
		List<BCiKeyValueOTO<BCcDataId, String>> nadinActionList = null;
		List<String> prCodeList = null;
		List<BCiKeyValueOTO<BCcDataId, String>> customerCategoryKeyValueList = null;
		BCiCorrectionPlanningParameterCarModelConditionOTO carModelConditionOTO = null;
		if (aSourceCorrectionPlanningParameterId != null) {

			sourceCorrectionPlanningParameterEO = planningParameterDAO.getCorrectionPlanningParameter(
					aSourceCorrectionPlanningParameterId, LockMode.NONE);

			switch (sourceCorrectionPlanningParameterEO.getPlanningParameterDiscriminator()) {
			case NADIN_ACTION:
				nadinActionList =
						sourceCorrectionPlanningParameterEO.getCorrectionPlanningParameterNadinActionCollection().stream()
								.map(BCcCorrectionPlanningParameterNadinActionEO::getExternalNadinActionDefinition)
								.map(nadinAction -> planningParameterTOHelper.fillKeyValueOTO(
										new BCcgdKeyValueOTO<>(),
										nadinAction.getNadinActionDefinitionId(),
										nadinAction.getNadinActionCode()))
								.collect(Collectors.toList());
				break;
			case PR_CODE:
				prCodeList = sourceCorrectionPlanningParameterEO.getCorrectionPlanningParameterPrCodeCollection().stream()
						.map(BCcCorrectionPlanningParameterPrCodeEO::getPrCode)
						.collect(Collectors.toList());
				break;
			case CUSTOMER_CATEGORY:
				customerCategoryKeyValueList = customerCategoryTOResolver.getCustomerCategoryKeyValueList(
						sourceCorrectionPlanningParameterEO.getCorrectionPlanningParameterCustomerCategoryCollection(),
						BCcCorrectionPlanningParameterCustomerCategoryEO::getCustomerCategory);
				break;
			case CAR_MODEL:
				carModelConditionOTO = planningParameterTOHelper.fillCorrectionPlanningParameterCarModelConditionOTO(
						new BCcgdCorrectionPlanningParameterCarModelConditionOTO(),
						sourceCorrectionPlanningParameterEO);
				break;
			default:
				throw new IllegalStateException("Unknown planning parameter discriminator");
			}
		}

		BCiCorrectionPlanningParameterFieldSecurityCondition correctionPlanningParameterFieldSecurityCondition = adminSecurityResolver.resolveCorrectionPlanningParameterFieldSecurityCondition(
				sessionUser,
				null);
		List<BCiFieldDescriptorOTO> fieldDescriptorList = resolveCorrectionPlanningParameterFieldDescriptorList(
				correctionPlanningParameterFieldSecurityCondition);

		BCiCorrectionPlanningParameterDetailOTO correctionPlanningParameterDetailOTO = planningParameterTOHelper.fillCorrectionPlanningParameterDetailOTOForNew(
				new BCcgdCorrectionPlanningParameterDetailOTO(),
				sourceCorrectionPlanningParameterEO,
				fieldDescriptorList,
				nadinActionList,
				prCodeList,
				customerCategoryKeyValueList,
				carModelConditionOTO,
				correctionPlanningParameterCreationPermissionLevel,
				correctionPlanningParameterModificationPermissionLevel,
				correctionPlanningParameterDeletionPermissionLevel);

		return correctionPlanningParameterDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CORRECTION_PLANNING_PARAMETER, paramName = CORRECTION_PLANNING_PARAMETER_ID_PARAM_NAME)
	public List<BCiCorrectionPlanningParameterHistoryItemOTO> getCorrectionPlanningParameterHistoryList(BCcDataId aCorrectionPlanningParameterId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningParameterDAO planningParameterDAO = daoManager.getPlanningParameterDAO();

		BCcCorrectionPlanningParameterEO correctionPlanningParameterEO = planningParameterDAO.getCorrectionPlanningParameter(
				aCorrectionPlanningParameterId,
				LockMode.NONE);
		Collection<BCcCorrectionPlanningParameterHistoryEO> historyCollection = correctionPlanningParameterEO.getCorrectionPlanningParameterHistoryCollection();

		List<BCiCorrectionPlanningParameterHistoryItemOTO> historyItemOTOList = historyCollection.stream()
				.map(historyEO -> planningParameterTOHelper.fillCorrectionPlanningParameterHistoryItemOTO(
						new BCcgdCorrectionPlanningParameterHistoryItemOTO(),
						historyEO))
				.collect(Collectors.toList());

		return historyItemOTOList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_CORRECTION_PLANNING_PARAMETER)
	public BCiPlanningParameterOperationResultOTO createCorrectionPlanningParameter(BCiNewCorrectionPlanningParameterITO aNewCorrectionPlanningParameterITO) {

		BCiPlanningParameterOperationResultOTO planningParameterOperationResultOTO = updateCorrectionPlanningParameter(
				getSessionUser(),
				aNewCorrectionPlanningParameterITO,
				new BCcCorrectionPlanningParameterEO());

		return planningParameterOperationResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_CORRECTION_PLANNING_PARAMETER, paramName = "aChangedCorrectionPlanningParameterITO.correctionPlanningParameterId")
	public BCiPlanningParameterOperationResultOTO modifyCorrectionPlanningParameter(BCiChangedCorrectionPlanningParameterITO aChangedCorrectionPlanningParameterITO) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiPlanningParameterDAO planningParameterDAO = getDaoManager().getPlanningParameterDAO();

		BCcCorrectionPlanningParameterEO correctionPlanningParameterEO = planningParameterDAO.getCorrectionPlanningParameter(
				aChangedCorrectionPlanningParameterITO.getCorrectionPlanningParameterId(),
				LockMode.PESSIMISTIC_WRITE);

		correctionPlanningParameterEO.setChangeTimestamp(aChangedCorrectionPlanningParameterITO.getChangeTimestamp());
		BCiPlanningParameterOperationResultOTO planningParameterOperationResultOTO = updateCorrectionPlanningParameter(
				sessionUser,
				aChangedCorrectionPlanningParameterITO,
				correctionPlanningParameterEO);

		return planningParameterOperationResultOTO;
	}

	private BCiPlanningParameterOperationResultOTO updateCorrectionPlanningParameter(
			BCiSessionUser aSessionUser,
			BCiCorrectionPlanningParameterITO aCorrectionPlanningParameterITO,
			BCcCorrectionPlanningParameterEO aCorrectionPlanningParameterEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningParameterDAO planningParameterDAO = daoManager.getPlanningParameterDAO();

		/* Data normalization */
		Date validSince = normalizeValidSince(aSessionUser, aCorrectionPlanningParameterITO.getValidSince());
		Date validUntil = normalizeValidUntil(aSessionUser, aCorrectionPlanningParameterITO.getValidUntil());
		List<Pair<String, String>> includedCarModelPatternList = aCorrectionPlanningParameterITO.getCarModelCondition() == null
				? null
				: aCorrectionPlanningParameterITO.getCarModelCondition().getIncludedCarModelPatternList().stream()
						.filter(Objects::nonNull)
						.map(this::validateAndNormalizeCarModelPattern)
						.collect(Collectors.toList());
		List<Pair<String, String>> excludedCarModelPatternList = aCorrectionPlanningParameterITO.getCarModelCondition() == null
				? null
				: aCorrectionPlanningParameterITO.getCarModelCondition().getExcludedCarModelPatternList().stream()
						.filter(Objects::nonNull)
						.map(this::validateAndNormalizeCarModelPattern)
						.collect(Collectors.toList());

		/* Data validation */
		validatePlanningParameterDiscriminator(aCorrectionPlanningParameterITO);

		List<String> duplicatedParameterList = validateCorrectionPlanningParameterPeriod(
				aCorrectionPlanningParameterEO,
				aCorrectionPlanningParameterITO.getNadinActionList(),
				aCorrectionPlanningParameterITO.getPrCodeList(),
				aCorrectionPlanningParameterITO.getCustomerCategoryList(),
				includedCarModelPatternList,
				excludedCarModelPatternList,
				aCorrectionPlanningParameterITO.getParameterDiscriminator(),
				validSince,
				validUntil,
				aCorrectionPlanningParameterITO.isActive());

		if (duplicatedParameterList != null && !duplicatedParameterList.isEmpty()) {
			BCiPlanningParameterOperationResultOTO planningParameterOperationResultOTO = planningParameterTOHelper.fillPlanningParameterOperationResultOTO(
					new BCcgdPlanningParameterOperationResultOTO(),
					false,
					aCorrectionPlanningParameterEO.getCorrectionPlanningParameterId(),
					false,
					duplicatedParameterList);

			return planningParameterOperationResultOTO;
		}

		Set<BCcDataId> originalCustomerCategoryIdSet = aCorrectionPlanningParameterEO.getCorrectionPlanningParameterCustomerCategoryCollection().stream()
				.map(e -> e.getCustomerCategory().getCustomerCategoryId())
				.collect(Collectors.toSet());
		validateCustomerCategorySelection(aCorrectionPlanningParameterITO.getCustomerCategoryList(), originalCustomerCategoryIdSet);

		BCiCorrectionPlanningParameterFieldSecurityCondition correctionPlanningParameterFieldSecurityCondition = adminSecurityResolver.resolveCorrectionPlanningParameterFieldSecurityCondition(
				aSessionUser,
				aCorrectionPlanningParameterEO.getCorrectionPlanningParameterId());
		List<String> mandatoryFieldNameList = resolveCorrectionPlanningParameterFieldNameList(
				correctionPlanningParameterFieldSecurityCondition.getMandatoryFieldList(),
				false);

		validateMandatoryFields(aCorrectionPlanningParameterITO, mandatoryFieldNameList);

		boolean dataChanged = updateValue(
				validSince,
				aCorrectionPlanningParameterEO.getValidSince(),
				aCorrectionPlanningParameterEO::setValidSince,
				false);
		dataChanged = updateValue(
				validUntil,
				aCorrectionPlanningParameterEO.getValidUntil(),
				aCorrectionPlanningParameterEO::setValidUntil,
				dataChanged);
		dataChanged = updateValue(
				aCorrectionPlanningParameterITO.getCorrectionInDays(),
				aCorrectionPlanningParameterEO.getCorrectionInDays(),
				aCorrectionPlanningParameterEO::setCorrectionInDays,
				dataChanged);
		dataChanged = updateValue(
				aCorrectionPlanningParameterITO.isActive(),
				aCorrectionPlanningParameterEO.isActive(),
				aCorrectionPlanningParameterEO::setActive,
				dataChanged);
		dataChanged = updateValue(
				aCorrectionPlanningParameterITO.getParameterType(),
				aCorrectionPlanningParameterEO.getPlanningParameterType(),
				aCorrectionPlanningParameterEO::setPlanningParameterType,
				dataChanged);
		dataChanged = updateValue(
				aCorrectionPlanningParameterITO.getParameterDiscriminator(),
				aCorrectionPlanningParameterEO.getPlanningParameterDiscriminator(),
				aCorrectionPlanningParameterEO::setPlanningParameterDiscriminator,
				dataChanged);

		boolean descriptionChanged = updateValue(
				aCorrectionPlanningParameterITO.getDescription(),
				aCorrectionPlanningParameterEO.getDescription(),
				aCorrectionPlanningParameterEO::setDescription,
				false);

		if (aCorrectionPlanningParameterEO.getCorrectionPlanningParameterId() == null) {
			String correctionPlanningParameterCode = planningParameterDAO.generateCorrectionPlanningParameterCode();
			aCorrectionPlanningParameterEO.setCorrectionPlanningParameterCode(correctionPlanningParameterCode);

			planningParameterDAO.insertCorrectionPlanningParameter(aCorrectionPlanningParameterEO);
		}

		dataChanged = updateNadinActions(aCorrectionPlanningParameterEO, aCorrectionPlanningParameterITO.getNadinActionList()) || dataChanged;
		dataChanged = updatePrCodes(aCorrectionPlanningParameterEO, aCorrectionPlanningParameterITO.getPrCodeList()) || dataChanged;
		dataChanged =
				updateCustomerCategories(aCorrectionPlanningParameterEO, aCorrectionPlanningParameterITO.getCustomerCategoryList()) || dataChanged;
		dataChanged =
				updateCarModelCondition(aCorrectionPlanningParameterEO, includedCarModelPatternList, excludedCarModelPatternList) || dataChanged;

		if (dataChanged || descriptionChanged) {
			insertCorrectionPlanningParameterHistory(aSessionUser, aCorrectionPlanningParameterEO);
		}

		BCiPlanningParameterOperationResultOTO planningParameterOperationResultOTO = planningParameterTOHelper.fillPlanningParameterOperationResultOTO(
				new BCcgdPlanningParameterOperationResultOTO(),
				true,
				aCorrectionPlanningParameterEO.getCorrectionPlanningParameterId(),
				dataChanged,
				duplicatedParameterList);

		return planningParameterOperationResultOTO;
	}

	private Pair<String, String> validateAndNormalizeCarModelPattern(String aCarModelPattern) {

		if (aCarModelPattern.length() > BCsCommonConsts.CORRECTION_PLANNING_PARAMETER_CAR_MODEL_LENGTH) {
			throwInvalidCarModelPatternException(aCarModelPattern);
		}

		if (StringUtils.countMatches(aCarModelPattern, BCsCommonConsts.CORRECTION_PLANNING_PARAMETER_CAR_MODEL_DELIMITER) != 1) {
			throwInvalidCarModelPatternException(aCarModelPattern);
		}

		String carModelCode = "";
		String carModelExtensionCode = "";
		String[] split = aCarModelPattern.split(BCsCommonConsts.CORRECTION_PLANNING_PARAMETER_CAR_MODEL_DELIMITER);

		if (split.length == 2) {
			carModelCode = split[0];
			carModelExtensionCode = split[1];
		}
		else if (split.length == 1) {
			if (aCarModelPattern.startsWith(BCsCommonConsts.CORRECTION_PLANNING_PARAMETER_CAR_MODEL_DELIMITER)) {
				carModelExtensionCode = split[0];
			}
			else {
				carModelCode = split[0];
			}
		}
		else if (split.length != 0) {
			throwInvalidCarModelPatternException(aCarModelPattern);
		}

		carModelCode = StringUtils.rightPad(
				carModelCode.toUpperCase(),
				BCsCommonConsts.CORRECTION_PLANNING_PARAMETER_CAR_MODEL_CODE_LENGTH,
				BCsCommonConsts.CORRECTION_PLANNING_PARAMETER_CAR_MODEL_SPACE_CHAR);
		if (carModelCode.length() > BCsCommonConsts.CORRECTION_PLANNING_PARAMETER_CAR_MODEL_CODE_LENGTH) {
			throwInvalidCarModelPatternException(aCarModelPattern);
		}

		carModelExtensionCode = StringUtils.rightPad(
				carModelExtensionCode.toUpperCase(),
				BCsCommonConsts.CORRECTION_PLANNING_PARAMETER_CAR_MODEL_EXTENSION_CODE_LENGTH,
				BCsCommonConsts.CORRECTION_PLANNING_PARAMETER_CAR_MODEL_SPACE_CHAR);
		if (carModelExtensionCode.length() > BCsCommonConsts.CORRECTION_PLANNING_PARAMETER_CAR_MODEL_EXTENSION_CODE_LENGTH) {
			throwInvalidCarModelPatternException(aCarModelPattern);
		}

		String regex = "[A-Za-z0-9\\" + BCsCommonConsts.CORRECTION_PLANNING_PARAMETER_CAR_MODEL_SPACE_CHAR + "]+";
		boolean alphanumeric = carModelCode.matches(regex) || carModelExtensionCode.matches(regex);
		if (!alphanumeric) {
			throw new IllegalArgumentException("Invalid car model pattern! - The [" + aCarModelPattern + "] is not alphanumeric!");
		}
		return Pair.of(
				carModelCode.replace(
						BCsCommonConsts.CORRECTION_PLANNING_PARAMETER_CAR_MODEL_SPACE_CHAR,
						BCsCommonConsts.CORRECTION_PLANNING_PARAMETER_CAR_MODEL_SPACE_DATABASE_CHAR),
				carModelExtensionCode.replace(
						BCsCommonConsts.CORRECTION_PLANNING_PARAMETER_CAR_MODEL_SPACE_CHAR,
						BCsCommonConsts.CORRECTION_PLANNING_PARAMETER_CAR_MODEL_SPACE_DATABASE_CHAR));
	}

	private IllegalArgumentException throwInvalidCarModelPatternException(String aCarModelPattern) {
		throw new IllegalArgumentException("Invalid car model pattern! - The [" + aCarModelPattern + "] doesn't have format ______"
				+ BCsCommonConsts.CORRECTION_PLANNING_PARAMETER_CAR_MODEL_DELIMITER + "___!");
	}

	private void validatePlanningParameterDiscriminator(BCiCorrectionPlanningParameterITO aCorrectionPlanningParameterITO) {

		boolean valid;
		switch (aCorrectionPlanningParameterITO.getParameterDiscriminator()) {
		case NADIN_ACTION:
			valid = (aCorrectionPlanningParameterITO.getPrCodeList() == null
					|| aCorrectionPlanningParameterITO.getPrCodeList().isEmpty())
					&& (aCorrectionPlanningParameterITO.getCustomerCategoryList() == null
					|| aCorrectionPlanningParameterITO.getCustomerCategoryList().isEmpty())
					&& (aCorrectionPlanningParameterITO.getCarModelCondition() == null);
			break;
		case PR_CODE:
			valid = (aCorrectionPlanningParameterITO.getNadinActionList() == null
					|| aCorrectionPlanningParameterITO.getNadinActionList().isEmpty())
					&& (aCorrectionPlanningParameterITO.getCustomerCategoryList() == null
					|| aCorrectionPlanningParameterITO.getCustomerCategoryList().isEmpty())
					&& (aCorrectionPlanningParameterITO.getCarModelCondition() == null);
			break;
		case CUSTOMER_CATEGORY:
			valid = (aCorrectionPlanningParameterITO.getPrCodeList() == null
					|| aCorrectionPlanningParameterITO.getPrCodeList().isEmpty())
					&& (aCorrectionPlanningParameterITO.getNadinActionList() == null
					|| aCorrectionPlanningParameterITO.getNadinActionList().isEmpty())
					&& (aCorrectionPlanningParameterITO.getCarModelCondition() == null);
			break;
		case CAR_MODEL:
			valid = (aCorrectionPlanningParameterITO.getPrCodeList() == null
					|| aCorrectionPlanningParameterITO.getPrCodeList().isEmpty())
					&& (aCorrectionPlanningParameterITO.getNadinActionList() == null
					|| aCorrectionPlanningParameterITO.getNadinActionList().isEmpty())
					&& (aCorrectionPlanningParameterITO.getCustomerCategoryList() == null
					|| aCorrectionPlanningParameterITO.getCustomerCategoryList().isEmpty());
			break;
		default:
			throw new IllegalStateException("Unknown planning parameter discriminator");
		}

		if (!valid) {
			throw new IllegalStateException("Planning parameter discriminator does not match the data");
		}
	}

	private List<String> validateCorrectionPlanningParameterPeriod(
			BCcCorrectionPlanningParameterEO aCorrectionPlanningParameterEO,
			List<BCiCorrectionPlanningParameterNadinActionITO> aNadinActionIdList,
			List<String> aPrCodeList,
			List<BCcDataId> aCustomerCategoryIdList,
			List<Pair<String, String>> aIncludedCarModelPatternList,
			List<Pair<String, String>> aExcludedCarModelPatternList,
			BCnPlanningParameterDiscriminator aPlanningParameterDiscriminator,
			Date aValidSince,
			Date aValidUntil,
			boolean aIsActive) {

		if (aValidSince != null && aValidUntil != null && !aValidSince.before(aValidUntil)) {
			throw new BCxInvalidDataException("Invalid time period [" + aValidSince + ", " + aValidUntil + "]!");
		}

		if (!aIsActive) {
			return Collections.emptyList();
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		List<String> nadinActionCodeList = null;
		List<String> prCodeList = null;
		List<BCcDataId> customerCategoryIdList = null;
		List<Pair<String, String>> includedCarModelList = null;
		List<Pair<String, String>> excludedCarModelList = null;
		if (BCnPlanningParameterDiscriminator.NADIN_ACTION.equals(aPlanningParameterDiscriminator)) {
			nadinActionCodeList = aNadinActionIdList.stream()
					.map(e -> {
						if (e.getExternalNadinActionDefinitionId() != null) {
							BCcExternalNadinActionDefinitionEO externalNadinActionDefinitionEO = promoteActionDAO.getExternalNadinActionDefinition(
									e.getExternalNadinActionDefinitionId(),
									LockMode.NONE);
							return externalNadinActionDefinitionEO.getNadinActionCode();
						}
						return e.getExternalNadinActionCode();
					})
					.filter(Objects::nonNull)
					.collect(Collectors.toList());
		}
		else if (BCnPlanningParameterDiscriminator.PR_CODE.equals(aPlanningParameterDiscriminator)) {
			prCodeList = aPrCodeList;
		}
		else if (BCnPlanningParameterDiscriminator.CUSTOMER_CATEGORY.equals(aPlanningParameterDiscriminator)) {
			customerCategoryIdList = aCustomerCategoryIdList;
		}
		else if (BCnPlanningParameterDiscriminator.CAR_MODEL.equals(aPlanningParameterDiscriminator)) {
			includedCarModelList = aIncludedCarModelPatternList;
			excludedCarModelList = aExcludedCarModelPatternList;
		}
		else {
			throw new IllegalStateException("Unknown planning parameter discriminator");
		}

		BCiPlanningParameterDAO planningParameterDAO = getDaoManager().getPlanningParameterDAO();
		List<BCcCorrectionPlanningParameterEO> correctionPlanningParameterList = planningParameterDAO.findCorrectionPlanningParameterListInTimePeriod(
				aPlanningParameterDiscriminator,
				nadinActionCodeList,
				prCodeList,
				customerCategoryIdList,
				aValidSince,
				aValidUntil,
				true);

		if (BCnPlanningParameterDiscriminator.CAR_MODEL.equals(aPlanningParameterDiscriminator)) {
			correctionPlanningParameterList = validateCorrectionPlanningParameterOverlapping(
					correctionPlanningParameterList,
					includedCarModelList,
					excludedCarModelList);
		}

		List<String> duplicatedParameterCodeList = correctionPlanningParameterList.stream()
				.filter(e -> !BCsObjectUtils.objectsEqual(
						e.getCorrectionPlanningParameterId(),
						aCorrectionPlanningParameterEO.getCorrectionPlanningParameterId()))
				.map(BCcCorrectionPlanningParameterEO::getCorrectionPlanningParameterCode)
				.collect(Collectors.toList());

		return duplicatedParameterCodeList;
	}

	private List<BCcCorrectionPlanningParameterEO> validateCorrectionPlanningParameterOverlapping(
			List<BCcCorrectionPlanningParameterEO> aDuplicatedCorrectionPlanningParameterList,
			List<Pair<String, String>> aIncludedCarModelList,
			List<Pair<String, String>> aExcludedCarModelList) {

		/* HPTASK roman.kunovsky 06.11.2023 9:22  */
		return Collections.emptyList();
	}

	private boolean updateNadinActions(
			BCcCorrectionPlanningParameterEO aCorrectionPlanningParameterEO,
			List<BCiCorrectionPlanningParameterNadinActionITO> aNadinActionList) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningParameterDAO planningParameterDAO = daoManager.getPlanningParameterDAO();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		Integer year;
		if (aCorrectionPlanningParameterEO.getValidSince() != null) {
			year = BCsDateTimeUtils.createYearOfDate(
					aCorrectionPlanningParameterEO.getValidSince(),
					sessionUser.getCurrentTimeZone(),
					sessionUser.getCurrentLocale());
		}
		else {
			year = BCsDateTimeUtils.createYearOfDate(
					BCsDateTimeUtils.createCurrentDate(),
					sessionUser.getCurrentTimeZone(),
					sessionUser.getCurrentLocale());
		}

		Map<BCcDataId, BCcCorrectionPlanningParameterNadinActionEO> nadinActionIdMap = aCorrectionPlanningParameterEO.getCorrectionPlanningParameterNadinActionCollection().stream()
				.collect(Collectors.toMap(e -> e.getExternalNadinActionDefinition().getNadinActionDefinitionId(), Function.identity()));
		Map<String, BCcDataId> nadinActionCodeMap = aCorrectionPlanningParameterEO.getCorrectionPlanningParameterNadinActionCollection().stream()
				.collect(Collectors.toMap(
						e -> e.getExternalNadinActionDefinition().getNadinActionCode(),
						e -> e.getExternalNadinActionDefinition().getNadinActionDefinitionId()));

		boolean dataChanged = false;
		if (aNadinActionList != null) {
			for (BCiCorrectionPlanningParameterNadinActionITO nadinActionITO : aNadinActionList) {
				BCcDataId nadinActionId = nadinActionITO.getExternalNadinActionDefinitionId();
				String nadinActionCode = nadinActionITO.getExternalNadinActionCode();
				if ((nadinActionId == null) == (nadinActionCode == null)) {
					throw new IllegalStateException("Exactly one of option has to be filled - nadin action ID or code");
				}

				BCcExternalNadinActionDefinitionEO externalNadinActionDefinitionEO;
				if (nadinActionId != null) {
					if (nadinActionIdMap.remove(nadinActionId) != null) {
						continue;
					}
					dataChanged = true;
					externalNadinActionDefinitionEO = promoteActionDAO.getExternalNadinActionDefinition(
							nadinActionId,
							LockMode.NONE);
				}
				else {
					nadinActionId = nadinActionCodeMap.get(nadinActionCode);
					if (nadinActionId != null) {
						if (nadinActionIdMap.remove(nadinActionId) != null) {
							continue;
						}
					}
					externalNadinActionDefinitionEO = promoteActionDAO.findExternalNadinActionDefinition(
							year, nadinActionCode);

					if (externalNadinActionDefinitionEO == null) {
						externalNadinActionDefinitionEO = new BCcExternalNadinActionDefinitionEO();
						externalNadinActionDefinitionEO.setNadinActionCode(nadinActionCode);
						externalNadinActionDefinitionEO.setYear(year);

						externalNadinActionDefinitionEO = promoteActionDAO.insertExternalNadinActionDefinition(externalNadinActionDefinitionEO);
					}
				}

				BCcCorrectionPlanningParameterNadinActionEO correctionPlanningParameterNadinActionEO = new BCcCorrectionPlanningParameterNadinActionEO();
				correctionPlanningParameterNadinActionEO.setExternalNadinActionDefinition(externalNadinActionDefinitionEO);
				correctionPlanningParameterNadinActionEO.setCorrectionPlanningParameter(aCorrectionPlanningParameterEO);

				planningParameterDAO.insertCorrectionPlanningParameterNadinAction(correctionPlanningParameterNadinActionEO);
			}
		}

		for (BCcCorrectionPlanningParameterNadinActionEO correctionPlanningParameterNadinActionEO : nadinActionIdMap.values()) {
			dataChanged = true;
			planningParameterDAO.deleteCorrectionPlanningParameterNadinAction(correctionPlanningParameterNadinActionEO);
		}
		return dataChanged;
	}

	private boolean updatePrCodes(BCcCorrectionPlanningParameterEO aCorrectionPlanningParameterEO, List<String> aPrCodeList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningParameterDAO planningParameterDAO = daoManager.getPlanningParameterDAO();

		Map<String, BCcCorrectionPlanningParameterPrCodeEO> prCodeMap = aCorrectionPlanningParameterEO.getCorrectionPlanningParameterPrCodeCollection().stream()
				.collect(Collectors.toMap(BCcCorrectionPlanningParameterPrCodeEO::getPrCode, Function.identity()));

		boolean dataChanged = false;
		if (aPrCodeList != null) {
			for (String prCode : aPrCodeList) {
				if (prCodeMap.remove(prCode) != null) {
					continue;
				}
				dataChanged = true;

				BCcCorrectionPlanningParameterPrCodeEO correctionPlanningParameterPrCodeEO = new BCcCorrectionPlanningParameterPrCodeEO();
				correctionPlanningParameterPrCodeEO.setPrCode(prCode);
				correctionPlanningParameterPrCodeEO.setCorrectionPlanningParameter(aCorrectionPlanningParameterEO);

				planningParameterDAO.insertCorrectionPlanningParameterPrCode(correctionPlanningParameterPrCodeEO);
			}
		}

		for (BCcCorrectionPlanningParameterPrCodeEO correctionPlanningParameterPrCodeEO : prCodeMap.values()) {
			dataChanged = true;
			planningParameterDAO.deleteCorrectionPlanningParameterPrCode(correctionPlanningParameterPrCodeEO);
		}
		return dataChanged;
	}

	private boolean updateCustomerCategories(
			BCcCorrectionPlanningParameterEO aCorrectionPlanningParameterEO,
			List<BCcDataId> aCustomerCategoryList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiPlanningParameterDAO planningParameterDAO = daoManager.getPlanningParameterDAO();

		Map<BCcDataId, BCcCorrectionPlanningParameterCustomerCategoryEO> customerCategoryMap = aCorrectionPlanningParameterEO.getCorrectionPlanningParameterCustomerCategoryCollection().stream()
				.collect(Collectors.toMap(e -> e.getCustomerCategory().getCustomerCategoryId(), Function.identity()));

		boolean dataChanged = false;
		if (aCustomerCategoryList != null) {
			for (BCcDataId customerCategoryId : aCustomerCategoryList) {
				if (customerCategoryMap.remove(customerCategoryId) != null) {
					continue;
				}
				dataChanged = true;

				BCcCustomerCategoryEO customerCategoryEO = customerDAO.getCustomerCategory(customerCategoryId, LockMode.NONE);

				BCcCorrectionPlanningParameterCustomerCategoryEO correctionPlanningParameterCustomerCategoryEO = new BCcCorrectionPlanningParameterCustomerCategoryEO();
				correctionPlanningParameterCustomerCategoryEO.setCustomerCategory(customerCategoryEO);
				correctionPlanningParameterCustomerCategoryEO.setCorrectionPlanningParameter(aCorrectionPlanningParameterEO);

				planningParameterDAO.insertCorrectionPlanningParameterCustomerCategory(correctionPlanningParameterCustomerCategoryEO);
			}
		}

		for (BCcCorrectionPlanningParameterCustomerCategoryEO correctionPlanningParameterCustomerCategoryEO : customerCategoryMap.values()) {
			dataChanged = true;
			planningParameterDAO.deleteCorrectionPlanningParameterCustomerCategory(correctionPlanningParameterCustomerCategoryEO);
		}
		return dataChanged;
	}

	private boolean updateCarModelCondition(
			BCcCorrectionPlanningParameterEO aCorrectionPlanningParameterEO,
			List<Pair<String, String>> aIncludedCarModelPatternList,
			List<Pair<String, String>> aExcludedCarModelPatternList) {

		boolean dataChanged = updateCarModelPatternList(
				aCorrectionPlanningParameterEO,
				true,
				aIncludedCarModelPatternList,
				false);

		dataChanged = updateCarModelPatternList(
				aCorrectionPlanningParameterEO,
				false,
				aExcludedCarModelPatternList,
				dataChanged);
		return dataChanged;
	}

	private boolean updateCarModelPatternList(
			BCcCorrectionPlanningParameterEO aCorrectionPlanningParameterEO,
			boolean aIsIncluded,
			List<Pair<String, String>> aCarModelPatternList,
			boolean aDataChanged) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningParameterDAO planningParameterDAO = daoManager.getPlanningParameterDAO();

		Map<Pair<String, String>, BCcCorrectionPlanningParameterCarModelEO> carModelMap = aCorrectionPlanningParameterEO.getCorrectionPlanningParameterCarModelCollection().stream()
				.filter(carModel -> carModel.isIncluded() == aIsIncluded)
				.collect(Collectors.toMap(
						carModel -> Pair.of(carModel.getCarModelCode(), carModel.getCarModelExtensionCode()),
						carModel -> carModel));

		boolean dataChanged = aDataChanged;
		if (aCarModelPatternList != null) {
			for (Pair<String, String> carModelPattern : aCarModelPatternList) {
				if (carModelMap.remove(carModelPattern) != null) {
					continue;
				}
				dataChanged = true;

				String carModelCode = carModelPattern.getLeft();
				String carModelExtensionCode = carModelPattern.getRight();

				BCcCorrectionPlanningParameterCarModelEO correctionPlanningParameterCarModelEO = new BCcCorrectionPlanningParameterCarModelEO();
				correctionPlanningParameterCarModelEO.setCorrectionPlanningParameter(aCorrectionPlanningParameterEO);
				correctionPlanningParameterCarModelEO.setIncluded(aIsIncluded);
				correctionPlanningParameterCarModelEO.setCarModelCode(carModelCode);
				correctionPlanningParameterCarModelEO.setCarModelExtensionCode(carModelExtensionCode);

				planningParameterDAO.insertCorrectionPlanningParameterCarModel(correctionPlanningParameterCarModelEO);
			}
		}

		for (BCcCorrectionPlanningParameterCarModelEO correctionPlanningParameterCarModelEO : carModelMap.values()) {
			dataChanged = true;
			planningParameterDAO.deleteCorrectionPlanningParameterCarModel(correctionPlanningParameterCarModelEO);
		}
		return dataChanged;
	}

	private void insertCorrectionPlanningParameterHistory(
			BCiSessionUser aSessionUser,
			BCcCorrectionPlanningParameterEO aCorrectionPlanningParameterEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiPlanningParameterDAO planningParameterDAO = daoManager.getPlanningParameterDAO();

		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCcCorrectionPlanningParameterHistoryEO correctionPlanningParameterHistoryEO = new BCcCorrectionPlanningParameterHistoryEO();
		correctionPlanningParameterHistoryEO.setCorrectionPlanningParameter(aCorrectionPlanningParameterEO);
		correctionPlanningParameterHistoryEO.setPlanningParameterType(aCorrectionPlanningParameterEO.getPlanningParameterType());
		correctionPlanningParameterHistoryEO.setPlanningParameterDiscriminator(aCorrectionPlanningParameterEO.getPlanningParameterDiscriminator());
		correctionPlanningParameterHistoryEO.setValidSince(aCorrectionPlanningParameterEO.getValidSince());
		correctionPlanningParameterHistoryEO.setValidUntil(aCorrectionPlanningParameterEO.getValidUntil());
		correctionPlanningParameterHistoryEO.setCorrectionInDays(aCorrectionPlanningParameterEO.getCorrectionInDays());
		correctionPlanningParameterHistoryEO.setDescription(aCorrectionPlanningParameterEO.getDescription());
		correctionPlanningParameterHistoryEO.setActive(aCorrectionPlanningParameterEO.isActive());
		correctionPlanningParameterHistoryEO.setChangedBy(userEO);
		correctionPlanningParameterHistoryEO.setChangedAt(currentDate);

		planningParameterDAO.insertCorrectionPlanningParameterHistory(correctionPlanningParameterHistoryEO);

		aCorrectionPlanningParameterEO.getCorrectionPlanningParameterNadinActionCollection().forEach(e -> {

			BCcCorrectionPlanningParameterNadinActionHistoryEO correctionPlanningParameterNadinActionHistoryEO = new BCcCorrectionPlanningParameterNadinActionHistoryEO();
			correctionPlanningParameterNadinActionHistoryEO.setCorrectionPlanningParameterHistory(correctionPlanningParameterHistoryEO);
			correctionPlanningParameterNadinActionHistoryEO.setExternalNadinActionDefinition(e.getExternalNadinActionDefinition());

			planningParameterDAO.insertCorrectionPlanningParameterNadinActionHistory(correctionPlanningParameterNadinActionHistoryEO);
		});

		aCorrectionPlanningParameterEO.getCorrectionPlanningParameterPrCodeCollection().forEach(e -> {

			BCcCorrectionPlanningParameterPrCodeHistoryEO correctionPlanningParameterPrCodeHistoryEO = new BCcCorrectionPlanningParameterPrCodeHistoryEO();
			correctionPlanningParameterPrCodeHistoryEO.setCorrectionPlanningParameterHistory(correctionPlanningParameterHistoryEO);
			correctionPlanningParameterPrCodeHistoryEO.setPrCode(e.getPrCode());

			planningParameterDAO.insertCorrectionPlanningParameterPrCodeHistory(correctionPlanningParameterPrCodeHistoryEO);
		});

		aCorrectionPlanningParameterEO.getCorrectionPlanningParameterCustomerCategoryCollection().forEach(e -> {

			BCcCorrectionPlanningParameterCustomerCategoryHistoryEO correctionPlanningParameterCustomerCategoryHistoryEO = new BCcCorrectionPlanningParameterCustomerCategoryHistoryEO();
			correctionPlanningParameterCustomerCategoryHistoryEO.setCorrectionPlanningParameterHistory(correctionPlanningParameterHistoryEO);
			correctionPlanningParameterCustomerCategoryHistoryEO.setCustomerCategory(e.getCustomerCategory());

			planningParameterDAO.insertCorrectionPlanningParameterCustomerCategoryHistory(correctionPlanningParameterCustomerCategoryHistoryEO);
		});

		aCorrectionPlanningParameterEO.getCorrectionPlanningParameterCarModelCollection().forEach(e -> {

			BCcCorrectionPlanningParameterCarModelHistoryEO correctionPlanningParameterCarModelHistoryEO = new BCcCorrectionPlanningParameterCarModelHistoryEO();
			correctionPlanningParameterCarModelHistoryEO.setCorrectionPlanningParameterHistory(correctionPlanningParameterHistoryEO);
			correctionPlanningParameterCarModelHistoryEO.setIncluded(e.isIncluded());
			correctionPlanningParameterCarModelHistoryEO.setCarModelCode(e.getCarModelCode());
			correctionPlanningParameterCarModelHistoryEO.setCarModelExtensionCode(e.getCarModelExtensionCode());

			planningParameterDAO.insertCorrectionPlanningParameterCarModelHistory(correctionPlanningParameterCarModelHistoryEO);
		});

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_CORRECTION_PLANNING_PARAMETER, paramName = CORRECTION_PLANNING_PARAMETER_ID_PARAM_NAME)
	public BCiPlanningParameterOperationResultOTO deleteCorrectionPlanningParameter(
			BCcDataId aCorrectionPlanningParameterId,
			Long aChangeTimestamp) {

		BCiPlanningParameterDAO planningParameterDAO = getDaoManager().getPlanningParameterDAO();

		BCcCorrectionPlanningParameterEO correctionPlanningParameterEO = planningParameterDAO.getCorrectionPlanningParameter(
				aCorrectionPlanningParameterId,
				LockMode.PESSIMISTIC_WRITE);
		boolean active = correctionPlanningParameterEO.isActive();

		correctionPlanningParameterEO.setChangeTimestamp(aChangeTimestamp);

		planningParameterDAO.deleteCorrectionPlanningParameter(correctionPlanningParameterEO);

		BCiPlanningParameterOperationResultOTO planningParameterOperationResultOTO = planningParameterTOHelper.fillPlanningParameterOperationResultOTO(
				new BCcgdPlanningParameterOperationResultOTO(),
				true,
				null,
				active,
				null);
		return planningParameterOperationResultOTO;
	}

	private void validateCustomerCategorySelection(List<BCcDataId> aCustomerCategoryIdList, Set<BCcDataId> aOriginalCustomerCategoryIdSet) {
		if (aCustomerCategoryIdList == null || aCustomerCategoryIdList.isEmpty()) {
			return;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerCategoryStructureEO customerCategoryStructureEO = customerDAO.getActiveCustomerCategoryStructure();

		customerCategoryTOResolver.validateCustomerCategorySelection(
				aCustomerCategoryIdList,
				customerCategoryStructureEO.getCustomerCategoryStructureId(),
				false,
				true,
				aOriginalCustomerCategoryIdSet);
	}

	private List<BCiFieldDescriptorOTO> resolveCorrectionPlanningParameterFieldDescriptorList(
			BCiCorrectionPlanningParameterFieldSecurityCondition aCorrectionPlanningParameterFieldSecurityCondition) {

		List<String> mandatoryFieldNameList = resolveCorrectionPlanningParameterFieldNameList(
				aCorrectionPlanningParameterFieldSecurityCondition.getMandatoryFieldList(),
				true);
		List<String> recommendedFieldNameList = resolveCorrectionPlanningParameterFieldNameList(
				aCorrectionPlanningParameterFieldSecurityCondition.getRecommendedFieldList(),
				true);
		List<String> optionalFieldNameList = resolveCorrectionPlanningParameterFieldNameList(
				aCorrectionPlanningParameterFieldSecurityCondition.getOptionalFieldList(),
				true);

		List<BCiFieldDescriptorOTO> fieldDescriptorList = planningParameterTOHelper.createFieldDescriptorList(
				mandatoryFieldNameList,
				recommendedFieldNameList,
				optionalFieldNameList);

		return fieldDescriptorList;
	}

	private List<String> resolveCorrectionPlanningParameterFieldNameList(
			List<BCnCorrectionPlanningParameterField> aCorrectionPlanningParameterFields,
			boolean aOutputFields) {

		List<String> fieldNameList = new ArrayList<>();
		for (BCnCorrectionPlanningParameterField customerField : aCorrectionPlanningParameterFields) {
			String fieldName;

			if (BCnCorrectionPlanningParameterField.VALID_SINCE.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_DETAIL_OTO.VALID_SINCE
						: BCcgFacadeTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_ITO.VALID_SINCE;
			}
			else if (BCnCorrectionPlanningParameterField.VALID_UNTIL.equals(customerField)) {
				fieldName = aOutputFields ? BCcgFacadeTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_DETAIL_OTO.VALID_UNTIL
						: BCcgFacadeTOMetadata.ADMIN_PLANNING_CORRECTION_PLANNING_PARAMETER_ITO.VALID_UNTIL;
			}
			else {
				continue;
			}

			fieldNameList.add(fieldName);
		}

		return fieldNameList;
	}

	/* Common methods */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public String getUpdatePlanningParameterDependentDataAsyncProcess(
			BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType,
			BCcDataId aPlanningParameterId) {

		BCiSessionUser sessionUser = getSessionUser();
		final BCiPlanningParameterResolver planningParameterResolver = getApplicationContext().getBean(
				BCiPlanningParameterResolver.class);
		String pId = getAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> planningParameterTOResolver.updateChangedPlanningParameterDependentData(
						sessionUser,
						aPlanningParameterDefinitionType,
						aPlanningParameterId,
						processTask,
						planningParameterResolver));

		return pId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public Long getAffectedCarCount(BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType, BCcDataId aPlanningParameterId) {

		Long carCount = planningParameterTOResolver.resolveAffectedCarCount(aPlanningParameterDefinitionType, aPlanningParameterId);
		return carCount;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_PLANNING_PARAMETERS_STATISTICS)
	public BCiPlanningParametersStatisticsOTO getPlanningParametersStatistics() {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningParameterDAO planningParameterDAO = daoManager.getPlanningParameterDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcTransportPlanningParameterEO defaultTransportPlanningParameterEO = planningParameterDAO.getDefaultTransportPlanningParameter();
		Long defaultTransportPlanningParameterCount = carDAO.getCarCount(
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				defaultTransportPlanningParameterEO.getTransportPlanningParameterId(),
				null,
				null,
				null);

		BCcStockPlanningParameterEO defaultStockPlanningParameterEO = planningParameterDAO.getDefaultStockPlanningParameter();
		Long defaultStockPlanningParameterCount = carDAO.getCarCount(
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				defaultStockPlanningParameterEO.getStockPlanningParameterId(),
				null,
				null);

		BCiPlanningParametersStatisticsOTO planningParametersStatisticsOTO = planningParameterTOHelper.fillPlanningParametersStatistics(
				new BCcgdPlanningParametersStatisticsOTO(),
				defaultTransportPlanningParameterEO,
				defaultTransportPlanningParameterCount,
				defaultStockPlanningParameterEO,
				defaultStockPlanningParameterCount);

		return planningParametersStatisticsOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableCarModelList(
			BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType,
			BCcDataId aPlanningParameterId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCiGeneralCarBrandSecurityCondition planningParameterSecurityCondition = adminSecurityResolver.resolvePlanningParameterSecurityCondition(
				sessionUser,
				true);

		List<BCcCarModelEO> carModelList = carDAO.getCarModelList(planningParameterSecurityCondition.getCarBrandCondition(), null);

		List<BCiKeyValueOTO<BCcDataId, String>> resultList = carModelList.stream()
				.map(e -> planningParameterTOHelper.fillCarModelKeyValueOTO(new BCcgdKeyValueOTO<>(), e))
				.collect(Collectors.toList());

		return resultList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiCustomerCategorySelectableTreeItemOTO> getAvailableCustomerCategoryList(
			BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType,
			BCcDataId aPlanningParameterId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningParameterDAO planningParameterDAO = daoManager.getPlanningParameterDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		Set<BCcDataId> customerCategoryIdSet = null;
		if (aPlanningParameterId != null) {
			if (BCnPlanningParameterDefinitionType.STOCK.equals(aPlanningParameterDefinitionType)) {
				BCcStockPlanningParameterEO stockPlanningParameterEO = planningParameterDAO.getStockPlanningParameter(
						aPlanningParameterId,
						LockMode.NONE);
				customerCategoryIdSet = stockPlanningParameterEO.getStockPlanningParameterCustomerCategoryCollection().stream()
						.map(e -> e.getCustomerCategory().getCustomerCategoryId())
						.collect(Collectors.toSet());
			}
			else if (BCnPlanningParameterDefinitionType.CORRECTION.equals(aPlanningParameterDefinitionType)) {
				BCcCorrectionPlanningParameterEO correctionPlanningParameterEO = planningParameterDAO.getCorrectionPlanningParameter(
						aPlanningParameterId,
						LockMode.NONE);

				customerCategoryIdSet = correctionPlanningParameterEO.getCorrectionPlanningParameterCustomerCategoryCollection().stream()
						.map(e -> e.getCustomerCategory().getCustomerCategoryId())
						.collect(Collectors.toSet());
			}
		}

		BCcCustomerCategoryStructureEO customerCategoryStructure = customerDAO.getActiveCustomerCategoryStructure();
		List<BCiCustomerCategorySelectableTreeItemOTO> customerCategoryTree = customerCategoryTOResolver.getAvailableCustomerCategoryTree(
				customerCategoryStructure,
				null,
				false,
				true,
				true,
				customerCategoryIdSet);

		return customerCategoryTree;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableTransshipPointList() {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		List<BCcTransshipPointEO> transshipPointList = systemDAO.getTransshipPointList();

		List<BCiKeyValueOTO<BCcDataId, String>> resultList = transshipPointList.stream()
				.map(e -> planningParameterTOHelper.fillTransshipPointKeyValueOTO(new BCcgdKeyValueOTO<>(), e))
				.collect(Collectors.toList());

		return resultList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiNadinActionKeyValueOTO> getAvailableNadinActionList(BCcDataId aCorrectionPlanningParameterId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiPlanningParameterDAO planningParameterDAO = daoManager.getPlanningParameterDAO();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		Collection<BCcCorrectionPlanningParameterNadinActionEO> correctionPlanningParameterNadinActionCollection = Collections.emptyList();
		if (aCorrectionPlanningParameterId != null) {
			BCcCorrectionPlanningParameterEO correctionPlanningParameterEO = planningParameterDAO.getCorrectionPlanningParameter(
					aCorrectionPlanningParameterId,
					LockMode.NONE);
			correctionPlanningParameterNadinActionCollection = correctionPlanningParameterEO.getCorrectionPlanningParameterNadinActionCollection();
		}

		Integer currentYear = BCsDateTimeUtils.createYearOfDate(
				BCsDateTimeUtils.createCurrentDate(),
				sessionUser.getCurrentTimeZone(),
				sessionUser.getCurrentLocale());

		List<String> externalVkfNadinCodeList = carDAO.getExternalVkfNadinCodeList(
				null,
				null,
				null,
				null,
				null,
				null,
				false,
				currentYear - 1,
				null);
		List<BCcExternalNadinActionDefinitionEO> externalNadinActionDefinitionList = promoteActionDAO.getExternalNadinActionDefinitionList(
				null, null);

		List<BCiNadinActionKeyValueOTO> keyValueList = Stream.of(
						correctionPlanningParameterNadinActionCollection.stream().map(
								BCcCorrectionPlanningParameterNadinActionEO::getExternalNadinActionDefinition).map(
								e -> planningParameterTOHelper.fillNadinActionKeyValueOTO(
										new BCcgdNadinActionKeyValueOTO(),
										e)),
						externalNadinActionDefinitionList.stream()
								.map(e -> planningParameterTOHelper.fillNadinActionKeyValueOTO(
										new BCcgdNadinActionKeyValueOTO(),
										e)),
						externalVkfNadinCodeList.stream()
								.map(e -> planningParameterTOHelper.fillNadinActionKeyValueOTO(
										new BCcgdNadinActionKeyValueOTO(),
										new BCcDataId(e),
										e))).flatMap(e -> e)
				.distinct()
				.sorted(Comparator.comparing(BCiKeyValueOTO::getText))
				.collect(Collectors.toList());

		return keyValueList;

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<String> getAvailablePrCodeList(BCcDataId aCorrectionPlanningParameterId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		List<String> prCodeList = carDAO.getPrCodeList();
		return prCodeList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<String> getAvailableFilterCustomerCategoryCodeList() {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		List<String> customerCategoryNameList = customerDAO.getCustomerCategoryNameList();

		return customerCategoryNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<String> getAvailableFilterCarModelCodeList() {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCiGeneralCarBrandSecurityCondition planningParameterSecurityCondition = adminSecurityResolver.resolvePlanningParameterSecurityCondition(
				sessionUser,
				false);

		List<BCcCarModelEO> carModelList = carDAO.getCarModelList(planningParameterSecurityCondition.getCarBrandCondition(), null);
		List<String> carModelCodeList = carModelList.stream()
				.map(e -> BCsCommonUtils.resolveCarModelCode(e.getCarBrand(), e.getCarModelCode()))
				.sorted()
				.distinct()
				.collect(Collectors.toList());

		return carModelCodeList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<String> getAvailableFilterTransshipPointNameList() {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		List<BCcTransshipPointEO> transshipPointList = systemDAO.getTransshipPointList();

		List<String> resultList = transshipPointList.stream()
				.map(BCcTransshipPointEO::getTransshipPointName)
				.sorted()
				.collect(Collectors.toList());

		return resultList;
	}

	private Date normalizeValidSince(BCiSessionUser aSessionUser, Date aValidSince) {
		return normalizeValidSince(aSessionUser, aValidSince, false);

	}

	private Date normalizeValidUntil(BCiSessionUser aSessionUser, Date aValidUntil) {
		return normalizeValidUntil(aSessionUser, aValidUntil, false);
	}
}
