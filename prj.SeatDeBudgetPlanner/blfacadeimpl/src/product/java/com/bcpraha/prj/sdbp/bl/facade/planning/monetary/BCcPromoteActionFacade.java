package com.bcpraha.prj.sdbp.bl.facade.planning.monetary;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.collections4.CollectionUtils;
import org.hibernate.LockMode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContextAware;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdFieldDescriptorOTO;
import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiFieldDescriptorOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.export.BCiExportDataCommand;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.car.BCiCarBrandCondition;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.common.BCnTrafficLight;
import com.bcpraha.prj.sdbp.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnPromoteActionAvailableTocTextBlockGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnPromoteActionGridViewType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnPromoteActionVersionGridViewType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningSheetState;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionApprovalState;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionBudgetStrategyType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSalesType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionDocumentType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionState;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionVersionState;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.extsys.BCnExternalActionType;
import com.bcpraha.prj.sdbp.bl.common.system.BCnMandant;
import com.bcpraha.prj.sdbp.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCiPromoteActionItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCiPromoteActionVersionItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCiTocTextBlockItemOTO;
import com.bcpraha.prj.sdbp.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.sdbp.bl.core.car.BCiCarModelSetResolver;
import com.bcpraha.prj.sdbp.bl.core.customer.BCiCustomerCategoryCoreService;
import com.bcpraha.prj.sdbp.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdbp.bl.core.planning.monetary.action.BCiPromoteActionCoreService;
import com.bcpraha.prj.sdbp.bl.core.planning.monetary.action.BCiPromoteActionParameterResolver;
import com.bcpraha.prj.sdbp.bl.core.planning.monetary.action.BCiPromoteActionPlannedData;
import com.bcpraha.prj.sdbp.bl.core.planning.monetary.action.BCiPromoteActionSecurityCondition;
import com.bcpraha.prj.sdbp.bl.core.planning.monetary.action.BCiPromoteActionSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.planning.monetary.action.extsys.BCiExternalActionSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.bl.core.system.BCnTransactionContext;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdbp.bl.facade.customer.BCiCustomerCategoryTOResolver;
import com.bcpraha.prj.sdbp.bl.facade.planning.BCiPlanningTOResolver;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.BCcPromoteActionTOHelper;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.BCiPromoteActionTOResolver;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.report.BCiPromoteActionBudgetPlanTemplateReportService;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.report.BCiPromoteActionTocDocumentReportService;
import com.bcpraha.prj.sdbp.bl.facade.planning.volume.common.BCiVolumePlanningSheetTOResolver;
import com.bcpraha.prj.sdbp.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdAvailableCarModelItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdAvailableCustomerCategoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdAvailableVolumeBasisVersionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdChangedPromoteActionDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdExternalActionKeyValueOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdNewPromoteActionVersionBaseDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdPromoteActionBaseDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdPromoteActionBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdPromoteActionConditionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdPromoteActionDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdPromoteActionDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdPromoteActionTypeGroupItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdPromoteActionTypeItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdPromoteActionVersionBaseDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdPromoteActionVersionBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdPromoteActionVersionInfoItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdPromoteActionVersionModificationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdPromoteActionVersionOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCcgdPublishedPromoteActionOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiAvailableCarModelItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiAvailableCustomerCategoryItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiAvailableVolumeBasisVersionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiChangedPromoteActionDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiChangedPromoteActionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiChangedPromoteActionVersionDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiChangedPromoteActionVersionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiCopiedPromoteActionVersionDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiExternalActionKeyValueOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiNewPromoteActionDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiNewPromoteActionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiNewPromoteActionVersionBaseDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiNewPromoteActionVersionDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiNewPromoteActionVersionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionBaseDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionCommonConditionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionConditionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionConditionOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionExternalActionConditionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionExternalActionConditionItemITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionTypeGroupItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionTypeItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionVersionBaseDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionVersionBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionVersionITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionVersionInfoItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionVersionModificationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPromoteActionVersionOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPublishedPromoteActionFilterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCiPublishedPromoteActionOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdNewPromoteActionVersionBaseDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdPromoteActionBaseDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.BCigdPromoteActionVersionInfoItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCcgdPromoteActionApprovalItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCcgdPromoteActionPlanDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCcgdPromoteActionPlanModificationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionApprovalItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionApprovalStateModificationDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionPlanDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionPlanDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan.BCiPromoteActionPlanModificationResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.toc.BCcgdPromoteActionAvailableTocTextBlockBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.toc.BCcgdPromoteActionTocDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.toc.BCcgdPromoteActionTocTextBlockItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.toc.BCiChangedPromoteActionTocDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.toc.BCiPromoteActionAvailableTocTextBlockBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.toc.BCiPromoteActionTocDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.toc.BCiPromoteActionTocTextBlockItemOTO;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.budget.BCiBudgetDAO;
import com.bcpraha.prj.sdbp.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.sdbp.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.sdbp.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.BCiPlanningDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.monetary.BCiPromoteActionDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.monetary.BCiTocTextBlockDAO;
import com.bcpraha.prj.sdbp.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.sdbp.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcExternalNadinActionDefinitionEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcEffectiveCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningYearEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionCustomerCategoryApprovalUserRoleEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionExternalActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionParameterApprovalUserRoleEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionParameterEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionSectionApprovalEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionSectionDocumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionSectionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionTocTextBlockEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionTypeEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionTypeGroupEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcTocTextBlockEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcTocTextBlockTransactionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCiPromoteActionConditionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetDwhTransmissionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserRoleDefinitionEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPromoteActionFacade}
 * </p>
 * <p>
 * Description: Promote Action Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 19.07.2019 15:39
 */
@Service
public class BCcPromoteActionFacade extends BCcCommonFacade implements BCiPromoteActionFacade, ApplicationContextAware {

	private static final String PROMOTE_ACTION_ID_PARAM_NAME = "aPromoteActionId";

	private static final String PROMOTE_ACTION_VERSION_ID_PARAM_NAME = "aPromoteActionVersionId";

	private static final List<BCnDataSourceType> SUPPORTED_DATA_SOURCE_TYPES = List.of(
			BCnDataSourceType.DELIVERY_TO_CUSTOMER,
			BCnDataSourceType.DESY_ORDERS,
			BCnDataSourceType.WHOLESALE);

	private static final Integer SEAT_CUPRA_CAR_BRAND_UNSUPPORTED_SINCE = 2021;

	private final Logger log = LoggerFactory.getLogger(this.getClass());

	@Autowired
	private BCcPromoteActionTOHelper promoteActionTOHelper;

	@Autowired
	private BCiPromoteActionSecurityResolver promoteActionSecurityResolver;

	@Autowired
	private BCiExternalActionSecurityResolver externalSystemSecurityResolver;

	@Autowired
	private BCiPromoteActionBudgetPlanTemplateReportService promoteActionBudgetPlanTemplateReportService;

	@Autowired
	private BCiPromoteActionTocDocumentReportService promoteActionTocDocumentReportService;

	@Autowired
	private BCiPromoteActionCoreService promoteActionCoreService;

	@Autowired
	private BCiPromoteActionTOResolver promoteActionTOResolver;

	@Autowired
	private BCiVolumePlanningSheetTOResolver volumePlanningSheetTOResolver;

	@Autowired
	private BCiCustomerCategoryCoreService customerCategoryCoreService;

	@Autowired
	private BCiCustomerCategoryTOResolver customerCategoryTOResolver;

	@Autowired
	private BCiPlanningTOResolver planningTOResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.VIEW_PROMOTE_ACTION_LIST)
	public BCiPromoteActionBrowseViewOTO getPromoteActionBrowseView(
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiPromoteActionDAO carDAO = getDaoManager().getPromoteActionDAO();

		BCiPromoteActionSecurityCondition promoteActionSecurityCondition = promoteActionSecurityResolver.resolvePromoteActionSecurityCondition(
				sessionUser,
				false);

		List<BCiPromoteActionItemOTO> promoteActionItemList = carDAO.getPromoteActionItemList(
				promoteActionSecurityCondition.getPromoteActionTypeIds(),
				null,
				null,
				null,
				null,
				null,
				null,
				aDataFilter);

		Long promoteActionItemCount = carDAO.getPromoteActionItemCount(
				promoteActionSecurityCondition.getPromoteActionTypeIds(),
				null,
				null,
				null,
				null,
				null,
				null,
				aDataFilter);

		BCnPermissionLevel promoteActionExportListPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionListExportPermissionLevel(
				sessionUser);
		BCnPermissionLevel promoteActionCreationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionCreationPermissionLevel(
				sessionUser,
				null);

		BCiPromoteActionBrowseViewOTO carModelBrowseViewOTO = promoteActionTOHelper.fillPromoteActionBrowseViewOTO(
				new BCcgdPromoteActionBrowseViewOTO(),
				promoteActionItemList,
				promoteActionItemCount,
				promoteActionCreationPermissionLevel,
				promoteActionCreationPermissionLevel,
				promoteActionExportListPermissionLevel);

		return carModelBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.VIEW_PROMOTE_ACTION_LIST)
	public BCiGridConfigurationOTO modifyPromoteActionGridConfiguration(
			BCnPromoteActionGridViewType aViewType,
			Date aPublishedSince,
			Date aPublishedUntil,
			BCiGridConfigurationOTO aGridConfiguration) {

		modifyPromoteActionFilter(aGridConfiguration.getSimpleCriteria(), aViewType, aPublishedSince, aPublishedUntil);

		Set<String> excludedFieldNameSet = new HashSet<>();
		excludedFieldNameSet.add(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.PLANNED_BUDGET);
		excludedFieldNameSet.add(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.ACTUAL_BUDGET);
		excludedFieldNameSet.add(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.PLANNED_AMOUNT);
		excludedFieldNameSet.add(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.ACTUAL_AMOUNT);

		modifyGridConfiguration(aGridConfiguration, null, excludedFieldNameSet, null);

		return aGridConfiguration;
	}

	private void modifyPromoteActionFilter(
			BCiAbstractFilterNode aGridFilter,
			BCnPromoteActionGridViewType aGridViewType,
			Date aPublishedSince,
			Date aPublishedUntil) {

		BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridFilter;

		BCnTrafficLight amountTrafficLight;
		Boolean overdraftAmount;
		BCnTrafficLight volumeTrafficLight;
		Boolean overdraftVolume;

		switch (aGridViewType) {
		case OVERDRAFT_AMOUNT_YELLOW_WARNING:
			amountTrafficLight = BCnTrafficLight.YELLOW;
			overdraftAmount = true;
			volumeTrafficLight = null;
			overdraftVolume = null;
			break;
		case OVERDRAFT_AMOUNT_RED_WARNING:
			amountTrafficLight = BCnTrafficLight.RED;
			overdraftAmount = true;
			volumeTrafficLight = null;
			overdraftVolume = null;
			break;
		case UNDERDRAFT_AMOUNT_YELLOW_WARNING:
			amountTrafficLight = BCnTrafficLight.YELLOW;
			overdraftAmount = false;
			volumeTrafficLight = null;
			overdraftVolume = null;
			break;
		case UNDERDRAFT_AMOUNT_RED_WARNING:
			amountTrafficLight = BCnTrafficLight.RED;
			overdraftAmount = false;
			volumeTrafficLight = null;
			overdraftVolume = null;
			break;
		case OVERDRAFT_VOLUME_YELLOW_WARNING:
			amountTrafficLight = null;
			overdraftAmount = null;
			volumeTrafficLight = BCnTrafficLight.YELLOW;
			overdraftVolume = true;
			break;
		case OVERDRAFT_VOLUME_RED_WARNING:
			amountTrafficLight = null;
			overdraftAmount = null;
			volumeTrafficLight = BCnTrafficLight.RED;
			overdraftVolume = true;
			break;
		case UNDERDRAFT_VOLUME_YELLOW_WARNING:
			amountTrafficLight = null;
			overdraftAmount = null;
			volumeTrafficLight = BCnTrafficLight.YELLOW;
			overdraftVolume = false;
			break;
		case UNDERDRAFT_VOLUME_RED_WARNING:
			amountTrafficLight = null;
			overdraftAmount = null;
			volumeTrafficLight = BCnTrafficLight.RED;
			overdraftVolume = false;
			break;
		default:
			amountTrafficLight = null;
			overdraftAmount = null;
			volumeTrafficLight = null;
			overdraftVolume = null;
		}

		if (amountTrafficLight != null) {
			logicalNode.getChildList().add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.FORECAST_WITH_PROGNOSIS_AMOUNT_TRAFFIC_LIGHT,
					BCnComparisonOperator.EQUALS,
					amountTrafficLight));
		}
		if (overdraftAmount != null) {
			logicalNode.getChildList().add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.FORECAST_WITH_PROGNOSIS_DELTA_ACTUAL_AMOUNT,
					overdraftAmount ? BCnComparisonOperator.GREATER_THAN_OR_EQUALS : BCnComparisonOperator.LESS_THAN,
					BigDecimal.ZERO));
		}
		if (volumeTrafficLight != null) {
			logicalNode.getChildList().add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.FORECAST_WITH_PROGNOSIS_CAR_TRAFFIC_LIGHT,
					BCnComparisonOperator.EQUALS,
					volumeTrafficLight));
		}
		if (overdraftVolume != null) {
			logicalNode.getChildList().add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.FORECAST_WITH_PROGNOSIS_CAR_EXPLOITATION,
					overdraftVolume ? BCnComparisonOperator.GREATER_THAN_OR_EQUALS : BCnComparisonOperator.LESS_THAN,
					BigDecimal.valueOf(100)));
		}
		if (amountTrafficLight != null || volumeTrafficLight != null) {

			Integer currentYear = BCsDateTimeUtils.createYearOfDate(
					BCsDateTimeUtils.createCurrentDate(),
					BCsLocaleContextHolder.getTimeZone(),
					BCsLocaleContextHolder.getLocale());

			logicalNode.getChildList().add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.YEAR,
					BCnComparisonOperator.EQUALS,
					currentYear));
		}

		if (BCnPromoteActionGridViewType.PUBLISHED.equals(aGridViewType)) {

			logicalNode.getChildList().add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.PROMOTE_ACTION_VERSION_STATE,
					BCnComparisonOperator.EQUALS,
					BCnPromoteActionVersionState.PUBLISHED));

			Date publishedSince = aPublishedSince == null ? null : BCsCommonUtils.normalizeValidSince(aPublishedSince);
			Date publishedUntil = aPublishedUntil == null ? null : BCsCommonUtils.normalizeValidUntil(aPublishedUntil);

			addBetweenCondition(
					logicalNode,
					BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITEM_OTO.PUBLISHED_AT,
					publishedSince,
					publishedUntil);
		}
	}

	private <T> void addBetweenCondition(BCcFilterLogicalNode aLogicalNode, String aFieldName, T aFromValue, T aToValue) {

		if (aFromValue != null && aToValue != null) {
			aLogicalNode.getChildList().add(BCsFilterUtils.createBetweenCondition(aFieldName, aFromValue, aToValue));
		}
		else if (aFromValue != null) {
			aLogicalNode.getChildList().add(
					BCsFilterUtils.createCondition(aFieldName, BCnComparisonOperator.GREATER_THAN_OR_EQUALS, aFromValue));
		}
		else if (aToValue != null) {
			aLogicalNode.getChildList().add(
					BCsFilterUtils.createCondition(aFieldName, BCnComparisonOperator.LESS_THAN_OR_EQUALS, aToValue));
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.EXPORT_PROMOTE_ACTION_LIST)
	public String getPromoteActionBrowseExportAsyncProcess(
			BCcDataId aTransactionId,
			BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createPromoteActionBrowseExport(
				aFilter,
				aProcessTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.EXPORT_PROMOTE_ACTION_LIST)
	public BCcDataId getPromoteActionBrowseExport(
			BCcDataId aTransactionId,
			BCiExportDataFilterITO<?> aFilter) {
		return createPromoteActionBrowseExport(aFilter, null);
	}

	private BCcDataId createPromoteActionBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {
		final BCiSessionUser sessionUser = getSessionUser();
		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();

		BCiPromoteActionSecurityCondition promoteActionSecurityCondition = promoteActionSecurityResolver.resolvePromoteActionSecurityCondition(
				sessionUser,
				false);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				new BCiExportDataCommand<>() {

					@Override
					public List<? extends BCiOutputDataObject> getData(BCiExportDataFilterITO<?> aFilter) {
						return promoteActionDAO.getPromoteActionItemList(
								promoteActionSecurityCondition.getPromoteActionTypeIds(),
								null,
								null,
								null,
								null,
								null,
								null,
								aFilter);
					}

					@Override
					public Long getCount(BCiExportDataFilterITO<?> aFilter) {
						return promoteActionDAO.getPromoteActionItemCount(
								promoteActionSecurityCondition.getPromoteActionTypeIds(),
								null,
								null,
								null,
								null,
								null,
								null,
								aFilter);
					}
				});

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.VIEW_PUBLISHED_PROMOTE_ACTION_OVERVIEW)
	public BCiPublishedPromoteActionOverviewOTO getPublishedPromoteActionOverview(BCiPublishedPromoteActionFilterITO aFilterITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();
		Date publishedSince;
		Date publishedUntil;
		if (aFilterITO == null) {
			Date currentDate = BCsDateTimeUtils.createCurrentDate();
			publishedSince = BCsCommonUtils.normalizeValidSince(currentDate);
			publishedUntil = BCsCommonUtils.normalizeValidUntil(currentDate);
		}
		else {
			publishedSince = BCsCommonUtils.normalizeValidSince(aFilterITO.getPublishedSince());
			publishedUntil = BCsCommonUtils.normalizeValidUntil(aFilterITO.getPublishedUntil());
		}
		Integer promoteActionCount = promoteActionDAO.getPromoteActionCount(
				List.of(BCnPromoteActionVersionState.PUBLISHED),
				BCcDateRange.of(publishedSince, publishedUntil));

		BCnPermissionLevel viewPromoteActionListPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionListViewingPermissionLevel(
				sessionUser);

		BCiPublishedPromoteActionOverviewOTO publishedPromoteActionOverviewOTO = promoteActionTOHelper.fillPublishedPromoteActionOverviewOTO(
				new BCcgdPublishedPromoteActionOverviewOTO(),
				publishedSince,
				publishedUntil,
				promoteActionCount,
				viewPromoteActionListPermissionLevel);

		return publishedPromoteActionOverviewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.VIEW_PROMOTE_ACTION_VERSION_LIST)
	public BCiPromoteActionVersionBrowseViewOTO getPromoteActionVersionBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiPromoteActionDAO carDAO = getDaoManager().getPromoteActionDAO();

		BCiPromoteActionSecurityCondition promoteActionVersionSecurityCondition = promoteActionSecurityResolver.resolvePromoteActionSecurityCondition(
				sessionUser,
				false);

		List<BCiPromoteActionVersionItemOTO> promoteActionVersionItemList = carDAO.getPromoteActionVersionItemList(
				promoteActionVersionSecurityCondition.getPromoteActionTypeIds(),
				aDataFilter);

		Long promoteActionVersionItemCount = carDAO.getPromoteActionVersionItemCount(
				promoteActionVersionSecurityCondition.getPromoteActionTypeIds(),
				aDataFilter);

		BCnPermissionLevel promoteActionVersionExportListPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionVersionListExportPermissionLevel(
				sessionUser);

		BCiPromoteActionVersionBrowseViewOTO promoteActionVersionBrowseViewOTO = promoteActionTOHelper.fillPromoteActionPlanningVersionBrowseViewOTO(
				new BCcgdPromoteActionVersionBrowseViewOTO(),
				promoteActionVersionItemList,
				promoteActionVersionItemCount,
				promoteActionVersionExportListPermissionLevel);

		return promoteActionVersionBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.VIEW_PROMOTE_ACTION_VERSION_LIST)
	public BCiGridConfigurationOTO modifyPromoteActionVersionGridConfiguration(
			BCnPromoteActionVersionGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		BCiSessionUser sessionUser = getSessionUser();
		BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridConfiguration.getSimpleCriteria();
		List<BCiAbstractFilterNode> childList = logicalNode.getChildList();

		if (BCnPromoteActionVersionGridViewType.DEFAULT.equals(aViewType)) {
			Calendar calendar = BCsCalendarUtils.getCalendarInstance(sessionUser.getCurrentTimeZone(), sessionUser.getCurrentLocale());

			int currentYear = calendar.get(Calendar.YEAR);
			logicalNode.getChildList().add(BCsFilterUtils.createCondition(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.YEAR,
					BCnComparisonOperator.EQUALS, currentYear));

			BCcFilterBinaryCondition<BCnPromoteActionVersionState> versionStateCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.PROMOTE_ACTION_VERSION_STATE,
					BCnComparisonOperator.EQUALS,
					BCnPromoteActionVersionState.DISCARDED);
			versionStateCondition.setNegation(true);

			logicalNode.getChildList().add(versionStateCondition);
		}
		else if (BCnPromoteActionVersionGridViewType.BUDGET_PENDING_APPROVAL.equals(aViewType)) {
			BCnUserRole currentUserRole = sessionUser.getCurrentUserRole();

			childList.add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.BUDGET_APPROVAL_PENDING_BY_USER_ROLES,
					BCnComparisonOperator.EQUALS, currentUserRole));
			childList.add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.BUDGET_SECTION_STATE,
					BCnComparisonOperator.EQUALS, BCnPromoteActionSectionState.READY_FOR_RELEASE));
			childList.add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.PROMOTE_ACTION_VERSION_STATE,
					BCnComparisonOperator.EQUALS, BCnPromoteActionVersionState.NOT_PUBLISHED));
		}
		else if (BCnPromoteActionVersionGridViewType.TOC_PENDING_APPROVAL.equals(aViewType)) {
			BCnUserRole currentUserRole = sessionUser.getCurrentUserRole();

			childList.add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.TOC_APPROVAL_PENDING_BY_USER_ROLES,
					BCnComparisonOperator.EQUALS, currentUserRole));
			childList.add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.TOC_SECTION_STATE,
					BCnComparisonOperator.EQUALS, BCnPromoteActionSectionState.READY_FOR_RELEASE));
			childList.add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.PROMOTE_ACTION_VERSION_STATE,
					BCnComparisonOperator.EQUALS, BCnPromoteActionVersionState.NOT_PUBLISHED));
		}
		else if (BCnPromoteActionVersionGridViewType.TOTAL_BUDGET_PENDING_APPROVAL.equals(aViewType)) {
			/* HPTASK marketa.jarkovska 12.10.2023 10:53 add condition for not empty "BUDGET_APPROVAL_PENDING_BY_USER_ROLES" */
			childList.add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.BUDGET_SECTION_STATE,
					BCnComparisonOperator.EQUALS, BCnPromoteActionSectionState.READY_FOR_RELEASE));
			childList.add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.PROMOTE_ACTION_VERSION_STATE,
					BCnComparisonOperator.EQUALS, BCnPromoteActionVersionState.NOT_PUBLISHED));
		}
		else if (BCnPromoteActionVersionGridViewType.TOTAL_TOC_PENDING_APPROVAL.equals(aViewType)) {
			/* HPTASK marketa.jarkovska 12.10.2023 10:53 add condition for not empty "TOC_APPROVAL_PENDING_BY_USER_ROLES" */
			childList.add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.TOC_SECTION_STATE,
					BCnComparisonOperator.EQUALS, BCnPromoteActionSectionState.READY_FOR_RELEASE));
			childList.add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.PROMOTE_ACTION_VERSION_STATE,
					BCnComparisonOperator.EQUALS, BCnPromoteActionVersionState.NOT_PUBLISHED));
		}
		else {
			throw new IllegalStateException("Unknown BCnPromoteActionVersionGridViewType [" + aViewType + "]!");
		}

		Set<String> hiddenFieldNameSet = new HashSet<>();
		hiddenFieldNameSet.add(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.DATA_SOURCE_TYPE);
		hiddenFieldNameSet.add(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.SALES_TYPE);
		hiddenFieldNameSet.add(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.CAR_MODEL_CODES);
		hiddenFieldNameSet.add(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.CUSTOMER_CATEGORY_CODES);
		hiddenFieldNameSet.add(BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_ITEM_OTO.EXTERNAL_ACTION_NAMES);

		modifyGridConfiguration(aGridConfiguration, null, null, hiddenFieldNameSet);

		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.EXPORT_PROMOTE_ACTION_VERSION_LIST)
	public String getPromoteActionVersionBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createPromoteActionPlanningVersionBrowseExport(
				aFilter,
				aProcessTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.EXPORT_PROMOTE_ACTION_VERSION_LIST)
	public BCcDataId getPromoteActionVersionBrowseExport(BCiExportDataFilterITO<?> aFilter) {
		return createPromoteActionPlanningVersionBrowseExport(aFilter, null);
	}

	private BCcDataId createPromoteActionPlanningVersionBrowseExport(
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {
		final BCiSessionUser sessionUser = getSessionUser();
		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();

		BCiPromoteActionSecurityCondition promoteActionSecurityCondition = promoteActionSecurityResolver.resolvePromoteActionSecurityCondition(
				sessionUser,
				false);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				new BCiExportDataCommand<>() {

					@Override
					public List<? extends BCiOutputDataObject> getData(BCiExportDataFilterITO<?> aFilter) {
						return promoteActionDAO.getPromoteActionVersionItemList(
								promoteActionSecurityCondition.getPromoteActionTypeIds(),
								aFilter);
					}

					@Override
					public Long getCount(BCiExportDataFilterITO<?> aFilter) {
						return promoteActionDAO.getPromoteActionVersionItemCount(
								promoteActionSecurityCondition.getPromoteActionTypeIds(),
								aFilter);
					}
				});

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.VIEW_PROMOTE_ACTION_VERSION_OVERVIEW)
	public BCiPromoteActionVersionOverviewOTO getPromoteActionVersionOverview() {

		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		BCiSessionUser sessionUser = getSessionUser();
		BCnUserRole currentUserRole = sessionUser.getCurrentUserRole();

		Integer budgetPendingApprovalCount = promoteActionDAO.getPromoteActionSectionCount(
				BCnPromoteActionSectionType.BUDGET,
				BCnPromoteActionSectionState.READY_FOR_RELEASE,
				BCnPromoteActionVersionState.NOT_PUBLISHED,
				BCnPromoteActionApprovalState.PENDING,
				currentUserRole);

		Integer tocPendingApprovalCount = promoteActionDAO.getPromoteActionSectionCount(
				BCnPromoteActionSectionType.TOC,
				BCnPromoteActionSectionState.READY_FOR_RELEASE,
				BCnPromoteActionVersionState.NOT_PUBLISHED,
				BCnPromoteActionApprovalState.PENDING,
				currentUserRole);

		Integer budgetPendingApprovalTotalCount = promoteActionDAO.getPromoteActionSectionCount(
				BCnPromoteActionSectionType.BUDGET,
				BCnPromoteActionSectionState.READY_FOR_RELEASE,
				BCnPromoteActionVersionState.NOT_PUBLISHED,
				BCnPromoteActionApprovalState.PENDING,
				null);

		Integer tocPendingApprovalTotalCount = promoteActionDAO.getPromoteActionSectionCount(
				BCnPromoteActionSectionType.TOC,
				BCnPromoteActionSectionState.READY_FOR_RELEASE,
				BCnPromoteActionVersionState.NOT_PUBLISHED,
				BCnPromoteActionApprovalState.PENDING,
				null);

		BCnPermissionLevel viewPromoteActionVersionListPermissionLevel =
				promoteActionSecurityResolver.resolvePromoteActionVersionListViewingPermissionLevel(sessionUser);

		BCiPromoteActionVersionOverviewOTO promoteActionApprovalOverviewOTO = promoteActionTOHelper.fillPromoteActionVersionOverviewOTO(
				new BCcgdPromoteActionVersionOverviewOTO(),
				budgetPendingApprovalCount,
				tocPendingApprovalCount,
				budgetPendingApprovalTotalCount,
				tocPendingApprovalTotalCount,
				viewPromoteActionVersionListPermissionLevel);

		return promoteActionApprovalOverviewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiPromoteActionDetailOTO getPromoteActionDetail(
			BCcDataId aPromoteActionId,
			BCcDataId aPromoteActionVersionId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel promoteActionViewingPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionViewingPermissionLevel(
				sessionUser,
				aPromoteActionId,
				aPromoteActionVersionId);

		if (!BCnPermissionLevel.ENABLED.equals(promoteActionViewingPermissionLevel)) {
			throw new AccessDeniedException("User can not access promote action detail!");
		}

		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();

		BCcPromoteActionEO promoteActionEO = promoteActionDAO.getPromoteAction(aPromoteActionId, LockMode.NONE);
		BCcPromoteActionVersionEO promoteActionVersionEO = resolvePromoteActionVersion(promoteActionEO, aPromoteActionVersionId);

		BCnPermissionLevel promoteActionDeletionPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionDeletionPermissionLevel(
				sessionUser,
				promoteActionEO.getPromoteActionId());
		BCnPermissionLevel viewPromoteActionDataPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionDataViewingPermissionLevel(
				sessionUser,
				promoteActionVersionEO.getPromoteActionVersionId());
		BCnPermissionLevel viewPromoteActionPlanDataPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionPlanDataViewingPermissionLevel(
				sessionUser,
				promoteActionEO.getCurrentPromoteActionVersion().getPromoteActionVersionId());
		BCnPermissionLevel viewPromoteActionTocDataPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionTocDataViewingPermissionLevel(
				sessionUser,
				promoteActionVersionEO.getPromoteActionVersionId());
		BCnPermissionLevel viewExternalIncentiveActionListPermissionLevel = externalSystemSecurityResolver.resolveExternalIncentiveActionViewingPermissionLevel(
				sessionUser,
				promoteActionEO.getPromoteActionId());
		BCnPermissionLevel viewExternalBankActionListPermissionLevel = externalSystemSecurityResolver.resolveExternalBankActionViewingPermissionLevel(
				sessionUser,
				promoteActionEO.getPromoteActionId());
		BCnPermissionLevel viewPromoteActionStatisticsDataPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionStatisticsDataViewingPermissionLevel(
				sessionUser,
				promoteActionVersionEO.getPromoteActionVersionId());
		BCnPermissionLevel viewPromoteActionDocumentListPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionDocumentListViewingPermissionLevel(
				sessionUser,
				promoteActionEO.getPromoteActionId());

		List<BCiPromoteActionVersionInfoItemOTO> promoteActionVersionInfoItemList = resolvePromoteActionVersionInfoList(
				promoteActionEO,
				promoteActionVersionEO);

		BCiPromoteActionDetailOTO promoteActionDetailOTO = promoteActionTOHelper.fillPromoteActionDetailOTO(
				new BCcgdPromoteActionDetailOTO(),
				promoteActionEO,
				promoteActionVersionEO,
				promoteActionVersionInfoItemList,
				promoteActionDeletionPermissionLevel,
				viewPromoteActionDataPermissionLevel,
				viewPromoteActionPlanDataPermissionLevel,
				viewPromoteActionTocDataPermissionLevel,
				viewExternalIncentiveActionListPermissionLevel,
				viewExternalBankActionListPermissionLevel,
				viewPromoteActionStatisticsDataPermissionLevel,
				viewPromoteActionDocumentListPermissionLevel);

		return promoteActionDetailOTO;
	}

	private List<BCiPromoteActionVersionInfoItemOTO> resolvePromoteActionVersionInfoList(
			BCcPromoteActionEO aPromoteActionEO,
			BCcPromoteActionVersionEO aSelectedPromoteActionVersionEO) {

		List<BCiPromoteActionVersionInfoItemOTO> promoteActionVersionInfoItemList = aPromoteActionEO.getPromoteActionVersionCollection()
				.stream()
				.sorted(Comparator.comparing(BCcPromoteActionVersionEO::getVersionNumber).reversed())
				.map(e -> {
					BCiPromoteActionPlannedData promoteActionPlannedData = promoteActionCoreService.resolvePromoteActionPlannedData(e.getPromoteActionVersionId());
					BCiPromoteActionVersionInfoItemOTO promoteActionVersionInfoItemOTO = promoteActionTOHelper.fillPromoteActionVersionInfoItemOTO(
							new BCcgdPromoteActionVersionInfoItemOTO(),
							e,
							BCsObjectUtils.objectsEqual(e, aSelectedPromoteActionVersionEO),
							promoteActionPlannedData);
					return promoteActionVersionInfoItemOTO;
				})
				.collect(Collectors.toList());
		return promoteActionVersionInfoItemList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.CREATE_PROMOTE_ACTION, paramName = PROMOTE_ACTION_VERSION_ID_PARAM_NAME)
	public BCiPromoteActionDetailOTO getPromoteActionDetailForNewPromoteAction(BCcDataId aSourcePromoteActionVersionId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCcPromoteActionEO sourcePromoteActionEO = null;
		if (aSourcePromoteActionVersionId != null) {
			BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();
			BCcPromoteActionVersionEO sourcePromoteActionVersionEO = promoteActionDAO.getPromoteActionVersion(
					aSourcePromoteActionVersionId,
					LockMode.NONE);
			sourcePromoteActionEO = sourcePromoteActionVersionEO.getPromoteAction();
		}

		BCnPermissionLevel promoteActionDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel viewPromoteActionDataPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel viewPromoteActionPlanVersionDataPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel viewPromoteActionTocDataPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel viewPromoteActionStatisticsDataPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel viewPromoteActionDocumentListPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel viewExternalIncentiveActionListPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel viewExternalBankActionListPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCiPromoteActionVersionInfoItemOTO promoteActionVersionInfoItemOTO = resolvePromoteActionVersionInfoItemForNewVersion(
				sessionUser,
				null);
		List<BCiPromoteActionVersionInfoItemOTO> promoteActionVersionInfoItemList = List.of(promoteActionVersionInfoItemOTO);

		BCiPromoteActionDetailOTO promoteActionDetailOTO = promoteActionTOHelper.fillPromoteActionDetailOTOForNewPromoteAction(
				new BCcgdPromoteActionDetailOTO(),
				sourcePromoteActionEO,
				promoteActionVersionInfoItemList,
				promoteActionDeletionPermissionLevel,
				viewPromoteActionDataPermissionLevel,
				viewPromoteActionPlanVersionDataPermissionLevel,
				viewPromoteActionTocDataPermissionLevel,
				viewExternalBankActionListPermissionLevel,
				viewExternalIncentiveActionListPermissionLevel,
				viewPromoteActionStatisticsDataPermissionLevel,
				viewPromoteActionDocumentListPermissionLevel);

		return promoteActionDetailOTO;
	}

	private BCiPromoteActionVersionInfoItemOTO resolvePromoteActionVersionInfoItemForNewVersion(
			BCiSessionUser aSessionUser,
			BCcPromoteActionEO aPromoteActionEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCigdPromoteActionVersionInfoItemOTO promoteActionVersionInfoItemOTO = promoteActionTOHelper.fillPromoteActionVersionInfoItemOTOForNewVersion(
				new BCcgdPromoteActionVersionInfoItemOTO(),
				userEO,
				aPromoteActionEO,
				currentDate);

		return promoteActionVersionInfoItemOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.VIEW_PROMOTE_ACTION_DATA, paramName = PROMOTE_ACTION_VERSION_ID_PARAM_NAME)
	public BCiPromoteActionDataOTO getPromoteActionData(BCcDataId aPromoteActionVersionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();

		BCcPromoteActionVersionEO promoteActionVersionEO = promoteActionDAO.getPromoteActionVersion(aPromoteActionVersionId, LockMode.NONE);
		BCcPromoteActionEO promoteActionEO = promoteActionVersionEO.getPromoteAction();

		BCiPromoteActionBaseDataOTO promoteActionBaseDataOTO = resolvePromoteActionBaseData(
				sessionUser,
				promoteActionVersionEO);
		BCiPromoteActionVersionBaseDataOTO promoteActionVersionBaseDataOTO = resolvePromoteActionVersionBaseData(
				sessionUser,
				promoteActionVersionEO);

		BCnPermissionLevel promoteActionCopyingPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel promoteActionVersionCreationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionVersionCreationPermissionLevel(
				sessionUser,
				promoteActionEO.getPromoteActionId());
		BCnPermissionLevel promoteActionVersionCopyingPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionVersionCopyingPermissionLevel(
				sessionUser,
				aPromoteActionVersionId);
		BCnPermissionLevel promoteActionVersionModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionVersionModificationPermissionLevel(
				sessionUser,
				promoteActionVersionEO.getPromoteActionVersionId());

		BCiPromoteActionDataOTO promoteActionDataOTO = promoteActionTOHelper.fillPromoteActionDataOTO(
				new BCcgdPromoteActionDataOTO(),
				promoteActionBaseDataOTO,
				promoteActionVersionBaseDataOTO,
				promoteActionCopyingPermissionLevel,
				promoteActionVersionCreationPermissionLevel,
				promoteActionVersionCopyingPermissionLevel,
				promoteActionVersionModificationPermissionLevel);

		return promoteActionDataOTO;
	}

	private BCiPromoteActionBaseDataOTO resolvePromoteActionBaseData(
			BCiSessionUser aSessionUser,
			BCcPromoteActionVersionEO aPromoteActionVersionEO) {

		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();

		BCcPromoteActionEO promoteActionEO = aPromoteActionVersionEO.getPromoteAction();
		BCcPromoteActionTypeEO promoteActionTypeEO = promoteActionEO.getPromoteActionType();
		BCcDataId promoteActionTypeId = promoteActionTypeEO.getPromoteActionTypeId();

		List<BCcPromoteActionTypeGroupEO> promoteActionTypeGroupList = promoteActionDAO.getPromoteActionTypeGroupList(null, null);
		Map<Boolean, List<BCiPromoteActionTypeGroupItemOTO>> promoteActionTypeGroupItemMap = resolvePromoteActionTypeGroupItemMap(
				promoteActionTypeGroupList, promoteActionTypeEO);

		List<BCiFieldDescriptorOTO> fieldDescriptorList = resolvePromoteActionFieldDescriptorList(promoteActionEO);

		BCnPermissionLevel planningYearModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionPlanningYearModificationPermissionLevel(
				aSessionUser, promoteActionEO.getPromoteActionId(), aPromoteActionVersionEO.getPromoteActionVersionId());
		BCnPermissionLevel baselineBudgetModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionBaselineBudgetModificationPermissionLevel(
				aSessionUser,
				promoteActionEO.getPromoteActionId(),
				aPromoteActionVersionEO.getPromoteActionVersionId());
		BCnPermissionLevel promoteActionCarBrandModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionCarBrandModificationPermissionLevel(
				aSessionUser, promoteActionEO.getPromoteActionId(), aPromoteActionVersionEO.getPromoteActionVersionId());
		BCnPermissionLevel promoteActionTypeModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionTypeModificationPermissionLevel(
				aSessionUser, promoteActionEO.getPromoteActionId(), aPromoteActionVersionEO.getPromoteActionVersionId());
		BCnPermissionLevel dataSourceModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionDataSourceTypeModificationPermissionLevel(
				aSessionUser, promoteActionEO.getPromoteActionId(), aPromoteActionVersionEO.getPromoteActionVersionId(), promoteActionTypeId);
		BCnPermissionLevel salesTypeModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionSalesTypeModificationPermissionLevel(
				aSessionUser, promoteActionEO.getPromoteActionId(), aPromoteActionVersionEO.getPromoteActionVersionId(), promoteActionTypeId);

		BCigdPromoteActionBaseDataOTO promoteActionBaseDataOTO = promoteActionTOHelper.fillPromoteActionBaseDataOTO(
				new BCcgdPromoteActionBaseDataOTO(),
				promoteActionEO,
				promoteActionTypeGroupItemMap,
				SUPPORTED_DATA_SOURCE_TYPES,
				List.of(BCnPromoteActionSalesType.values()),
				fieldDescriptorList,
				planningYearModificationPermissionLevel,
				promoteActionCarBrandModificationPermissionLevel,
				baselineBudgetModificationPermissionLevel,
				promoteActionTypeModificationPermissionLevel, dataSourceModificationPermissionLevel, salesTypeModificationPermissionLevel);

		return promoteActionBaseDataOTO;
	}

	private BCiPromoteActionVersionBaseDataOTO resolvePromoteActionVersionBaseData(
			BCiSessionUser aSessionUser,
			BCcPromoteActionVersionEO aPromoteActionVersionEO) {

		BCcDataId promoteActionVersionId = aPromoteActionVersionEO.getPromoteActionVersionId();
		BCcPromoteActionEO promoteActionEO = aPromoteActionVersionEO.getPromoteAction();
		BCcPromoteActionTypeEO promoteActionTypeEO = promoteActionEO.getPromoteActionType();
		BCcDataId promoteActionTypeId = promoteActionTypeEO.getPromoteActionTypeId();

		BCnPermissionLevel promoteActionConditionModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionConditionModificationPermissionLevel(
				aSessionUser,
				promoteActionVersionId,
				promoteActionTypeId);
		BCnPermissionLevel promoteActionExternalConditionModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionExternalConditionModificationPermissionLevel(
				aSessionUser,
				promoteActionVersionId,
				promoteActionTypeId);

		List<BCcCarModelEO> carModelList = promoteActionTOResolver.resolveCarModelList(aPromoteActionVersionEO);
		BCiPromoteActionConditionOTO carModelCondition = promoteActionTOHelper.fillPromoteActionCarModelConditionOTO(
				new BCcgdPromoteActionConditionOTO(),
				carModelList,
				promoteActionConditionModificationPermissionLevel);

		List<BCcEffectiveCustomerCategoryStructureEO> effectiveCustomerCategoryStructureList = resolveEffectiveCustomerCategoryStructureList(
				aPromoteActionVersionEO);
		BCiPromoteActionConditionOTO customerCategoryCondition = promoteActionTOHelper.fillPromoteActionCustomerCategoryConditionOTO(
				new BCcgdPromoteActionConditionOTO(),
				effectiveCustomerCategoryStructureList,
				promoteActionConditionModificationPermissionLevel);

		BCiPromoteActionConditionOTO externalActionCondition = promoteActionTOHelper.fillPromoteActionExternalActionConditionOTO(
				new BCcgdPromoteActionConditionOTO(),
				aPromoteActionVersionEO,
				promoteActionExternalConditionModificationPermissionLevel);

		BCnPermissionLevel validTimePeriodModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionValidTimePeriodModificationPermissionLevel(
				aSessionUser,
				promoteActionVersionId);
		BCnPermissionLevel volumeBasisVersionModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionVolumeBasisModificationPermissionLevel(
				aSessionUser,
				promoteActionVersionId,
				promoteActionTypeId);

		BCiKeyValueOTO<BCcDataId, String> volumeBasisVersionOTO = resolveVolumeBasisVersionOTO(aPromoteActionVersionEO.getVolumePlanningSheet());

		BCiPromoteActionVersionBaseDataOTO promoteActionVersionBaseDataOTO = promoteActionTOHelper.fillPromoteActionVersionBaseDataOTO(
				new BCcgdPromoteActionVersionBaseDataOTO(),
				aPromoteActionVersionEO,
				volumeBasisVersionOTO,
				carModelCondition,
				customerCategoryCondition,
				externalActionCondition,
				validTimePeriodModificationPermissionLevel,
				volumeBasisVersionModificationPermissionLevel);

		return promoteActionVersionBaseDataOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.CREATE_PROMOTE_ACTION, paramName = PROMOTE_ACTION_VERSION_ID_PARAM_NAME)
	public BCiPromoteActionDataOTO getPromoteActionDataForNewPromoteAction(BCcDataId aSourcePromoteActionVersionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();

		BCcPromoteActionEO sourcePromoteActionEO = null;
		BCcPromoteActionVersionEO sourcePromoteActionVersionEO = null;

		List<BCcPromoteActionTypeGroupEO> promoteActionTypeGroupList = promoteActionDAO.getPromoteActionTypeGroupList(null, null);

		BCcPromoteActionTypeEO promoteActionTypeEO;
		if (aSourcePromoteActionVersionId != null) {
			sourcePromoteActionVersionEO = promoteActionDAO.getPromoteActionVersion(aSourcePromoteActionVersionId, LockMode.NONE);
			sourcePromoteActionEO = sourcePromoteActionVersionEO.getPromoteAction();

			promoteActionTypeEO = sourcePromoteActionEO.getPromoteActionType();
			BCcPromoteActionTypeGroupEO currentPromoteActionTypeGroup = promoteActionTypeEO.getPromoteActionTypeGroup();

			if (!promoteActionTypeGroupList.contains(currentPromoteActionTypeGroup)) {
				throw new IllegalStateException("Promote action type is not avilable!");
			}
		}
		else {
			promoteActionTypeEO = resolveDefaultPromoteActionType(promoteActionTypeGroupList);
		}

		BCcDataId promoteActionTypeId = promoteActionTypeEO.getPromoteActionTypeId();
		Map<Boolean, List<BCiPromoteActionTypeGroupItemOTO>> promoteActionTypeGroupItemMap = resolvePromoteActionTypeGroupItemMap(
				promoteActionTypeGroupList, promoteActionTypeEO);

		List<BCiFieldDescriptorOTO> fieldDescriptorList = resolvePromoteActionFieldDescriptorList(null);

		BCnPermissionLevel planningYearModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionPlanningYearModificationPermissionLevel(
				sessionUser, null, null);
		BCnPermissionLevel baselineBudgetModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionBaselineBudgetModificationPermissionLevel(
				sessionUser,
				null,
				null);
		BCnPermissionLevel promoteActionCarBrandModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionCarBrandModificationPermissionLevel(
				sessionUser, null, null);
		BCnPermissionLevel promoteActionTypeModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionTypeModificationPermissionLevel(
				sessionUser, null, null);
		BCnPermissionLevel dataSourceModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionDataSourceTypeModificationPermissionLevel(
				sessionUser, null, null, promoteActionTypeId);
		BCnPermissionLevel salesTypeModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionSalesTypeModificationPermissionLevel(
				sessionUser, null, null, promoteActionTypeId);

		BCiPromoteActionBaseDataOTO promoteActionBaseDataOTO = promoteActionTOHelper.fillPromoteActionBaseDataOTOForNewPromoteAction(
				new BCcgdPromoteActionBaseDataOTO(),
				sourcePromoteActionEO,
				promoteActionTypeEO,
				promoteActionTypeGroupItemMap,
				SUPPORTED_DATA_SOURCE_TYPES,
				List.of(BCnPromoteActionSalesType.values()),
				fieldDescriptorList,
				planningYearModificationPermissionLevel,
				promoteActionCarBrandModificationPermissionLevel,
				baselineBudgetModificationPermissionLevel,
				promoteActionTypeModificationPermissionLevel, dataSourceModificationPermissionLevel, salesTypeModificationPermissionLevel);

		BCiPromoteActionVersionBaseDataOTO promoteActionVersionBaseDataOTO = resolvePromoteActionVersionBaseDataOTO(
				sessionUser,
				sourcePromoteActionVersionEO,
				null,
				promoteActionTypeId,
				(
						aPromoteActionVersionEO,
						aVolumeBasisVersionOTO,
						aCarModelCondition,
						aCustomerCategoryCondition,
						aExternalActionCondition,
						aValidTimePeriodModificationPermissionLevel,
						aVolumeBasisVersionModificationPermissionLevel) ->
						promoteActionTOHelper.fillPromoteActionVersionBaseDataOTOForNewPromoteAction(
								new BCcgdPromoteActionVersionBaseDataOTO(),
								aPromoteActionVersionEO,
								aVolumeBasisVersionOTO,
								aCarModelCondition,
								aCustomerCategoryCondition,
								aExternalActionCondition,
								aValidTimePeriodModificationPermissionLevel,
								aVolumeBasisVersionModificationPermissionLevel));

		BCnPermissionLevel promoteActionCopyingPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel promoteActionVersionCreationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel promoteActionVersionCopyingPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel promoteActionVersionModificationPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCiPromoteActionDataOTO promoteActionDataOTO = promoteActionTOHelper.fillPromoteActionDataOTO(
				new BCcgdPromoteActionDataOTO(),
				promoteActionBaseDataOTO,
				promoteActionVersionBaseDataOTO,
				promoteActionCopyingPermissionLevel,
				promoteActionVersionCreationPermissionLevel,
				promoteActionVersionCopyingPermissionLevel,
				promoteActionVersionModificationPermissionLevel
		);

		return promoteActionDataOTO;
	}

	private <S extends BCiPromoteActionVersionBaseDataOTO> S resolvePromoteActionVersionBaseDataOTO(
			BCiSessionUser aSessionUser,
			BCcPromoteActionVersionEO aSourcePromoteActionVersionEO,
			BCcDataId aPromoteActionVersionId,
			BCcDataId aPromoteActionTypeId,
			BCiFillPromoteActionVersionBaseDataOTOFunction<S> aFillPromoteActionVersionBaseDataOTOFunction) {

		BCnPermissionLevel promoteActionConditionModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionConditionModificationPermissionLevel(
				aSessionUser,
				aPromoteActionVersionId,
				aPromoteActionTypeId);
		BCnPermissionLevel promoteActionExternalConditionModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionExternalConditionModificationPermissionLevel(
				aSessionUser,
				aPromoteActionVersionId,
				aPromoteActionTypeId);

		BCiKeyValueOTO<BCcDataId, String> volumeBasisVersionOTO;
		BCiPromoteActionConditionOTO carModelCondition;
		BCiPromoteActionConditionOTO customerCategoryCondition;
		BCiPromoteActionConditionOTO externalActionCondition;
		if (aSourcePromoteActionVersionEO == null) {
			volumeBasisVersionOTO = null;

			carModelCondition = promoteActionTOHelper.fillPromoteActionConditionOTO(
					new BCcgdPromoteActionConditionOTO(),
					false,
					true,
					Collections.emptyList(),
					promoteActionConditionModificationPermissionLevel);

			customerCategoryCondition = promoteActionTOHelper.fillPromoteActionConditionOTO(
					new BCcgdPromoteActionConditionOTO(),
					false,
					true,
					Collections.emptyList(),
					promoteActionConditionModificationPermissionLevel);

			externalActionCondition = promoteActionTOHelper.fillPromoteActionConditionOTO(
					new BCcgdPromoteActionConditionOTO(),
					false,
					false,
					Collections.emptyList(),
					promoteActionExternalConditionModificationPermissionLevel);
		}
		else {
			volumeBasisVersionOTO = resolveVolumeBasisVersionOTO(aSourcePromoteActionVersionEO.getVolumePlanningSheet());

			List<BCcCarModelEO> carModelList = promoteActionTOResolver.resolveCarModelList(aSourcePromoteActionVersionEO);
			carModelCondition = promoteActionTOHelper.fillPromoteActionCarModelConditionOTO(
					new BCcgdPromoteActionConditionOTO(),
					carModelList,
					promoteActionConditionModificationPermissionLevel);

			List<BCcEffectiveCustomerCategoryStructureEO> effectiveCustomerCategoryStructureList = resolveEffectiveCustomerCategoryStructureList(
					aSourcePromoteActionVersionEO);
			customerCategoryCondition = promoteActionTOHelper.fillPromoteActionCustomerCategoryConditionOTO(
					new BCcgdPromoteActionConditionOTO(),
					effectiveCustomerCategoryStructureList,
					promoteActionConditionModificationPermissionLevel);

			externalActionCondition = promoteActionTOHelper.fillPromoteActionExternalActionConditionOTO(
					new BCcgdPromoteActionConditionOTO(),
					aSourcePromoteActionVersionEO,
					promoteActionConditionModificationPermissionLevel);
		}

		BCnPermissionLevel validTimePeriodModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionValidTimePeriodModificationPermissionLevel(
				aSessionUser,
				aPromoteActionVersionId);
		BCnPermissionLevel volumeBasisVersionModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionVolumeBasisModificationPermissionLevel(
				aSessionUser,
				aPromoteActionVersionId,
				aPromoteActionTypeId);
		return aFillPromoteActionVersionBaseDataOTOFunction.apply(
				aSourcePromoteActionVersionEO,
				volumeBasisVersionOTO,
				carModelCondition,
				customerCategoryCondition,
				externalActionCondition,
				validTimePeriodModificationPermissionLevel,
				volumeBasisVersionModificationPermissionLevel);
	}

	private List<BCiFieldDescriptorOTO> resolvePromoteActionFieldDescriptorList(BCcPromoteActionEO aPromoteActionEO) {
		List<String> promoteActionMandatoryFieldList = resolvePromoteActionMandatoryFieldList(aPromoteActionEO, true);
		List<BCiFieldDescriptorOTO> fieldDescriptorList = promoteActionMandatoryFieldList.stream()
				.map(e -> promoteActionTOHelper.fillFieldDescriptorOTO(
						new BCcgdFieldDescriptorOTO(),
						e,
						true,
						false))
				.collect(Collectors.toList());
		return fieldDescriptorList;
	}

	private List<String> resolvePromoteActionMandatoryFieldList(BCcPromoteActionEO aPromoteActionEO, boolean aOutputFields) {
		List<String> fieldNameList;
		if (aPromoteActionEO == null || aPromoteActionEO.getPromoteActionId() == null || aPromoteActionEO.getBaselineBudget() != null) {
			if (aOutputFields) {
				fieldNameList = List.of(BCcgFacadeTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_BASE_DATA_OTO.BASELINE_BUDGET);
			}
			else {
				fieldNameList = List.of(BCcgFacadeTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_ITO.BASELINE_BUDGET_ID);
			}
		}
		else {
			fieldNameList = Collections.emptyList();
		}
		return fieldNameList;
	}

	private List<BCcEffectiveCustomerCategoryStructureEO> resolveEffectiveCustomerCategoryStructureList(BCcPromoteActionVersionEO aPromoteActionVersionEO) {

		Collection<BCcPromoteActionCustomerCategoryEO> promoteActionCustomerCategoryCollection = aPromoteActionVersionEO.getPromoteActionCustomerCategoryCollection();
		if (promoteActionCustomerCategoryCollection.isEmpty()) {
			return Collections.emptyList();
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		List<BCcDataId> customerCategoryIdList = promoteActionCustomerCategoryCollection.stream()
				.map(BCcPromoteActionCustomerCategoryEO::getCustomerCategoryId)
				.collect(Collectors.toList());

		BCcVolumePlanningSheetEO volumePlanningSheetEO = promoteActionTOResolver.resolveVolumePlanningSheet(aPromoteActionVersionEO);

		BCcCustomerCategoryStructureEO customerCategoryStructureEO = volumePlanningSheetEO.getCustomerCategoryStructure();
		List<BCcEffectiveCustomerCategoryStructureEO> effectiveCustomerCategoryStructureList = customerDAO.getEffectiveCustomerCategoryStructureList(
				customerCategoryStructureEO.getCustomerCategoryStructureId(),
				customerCategoryIdList,
				true);

		return effectiveCustomerCategoryStructureList;
	}

	private interface BCiFillPromoteActionVersionBaseDataOTOFunction<R extends BCiPromoteActionVersionBaseDataOTO> {

		R apply(
				BCcPromoteActionVersionEO aPromoteActionVersionEO,
				BCiKeyValueOTO<BCcDataId, String> aVolumeBasisVersionOTO,
				BCiPromoteActionConditionOTO aCarModelCondition,
				BCiPromoteActionConditionOTO aCustomerCategoryCondition,
				BCiPromoteActionConditionOTO aExternalActionCondition,
				BCnPermissionLevel aValidTimePeriodModificationPermissionLevel,
				BCnPermissionLevel aVolumeBasisVersionModificationPermissionLevel);
	}

	private Map<Boolean, List<BCiPromoteActionTypeGroupItemOTO>> resolvePromoteActionTypeGroupItemMap(
			List<BCcPromoteActionTypeGroupEO> aPromoteActionTypeGroupList,
			BCcPromoteActionTypeEO aPromoteActionTypeEO) {

		Map<Boolean, List<BCiPromoteActionTypeGroupItemOTO>> map = aPromoteActionTypeGroupList.stream()
				.sorted(Comparator.comparingInt(BCcPromoteActionTypeGroupEO::getSortOrder))
				.collect(Collectors.groupingBy(
						BCcPromoteActionTypeGroupEO::isCarRelated,
						Collectors.mapping(
								e -> {

									Collection<BCcPromoteActionTypeEO> promoteActionTypeCollection = e.getPromoteActionTypeCollection();
									List<BCiPromoteActionTypeItemOTO> promoteActionTypeOTOList = promoteActionTypeCollection.stream()
											.filter(f -> {
												if (f.isActive()) {
													return true;
												}
												if (aPromoteActionTypeEO == null) {
													return false;
												}
												return BCsObjectUtils.objectsEqual(aPromoteActionTypeEO, f);
											})
											.sorted(Comparator.comparingInt(BCcPromoteActionTypeEO::getSortOrder))
											.map(f -> promoteActionTOHelper.fillPromoteActionTypeItemOTO(new BCcgdPromoteActionTypeItemOTO(), f))
											.collect(Collectors.toList());

									BCiPromoteActionTypeGroupItemOTO promoteActionTypeGroupItemOTO = promoteActionTOHelper.fillPromoteActionTypeGroupItemOTO(
											new BCcgdPromoteActionTypeGroupItemOTO(),
											e,
											promoteActionTypeOTOList);

									return promoteActionTypeGroupItemOTO;
								},
								Collectors.filtering(e -> !e.getPromoteActionTypeList().isEmpty(), Collectors.toList()))));

		return map;
	}

	private BCcPromoteActionTypeEO resolveDefaultPromoteActionType(List<BCcPromoteActionTypeGroupEO> aPromoteActionTypeGroupList) {
		BCcPromoteActionTypeEO promoteActionTypeEO = aPromoteActionTypeGroupList.stream()
				.min(Comparator.comparingInt(BCcPromoteActionTypeGroupEO::getSortOrder))
				.flatMap(aPromoteActionTypeGroupEO -> aPromoteActionTypeGroupEO.getPromoteActionTypeCollection().stream()
						.filter(BCcPromoteActionTypeEO::isActive)
						.min(Comparator.comparingInt(BCcPromoteActionTypeEO::getSortOrder)))
				.orElseThrow(() -> new IllegalStateException("No default promote action type has been found!"));

		return promoteActionTypeEO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiChangedPromoteActionDataOTO getChangedPromoteActionData(
			BCcDataId aPromoteActionId,
			BCcDataId aPromoteActionVersionId,
			BCcDataId aPromoteActionTypeId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();

		BCnPermissionLevel permissionLevel;
		BCcPromoteActionVersionEO promoteActionVersionEO;
		if (aPromoteActionId == null && aPromoteActionVersionId == null) {
			promoteActionVersionEO = null;
			permissionLevel = promoteActionSecurityResolver.resolvePromoteActionCreationPermissionLevel(sessionUser, null);
		}
		else if (aPromoteActionId == null) {
			throw new IllegalStateException("Promote action id is null and promote action version id is not!");
		}
		else if (aPromoteActionVersionId == null) {
			promoteActionVersionEO = null;

			permissionLevel = promoteActionSecurityResolver.resolvePromoteActionVersionCreationPermissionLevel(
					sessionUser,
					aPromoteActionId);

			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				permissionLevel = promoteActionSecurityResolver.resolvePromoteActionVersionCopyingPermissionLevel(
						sessionUser,
						null);
			}
		}
		else {
			BCcPromoteActionEO promoteActionEO = promoteActionDAO.getPromoteAction(aPromoteActionId, LockMode.NONE);
			promoteActionVersionEO = promoteActionDAO.getPromoteActionVersion(aPromoteActionVersionId, LockMode.NONE);
			BCcPromoteActionEO promoteActionFromVersion = promoteActionVersionEO.getPromoteAction();

			if (!promoteActionEO.equals(promoteActionFromVersion)) {
				throw new IllegalStateException("Given promote action is not same as promote action on given promote action version!");
			}

			permissionLevel = promoteActionSecurityResolver.resolvePromoteActionVersionModificationPermissionLevel(
					sessionUser,
					aPromoteActionVersionId);
		}

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User can not change promote action data!");
		}

		BCcPromoteActionTypeEO promoteActionTypeEO = promoteActionDAO.getPromoteActionType(aPromoteActionTypeId, LockMode.NONE);
		BCcDataId promoteActionTypeId = promoteActionTypeEO.getPromoteActionTypeId();

		BCiPromoteActionVersionBaseDataOTO promoteActionVersionBaseDataOTO;
		if (promoteActionVersionEO == null) {
			promoteActionVersionBaseDataOTO = resolvePromoteActionVersionBaseDataOTO(
					sessionUser,
					null,
					null,
					promoteActionTypeId,
					(
							aPromoteActionVersionEO,
							aVolumeBasisVersionOTO,
							aCarModelCondition,
							aCustomerCategoryCondition,
							aExternalActionCondition,
							aValidTimePeriodModificationPermissionLevel,
							aVolumeBasisVersionModificationPermissionLevel) ->
							promoteActionTOHelper.fillPromoteActionVersionBaseDataOTOForNewPromoteAction(
									new BCcgdPromoteActionVersionBaseDataOTO(),
									aPromoteActionVersionEO,
									aVolumeBasisVersionOTO,
									aCarModelCondition,
									aCustomerCategoryCondition,
									aExternalActionCondition,
									aValidTimePeriodModificationPermissionLevel,
									aVolumeBasisVersionModificationPermissionLevel));
		}
		else {
			promoteActionVersionBaseDataOTO = resolvePromoteActionVersionBaseDataOTO(
					sessionUser,
					null,
					aPromoteActionVersionId,
					promoteActionTypeId,
					(
							aPromoteActionVersionEO,
							aVolumeBasisVersionOTO,
							aCarModelCondition,
							aCustomerCategoryCondition,
							aExternalActionCondition,
							aValidTimePeriodModificationPermissionLevel,
							aVolumeBasisVersionModificationPermissionLevel) ->
							promoteActionTOHelper.fillPromoteActionVersionBaseDataOTOForChangedPromoteAction(
									new BCcgdPromoteActionVersionBaseDataOTO(),
									promoteActionVersionEO,
									aCarModelCondition,
									aCustomerCategoryCondition,
									aExternalActionCondition,
									aValidTimePeriodModificationPermissionLevel,
									aVolumeBasisVersionModificationPermissionLevel));
		}

		BCnPermissionLevel dataSourceTypeModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionDataSourceTypeModificationPermissionLevel(
				sessionUser, aPromoteActionId, aPromoteActionVersionId, aPromoteActionTypeId);
		BCnPermissionLevel saleTypeModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionSalesTypeModificationPermissionLevel(
				sessionUser, aPromoteActionId, aPromoteActionVersionId, aPromoteActionTypeId);

		BCiChangedPromoteActionDataOTO changedPromoteActionDataOTO = promoteActionTOHelper.fillChangedPromoteActionDataOTO(
				new BCcgdChangedPromoteActionDataOTO(),
				promoteActionTypeEO,
				promoteActionVersionBaseDataOTO,
				dataSourceTypeModificationPermissionLevel,
				saleTypeModificationPermissionLevel);

		return changedPromoteActionDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.CREATE_PROMOTE_ACTION)
	public BCcDataId createPromoteAction(BCiNewPromoteActionDataITO aNewPromoteActionDataITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();

		BCiNewPromoteActionITO newPromoteActionITO = aNewPromoteActionDataITO.getPromoteAction();
		BCiNewPromoteActionVersionITO newPromoteActionVersionITO = aNewPromoteActionDataITO.getPromoteActionVersion();

		BCcPromoteActionEO promoteActionEO = new BCcPromoteActionEO();
		BCcPromoteActionVersionEO promoteActionVersionEO = new BCcPromoteActionVersionEO();

		BCcPromoteActionModificationContext promoteActionModificationContext = resolvePromoteActionModificationContext(sessionUser);

		updatePromoteActionData(sessionUser, promoteActionModificationContext, promoteActionEO, promoteActionVersionEO, newPromoteActionITO);
		promoteActionVersionEO.setPromoteAction(promoteActionEO);
		updatePromoteActionVersionData(
				sessionUser,
				promoteActionModificationContext,
				promoteActionVersionEO,
				newPromoteActionVersionITO,
				null,
				false,
				false);

		promoteActionDAO.flush();
		promoteActionCoreService.updatePromoteActionStatistics(promoteActionVersionEO.getPromoteActionId());

		getEventLoggingScheduler().schedulePromoteActionCreationLogEvent(promoteActionEO);
		return promoteActionEO.getPromoteActionId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.DELETE_PROMOTE_ACTION, paramName = PROMOTE_ACTION_ID_PARAM_NAME)
	public void deletePromoteAction(BCcDataId aPromoteActionId, Long aChangeTimestamp) {

		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();
		BCcPromoteActionEO promoteActionEO = promoteActionDAO.getPromoteAction(aPromoteActionId, LockMode.PESSIMISTIC_WRITE);

		promoteActionEO.setChangeTimestamp(aChangeTimestamp);

		promoteActionDAO.deletePromoteAction(promoteActionEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiNewPromoteActionVersionBaseDataOTO getNewPromoteActionVersionBaseDataForNewVersion(
			BCcDataId aPromoteActionId,
			BCcDataId aSourcePromoteActionVersionId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();

		BCnPermissionLevel permissionLevel;
		if (aSourcePromoteActionVersionId == null) {
			permissionLevel = promoteActionSecurityResolver.resolvePromoteActionVersionCreationPermissionLevel(
					sessionUser,
					aPromoteActionId);
		}
		else {
			permissionLevel = promoteActionSecurityResolver.resolvePromoteActionVersionCopyingPermissionLevel(
					sessionUser,
					aSourcePromoteActionVersionId);
		}

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User can not access promote action version!");
		}

		BCcPromoteActionEO promoteActionEO = promoteActionDAO.getPromoteAction(aPromoteActionId, LockMode.NONE);

		BCcPromoteActionVersionEO sourcePromoteActionVersionEO = null;
		if (aSourcePromoteActionVersionId != null) {
			sourcePromoteActionVersionEO = promoteActionDAO.getPromoteActionVersion(aSourcePromoteActionVersionId, LockMode.NONE);
		}

		BCcPromoteActionTypeEO promoteActionTypeEO = promoteActionEO.getPromoteActionType();
		BCcDataId promoteActionTypeId = promoteActionTypeEO.getPromoteActionTypeId();

		List<BCiPromoteActionVersionInfoItemOTO> promoteActionVersionInfoItemList = resolvePromoteActionVersionInfoList(
				promoteActionEO,
				null);
		BCiPromoteActionVersionInfoItemOTO promoteActionVersionInfoItemOTO = resolvePromoteActionVersionInfoItemForNewVersion(
				sessionUser,
				promoteActionEO);

		promoteActionVersionInfoItemList.add(0, promoteActionVersionInfoItemOTO);

		BCnPermissionLevel planningYearModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionPlanningYearModificationPermissionLevel(
				sessionUser,
				aPromoteActionId,
				null);
		BCnPermissionLevel promoteActionCarBrandModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionCarBrandModificationPermissionLevel(
				sessionUser,
				aPromoteActionId,
				null);
		BCnPermissionLevel promoteActionTypeModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionTypeModificationPermissionLevel(
				sessionUser,
				aPromoteActionId,
				null);
		BCnPermissionLevel dataSourceTypeModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionDataSourceTypeModificationPermissionLevel(
				sessionUser,
				aPromoteActionId,
				null,
				promoteActionTypeId);
		BCnPermissionLevel saleTypeModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionSalesTypeModificationPermissionLevel(
				sessionUser,
				aPromoteActionId,
				null,
				promoteActionTypeId);

		BCigdNewPromoteActionVersionBaseDataOTO newPromoteActionVersionBaseDataOTO = resolvePromoteActionVersionBaseDataOTO(
				sessionUser,
				sourcePromoteActionVersionEO,
				null,
				promoteActionTypeId,
				(
						aPromoteActionVersionEO,
						aVolumeBasisVersionOTO,
						aCarModelCondition,
						aCustomerCategoryCondition,
						aExternalActionCondition,
						aValidTimePeriodModificationPermissionLevel,
						aVolumeBasisVersionModificationPermissionLevel) ->
						promoteActionTOHelper.fillNewPromoteActionVersionBaseDataOTO(
								new BCcgdNewPromoteActionVersionBaseDataOTO(),
								aPromoteActionVersionEO,
								promoteActionVersionInfoItemOTO.getVersionNumber(),
								promoteActionVersionInfoItemList,
								aVolumeBasisVersionOTO,
								aCarModelCondition,
								aCustomerCategoryCondition,
								aExternalActionCondition,
								aValidTimePeriodModificationPermissionLevel,
								aVolumeBasisVersionModificationPermissionLevel,
								planningYearModificationPermissionLevel,
								promoteActionCarBrandModificationPermissionLevel,
								promoteActionTypeModificationPermissionLevel,
								dataSourceTypeModificationPermissionLevel,
								saleTypeModificationPermissionLevel));

		return newPromoteActionVersionBaseDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.CREATE_PROMOTE_ACTION_VERSION, paramName = "aNewPromoteActionVersionDataITO.promoteAction.promoteActionId")
	public BCcDataId createPromoteActionVersion(BCiNewPromoteActionVersionDataITO aNewPromoteActionVersionDataITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiChangedPromoteActionITO changedPromoteActionITO = aNewPromoteActionVersionDataITO.getPromoteAction();
		BCiNewPromoteActionVersionITO newPromoteActionVersionITO = aNewPromoteActionVersionDataITO.getPromoteActionVersion();

		BCcDataId promoteActionVersionId = createPromoteActionVersion(sessionUser, changedPromoteActionITO, newPromoteActionVersionITO, null);
		return promoteActionVersionId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.COPY_PROMOTE_ACTION_VERSION, paramName = "aNewPromoteActionVersionDataITO.sourcePromoteActionVersionId")
	public BCcDataId copyPromoteActionVersion(BCiCopiedPromoteActionVersionDataITO aNewPromoteActionVersionDataITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();

		BCiChangedPromoteActionITO changedPromoteActionITO = aNewPromoteActionVersionDataITO.getPromoteAction();
		BCiNewPromoteActionVersionITO newPromoteActionVersionITO = aNewPromoteActionVersionDataITO.getPromoteActionVersion();

		BCcPromoteActionVersionEO promoteActionVersionEO = promoteActionDAO.getPromoteActionVersion(
				aNewPromoteActionVersionDataITO.getSourcePromoteActionVersionId(),
				LockMode.NONE);

		boolean copyApprovals = !resolveIsPromoteActionVersionPlanDataResetNecessary(
				sessionUser,
				promoteActionVersionEO,
				newPromoteActionVersionITO);

		BCcDataId promoteActionVersionId = createPromoteActionVersion(
				sessionUser,
				changedPromoteActionITO,
				newPromoteActionVersionITO, copyApprovals ? promoteActionVersionEO : null);
		return promoteActionVersionId;
	}

	private BCcDataId createPromoteActionVersion(
			BCiSessionUser aSessionUser,
			BCiChangedPromoteActionITO aChangedPromoteActionITO,
			BCiNewPromoteActionVersionITO aNewPromoteActionVersionITO,
			BCcPromoteActionVersionEO aSourcePromoteActionVersionEO) {

		BCiDaoManager daoManager = getDaoManager();

		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		BCcPromoteActionModificationContext promoteActionModificationContext = resolvePromoteActionModificationContext(aSessionUser);

		BCcPromoteActionEO promoteActionEO = promoteActionDAO.getPromoteAction(
				aChangedPromoteActionITO.getPromoteActionId(),
				LockMode.PESSIMISTIC_WRITE);
		BCcPromoteActionVersionEO promoteActionVersionEO = new BCcPromoteActionVersionEO();

		/* Updates the promote action */
		updatePromoteActionData(
				aSessionUser,
				promoteActionModificationContext,
				promoteActionEO,
				promoteActionVersionEO,
				aChangedPromoteActionITO);
		promoteActionEO.setChangeTimestamp(aChangedPromoteActionITO.getChangeTimestamp());
		promoteActionEO.setChangedBy(promoteActionModificationContext.getCurrentUser());
		promoteActionEO.setChangedAt(promoteActionModificationContext.getCurrentDate());

		promoteActionVersionEO.setPromoteAction(promoteActionEO);

		updatePromoteActionVersionData(
				aSessionUser,
				promoteActionModificationContext,
				promoteActionVersionEO,
				aNewPromoteActionVersionITO,
				aSourcePromoteActionVersionEO,
				false,
				false);

		promoteActionDAO.flush();
		promoteActionCoreService.updatePromoteActionStatistics(promoteActionVersionEO.getPromoteActionId());

		getEventLoggingScheduler().schedulePromoteActionVersionCreationLogEvent(promoteActionVersionEO);
		return promoteActionVersionEO.getPromoteActionVersionId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.MODIFY_PROMOTE_ACTION_VERSION, paramName = "aChangedPromoteActionVersionDataITO.promoteActionVersion.promoteActionVersionId")
	public BCiPromoteActionVersionModificationResultOTO modifyPromoteActionVersion(BCiChangedPromoteActionVersionDataITO aChangedPromoteActionVersionDataITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		BCiChangedPromoteActionITO changedPromoteActionITO = aChangedPromoteActionVersionDataITO.getPromoteAction();
		BCiChangedPromoteActionVersionITO changedPromoteActionVersionITO = aChangedPromoteActionVersionDataITO.getPromoteActionVersion();

		BCcPromoteActionEO promoteActionEO = promoteActionDAO.getPromoteAction(
				changedPromoteActionITO.getPromoteActionId(),
				LockMode.PESSIMISTIC_WRITE);

		BCcDataId promoteActionVersionId = changedPromoteActionVersionITO.getPromoteActionVersionId();
		BCcPromoteActionVersionEO promoteActionVersionEO = promoteActionDAO.getPromoteActionVersion(
				promoteActionVersionId,
				LockMode.PESSIMISTIC_WRITE);

		boolean promoteActionVersionPlanDataResetNecessary = resolveIsPromoteActionVersionPlanDataResetNecessary(
				sessionUser,
				promoteActionVersionEO,
				changedPromoteActionVersionITO);

		boolean isPromoteActionVersionTocDocumentsRegenerationNecessary = resolveIsPromoteActionVersionTocDocumentsRegenerationNecessary(
				promoteActionEO,
				changedPromoteActionITO);

		if (promoteActionVersionPlanDataResetNecessary && !aChangedPromoteActionVersionDataITO.isResetOfPromoteActionPlanEnabled()) {
			BCiPromoteActionVersionModificationResultOTO promoteActionVersionModificationResultOTO = promoteActionTOHelper.fillPromoteActionVersionModificationResultOTO(
					new BCcgdPromoteActionVersionModificationResultOTO(),
					false,
					true);

			return promoteActionVersionModificationResultOTO;
		}

		promoteActionEO.setChangeTimestamp(changedPromoteActionITO.getChangeTimestamp());
		promoteActionVersionEO.setChangeTimestamp(changedPromoteActionVersionITO.getChangeTimestamp());

		BCcPromoteActionModificationContext promoteActionModificationContext = resolvePromoteActionModificationContext(sessionUser);

		boolean promoteActionDataChanged = updatePromoteActionData(
				sessionUser,
				promoteActionModificationContext,
				promoteActionEO,
				promoteActionVersionEO,
				changedPromoteActionITO);
		boolean promoteActionVersionDataChanged = updatePromoteActionVersionData(
				sessionUser,
				promoteActionModificationContext,
				promoteActionVersionEO,
				changedPromoteActionVersionITO,
				null,
				isPromoteActionVersionTocDocumentsRegenerationNecessary,
				promoteActionVersionPlanDataResetNecessary);

		if (promoteActionDataChanged || promoteActionVersionDataChanged || promoteActionVersionPlanDataResetNecessary) {
			if (promoteActionVersionDataChanged) {
				promoteActionVersionEO.setChangedBy(promoteActionModificationContext.getCurrentUser());
				promoteActionVersionEO.setChangedAt(promoteActionModificationContext.getCurrentDate());
			}

			promoteActionEO.setChangedBy(promoteActionModificationContext.getCurrentUser());
			promoteActionEO.setChangedAt(promoteActionModificationContext.getCurrentDate());

			promoteActionDAO.flush();
			promoteActionCoreService.updatePromoteActionStatistics(promoteActionEO.getPromoteActionId());
		}

		BCiPromoteActionVersionModificationResultOTO promoteActionVersionModificationResultOTO = promoteActionTOHelper.fillPromoteActionVersionModificationResultOTO(
				new BCcgdPromoteActionVersionModificationResultOTO(),
				true,
				false);

		if (promoteActionDataChanged) {
			getEventLoggingScheduler().schedulePromoteActionModificationLogEvent(promoteActionEO);
		}
		if (promoteActionVersionDataChanged) {
			getEventLoggingScheduler().schedulePromoteActionVersionModificationLogEvent(promoteActionVersionEO);
		}
		return promoteActionVersionModificationResultOTO;
	}

	private boolean updatePromoteActionData(
			BCiSessionUser aSessionUser,
			BCcPromoteActionModificationContext aPromoteActionModificationContext,
			BCcPromoteActionEO aPromoteActionEO,
			BCcPromoteActionVersionEO aPromoteActionVersionEO,
			BCiPromoteActionITO aPromoteActionITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();

		List<String> promoteActionMandatoryFieldList = resolvePromoteActionMandatoryFieldList(aPromoteActionEO, false);
		validateMandatoryFields(aPromoteActionITO, promoteActionMandatoryFieldList);

		BCcDataId originalPlanningYearId = Optional.ofNullable(aPromoteActionEO.getPlanningYear())
				.map(BCcPlanningYearEO::getPlanningYearId).orElse(null);
		BCcDataId originalPromoteActionTypeId = Optional.ofNullable(aPromoteActionEO.getPromoteActionType())
				.map(BCcPromoteActionTypeEO::getPromoteActionTypeId).orElse(null);

		boolean changed = false;

		if (!BCsObjectUtils.objectsEqual(aPromoteActionEO.getPromoteActionName(), aPromoteActionITO.getPromoteActionName())) {
			aPromoteActionEO.setPromoteActionName(aPromoteActionITO.getPromoteActionName());
			changed = true;
		}

		validateValue(
				aPromoteActionITO.getPlanningYearId(),
				originalPlanningYearId,
				!BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_ENTITY.PLANNING_YEAR_ID_NULLABLE,
				() -> promoteActionSecurityResolver.resolvePromoteActionPlanningYearModificationPermissionLevel(
						aSessionUser,
						aPromoteActionEO.getPromoteActionId(),
						aPromoteActionVersionEO.getPromoteActionVersionId()),
				BCcgFacadeTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_BASE_DATA_OTO.PLANNING_YEAR);

		if (!BCsObjectUtils.objectsEqual(originalPlanningYearId, aPromoteActionITO.getPlanningYearId())) {
			BCcPlanningYearEO planningYearEO = planningDAO.getPlanningYear(aPromoteActionITO.getPlanningYearId(), LockMode.NONE);
			aPromoteActionEO.setPlanningYear(planningYearEO);
			changed = true;
		}

		validateValue(
				aPromoteActionITO.getPromoteActionTypeId(),
				originalPromoteActionTypeId,
				!BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_TYPE_ID_NULLABLE,
				() -> promoteActionSecurityResolver.resolvePromoteActionTypeModificationPermissionLevel(
						aSessionUser,
						aPromoteActionEO.getPromoteActionId(),
						aPromoteActionVersionEO.getPromoteActionVersionId()),
				BCcgFacadeTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_BASE_DATA_OTO.PROMOTE_ACTION_TYPE_ID);

		if (!BCsObjectUtils.objectsEqual(originalPromoteActionTypeId, aPromoteActionITO.getPromoteActionTypeId())) {
			BCcPromoteActionTypeEO promoteActionTypeEO = promoteActionDAO.getPromoteActionType(
					aPromoteActionITO.getPromoteActionTypeId(),
					LockMode.NONE);

			if (!promoteActionTypeEO.isActive()) {
				throw new IllegalArgumentException("Promote action type[" + promoteActionTypeEO.getPromoteActionTypeId() + "] is not active!");
			}

			aPromoteActionEO.setPromoteActionType(promoteActionTypeEO);
			changed = true;
		}

		BCcPromoteActionTypeEO promoteActionTypeEO = aPromoteActionEO.getPromoteActionType();
		BCnPromoteActionBudgetStrategyType promoteActionBudgetStrategyType = promoteActionTypeEO.getPromoteActionBudgetStrategyType();
		boolean isPlanningSheetBudgetStrategy = BCnPromoteActionBudgetStrategyType.PLANNING_SHEET.equals(promoteActionBudgetStrategyType);
		if (!isPlanningSheetBudgetStrategy) {
			aPromoteActionEO.setDataSourceType(null);
			aPromoteActionEO.setSalesType(null);
		}

		validateValue(
				aPromoteActionITO.getDataSourceType(),
				aPromoteActionEO.getDataSourceType(),
				isPlanningSheetBudgetStrategy || !BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_ENTITY.DATA_SOURCE_TYPE_NULLABLE,
				() -> promoteActionSecurityResolver.resolvePromoteActionDataSourceTypeModificationPermissionLevel(
						aSessionUser,
						aPromoteActionEO.getPromoteActionId(),
						aPromoteActionVersionEO.getPromoteActionVersionId(),
						promoteActionTypeEO.getPromoteActionTypeId()
				),
				BCcgFacadeTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_BASE_DATA_OTO.DATA_SOURCE_TYPE);

		if (!BCsObjectUtils.objectsEqual(aPromoteActionEO.getDataSourceType(), aPromoteActionITO.getDataSourceType())) {

			aPromoteActionEO.setDataSourceType(aPromoteActionITO.getDataSourceType());
			changed = true;
		}

		validateValue(
				aPromoteActionITO.getSalesType(),
				aPromoteActionEO.getSalesType(),
				isPlanningSheetBudgetStrategy || !BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_ENTITY.SALES_TYPE_NULLABLE,
				() -> promoteActionSecurityResolver.resolvePromoteActionSalesTypeModificationPermissionLevel(
						aSessionUser,
						aPromoteActionEO.getPromoteActionId(),
						aPromoteActionVersionEO.getPromoteActionVersionId(),
						promoteActionTypeEO.getPromoteActionTypeId()
				),
				BCcgFacadeTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_BASE_DATA_OTO.SALES_TYPE);

		if (!BCsObjectUtils.objectsEqual(aPromoteActionEO.getSalesType(), aPromoteActionITO.getSalesType())) {
			aPromoteActionEO.setSalesType(aPromoteActionITO.getSalesType());
			changed = true;
		}

		BCnPromoteActionCarBrand promoteActionCarBrand = aPromoteActionITO.getPromoteActionCarBrand();
		validatePromoteActionCarBrand(aSessionUser, aPromoteActionEO.getPlanningYear(), promoteActionCarBrand);

		validateValue(
				promoteActionCarBrand,
				aPromoteActionEO.getPromoteActionCarBrand(),
				!BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_CAR_BRAND_NULLABLE,
				() -> promoteActionSecurityResolver.resolvePromoteActionCarBrandModificationPermissionLevel(
						aSessionUser,
						aPromoteActionEO.getPromoteActionId(),
						aPromoteActionVersionEO.getPromoteActionVersionId()),
				BCcgFacadeTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_BASE_DATA_OTO.PROMOTE_ACTION_CAR_BRAND);

		if (!BCsObjectUtils.objectsEqual(aPromoteActionEO.getPromoteActionCarBrand(), promoteActionCarBrand)) {
			aPromoteActionEO.setPromoteActionCarBrand(promoteActionCarBrand);
			changed = true;
		}

		BCcBaselineBudgetEO baselineBudgetEO =
				aPromoteActionITO.getBaselineBudgetId() != null ? budgetDAO.getBaselineBudget(
						aPromoteActionITO.getBaselineBudgetId(),
						LockMode.NONE) : null;

		validateBaselineBudget(aPromoteActionEO.getPlanningYear(), aPromoteActionEO.getPromoteActionCarBrand(), baselineBudgetEO);
		if (!BCsObjectUtils.objectsEqual(aPromoteActionEO.getBaselineBudget(), baselineBudgetEO)) {
			aPromoteActionEO.setBaselineBudget(baselineBudgetEO);
			changed = true;
		}

		if (changed || aPromoteActionEO.getPromoteActionId() == null) {
			aPromoteActionEO.setChangedBy(aPromoteActionModificationContext.getCurrentUser());
			aPromoteActionEO.setChangedAt(aPromoteActionModificationContext.getCurrentDate());
		}

		if (aPromoteActionEO.getPromoteActionId() == null) {
			String promoteActionCode = systemDAO.generatePromoteActionCode(aPromoteActionEO.getPlanningYear().getYear());

			aPromoteActionEO.setPromoteActionCode(promoteActionCode);
			aPromoteActionEO.setCreatedBy(aPromoteActionModificationContext.getCurrentUser());
			aPromoteActionEO.setCreatedAt(aPromoteActionModificationContext.getCurrentDate());

			promoteActionDAO.insertPromoteAction(aPromoteActionEO);
		}

		return changed;
	}

	private void validatePromoteActionCarBrand(
			BCiSessionUser aSessionUser,
			BCcPlanningYearEO aPlanningYearEO,
			BCnPromoteActionCarBrand aPromoteActionCarBrand) {

		List<BCnPromoteActionCarBrand> carBrandList = resolveAvailablePromoteActionCarBrandList(
				aSessionUser,
				() -> aPlanningYearEO);

		if (!carBrandList.contains(aPromoteActionCarBrand)) {
			throw new IllegalArgumentException("Invalid promote action car brand [" + aPromoteActionCarBrand + "]!");
		}
	}

	private void validateBaselineBudget(
			BCcPlanningYearEO aPlanningYearEO,
			BCnPromoteActionCarBrand aPromoteActionCarBrand,
			BCcBaselineBudgetEO aBaselineBudgetEO) {

		if (aBaselineBudgetEO == null) {
			return;
		}

		if (aPlanningYearEO != null && !BCsObjectUtils.objectsEqual(aPlanningYearEO, aBaselineBudgetEO.getPlanningYear())) {
			throw new IllegalArgumentException("Invalid baseline budget! - wrong planning year");
		}
		BCnCarBrand carBrand = aPromoteActionCarBrand != null ? aPromoteActionCarBrand.getCarBrand() : null;
		if (carBrand != null && !BCsObjectUtils.objectsEqual(carBrand, aBaselineBudgetEO.getCarBrand())) {
			throw new IllegalArgumentException("Invalid baseline budget! - wrong car brand");
		}
	}

	private boolean updatePromoteActionVersionData(
			BCiSessionUser aSessionUser,
			BCcPromoteActionModificationContext aPromoteActionModificationContext,
			BCcPromoteActionVersionEO aPromoteActionVersionEO,
			BCiPromoteActionVersionITO aPromoteActionVersionITO,
			BCcPromoteActionVersionEO aSourcePromoteActionVersionEO,
			boolean aIsPromoteActionVersionTocDocumentsRegenerationNecessary,
			boolean aResetPromoteActionSectionData) {

		if (aSourcePromoteActionVersionEO != null && aPromoteActionVersionEO.getPromoteActionVersionId() != null) {
			throw new IllegalArgumentException("Source promote action version can be used only for a new promote action version");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcPromoteActionEO promoteActionEO = aPromoteActionVersionEO.getPromoteAction();
		BCcPlanningYearEO planningYearEO = promoteActionEO.getPlanningYear();

		BCcPromoteActionTypeEO promoteActionTypeEO = promoteActionEO.getPromoteActionType();
		BCnPromoteActionBudgetStrategyType promoteActionBudgetStrategyType = promoteActionTypeEO.getPromoteActionBudgetStrategyType();
		boolean isPlanningSheetBudgetStrategy = BCnPromoteActionBudgetStrategyType.PLANNING_SHEET.equals(promoteActionBudgetStrategyType);

		if (!isPlanningSheetBudgetStrategy) {
			aPromoteActionVersionEO.setVolumePlanningSheet(null);

			updateItemConditionCollection(
					BCnPermissionLevel.ENABLED,
					null,
					null,
					aPromoteActionVersionEO.getPromoteActionCarModelCollection(),
					(aCarModelId) -> {
						throw new IllegalStateException("The insert operation is not supported!");
					},
					promoteActionDAO::deletePromoteActionCarModel);

			updateItemConditionCollection(
					BCnPermissionLevel.ENABLED,
					null,
					null,
					aPromoteActionVersionEO.getPromoteActionCustomerCategoryCollection(),
					(aCustomerCategoryId) -> {
						throw new IllegalStateException("The insert operation is not supported!");
					},
					promoteActionDAO::deletePromoteActionCustomerCategory);

			updateItemConditionCollection(
					BCnPermissionLevel.ENABLED,
					null,
					null,
					aPromoteActionVersionEO.getPromoteActionExternalActionCollection(),
					(aExternalNadinActionDefinitionId) -> {
						throw new IllegalStateException("The insert operation is not supported");
					},
					promoteActionDAO::deletePromoteActionExternalAction);
		}

		Date validSince = normalizeValidSince(aSessionUser, aPromoteActionVersionITO.getValidSince());
		Date validUntil = normalizeValidUntil(aSessionUser, aPromoteActionVersionITO.getValidUntil());

		BCcPlanningInstrumentVersionEO volumeBasisVersionEO =
				aPromoteActionVersionITO.getVolumeBasisVersionId() == null ? null : planningDAO.getPlanningInstrumentVersion(
						aPromoteActionVersionITO.getVolumeBasisVersionId(),
						LockMode.NONE);

		/* validations */

		validateValue(
				validSince,
				aPromoteActionVersionEO.getValidSince(),
				!BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.VALID_SINCE_NULLABLE,
				() -> promoteActionSecurityResolver.resolvePromoteActionValidTimePeriodModificationPermissionLevel(
						aSessionUser,
						aPromoteActionVersionEO.getPromoteActionVersionId()),
				BCcgFacadeTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_BASE_DATA_OTO.VALID_SINCE);
		validateValue(
				validUntil,
				aPromoteActionVersionEO.getValidUntil(),
				!BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.VALID_UNTIL_NULLABLE,
				() -> promoteActionSecurityResolver.resolvePromoteActionValidTimePeriodModificationPermissionLevel(
						aSessionUser,
						aPromoteActionVersionEO.getPromoteActionVersionId()),
				BCcgFacadeTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_BASE_DATA_OTO.VALID_UNTIL);

		validateVolumeBasisVersion(
				volumeBasisVersionEO,
				aPromoteActionVersionEO,
				isPlanningSheetBudgetStrategy,
				() -> promoteActionSecurityResolver.resolvePromoteActionVolumeBasisModificationPermissionLevel(
						aSessionUser,
						aPromoteActionVersionEO.getPromoteActionVersionId(),
						promoteActionTypeEO.getPromoteActionTypeId()));

		validateCarModelCondition(
				aPromoteActionVersionITO.getCarModelCondition(),
				promoteActionEO,
				volumeBasisVersionEO,
				isPlanningSheetBudgetStrategy);

		validateCustomerCategoryCondition(
				aPromoteActionVersionITO.getCustomerCategoryCondition(),
				volumeBasisVersionEO,
				isPlanningSheetBudgetStrategy);

		validateExternalActionCondition(aPromoteActionVersionITO.getExternalActionCondition(), planningYearEO, isPlanningSheetBudgetStrategy);

		BCcVolumePlanningSheetEO volumePlanningSheetEO = volumeBasisVersionEO == null ? null : planningDAO.findVolumePlanningSheet(
				volumeBasisVersionEO.getPlanningInstrumentVersionId(),
				promoteActionEO.getDataSourceType());

		boolean baseDataChanged = false;

		if (!BCsObjectUtils.objectsEqual(validSince, aPromoteActionVersionEO.getValidSince())) {
			Integer year = BCsDateTimeUtils.createYearOfDate(
					validSince,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());

			if (!BCsObjectUtils.objectsEqual(year, planningYearEO.getYear())) {
				throw new IllegalArgumentException("Invalid promote action since date!");
			}

			aPromoteActionVersionEO.setValidSince(validSince);
			baseDataChanged = true;
		}

		if (!BCsObjectUtils.objectsEqual(validUntil, aPromoteActionVersionEO.getValidUntil())) {
			Integer year = BCsDateTimeUtils.createYearOfDate(
					validUntil,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());

			if (!BCsObjectUtils.objectsEqual(year, planningYearEO.getYear())) {
				throw new IllegalArgumentException("Invalid promote action until date!");
			}

			aPromoteActionVersionEO.setValidUntil(validUntil);
			baseDataChanged = true;
		}

		if (!BCsObjectUtils.objectsEqual(volumePlanningSheetEO, aPromoteActionVersionEO.getVolumePlanningSheet())) {

			aPromoteActionVersionEO.setVolumePlanningSheet(volumePlanningSheetEO);
			baseDataChanged = true;
		}

		if (aPromoteActionVersionEO.getPromoteActionVersionId() == null) {

			int maxVersionNumber = promoteActionEO.getPromoteActionVersionCollection().stream()
					.mapToInt(BCcPromoteActionVersionEO::getVersionNumber)
					.max().orElse(0);

			aPromoteActionVersionEO.setVersionNumber(++maxVersionNumber);
			aPromoteActionVersionEO.setPromoteActionVersionState(BCnPromoteActionVersionState.NOT_PUBLISHED);
			aPromoteActionVersionEO.setStateChangedBy(aPromoteActionModificationContext.getCurrentUser());
			aPromoteActionVersionEO.setStateChangedAt(aPromoteActionModificationContext.getCurrentDate());
			aPromoteActionVersionEO.setCreatedBy(aPromoteActionModificationContext.getCurrentUser());
			aPromoteActionVersionEO.setCreatedAt(aPromoteActionModificationContext.getCurrentDate());
			aPromoteActionVersionEO.setChangedBy(aPromoteActionModificationContext.getCurrentUser());
			aPromoteActionVersionEO.setChangedAt(aPromoteActionModificationContext.getCurrentDate());

			promoteActionDAO.insertPromoteActionVersion(aPromoteActionVersionEO);
			promoteActionCoreService.updateCurrentPromoteActionVersion(aPromoteActionVersionEO.getPromoteActionId());
		}

		BCnPermissionLevel promoteActionConditionModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionConditionModificationPermissionLevel(
				aSessionUser,
				aPromoteActionVersionEO.getPromoteActionVersionId(),
				promoteActionTypeEO.getPromoteActionTypeId());
		BCnPermissionLevel promoteActionExternalConditionModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionExternalConditionModificationPermissionLevel(
				aSessionUser,
				aPromoteActionVersionEO.getPromoteActionVersionId(),
				promoteActionTypeEO.getPromoteActionTypeId());

		boolean carModelConditionChanged = updateItemConditionCollection(
				promoteActionConditionModificationPermissionLevel,
				aPromoteActionVersionITO.getCarModelCondition(),
				e -> e,
				aPromoteActionVersionEO.getPromoteActionCarModelCollection(),
				(aCarModelId) -> {
					BCcCarModelEO carModelEO = carDAO.getCarModel(aCarModelId, LockMode.NONE);

					BCcPromoteActionCarModelEO promoteActionCarModelEO = new BCcPromoteActionCarModelEO();
					promoteActionCarModelEO.setCarModel(carModelEO);
					promoteActionCarModelEO.setPromoteActionVersion(aPromoteActionVersionEO);
					promoteActionDAO.insertPromoteActionCarModel(promoteActionCarModelEO);
				},
				promoteActionDAO::deletePromoteActionCarModel);

		boolean customerCategoryConditionChanged = updateItemConditionCollection(
				promoteActionConditionModificationPermissionLevel,
				aPromoteActionVersionITO.getCustomerCategoryCondition(),
				e -> e,
				aPromoteActionVersionEO.getPromoteActionCustomerCategoryCollection(),
				(aCustomerCategoryId) -> {
					BCcCustomerCategoryEO customerCategoryEO = customerDAO.getCustomerCategory(aCustomerCategoryId, LockMode.NONE);

					BCcPromoteActionCustomerCategoryEO promoteActionCustomerCategoryEO = new BCcPromoteActionCustomerCategoryEO();
					promoteActionCustomerCategoryEO.setCustomerCategory(customerCategoryEO);
					promoteActionCustomerCategoryEO.setPromoteActionVersion(aPromoteActionVersionEO);
					promoteActionDAO.insertPromoteActionCustomerCategory(promoteActionCustomerCategoryEO);
				},
				promoteActionDAO::deletePromoteActionCustomerCategory);

		boolean externalActionConditionChanged = updateItemConditionCollection(
				promoteActionExternalConditionModificationPermissionLevel,
				aPromoteActionVersionITO.getExternalActionCondition(),
				(aExternalConditionItem) -> {
					if (aExternalConditionItem.getExternalActionDefinitionId() != null) {
						return aExternalConditionItem.getExternalActionDefinitionId();
					}

					BCcExternalNadinActionDefinitionEO externalNadinActionDefinitionEO = findOrCreateExternalNadinActionDefinition(
							planningYearEO.getYear(),
							aExternalConditionItem.getExternalActionCode());
					return externalNadinActionDefinitionEO.getNadinActionDefinitionId();
				},
				aPromoteActionVersionEO.getPromoteActionExternalActionCollection(),
				(aExternalNadinActionDefinitionId) -> {
					BCcExternalNadinActionDefinitionEO externalNadinActionDefinitionEO = promoteActionDAO.getExternalNadinActionDefinition(
							aExternalNadinActionDefinitionId,
							LockMode.NONE);

					BCcPromoteActionExternalActionEO promoteActionExternalActionEO = new BCcPromoteActionExternalActionEO();
					promoteActionExternalActionEO.setNadinActionDefinition(externalNadinActionDefinitionEO);
					promoteActionExternalActionEO.setPromoteActionVersion(aPromoteActionVersionEO);
					promoteActionDAO.insertPromoteActionExternalAction(promoteActionExternalActionEO);
				},
				promoteActionDAO::deletePromoteActionExternalAction);


		/* Promote action section data */

		BCcPromoteActionSectionEO budgetPromoteActionSectionEO = aPromoteActionVersionEO.getPromoteActionSection(BCnPromoteActionSectionType.BUDGET);
		if (promoteActionBudgetStrategyType.isBudgetPlanSupported()) {
			if (budgetPromoteActionSectionEO == null || aResetPromoteActionSectionData) {
				updatePromoteActionSectionData(
						aPromoteActionModificationContext,
						aPromoteActionVersionEO,
						aSourcePromoteActionVersionEO,
						BCnPromoteActionSectionType.BUDGET
				);
			}
		}
		else if (budgetPromoteActionSectionEO != null) {
			promoteActionDAO.deletePromoteActionSection(budgetPromoteActionSectionEO);
		}

		BCcPromoteActionSectionEO tocPromoteActionSectionEO = aPromoteActionVersionEO.getPromoteActionSection(BCnPromoteActionSectionType.TOC);
		if (tocPromoteActionSectionEO == null || aResetPromoteActionSectionData) {
			updatePromoteActionSectionData(
					aPromoteActionModificationContext,
					aPromoteActionVersionEO,
					aSourcePromoteActionVersionEO,
					BCnPromoteActionSectionType.TOC
			);
		}

		if (aIsPromoteActionVersionTocDocumentsRegenerationNecessary) {
			updateTocSectionDocuments(aPromoteActionVersionEO);
		}

		return baseDataChanged || carModelConditionChanged || customerCategoryConditionChanged || externalActionConditionChanged;
	}

	private void updatePromoteActionSectionData(
			BCcPromoteActionModificationContext aPromoteActionModificationContext,
			BCcPromoteActionVersionEO aPromoteActionVersionEO,
			BCcPromoteActionVersionEO aSourcePromoteActionVersionEO,
			BCnPromoteActionSectionType aPromoteActionSectionType) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		BCcPromoteActionSectionEO promoteActionSectionEO = aPromoteActionVersionEO.getPromoteActionSection(aPromoteActionSectionType);
		if (promoteActionSectionEO == null) {
			BCnPromoteActionSectionState promoteActionSectionState = BCnPromoteActionSectionState.PROCESSING;

			if (aSourcePromoteActionVersionEO != null) {
				BCcPromoteActionSectionEO sourcePromoteActionSectionEO = aSourcePromoteActionVersionEO.getPromoteActionSection(
						aPromoteActionSectionType);
				promoteActionSectionState = sourcePromoteActionSectionEO.getPromoteActionSectionState();
			}

			promoteActionSectionEO = new BCcPromoteActionSectionEO();
			promoteActionSectionEO.setPromoteActionSectionType(aPromoteActionSectionType);
			promoteActionSectionEO.setPromoteActionVersion(aPromoteActionVersionEO);
			updateSectionState(promoteActionSectionEO, promoteActionSectionState, aPromoteActionModificationContext);

			promoteActionSectionEO = promoteActionDAO.insertPromoteActionSection(promoteActionSectionEO);
		}
		else if (!BCnPromoteActionSectionState.PROCESSING.equals(promoteActionSectionEO.getPromoteActionSectionState())) {
			updateSectionState(promoteActionSectionEO, BCnPromoteActionSectionState.PROCESSING, aPromoteActionModificationContext);
		}

		BCcPromoteActionSectionEO sourcePromoteActionSectionEO = Optional.ofNullable(aSourcePromoteActionVersionEO)
				.map(e -> e.getPromoteActionSection(aPromoteActionSectionType))
				.orElse(null);

		/* TOC text blocks and documents deletion analysis */
		boolean deleteTocTextBlocks;
		boolean deleteDocuments;
		Collection<BCcPromoteActionTocTextBlockEO> promoteActionTocTextBlockCollection = aPromoteActionVersionEO.getPromoteActionTocTextBlockCollection();
		if (BCnPromoteActionSectionType.TOC.equals(aPromoteActionSectionType) && sourcePromoteActionSectionEO == null) {
			BCcPromoteActionTypeEO promoteActionTypeEO = aPromoteActionVersionEO.getPromoteAction().getPromoteActionType();
			if (promoteActionTypeEO.isTocTextBlockSupported()) {
				deleteTocTextBlocks = false;
				deleteDocuments = promoteActionTocTextBlockCollection.isEmpty();
			}
			else {
				deleteTocTextBlocks = true;
				deleteDocuments = !promoteActionTocTextBlockCollection.isEmpty();
			}
		}
		else {
			deleteTocTextBlocks = true;
			deleteDocuments = true;
		}

		/* Reset/copy section documents */

		if (deleteDocuments) {
			List<BCcPromoteActionSectionDocumentEO> promoteActionSectionDocumentList = new ArrayList<>(promoteActionSectionEO.getPromoteActionSectionDocumentCollection());
			for (BCcPromoteActionSectionDocumentEO promoteActionSectionDocumentEO : promoteActionSectionDocumentList) {
				promoteActionDAO.deletePromoteActionSectionDocument(promoteActionSectionDocumentEO);
			}
		}

		if (sourcePromoteActionSectionEO != null) {
			Collection<BCcPromoteActionSectionDocumentEO> promoteActionSectionDocumentCollection = sourcePromoteActionSectionEO.getPromoteActionSectionDocumentCollection();
			for (BCcPromoteActionSectionDocumentEO sourcePromoteActionSectionDocumentEO : promoteActionSectionDocumentCollection) {
				BCcPromoteActionSectionDocumentEO promoteActionSectionDocumentEO = new BCcPromoteActionSectionDocumentEO();
				promoteActionSectionDocumentEO.setPromoteActionSection(promoteActionSectionEO);
				promoteActionSectionDocumentEO.setDocument(sourcePromoteActionSectionDocumentEO.getDocument());
				promoteActionSectionDocumentEO.setDocumentType(sourcePromoteActionSectionDocumentEO.getDocumentType());
				promoteActionSectionDocumentEO.setChangedBy(sourcePromoteActionSectionDocumentEO.getChangedBy());
				promoteActionSectionDocumentEO.setChangedAt(sourcePromoteActionSectionDocumentEO.getChangedAt());

				promoteActionDAO.insertPromoteActionSectionDocument(promoteActionSectionDocumentEO);
			}
		}

		if (BCnPromoteActionSectionType.BUDGET.equals(aPromoteActionSectionType)) {
			promoteActionSectionEO.setPlannedBudget(
					sourcePromoteActionSectionEO != null ? sourcePromoteActionSectionEO.getPlannedBudget() : null);
			promoteActionSectionEO.setPlannedVolumeValue(
					sourcePromoteActionSectionEO != null ? sourcePromoteActionSectionEO.getPlannedVolumeValue() : null);
			promoteActionTOResolver.updatePromoteActionBudgetPlanData(aPromoteActionVersionEO.getPromoteActionVersionId());
		}
		else if (BCnPromoteActionSectionType.TOC.equals(aPromoteActionSectionType)) {

			if (deleteTocTextBlocks) {
				aPromoteActionVersionEO.setTocDescription(null);

				List<BCcPromoteActionTocTextBlockEO> promoteActionTocTextBlockList = new ArrayList<>(promoteActionTocTextBlockCollection);
				promoteActionTocTextBlockList.forEach(promoteActionDAO::deletePromoteActionTocTextBlock);
			}

			if (aSourcePromoteActionVersionEO != null) {
				promoteActionDAO.flush();

				aPromoteActionVersionEO.setTocDescription(aSourcePromoteActionVersionEO.getTocDescription());
				for (BCcPromoteActionTocTextBlockEO sourcePromoteActionTocTextBlockEO : aSourcePromoteActionVersionEO.getPromoteActionTocTextBlockCollection()) {
					BCcPromoteActionTocTextBlockEO promoteActionTocTextBlockEO = new BCcPromoteActionTocTextBlockEO();
					promoteActionTocTextBlockEO.setPromoteActionVersion(aPromoteActionVersionEO);
					promoteActionTocTextBlockEO.setTocTextBlock(sourcePromoteActionTocTextBlockEO.getTocTextBlock());
					promoteActionTocTextBlockEO.setSortOrder(sourcePromoteActionTocTextBlockEO.getSortOrder());

					promoteActionDAO.insertPromoteActionTocTextBlock(promoteActionTocTextBlockEO);
				}
			}
		}
		else {
			throw new IllegalStateException("Unknown promote action section type [" + aPromoteActionSectionType + "]!");
		}

		/* Section approvals */

		List<BCcPromoteActionSectionApprovalData> defaultPromoteActionSectionApprovalList = resolveDefaultPromoteActionSectionApprovalList(
				aPromoteActionVersionEO,
				sourcePromoteActionSectionEO,
				aPromoteActionSectionType);

		Collection<BCcPromoteActionSectionApprovalEO> promoteActionSectionApprovalCollection = promoteActionSectionEO.getPromoteActionSectionApprovalCollection();

		AtomicInteger maxSortOrder = new AtomicInteger(promoteActionSectionApprovalCollection.stream()
				.map(BCcPromoteActionSectionApprovalEO::getSortOrder)
				.max(Comparator.comparingInt(sortOrder -> sortOrder))
				.orElse(0));
		maxSortOrder.addAndGet(defaultPromoteActionSectionApprovalList.size() + 1);

		Map<BCnUserRole, BCcPromoteActionSectionApprovalEO> currentPromoteActionSectionApprovalMap = promoteActionSectionApprovalCollection
				.stream()
				.peek(aPromoteActionSectionApprovalEO -> {
					int sortOrder = maxSortOrder.intValue();
					aPromoteActionSectionApprovalEO.setSortOrder(sortOrder);
					maxSortOrder.set(sortOrder + 1);
				})
				.collect(Collectors.toMap(
						aPromoteActionSectionApprovalEO -> aPromoteActionSectionApprovalEO.getUserRoleDefinition().getUserRole(),
						aPromoteActionSectionApprovalEO -> aPromoteActionSectionApprovalEO));

		promoteActionDAO.flush();

		int sortOrder = 0;
		boolean resetSectionState = false;
		for (BCcPromoteActionSectionApprovalData promoteActionSectionApprovalData : defaultPromoteActionSectionApprovalList) {
			BCcUserRoleDefinitionEO userRoleDefinitionEO = promoteActionSectionApprovalData.getUserRoleDefinition();
			BCnUserRole userRole = userRoleDefinitionEO.getUserRole();

			BCcPromoteActionSectionApprovalEO promoteActionSectionApprovalEO = currentPromoteActionSectionApprovalMap.remove(userRole);

			boolean isPromoteActionSectionApprovalNew = false;
			if (promoteActionSectionApprovalEO == null) {
				promoteActionSectionApprovalEO = new BCcPromoteActionSectionApprovalEO();
				promoteActionSectionApprovalEO.setPromoteActionSection(promoteActionSectionEO);
				promoteActionSectionApprovalEO.setUserRoleDefinition(userRoleDefinitionEO);
				isPromoteActionSectionApprovalNew = true;
			}

			BCnPromoteActionApprovalState approvalState;
			BCcUserEO changedBy;
			Date changedAt;
			BCcPromoteActionVersionEO approvedInPromoteActionVersionEO;

			BCcPromoteActionSectionApprovalEO sourcePromoteActionSectionApprovalEO = promoteActionSectionApprovalData.getSourcePromoteActionSectionApproval();
			if (sourcePromoteActionSectionApprovalEO == null) {
				approvalState = BCnPromoteActionApprovalState.PENDING;
				changedBy = null;
				changedAt = null;
				approvedInPromoteActionVersionEO = null;

				resetSectionState = true;
			}
			else {
				approvalState = sourcePromoteActionSectionApprovalEO.getApprovalState();
				changedBy = sourcePromoteActionSectionApprovalEO.getChangedBy();
				changedAt = sourcePromoteActionSectionApprovalEO.getChangedAt();
				approvedInPromoteActionVersionEO = sourcePromoteActionSectionApprovalEO.getApprovedInPromoteActionVersion();
			}

			promoteActionSectionApprovalEO.setApprovalState(approvalState);
			promoteActionSectionApprovalEO.setChangedBy(changedBy);
			promoteActionSectionApprovalEO.setChangedAt(changedAt);
			promoteActionSectionApprovalEO.setApprovedInPromoteActionVersion(approvedInPromoteActionVersionEO);
			promoteActionSectionApprovalEO.setSortOrder(sortOrder);

			sortOrder++;

			if (isPromoteActionSectionApprovalNew) {
				promoteActionDAO.insertPromoteActionSectionApproval(promoteActionSectionApprovalEO);
			}
		}
		if (resetSectionState) {
			updateSectionState(promoteActionSectionEO, BCnPromoteActionSectionState.PROCESSING, aPromoteActionModificationContext);
		}

		currentPromoteActionSectionApprovalMap.forEach((key, value) -> promoteActionDAO.deletePromoteActionSectionApproval(value));
	}

	private List<BCcPromoteActionSectionApprovalData> resolveDefaultPromoteActionSectionApprovalList(
			BCcPromoteActionVersionEO aPromoteActionVersionEO,
			BCcPromoteActionSectionEO aSourcePromoteActionSectionEO,
			BCnPromoteActionSectionType aPromoteActionSectionType) {

		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();
		final BCiPromoteActionParameterResolver promoteActionParameterResolver = getApplicationContext().getBean(
				BCiPromoteActionParameterResolver.class);

		BCcPromoteActionEO promoteActionEO = aPromoteActionVersionEO.getPromoteAction();
		BCcPromoteActionTypeEO promoteActionTypeEO = promoteActionEO.getPromoteActionType();
		BCcPromoteActionTypeGroupEO promoteActionTypeGroupEO = promoteActionTypeEO.getPromoteActionTypeGroup();

		BCcDataId promoteActionParameterId = promoteActionParameterResolver.resolvePromoteActionParameterId(
				aPromoteActionSectionType,
				promoteActionTypeGroupEO.getPromoteActionTypeGroupId(),
				promoteActionTypeEO.getPromoteActionTypeId());

		Map<BCnUserRole, BCcPromoteActionSectionApprovalEO> map = new HashMap<>();
		if (aSourcePromoteActionSectionEO != null) {
			map = aSourcePromoteActionSectionEO.getPromoteActionSectionApprovalCollection().stream()
					.collect(Collectors.toMap(
							promoteActionSectionApprovalEO -> promoteActionSectionApprovalEO.getUserRoleDefinition().getUserRole(),
							promoteActionSectionApprovalEO -> promoteActionSectionApprovalEO));
		}
		Map<BCnUserRole, BCcPromoteActionSectionApprovalEO> promoteActionSectionApprovalMap = map;

		List<BCcPromoteActionSectionApprovalData> promoteActionSectionApprovalDataList = new ArrayList<>();
		Set<BCnUserRole> userRoleSet = new HashSet<>();

		if (promoteActionParameterId != null) {
			BCcPromoteActionParameterEO promoteActionParameterEO = promoteActionDAO.getPromoteActionParameter(
					promoteActionParameterId,
					LockMode.NONE);

			Collection<BCcPromoteActionParameterApprovalUserRoleEO> promoteActionParameterApprovalUserRoleCollection
					= promoteActionParameterEO.getPromoteActionParameterApprovalUserRoleCollection();

			promoteActionParameterApprovalUserRoleCollection
					.stream()
					.sorted(Comparator.comparingInt(BCcPromoteActionParameterApprovalUserRoleEO::getSortOrder))
					.forEach(
							aPromoteActionParameterApprovalUserRoleEO -> {

								BCcUserRoleDefinitionEO userRoleDefinitionEO = aPromoteActionParameterApprovalUserRoleEO.getUserRoleDefinition();
								userRoleSet.add(userRoleDefinitionEO.getUserRole());

								BCcPromoteActionSectionApprovalData promoteActionSectionApprovalData = resolvePromoteActionSectionApprovalData(
										userRoleDefinitionEO,
										promoteActionSectionApprovalMap);
								promoteActionSectionApprovalDataList.add(promoteActionSectionApprovalData);
							});
		}

		if (!BCnPromoteActionBudgetStrategyType.PLANNING_SHEET.equals(promoteActionTypeEO.getPromoteActionBudgetStrategyType())) {
			return promoteActionSectionApprovalDataList;
		}

		BCcVolumePlanningSheetEO volumePlanningSheetEO = promoteActionTOResolver.resolveVolumePlanningSheet(aPromoteActionVersionEO);
		BCcCustomerCategoryStructureEO customerCategoryStructureEO = volumePlanningSheetEO.getCustomerCategoryStructure();
		BCcDataId customerCategoryStructureId = customerCategoryStructureEO.getCustomerCategoryStructureId();

		Collection<BCcPromoteActionCustomerCategoryEO> promoteActionCustomerCategoryCollection = aPromoteActionVersionEO.getPromoteActionCustomerCategoryCollection();
		Set<BCcDataId> customerCategoryIdSet = promoteActionCustomerCategoryCollection.stream()
				.map(BCcPromoteActionCustomerCategoryEO::getCustomerCategoryId)
				.collect(Collectors.toSet());

		if (customerCategoryIdSet.isEmpty()) {
			return promoteActionSectionApprovalDataList;
		}

		if (promoteActionParameterId != null) {
			customerCategoryCoreService.traverseCustomerCategoryStructure(
					customerCategoryStructureEO.getCustomerCategoryStructureId(),
					BCcCustomerCategoryIdHolder::new,
					(aCustomerCategoryId, aEffectiveCustomerCategoryStructureEO) -> {
						BCcDataId customerCategoryId = aCustomerCategoryId.getCustomerCategoryId();
						if (customerCategoryIdSet.contains(customerCategoryId)) {
							return true;
						}
						return false;
					},
					(aParent, aChild) -> {
						BCcDataId dataId = aParent.getCustomerCategoryId();
						if (dataId != null) {
							customerCategoryIdSet.add(dataId);
						}
					});

			List<BCcPromoteActionCustomerCategoryApprovalUserRoleEO> currentPromoteActionCustomerCategoryApprovalUserRoleList =
					promoteActionDAO.getPromoteActionCustomerCategoryApprovalUserRoleList(
							promoteActionParameterId, customerCategoryStructureId, customerCategoryIdSet);

			currentPromoteActionCustomerCategoryApprovalUserRoleList.stream()
					.filter(aPromoteActionCustomerCategoryApprovalUserRoleEO -> {
						BCnUserRole userRole = aPromoteActionCustomerCategoryApprovalUserRoleEO.getUserRoleDefinition().getUserRole();
						if (!userRoleSet.contains(userRole)) {
							userRoleSet.add(userRole);
							return true;
						}
						else {
							return false;
						}
					}).sorted(Comparator.comparing(aPromoteActionCustomerCategoryApprovalUserRoleEO -> BCsLocalizator.getText(
							aPromoteActionCustomerCategoryApprovalUserRoleEO.getUserRoleDefinition().getUserRole().getLocalizationKey())))
					.forEach(
							aPromoteActionCustomerCategoryApprovalUserRoleEO -> {
								BCcPromoteActionSectionApprovalData promoteActionSectionApprovalData = resolvePromoteActionSectionApprovalData(
										aPromoteActionCustomerCategoryApprovalUserRoleEO.getUserRoleDefinition(),
										promoteActionSectionApprovalMap);
								promoteActionSectionApprovalDataList.add(promoteActionSectionApprovalData);
							});
		}

		return promoteActionSectionApprovalDataList;
	}

	private BCcPromoteActionSectionApprovalData resolvePromoteActionSectionApprovalData(
			BCcUserRoleDefinitionEO aUserRoleDefinitionEO,
			Map<BCnUserRole, BCcPromoteActionSectionApprovalEO> aSourcePromoteActionSectionApprovalMap) {

		BCnUserRole userRole = aUserRoleDefinitionEO.getUserRole();
		BCcPromoteActionSectionApprovalEO sourcePromoteActionSectionApprovalEO = aSourcePromoteActionSectionApprovalMap.get(
				userRole);

		return new BCcPromoteActionSectionApprovalData(aUserRoleDefinitionEO, sourcePromoteActionSectionApprovalEO);
	}

	private boolean resolveIsPromoteActionVersionTocDocumentsRegenerationNecessary(
			BCcPromoteActionEO aPromoteActionEO,
			BCiPromoteActionITO aPromoteActionITO) {

		return !BCsObjectUtils.objectsEqual(aPromoteActionITO.getPromoteActionName(), aPromoteActionEO.getPromoteActionName());
	}

	private boolean resolveIsPromoteActionVersionPlanDataResetNecessary(
			BCiSessionUser aSessionUser,
			BCcPromoteActionVersionEO aPromoteActionVersionEO,
			BCiPromoteActionVersionITO aPromoteActionVersionITO) {

		boolean plannedDataExist = aPromoteActionVersionEO.getPromoteActionSectionCollection().stream().anyMatch(e -> {
			if (!e.getPromoteActionSectionDocumentCollection().isEmpty()) {
				return true;
			}
			if (e.getPlannedBudget() != null || e.getPlannedVolumeValue() != null) {
				return true;
			}
			if (!BCnPromoteActionSectionState.PROCESSING.equals(e.getPromoteActionSectionState())) {
				return true;
			}
			return false;
		});

		if (!plannedDataExist) {
			return false;
		}

		Date validSince = normalizeValidSince(aSessionUser, aPromoteActionVersionITO.getValidSince());
		Date validUntil = normalizeValidUntil(aSessionUser, aPromoteActionVersionITO.getValidUntil());
		BCcDataId originalVolumeBasisVersionId = Optional.ofNullable(aPromoteActionVersionEO.getVolumePlanningSheet())
				.map(BCcPlanningSheetEO::getPlanningInstrumentVersion)
				.map(BCcPlanningInstrumentVersionEO::getPlanningInstrumentVersionId)
				.orElse(null);

		if (!BCsObjectUtils.objectsEqual(validSince, aPromoteActionVersionEO.getValidSince())
				|| !BCsObjectUtils.objectsEqual(validUntil, aPromoteActionVersionEO.getValidUntil())
				|| !BCsObjectUtils.objectsEqual(originalVolumeBasisVersionId, aPromoteActionVersionITO.getVolumeBasisVersionId())) {
			return true;
		}

		boolean isCustomerCategoryConditionChanged = resolveIsPromoteActionConditionChanged(
				aPromoteActionVersionITO.getCustomerCategoryCondition(),
				e -> e,
				aPromoteActionVersionEO.getPromoteActionCustomerCategoryCollection());

		if (isCustomerCategoryConditionChanged) {
			return true;
		}

		boolean isCarModelConditionChanged = resolveIsPromoteActionConditionChanged(
				aPromoteActionVersionITO.getCarModelCondition(),
				e -> e,
				aPromoteActionVersionEO.getPromoteActionCarModelCollection());

		if (isCarModelConditionChanged) {
			return true;
		}

		boolean isExternalActionConditionChanged = resolveIsPromoteActionConditionChanged(
				aPromoteActionVersionITO.getExternalActionCondition(),
				BCiPromoteActionExternalActionConditionItemITO::getExternalActionDefinitionId,
				aPromoteActionVersionEO.getPromoteActionExternalActionCollection());

		return isExternalActionConditionChanged;
	}

	private <T> boolean resolveIsPromoteActionConditionChanged(
			BCiPromoteActionCommonConditionITO<T> aPromoteActionConditionITO,
			Function<T, BCcDataId> aPromoteActionConditionIdResolver,
			Collection<? extends BCiPromoteActionConditionEO> aPromoteActionConditionCollection) {

		Set<BCcDataId> originalConditionIdSet = aPromoteActionConditionCollection.stream()
				.map(BCiPromoteActionConditionEO::getConditionBaseEntityId)
				.collect(Collectors.toSet());

		List<T> conditionIdList = aPromoteActionConditionITO == null
				? Collections.emptyList()
				: aPromoteActionConditionITO.getConditionItemList();
		if (conditionIdList.size() != originalConditionIdSet.size()) {
			return true;
		}

		for (T conditionData : conditionIdList) {
			BCcDataId dataId = aPromoteActionConditionIdResolver.apply(conditionData);
			if (dataId == null) {
				return true;
			}

			boolean removed = originalConditionIdSet.remove(dataId);
			if (!removed) {
				return true;
			}
		}

		if (!originalConditionIdSet.isEmpty()) {
			return true;
		}
		return false;
	}

	private void validateVolumeBasisVersion(
			BCcPlanningInstrumentVersionEO aVolumeBasisVersionEO,
			BCcPromoteActionVersionEO aPromoteActionVersionEO,
			boolean aIsPlanningSheetBudgetStrategy,
			Supplier<BCnPermissionLevel> aPromoteActionVolumeBasisModificationPermissionLevelSupplier) {

		validateValue(
				aVolumeBasisVersionEO,
				Optional.ofNullable(aPromoteActionVersionEO.getVolumePlanningSheet())
						.map(BCcVolumePlanningSheetEO::getPlanningInstrumentVersion).orElse(null),
				aIsPlanningSheetBudgetStrategy || !BCcgTOConstraintMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.VOLUME_PLANNING_SHEET_ID_NULLABLE,
				aPromoteActionVolumeBasisModificationPermissionLevelSupplier,
				BCcgFacadeTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_VERSION_BASE_DATA_OTO.VOLUME_BASIS_VERSION);

		if (aVolumeBasisVersionEO == null) {
			return;
		}

		BCcPromoteActionEO promoteActionEO = aPromoteActionVersionEO.getPromoteAction();
		BCcPlanningYearEO planningYearEO = promoteActionEO.getPlanningYear();
		BCnDataSourceType dataSourceType = promoteActionEO.getDataSourceType();
		Collection<BCcPlanningSheetEO> planningSheetCollection = aVolumeBasisVersionEO.getPlanningSheetCollection();

		BCcPlanningSheetEO planningSheetEO = planningSheetCollection.stream()
				.filter(aPlanningSheetEO -> BCsObjectUtils.objectsEqual(aPlanningSheetEO.getDataSourceType(), dataSourceType)
						&& !aPlanningSheetEO.isDeleted())
				.findFirst()
				.orElseThrow(() -> new IllegalArgumentException(
						"No planning sheet was found for the planning instrument version [" + aVolumeBasisVersionEO.getPlanningInstrumentVersionId()
								+ "] and the data source type [" + dataSourceType + "]!"));

		if (BCnPlanningSheetState.DRAFT.equals(planningSheetEO.getState())) {
			throw new IllegalArgumentException(
					"The planning sheet [" + planningSheetEO.getPlanningSheetId() + "] can't be in the DRAFT state");
		}

		BCcPlanningInstrumentEO planningInstrumentEO = aVolumeBasisVersionEO.getPlanningInstrumentInput().getPlanningInstrument();
		BCnPlanningInstrumentType planningInstrumentType = planningInstrumentEO.getPlanningInstrumentType();

		if (!BCnPlanningInstrumentType.VOLUME_FORECAST.equals(planningInstrumentType) && !BCnPlanningInstrumentType.VOLUME_BUDGET.equals(
				planningInstrumentType)) {
			throw new IllegalArgumentException("Planning instrument with id: " + planningInstrumentEO.getPlanningInstrumentId().getValue()
					+ " connected to volumeBasisVersion hasn't VOLUME_FORECAST/VOLUME BUDGET type!");
		}
		if (!BCsObjectUtils.objectsEqual(planningInstrumentEO.getPlanningYear(), planningYearEO)) {
			throw new IllegalArgumentException("Planning instrument with id: " + planningInstrumentEO.getPlanningInstrumentId().getValue()
					+ " connected to volumeBasisVersion isn't connected to planningYear with id: " + planningYearEO.getPlanningYearId().getValue());
		}
	}

	private void validateCarModelCondition(
			BCiPromoteActionConditionITO aCarModelConditionITO,
			BCcPromoteActionEO aPromoteActionEO,
			BCcPlanningInstrumentVersionEO aVolumeBasisVersionEO,
			boolean aIsPlanningSheetBudgetStrategy) {

		List<BCcDataId> carModelIdList = aCarModelConditionITO == null ? null : aCarModelConditionITO.getConditionItemList();

		if (aIsPlanningSheetBudgetStrategy) {
			if (CollectionUtils.isEmpty(carModelIdList)) {
				throw new IllegalArgumentException("The car model condition is required!");
			}
		}
		else {
			if (CollectionUtils.isNotEmpty(carModelIdList)) {
				throw new IllegalArgumentException("The car model condition is not supported!");
			}
			return;
		}

		BCnPromoteActionCarBrand promoteActionCarBrand = aPromoteActionEO.getPromoteActionCarBrand();
		List<BCcCarModelEO> carModelList = resolveAvailableCarModelList(aVolumeBasisVersionEO, aPromoteActionEO.getDataSourceType(),
				promoteActionCarBrand);

		BCnCarBrand carBrand = promoteActionCarBrand.getCarBrand();
		Set<BCcDataId> carModelIdSet = carModelList.stream()
				.peek(aCarModelEO -> {
					if (carBrand != null && !carBrand.equals(aCarModelEO.getCarBrand())) {
						throw new IllegalStateException("All car models must belong to proper car brand [" + carBrand + "]!");
					}
				})
				.map(BCcCarModelEO::getCarModelId)
				.collect(Collectors.toSet());

		for (BCcDataId carModelId : carModelIdList) {
			if (!carModelIdSet.remove(carModelId)) {
				throw new IllegalArgumentException("Car model with id: " + carModelId.getValue() + " is not valid for the promote action!");
			}
		}
	}

	private void validateCustomerCategoryCondition(
			BCiPromoteActionConditionITO aCustomerCategoryConditionITO,
			BCcPlanningInstrumentVersionEO aVolumeBasisVersionEO,
			boolean aIsPlanningSheetBudgetStrategy) {

		List<BCcDataId> customerCategoryIdList =
				aCustomerCategoryConditionITO == null ? null : aCustomerCategoryConditionITO.getConditionItemList();

		if (aIsPlanningSheetBudgetStrategy) {
			if (CollectionUtils.isEmpty(customerCategoryIdList)) {
				throw new IllegalArgumentException("The customer category condition is required!");
			}
		}
		else {
			if (CollectionUtils.isNotEmpty(customerCategoryIdList)) {
				throw new IllegalArgumentException("The customer category condition is not supported!");
			}
			return;
		}

		BCcCustomerCategoryStructureEO customerCategoryStructureEO = aVolumeBasisVersionEO.getPlanningSheetCollection().stream()
				.map(BCcPlanningSheetEO::getCustomerCategoryStructure)
				.findFirst()
				.orElseThrow(() -> new IllegalStateException(
						"Planning instrument version with id: " + aVolumeBasisVersionEO.getPlanningInstrumentVersionId().getValue()
								+ " has no planning sheets"));

		customerCategoryTOResolver.validateCustomerCategorySelection(
				customerCategoryIdList,
				customerCategoryStructureEO.getCustomerCategoryStructureId(),
				true,
				false,
				null);
	}

	private void validateExternalActionCondition(
			BCiPromoteActionExternalActionConditionITO aExternalActionConditionITO,
			BCcPlanningYearEO aPlanningYearEO,
			boolean aIsPlanningSheetBudgetStrategy) {

		List<BCiPromoteActionExternalActionConditionItemITO> conditionItemList =
				aExternalActionConditionITO == null ? Collections.emptyList() : aExternalActionConditionITO.getConditionItemList();

		if (!aIsPlanningSheetBudgetStrategy) {
			if (CollectionUtils.isNotEmpty(conditionItemList)) {
				throw new IllegalArgumentException("The external action condition is not supported!");
			}
			return;
		}

		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();
		Set<String> externalNadinActionCodeSet = new HashSet<>();
		for (BCiPromoteActionExternalActionConditionItemITO promoteActionExternalActionConditionItemITO : conditionItemList) {

			BCcDataId externalActionDefinitionId = promoteActionExternalActionConditionItemITO.getExternalActionDefinitionId();
			String externalActionCode = promoteActionExternalActionConditionItemITO.getExternalActionCode();
			if ((externalActionDefinitionId == null) == (externalActionCode == null)) {
				throw new IllegalArgumentException(
						"Invalid external action definition. Exacty one of the id/code must be not null! [" + externalActionDefinitionId + "/"
								+ externalActionCode + "]");
			}

			if (externalActionDefinitionId != null) {
				BCcExternalNadinActionDefinitionEO externalNadinActionDefinitionEO = promoteActionDAO.getExternalNadinActionDefinition(
						externalActionDefinitionId,
						LockMode.NONE);
				externalActionCode = externalNadinActionDefinitionEO.getNadinActionCode();

				if (!BCsObjectUtils.objectsEqual(externalNadinActionDefinitionEO.getYear(), aPlanningYearEO.getYear())
						&& !BCsObjectUtils.objectsEqual(externalNadinActionDefinitionEO.getYear(), aPlanningYearEO.getYear() - 1)) {
					throw new IllegalArgumentException(
							"Invalid external action - invalid year. It should be [" + aPlanningYearEO.getYear() + "] but it is ["
									+ externalNadinActionDefinitionEO.getYear() + "]");
				}
			}

			boolean isUnique = externalNadinActionCodeSet.add(externalActionCode);
			if (!isUnique) {
				throw new IllegalArgumentException("Invalid external action conditions - duplicated action code [" + externalActionCode + "]");
			}
		}
	}

	private BCcExternalNadinActionDefinitionEO findOrCreateExternalNadinActionDefinition(Integer aYear, String aExternalActionCode) {

		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();

		BCcExternalNadinActionDefinitionEO externalNadinActionDefinitionEO = promoteActionDAO.findExternalNadinActionDefinition(
				aYear, aExternalActionCode
		);

		if (externalNadinActionDefinitionEO != null) {
			return externalNadinActionDefinitionEO;
		}

		externalNadinActionDefinitionEO = new BCcExternalNadinActionDefinitionEO();
		externalNadinActionDefinitionEO.setNadinActionCode(aExternalActionCode);
		externalNadinActionDefinitionEO.setYear(aYear);

		externalNadinActionDefinitionEO = promoteActionDAO.insertExternalNadinActionDefinition(externalNadinActionDefinitionEO);
		return externalNadinActionDefinitionEO;
	}

	private <T extends BCiPromoteActionConditionEO, S> boolean updateItemConditionCollection(
			BCnPermissionLevel aConditionModificationPermissionLevel,
			BCiPromoteActionCommonConditionITO<S> aPromoteActionCommonConditionITO,
			Function<S, BCcDataId> aConditionItemIdResolver,
			Collection<T> aItemCollection,
			Consumer<BCcDataId> aSetItem,
			Consumer<T> aDeleteItem) {

		boolean changed = false;
		if (aPromoteActionCommonConditionITO == null) {
			if (!aItemCollection.isEmpty()) {
				changed = true;
				Collection<T> copyItemCollection = new ArrayList<>(aItemCollection);
				for (T itemEO : copyItemCollection) {
					aDeleteItem.accept(itemEO);
				}
			}
		}
		else {
			List<S> conditionItemList = aPromoteActionCommonConditionITO.getConditionItemList();

			Map<BCcDataId, T> promoteActionCarModelMap = aItemCollection.stream()
					.collect(Collectors.toMap(BCiPromoteActionConditionEO::getConditionBaseEntityId, e -> e));

			for (S item : conditionItemList) {
				BCcDataId itemId = aConditionItemIdResolver.apply(item);
				T removed = promoteActionCarModelMap.remove(itemId);
				if (removed == null) {
					changed = true;
					aSetItem.accept(itemId);
				}
			}

			if (!promoteActionCarModelMap.isEmpty()) {
				changed = true;
				promoteActionCarModelMap.forEach((aKey, aValue) -> aDeleteItem.accept(aValue));
			}
		}

		if (!BCnPermissionLevel.ENABLED.equals(aConditionModificationPermissionLevel) && changed) {
			throw new IllegalArgumentException("The condition can not be modified! ");
		}

		return changed;
	}


	/* Promote action plan version */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.VIEW_PROMOTE_ACTION_PLAN_DATA, paramName = PROMOTE_ACTION_VERSION_ID_PARAM_NAME)
	public BCiPromoteActionPlanDataOTO getPromoteActionPlanData(BCcDataId aPromoteActionVersionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		BCcPromoteActionVersionEO promoteActionVersionEO = promoteActionDAO.getPromoteActionVersion(aPromoteActionVersionId, LockMode.NONE);

		BCcPromoteActionSectionEO budgetPromoteActionSectionEO = promoteActionVersionEO.getPromoteActionSection(BCnPromoteActionSectionType.BUDGET);
		BCcPromoteActionSectionEO tocPromoteActionSectionEO = promoteActionVersionEO.getPromoteActionSection(BCnPromoteActionSectionType.TOC);

		List<BCiPromoteActionApprovalItemOTO> budgetPromoteActionApprovalList = resolvePromoteActionApprovalList(
				sessionUser,
				budgetPromoteActionSectionEO);
		List<BCiPromoteActionApprovalItemOTO> tocPromoteActionApprovalList = resolvePromoteActionApprovalList(
				sessionUser,
				tocPromoteActionSectionEO);

		List<BCnPromoteActionSectionState> availableBudgetSectionStateList = resolveAvailableSectionStateList(budgetPromoteActionSectionEO);
		List<BCnPromoteActionSectionState> availableTocSectionStateList = resolveAvailableSectionStateList(tocPromoteActionSectionEO);

		BCnPermissionLevel budgetSectionDataViewingPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionBudgetSectionViewingPermissionLevel(
				sessionUser,
				aPromoteActionVersionId);
		BCnPermissionLevel budgetPlanTemplateGenerationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionBudgetPlanTemplateGenerationPermissionLevel(
				sessionUser,
				aPromoteActionVersionId);
		BCnPermissionLevel budgetPlanDocumentModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionBudgetPlanDocumentModificationPermissionLevel(
				sessionUser,
				aPromoteActionVersionId);
		BCnPermissionLevel simplePlanBudgetModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionSimplePlanModificationPermissionLevel(
				sessionUser,
				aPromoteActionVersionId);
		BCnPermissionLevel simplePlanVolumeValueModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionSimplePlanModificationPermissionLevel(
				sessionUser,
				aPromoteActionVersionId);
		BCnPermissionLevel tocSectionDataViewingPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionTocSectionViewingPermissionLevel(
				sessionUser,
				aPromoteActionVersionId);
		BCnPermissionLevel tocInternalDocumentModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionTocInternalDocumentModificationPermissionLevel(
				sessionUser,
				aPromoteActionVersionId);
		BCnPermissionLevel tocDealerDocumentModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionTocDealerDocumentModificationPermissionLevel(
				sessionUser,
				aPromoteActionVersionId);
		BCnPermissionLevel tocCustomerDocumentModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionTocCustomerDocumentModificationPermissionLevel(
				sessionUser,
				aPromoteActionVersionId);
		BCnPermissionLevel promoteActionPlanDataModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionPlanDataModificationPermissionLevel(
				sessionUser,
				aPromoteActionVersionId);

		BCiPromoteActionPlanDataOTO promoteActionPlanDataOTO = promoteActionTOHelper.fillPromoteActionPromoteActionPlanDataOTO(
				new BCcgdPromoteActionPlanDataOTO(),
				promoteActionVersionEO,
				budgetPromoteActionSectionEO,
				tocPromoteActionSectionEO,
				budgetPromoteActionApprovalList,
				tocPromoteActionApprovalList,
				availableBudgetSectionStateList,
				availableTocSectionStateList,
				budgetSectionDataViewingPermissionLevel,
				budgetPlanTemplateGenerationPermissionLevel,
				budgetPlanDocumentModificationPermissionLevel,
				simplePlanBudgetModificationPermissionLevel,
				simplePlanVolumeValueModificationPermissionLevel,
				tocSectionDataViewingPermissionLevel,
				tocInternalDocumentModificationPermissionLevel,
				tocDealerDocumentModificationPermissionLevel,
				tocCustomerDocumentModificationPermissionLevel,
				promoteActionPlanDataModificationPermissionLevel);

		return promoteActionPlanDataOTO;
	}

	private List<BCnPromoteActionSectionState> resolveAvailableSectionStateList(BCcPromoteActionSectionEO aPromoteActionSectionEO) {

		if (aPromoteActionSectionEO == null) {
			return Collections.emptyList();
		}

		BCnPromoteActionSectionState promoteActionSectionState = aPromoteActionSectionEO.getPromoteActionSectionState();

		List<BCnPromoteActionSectionState> actionSectionStateList;
		if (BCnPromoteActionSectionState.PROCESSING.equals(promoteActionSectionState)) {
			boolean isPromoteActionSectionReadyForApproval = resolveIsPromoteActionSectionReadyForApproval(aPromoteActionSectionEO);
			if (isPromoteActionSectionReadyForApproval) {
				actionSectionStateList = List.of(
						BCnPromoteActionSectionState.PROCESSING,
						BCnPromoteActionSectionState.READY_FOR_RELEASE);
			}
			else {
				actionSectionStateList = List.of(BCnPromoteActionSectionState.PROCESSING);
			}
		}
		else if (BCnPromoteActionSectionState.READY_FOR_RELEASE.equals(promoteActionSectionState)) {
			boolean isAllApproved = aPromoteActionSectionEO.getPromoteActionSectionApprovalCollection().stream()
					.map(BCcPromoteActionSectionApprovalEO::getApprovalState)
					.allMatch(e -> e.equals(BCnPromoteActionApprovalState.APPROVED));

			if (isAllApproved) {
				actionSectionStateList = List.of(
						BCnPromoteActionSectionState.PROCESSING,
						BCnPromoteActionSectionState.READY_FOR_RELEASE,
						BCnPromoteActionSectionState.RELEASED);
			}
			else {
				actionSectionStateList = List.of(
						BCnPromoteActionSectionState.PROCESSING,
						BCnPromoteActionSectionState.READY_FOR_RELEASE);
			}
		}
		else if (BCnPromoteActionSectionState.RELEASED.equals(promoteActionSectionState)) {
			actionSectionStateList = List.of(BCnPromoteActionSectionState.PROCESSING, BCnPromoteActionSectionState.RELEASED);
		}
		else {
			throw new IllegalArgumentException("Unsupported section state [" + promoteActionSectionState + "]");
		}

		return actionSectionStateList;
	}

	private boolean resolveIsPromoteActionSectionReadyForApproval(
			BCcPromoteActionSectionEO aPromoteActionSectionEO) {

		BCnPromoteActionSectionType promoteActionSectionType = aPromoteActionSectionEO.getPromoteActionSectionType();

		if (BCnPromoteActionSectionType.TOC.equals(promoteActionSectionType)) {
			BCcPromoteActionSectionDocumentEO promoteActionSectionDocumentEO = aPromoteActionSectionEO.getPromoteActionSectionDocument(
					BCnPromoteActionSectionDocumentType.DEALER);
			if (promoteActionSectionDocumentEO == null) {
				return false;
			}
		}
		else if (BCnPromoteActionSectionType.BUDGET.equals(promoteActionSectionType)) {

			BCcPromoteActionVersionEO promoteActionVersionEO = aPromoteActionSectionEO.getPromoteActionVersion();
			BCcPromoteActionEO promoteActionEO = promoteActionVersionEO.getPromoteAction();
			BCcPromoteActionTypeEO promoteActionTypeEO = promoteActionEO.getPromoteActionType();
			BCnPromoteActionBudgetStrategyType promoteActionBudgetStrategyType = promoteActionTypeEO.getPromoteActionBudgetStrategyType();

			if (BCnPromoteActionBudgetStrategyType.PLANNING_SHEET.equals(promoteActionBudgetStrategyType)) {
				BCcPromoteActionSectionDocumentEO promoteActionSectionDocumentEO = aPromoteActionSectionEO.getPromoteActionSectionDocument(
						BCnPromoteActionSectionDocumentType.BUDGET_PLAN);
				if (promoteActionSectionDocumentEO == null) {
					return false;
				}
			}
			else if (BCnPromoteActionBudgetStrategyType.SIMPLE.equals(promoteActionBudgetStrategyType)) {
				if (aPromoteActionSectionEO.getPlannedBudget() == null || aPromoteActionSectionEO.getPlannedVolumeValue() == null) {
					return false;
				}
			}
			else {
				throw new IllegalStateException("Invalid strategy!");
			}
		}
		else {
			throw new IllegalStateException("Invalid section type!");
		}
		return true;
	}

	private List<BCiPromoteActionApprovalItemOTO> resolvePromoteActionApprovalList(
			BCiSessionUser aSessionUser,
			BCcPromoteActionSectionEO aPromoteActionSectionEO) {

		if (aPromoteActionSectionEO == null) {
			return Collections.emptyList();
		}

		List<BCiPromoteActionApprovalItemOTO> promoteActionApprovalItemList = aPromoteActionSectionEO.getPromoteActionSectionApprovalCollection().stream()
				.map(e -> {

					BCnPermissionLevel approvalStateModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionApprovalStateModificationPermissionLevel(
							aSessionUser,
							e.getPromoteActionSectionApprovalId());

					BCiPromoteActionApprovalItemOTO promoteActionApprovalItemOTO = promoteActionTOHelper.fillPromoteActionApprovalItemOTO(
							new BCcgdPromoteActionApprovalItemOTO(),
							e,
							approvalStateModificationPermissionLevel);
					return promoteActionApprovalItemOTO;
				})
				.collect(Collectors.toList());

		return promoteActionApprovalItemList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.MODIFY_PROMOTE_ACTION_PLAN_DATA, paramName = "aPromoteActionPlanDataITO.promoteActionVersionId")
	public BCiPromoteActionPlanModificationResultOTO modifyPromoteActionPlanData(BCiPromoteActionPlanDataITO aPromoteActionPlanDataITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		BCcPromoteActionVersionEO promoteActionVersionEO = promoteActionDAO.getPromoteActionVersion(
				aPromoteActionPlanDataITO.getPromoteActionVersionId(),
				LockMode.PESSIMISTIC_WRITE);

		BCcPromoteActionSectionEO budgetPromoteActionSectionEO = promoteActionVersionEO.getPromoteActionSection(BCnPromoteActionSectionType.BUDGET);
		BCcPromoteActionSectionEO tocPromoteActionSectionEO = promoteActionVersionEO.getPromoteActionSection(BCnPromoteActionSectionType.TOC);

		Map<BCnPromoteActionSectionType, Boolean> approvalResetMap = Stream.of(
						budgetPromoteActionSectionEO,
						tocPromoteActionSectionEO)
				.filter(Objects::nonNull)
				.collect(Collectors.toMap(
						BCcPromoteActionSectionEO::getPromoteActionSectionType,
						e -> resolveIsPromoteActionApprovalResetNecessary(e, aPromoteActionPlanDataITO)));

		boolean isBudgetApprovalResetNecessary = approvalResetMap.getOrDefault(BCnPromoteActionSectionType.BUDGET, false);
		boolean isTocApprovalResetNecessary = approvalResetMap.getOrDefault(BCnPromoteActionSectionType.TOC, false);

		if ((isBudgetApprovalResetNecessary || isTocApprovalResetNecessary)
				&& !aPromoteActionPlanDataITO.isResetOfAllPromoteActionApprovalsEnabled()) {

			BCiPromoteActionPlanModificationResultOTO promoteActionPlanModificationResultOTO =
					promoteActionTOHelper.fillPromoteActionPlanModificationResultOTO(
							new BCcgdPromoteActionPlanModificationResultOTO(),
							false,
							true);

			return promoteActionPlanModificationResultOTO;
		}
		BCcPromoteActionModificationContext promoteActionModificationContext = resolvePromoteActionModificationContext(sessionUser);

		boolean changed = updateBudgetSectionData(
				sessionUser,
				promoteActionModificationContext,
				promoteActionVersionEO,
				budgetPromoteActionSectionEO,
				aPromoteActionPlanDataITO,
				isBudgetApprovalResetNecessary);
		changed = updateTocSectionData(
				sessionUser,
				promoteActionModificationContext,
				promoteActionVersionEO,
				tocPromoteActionSectionEO,
				aPromoteActionPlanDataITO,
				isTocApprovalResetNecessary) || changed;

		if (!BCsObjectUtils.objectsEqual(
				promoteActionVersionEO.getPromoteActionVersionState(),
				aPromoteActionPlanDataITO.getPromoteActionVersionState())) {

			validatePromoteActionVersionState(promoteActionVersionEO, aPromoteActionPlanDataITO);

			if (BCnPromoteActionVersionState.PUBLISHED.equals(aPromoteActionPlanDataITO.getPromoteActionVersionState())) {
				BCcPromoteActionEO promoteActionEO = promoteActionVersionEO.getPromoteAction();
				promoteActionEO.getPromoteActionVersionCollection().stream()
						.filter(e -> BCnPromoteActionVersionState.PUBLISHED.equals(e.getPromoteActionVersionState()))
						.forEach(e -> e.setPromoteActionVersionState(BCnPromoteActionVersionState.PREVIOUSLY_PUBLISHED));

				promoteActionVersionEO.setPublishedBy(promoteActionModificationContext.getCurrentUser());
				promoteActionVersionEO.setPublishedAt(promoteActionModificationContext.getCurrentDate());
			}

			promoteActionVersionEO.setPromoteActionVersionState(aPromoteActionPlanDataITO.getPromoteActionVersionState());
			promoteActionVersionEO.setStateChangedBy(promoteActionModificationContext.getCurrentUser());
			promoteActionVersionEO.setStateChangedAt(promoteActionModificationContext.getCurrentDate());
			promoteActionCoreService.updateCurrentPromoteActionVersion(promoteActionVersionEO.getPromoteActionId());

			changed = true;
		}

		if (changed) {
			promoteActionVersionEO.setChangedBy(promoteActionModificationContext.getCurrentUser());
			promoteActionVersionEO.setChangedAt(promoteActionModificationContext.getCurrentDate());

			promoteActionDAO.flush();
			promoteActionCoreService.updatePromoteActionStatistics(promoteActionVersionEO.getPromoteActionId());
		}

		BCiPromoteActionPlanModificationResultOTO promoteActionPlanModificationResultOTO =
				promoteActionTOHelper.fillPromoteActionPlanModificationResultOTO(
						new BCcgdPromoteActionPlanModificationResultOTO(),
						true,
						false);

		return promoteActionPlanModificationResultOTO;
	}

	private boolean updateBudgetSectionData(
			BCiSessionUser aSessionUser,
			BCcPromoteActionModificationContext aPromoteActionModificationContext,
			BCcPromoteActionVersionEO aPromoteActionVersionEO,
			BCcPromoteActionSectionEO aBudgetPromoteActionSectionEO,
			BCiPromoteActionPlanDataITO aPromoteActionPlanDataITO,
			boolean aResetApprovals) {

		if (aBudgetPromoteActionSectionEO == null) {
			if (aPromoteActionPlanDataITO.getBudgetSectionState() != null || aPromoteActionPlanDataITO.getBudgetPlanDocumentId() != null
					|| aPromoteActionPlanDataITO.getSimplePlanBudget() != null || aPromoteActionPlanDataITO.getSimplePlanVolumeValue() != null) {
				throw new IllegalArgumentException("Budget values can not be modified!");
			}

			return false;
		}

		// Validation
		BCnPermissionLevel budgetPlanDocumentModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionBudgetPlanDocumentModificationPermissionLevel(
				aSessionUser,
				aPromoteActionVersionEO.getPromoteActionVersionId());
		BCnPermissionLevel simplePlanModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionSimplePlanModificationPermissionLevel(
				aSessionUser,
				aPromoteActionVersionEO.getPromoteActionVersionId());

		validateValue(
				aPromoteActionPlanDataITO.getBudgetPlanDocumentId(),
				resolvePromoteActionSectionDocumentId(aBudgetPromoteActionSectionEO, BCnPromoteActionSectionDocumentType.BUDGET_PLAN),
				false,
				budgetPlanDocumentModificationPermissionLevel,
				BCcgFacadeTOMetadata.PLANNING_MONETARY_ACTION_PLAN_PROMOTE_ACTION_PLAN_DATA_OTO.BUDGET_PLAN_DOCUMENT);
		validateValue(
				aPromoteActionPlanDataITO.getSimplePlanBudget(),
				aBudgetPromoteActionSectionEO.getPlannedBudget(),
				!BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.PLANNED_BUDGET_NULLABLE,
				simplePlanModificationPermissionLevel,
				BCcgFacadeTOMetadata.PLANNING_MONETARY_ACTION_PLAN_PROMOTE_ACTION_PLAN_DATA_OTO.SIMPLE_PLAN_BUDGET);
		validateValue(
				aPromoteActionPlanDataITO.getSimplePlanVolumeValue(),
				aBudgetPromoteActionSectionEO.getPlannedVolumeValue(),
				!BCcgMetadata.DPA_PROMOTE_ACTION_SECTION_ENTITY.PLANNED_VOLUME_VALUE_NULLABLE,
				simplePlanModificationPermissionLevel,
				BCcgFacadeTOMetadata.PLANNING_MONETARY_ACTION_PLAN_PROMOTE_ACTION_PLAN_DATA_OTO.SIMPLE_PLAN_VOLUME_VALUE);

		boolean changed = false;

		if (!BCsObjectUtils.objectsEqual(
				aBudgetPromoteActionSectionEO.getPromoteActionSectionState(),
				aPromoteActionPlanDataITO.getBudgetSectionState())) {

			validatePromoteActionSectionState(
					aBudgetPromoteActionSectionEO,
					aPromoteActionPlanDataITO);

			updateSectionState(
					aBudgetPromoteActionSectionEO,
					aPromoteActionPlanDataITO.getBudgetSectionState(),
					aPromoteActionModificationContext);

			changed = true;
		}

		changed = updateValue(
				aPromoteActionPlanDataITO.getSimplePlanBudget(),
				aBudgetPromoteActionSectionEO.getPlannedBudget(),
				aBudgetPromoteActionSectionEO::setPlannedBudget,
				changed);
		changed = updateValue(
				aPromoteActionPlanDataITO.getSimplePlanVolumeValue(),
				aBudgetPromoteActionSectionEO.getPlannedVolumeValue(),
				aBudgetPromoteActionSectionEO::setPlannedVolumeValue,
				changed);

		changed = updatePromoteActionSectionDocument(
				aPromoteActionModificationContext,
				aPromoteActionPlanDataITO.getBudgetPlanDocumentId(),
				aBudgetPromoteActionSectionEO,
				BCnPromoteActionSectionDocumentType.BUDGET_PLAN) || changed;

		promoteActionTOResolver.updatePromoteActionBudgetPlanData(aPromoteActionVersionEO.getPromoteActionVersionId());

		if (aResetApprovals) {
			resetOfAllPromoteActionApprovals(aBudgetPromoteActionSectionEO);
			changed = true;
		}

		return changed;
	}

	private boolean updateTocSectionData(
			BCiSessionUser aSessionUser,
			BCcPromoteActionModificationContext aPromoteActionModificationContext,
			BCcPromoteActionVersionEO aPromoteActionVersionEO,
			BCcPromoteActionSectionEO aTocPromoteActionSectionEO,
			BCiPromoteActionPlanDataITO aPromoteActionPlanDataITO,
			boolean aResetApprovals) {

		if (aTocPromoteActionSectionEO == null) {
			if (aPromoteActionPlanDataITO.getTocSectionState() != null || aPromoteActionPlanDataITO.getTocDealerDocumentId() != null
					|| aPromoteActionPlanDataITO.getTocInternalDocumentId() != null) {
				throw new IllegalArgumentException("TOC values can not be modified!");
			}
			return false;
		}

		// Validation
		BCnPermissionLevel tocInternalDocumentModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionTocInternalDocumentModificationPermissionLevel(
				aSessionUser,
				aPromoteActionVersionEO.getPromoteActionVersionId());
		BCnPermissionLevel tocDealerDocumentModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionTocDealerDocumentModificationPermissionLevel(
				aSessionUser,
				aPromoteActionVersionEO.getPromoteActionVersionId());
		BCnPermissionLevel tocCustomerDocumentModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionTocCustomerDocumentModificationPermissionLevel(
				aSessionUser,
				aPromoteActionVersionEO.getPromoteActionVersionId());

		validateValue(
				aPromoteActionPlanDataITO.getTocInternalDocumentId(),
				resolvePromoteActionSectionDocumentId(aTocPromoteActionSectionEO, BCnPromoteActionSectionDocumentType.INTERNAL),
				false,
				tocInternalDocumentModificationPermissionLevel,
				BCcgFacadeTOMetadata.PLANNING_MONETARY_ACTION_PLAN_PROMOTE_ACTION_PLAN_DATA_OTO.TOC_INTERNAL_DOCUMENT);
		validateValue(
				aPromoteActionPlanDataITO.getTocDealerDocumentId(),
				resolvePromoteActionSectionDocumentId(aTocPromoteActionSectionEO, BCnPromoteActionSectionDocumentType.DEALER),
				false,
				tocDealerDocumentModificationPermissionLevel,
				BCcgFacadeTOMetadata.PLANNING_MONETARY_ACTION_PLAN_PROMOTE_ACTION_PLAN_DATA_OTO.TOC_DEALER_DOCUMENT);
		validateValue(
				aPromoteActionPlanDataITO.getTocCustomerDocumentId(),
				resolvePromoteActionSectionDocumentId(aTocPromoteActionSectionEO, BCnPromoteActionSectionDocumentType.CUSTOMER),
				false,
				tocCustomerDocumentModificationPermissionLevel,
				BCcgFacadeTOMetadata.PLANNING_MONETARY_ACTION_PLAN_PROMOTE_ACTION_PLAN_DATA_OTO.TOC_CUSTOMER_DOCUMENT);

		boolean changed = false;

		if (!BCsObjectUtils.objectsEqual(
				aTocPromoteActionSectionEO.getPromoteActionSectionState(),
				aPromoteActionPlanDataITO.getTocSectionState())) {

			validatePromoteActionSectionState(
					aTocPromoteActionSectionEO,
					aPromoteActionPlanDataITO);

			updateSectionState(aTocPromoteActionSectionEO, aPromoteActionPlanDataITO.getTocSectionState(), aPromoteActionModificationContext);

			changed = true;
		}

		if (aResetApprovals) {
			resetOfAllPromoteActionApprovals(aTocPromoteActionSectionEO);
			changed = true;
		}

		changed = updatePromoteActionSectionDocument(
				aPromoteActionModificationContext,
				aPromoteActionPlanDataITO.getTocInternalDocumentId(),
				aTocPromoteActionSectionEO,
				BCnPromoteActionSectionDocumentType.INTERNAL) || changed;
		changed = updatePromoteActionSectionDocument(
				aPromoteActionModificationContext,
				aPromoteActionPlanDataITO.getTocDealerDocumentId(),
				aTocPromoteActionSectionEO,
				BCnPromoteActionSectionDocumentType.DEALER) || changed;
		changed = updatePromoteActionSectionDocument(
				aPromoteActionModificationContext,
				aPromoteActionPlanDataITO.getTocCustomerDocumentId(),
				aTocPromoteActionSectionEO,
				BCnPromoteActionSectionDocumentType.CUSTOMER) || changed;

		return changed;
	}

	private void updateSectionState(
			BCcPromoteActionSectionEO aPromoteActionSectionEO,
			BCnPromoteActionSectionState aPromoteActionSectionState,
			BCcPromoteActionModificationContext aPromoteActionModificationContext) {
		aPromoteActionSectionEO.setStateChangedBy(aPromoteActionModificationContext.getCurrentUser());
		aPromoteActionSectionEO.setStateChangedAt(aPromoteActionModificationContext.getCurrentDate());
		aPromoteActionSectionEO.setPromoteActionSectionState(aPromoteActionSectionState);
	}

	private BCcDataId resolvePromoteActionSectionDocumentId(
			BCcPromoteActionSectionEO aPromoteActionSectionEO,
			BCnPromoteActionSectionDocumentType aPromoteActionSectionDocumentType) {

		BCcDataId documentId = Optional.ofNullable(aPromoteActionSectionEO)
				.map(section -> aPromoteActionSectionEO.getPromoteActionSectionDocument(aPromoteActionSectionDocumentType))
				.map(BCcPromoteActionSectionDocumentEO::getDocument)
				.map(BCcDocumentEO::getDocumentId)
				.orElse(null);

		return documentId;
	}

	private boolean updatePromoteActionSectionDocument(
			BCcPromoteActionModificationContext aPromoteActionModificationContext,
			BCcDataId aNewDocumentId,
			BCcPromoteActionSectionEO aPromoteActionSectionEO,
			BCnPromoteActionSectionDocumentType aDocumentType) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();
		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();

		BCcPromoteActionSectionDocumentEO promoteActionSectionDocumentEO = aPromoteActionSectionEO.getPromoteActionSectionDocument(
				aDocumentType);

		if (promoteActionSectionDocumentEO != null) {
			if (aNewDocumentId == null) {
				promoteActionDAO.deletePromoteActionSectionDocument(promoteActionSectionDocumentEO);
				return true;
			}
			else {
				BCcDocumentEO documentEO = promoteActionSectionDocumentEO.getDocument();
				if (BCsObjectUtils.objectsEqual(documentEO.getDocumentId(), aNewDocumentId)) {
					return false;
				}
			}
		}
		else {
			if (aNewDocumentId == null) {
				return false;
			}

			promoteActionSectionDocumentEO = new BCcPromoteActionSectionDocumentEO();
			promoteActionSectionDocumentEO.setPromoteActionSection(aPromoteActionSectionEO);
			promoteActionSectionDocumentEO.setDocumentType(aDocumentType);
		}

		BCcDocumentEO documentEO = resourceDAO.getDocument(aNewDocumentId);

		promoteActionSectionDocumentEO.setDocument(documentEO);
		promoteActionSectionDocumentEO.setChangedBy(aPromoteActionModificationContext.getCurrentUser());
		promoteActionSectionDocumentEO.setChangedAt(aPromoteActionModificationContext.getCurrentDate());

		if (promoteActionSectionDocumentEO.getPromoteActionSectionDocumentId() == null) {
			promoteActionDAO.insertPromoteActionSectionDocument(promoteActionSectionDocumentEO);
		}

		return true;
	}

	private boolean resolveIsPromoteActionApprovalResetNecessary(
			BCcPromoteActionSectionEO aPromoteActionSectionEO,
			BCiPromoteActionPlanDataITO aPromoteActionPlanDataITO) {

		BCnPromoteActionSectionState newPromoteActionSectionState = BCsObjectUtils.objectsEqual(
				BCnPromoteActionSectionType.BUDGET,
				aPromoteActionSectionEO.getPromoteActionSectionType())
				? aPromoteActionPlanDataITO.getBudgetSectionState()
				: aPromoteActionPlanDataITO.getTocSectionState();

		if (BCsObjectUtils.objectsEqual(BCnPromoteActionSectionState.PROCESSING, newPromoteActionSectionState)
				&& (
				BCsObjectUtils.objectsEqual(BCnPromoteActionSectionState.READY_FOR_RELEASE, aPromoteActionSectionEO.getPromoteActionSectionState())
						|| BCsObjectUtils.objectsEqual(
						BCnPromoteActionSectionState.RELEASED,
						aPromoteActionSectionEO.getPromoteActionSectionState()))) {

			return aPromoteActionSectionEO.getPromoteActionSectionApprovalCollection()
					.stream()
					.map(BCcPromoteActionSectionApprovalEO::getApprovalState)
					.anyMatch(BCnPromoteActionApprovalState.APPROVED::equals);
		}
		else {
			return false;
		}
	}

	private void resetOfAllPromoteActionApprovals(BCcPromoteActionSectionEO aPromoteActionSectionEO) {

		aPromoteActionSectionEO.getPromoteActionSectionApprovalCollection().forEach(
				e -> {
					e.setApprovalState(BCnPromoteActionApprovalState.PENDING);
					e.setApprovedInPromoteActionVersion(null);
					e.setChangedBy(null);
					e.setChangedAt(null);
				}
		);
	}

	private void validatePromoteActionSectionState(
			BCcPromoteActionSectionEO aPromoteActionSectionEO,
			BCiPromoteActionPlanDataITO aPromoteActionPlanDataITO) {

		BCnPromoteActionSectionType promoteActionSectionType = aPromoteActionSectionEO.getPromoteActionSectionType();
		BCnPromoteActionSectionState newPromoteActionSectionState = BCsObjectUtils.objectsEqual(
				BCnPromoteActionSectionType.BUDGET,
				promoteActionSectionType)
				? aPromoteActionPlanDataITO.getBudgetSectionState()
				: aPromoteActionPlanDataITO.getTocSectionState();

		if (BCsObjectUtils.objectsEqual(newPromoteActionSectionState, aPromoteActionSectionEO.getPromoteActionSectionState())) {
			return;
		}

		List<BCnPromoteActionSectionState> availableSectionStateList = resolveAvailableSectionStateList(aPromoteActionSectionEO);
		boolean isValidSectionState = availableSectionStateList.stream()
				.anyMatch(e -> BCsObjectUtils.objectsEqual(newPromoteActionSectionState, e));
		if (!isValidSectionState) {
			throw new IllegalArgumentException("Invalid section state! [" + newPromoteActionSectionState + "]");
		}

		if (BCnPromoteActionSectionType.BUDGET.equals(promoteActionSectionType)) {
			BCcDataId budgetPlanDocumentId = resolvePromoteActionSectionDocumentId(
					aPromoteActionSectionEO,
					BCnPromoteActionSectionDocumentType.BUDGET_PLAN);

			if (!BCsObjectUtils.objectsEqual(budgetPlanDocumentId, aPromoteActionPlanDataITO.getBudgetPlanDocumentId(), true)
					|| !BCsObjectUtils.objectsEqual(aPromoteActionSectionEO.getPlannedBudget(), aPromoteActionPlanDataITO.getSimplePlanBudget(), true)
					|| !BCsObjectUtils.objectsEqual(
					aPromoteActionSectionEO.getPlannedVolumeValue(),
					aPromoteActionPlanDataITO.getSimplePlanVolumeValue(),
					true)) {
				throw new IllegalArgumentException("Budget section state can not be modified in the same time as section attributes!");
			}

		}
		else if (BCnPromoteActionSectionType.TOC.equals(promoteActionSectionType)) {
			BCcDataId dealerDocumentId = resolvePromoteActionSectionDocumentId(
					aPromoteActionSectionEO,
					BCnPromoteActionSectionDocumentType.DEALER);
			BCcDataId internalDocumentId = resolvePromoteActionSectionDocumentId(
					aPromoteActionSectionEO,
					BCnPromoteActionSectionDocumentType.INTERNAL);

			if (!BCsObjectUtils.objectsEqual(dealerDocumentId, aPromoteActionPlanDataITO.getTocDealerDocumentId(), true)
					|| !BCsObjectUtils.objectsEqual(internalDocumentId, aPromoteActionPlanDataITO.getTocInternalDocumentId(), true)) {
				throw new IllegalArgumentException("TOC section state can not be modified in the same time as section attributes!");
			}
		}
	}

	private void validatePromoteActionVersionState(
			BCcPromoteActionVersionEO aPromoteActionVersionEO,
			BCiPromoteActionPlanDataITO aPromoteActionPlanDataITO) {

		List<BCnPromoteActionVersionState> availablePromoteActionVersionStateList = resolveAvailablePromoteActionVersionStateList(
				aPromoteActionVersionEO.getPromoteActionVersionState(),
				aPromoteActionPlanDataITO.getBudgetSectionState(),
				aPromoteActionPlanDataITO.getTocSectionState());
		BCnPromoteActionVersionState promoteActionVersionState = aPromoteActionPlanDataITO.getPromoteActionVersionState();
		boolean isNewPromoteActionStateValid = availablePromoteActionVersionStateList.stream().anyMatch(e -> BCsObjectUtils.objectsEqual(
				promoteActionVersionState,
				e));
		if (!isNewPromoteActionStateValid) {
			throw new IllegalArgumentException("Invalid promote action version state [" + promoteActionVersionState + "]");
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.MODIFY_PROMOTE_ACTION_PLAN_DATA, paramName = PROMOTE_ACTION_VERSION_ID_PARAM_NAME)
	public List<BCnPromoteActionVersionState> getAvailablePromoteActionVersionStateList(
			BCcDataId aPromoteActionVersionId,
			BCnPromoteActionSectionState aBudgetSectionState,
			BCnPromoteActionSectionState aTocSectionState) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		if (aBudgetSectionState == null && aTocSectionState == null) {
			throw new IllegalArgumentException("At least one section state must be different of null.");
		}

		BCcPromoteActionVersionEO promoteActionVersionEO = promoteActionDAO.getPromoteActionVersion(aPromoteActionVersionId, LockMode.NONE);

		BCcPromoteActionSectionEO budgetPromoteActionSectionEO = promoteActionVersionEO.getPromoteActionSection(BCnPromoteActionSectionType.BUDGET);
		BCcPromoteActionSectionEO tocPromoteActionSectionEO = promoteActionVersionEO.getPromoteActionSection(BCnPromoteActionSectionType.TOC);

		if ((aBudgetSectionState == null) != (budgetPromoteActionSectionEO == null)) {
			throw new IllegalArgumentException("Budget section state has invalid state!");
		}

		if ((aTocSectionState == null) != (tocPromoteActionSectionEO == null)) {
			throw new IllegalArgumentException("TOC section state has invalid state!");
		}

		List<BCnPromoteActionVersionState> promoteActionVersionStateList = resolveAvailablePromoteActionVersionStateList(
				promoteActionVersionEO.getPromoteActionVersionState(),
				aBudgetSectionState,
				aTocSectionState);

		return promoteActionVersionStateList;
	}

	private List<BCnPromoteActionVersionState> resolveAvailablePromoteActionVersionStateList(
			BCnPromoteActionVersionState aPromoteActionVersionState,
			BCnPromoteActionSectionState aBudgetPromoteActionSectionState,
			BCnPromoteActionSectionState aTocPromoteActionSectionState) {

		switch (aPromoteActionVersionState) {
		case PUBLISHED:
			return List.of(BCnPromoteActionVersionState.PUBLISHED);
		case PREVIOUSLY_PUBLISHED:
			return List.of(BCnPromoteActionVersionState.PREVIOUSLY_PUBLISHED);
		case DISCARDED:
			return List.of(BCnPromoteActionVersionState.DISCARDED);
		case NOT_PUBLISHED:

			boolean allSectionsReleased = Stream.of(
							aBudgetPromoteActionSectionState,
							aTocPromoteActionSectionState)
					.filter(Objects::nonNull).allMatch(e -> e.equals(BCnPromoteActionSectionState.RELEASED));

			if (allSectionsReleased) {
				return List.of(
						BCnPromoteActionVersionState.NOT_PUBLISHED,
						BCnPromoteActionVersionState.PUBLISHED,
						BCnPromoteActionVersionState.DISCARDED);
			}
			else {
				return List.of(BCnPromoteActionVersionState.NOT_PUBLISHED, BCnPromoteActionVersionState.DISCARDED);
			}

		default:
			return Collections.emptyList();
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.MODIFY_PROMOTE_ACTION_APPROVAL_STATE, paramName = "aPromoteActionApprovalStateModificationDataITO.promoteActionSectionApprovalId")
	public void modifyPromoteActionApprovalState(BCiPromoteActionApprovalStateModificationDataITO aPromoteActionApprovalStateModificationDataITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		BCcPromoteActionSectionApprovalEO promoteActionSectionApprovalEO = promoteActionDAO.getPromoteActionSectionApproval(
				aPromoteActionApprovalStateModificationDataITO.getPromoteActionSectionApprovalId(),
				LockMode.PESSIMISTIC_WRITE);
		BCcPromoteActionSectionEO promoteActionSectionEO = promoteActionSectionApprovalEO.getPromoteActionSection();

		BCnPromoteActionApprovalState promoteActionApprovalState = aPromoteActionApprovalStateModificationDataITO.getPromoteActionApprovalState();
		if (BCsObjectUtils.objectsEqual(promoteActionApprovalState, promoteActionSectionApprovalEO.getApprovalState())) {
			return;
		}

		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);

		BCcPromoteActionVersionEO approvedInPromoteActionVersionEO;
		BCcPromoteActionModificationContext promoteActionModificationContext;

		if (BCnPromoteActionApprovalState.APPROVED.equals(promoteActionApprovalState)) {
			approvedInPromoteActionVersionEO = promoteActionSectionEO.getPromoteActionVersion();
			promoteActionModificationContext = new BCcPromoteActionModificationContext(userEO, BCsDateTimeUtils.createCurrentDate());
		}
		else if (BCnPromoteActionApprovalState.NOT_APPROVED.equals(promoteActionApprovalState)) {
			approvedInPromoteActionVersionEO = null;
			promoteActionModificationContext = new BCcPromoteActionModificationContext(userEO, BCsDateTimeUtils.createCurrentDate());
		}
		else {
			approvedInPromoteActionVersionEO = null;
			promoteActionModificationContext = new BCcPromoteActionModificationContext(null, null);
		}

		promoteActionSectionApprovalEO.setApprovalState(promoteActionApprovalState);
		promoteActionSectionApprovalEO.setChangedBy(promoteActionModificationContext.getCurrentUser());
		promoteActionSectionApprovalEO.setChangedAt(promoteActionModificationContext.getCurrentDate());
		promoteActionSectionApprovalEO.setApprovedInPromoteActionVersion(approvedInPromoteActionVersionEO);
		promoteActionSectionApprovalEO.setChangeTimestamp(aPromoteActionApprovalStateModificationDataITO.getChangeTimestamp());

		if (BCnPromoteActionApprovalState.APPROVED.equals(promoteActionApprovalState)) {
			List<BCnPromoteActionSectionState> promoteActionSectionStateList = resolveAvailableSectionStateList(promoteActionSectionEO);
			if (promoteActionSectionStateList.contains(BCnPromoteActionSectionState.RELEASED)) {
				updateSectionState(promoteActionSectionEO, BCnPromoteActionSectionState.RELEASED, promoteActionModificationContext);
			}
		}
		getEventLoggingScheduler().schedulePromoteActionApprovalStateModificationLogEvent(promoteActionApprovalState);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.GENERATE_PROMOTE_ACTION_BUDGET_PLAN_TEMPLATE, paramName = PROMOTE_ACTION_VERSION_ID_PARAM_NAME)
	public BCcDataId getPromoteActionBudgetPlanTemplate(BCcDataId aPromoteActionVersionId) {

		return createPromoteActionBudgetPlanTemplate(aPromoteActionVersionId, null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.GENERATE_PROMOTE_ACTION_BUDGET_PLAN_TEMPLATE, paramName = PROMOTE_ACTION_VERSION_ID_PARAM_NAME)
	public String getPromoteActionBudgetPlanTemplateAsyncProcess(BCcDataId aPromoteActionVersionId) {

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createPromoteActionBudgetPlanTemplate(
				aPromoteActionVersionId,
				aProcessTask));
		return pId;
	}

	private BCcDataId createPromoteActionBudgetPlanTemplate(
			BCcDataId aPromoteActionVersionId,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId docId = getDataReportExecutor().generateReport(
				promoteActionBudgetPlanTemplateReportService,
				aProcessTask,
				() -> promoteActionTOResolver.resolvePromoteActionBudgetPlanTemplateReportData(aPromoteActionVersionId));
		return docId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.GENERATE_PROMOTE_ACTION_TOC_DOCUMENT, paramName = PROMOTE_ACTION_VERSION_ID_PARAM_NAME)
	public BCcDataId getPromoteActionTocDocument(BCcDataId aPromoteActionVersionId, BCnPromoteActionSectionDocumentType aDocumentType) {
		return createPromoteActionTocDocument(aPromoteActionVersionId, aDocumentType, null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.GENERATE_PROMOTE_ACTION_TOC_DOCUMENT, paramName = PROMOTE_ACTION_VERSION_ID_PARAM_NAME)
	public String getPromoteActionTocDocumentAsyncProcess(
			BCcDataId aPromoteActionVersionId,
			BCnPromoteActionSectionDocumentType aDocumentType) {

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createPromoteActionTocDocument(
				aPromoteActionVersionId,
				aDocumentType,
				aProcessTask));
		return pId;
	}

	private BCcDataId createPromoteActionTocDocument(
			BCcDataId aPromoteActionVersionId,
			BCnPromoteActionSectionDocumentType aDocumentType,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId docId = getDataReportExecutor().generateReport(
				promoteActionTocDocumentReportService,
				aProcessTask,
				() -> promoteActionTOResolver.resolvePromoteActionTocDocumentReportData(aPromoteActionVersionId, aDocumentType));
		return docId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.UPDATE_PROMOTE_ACTION_BUDGET_PLANS)
	public void updatePromoteActionBudgetPlans() {

		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		List<BCcPromoteActionSectionDocumentEO> promoteActionSectionDocumentList = promoteActionDAO.getPromoteActionSectionDocumentList(
				List.of(
						BCnPromoteActionVersionState.NOT_PUBLISHED,
						BCnPromoteActionVersionState.PUBLISHED,
						BCnPromoteActionVersionState.PREVIOUSLY_PUBLISHED),
				List.of(BCnExternalActionType.INCENTIVE_ACTION, BCnExternalActionType.BANK_ACTION),
				BCnPromoteActionSectionType.BUDGET,
				BCnPromoteActionSectionDocumentType.BUDGET_PLAN
		);

		List<BCcDataId> failedPromoteActionVersionIdList = new ArrayList<>();

		for (BCcPromoteActionSectionDocumentEO promoteActionSectionDocumentEO : promoteActionSectionDocumentList) {
			BCcDataId promoteActionVersionId = promoteActionSectionDocumentEO.getPromoteActionSection().getPromoteActionVersion().getPromoteActionVersionId();

			try {
				getTransactionalConcurrencyMediator().execute(
						() -> promoteActionTOResolver.updatePromoteActionBudgetPlanData(promoteActionVersionId),
						BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
						"Update promote action budget plans");
			}
			catch (Throwable e) {
				log.info("Failed updating a budget plan for a Promote Action Version with ID: " + promoteActionVersionId, e);
				failedPromoteActionVersionIdList.add(promoteActionVersionId);
			}
		}

		log.info("Promote Action Versions with failed budget plan update: "
				+ failedPromoteActionVersionIdList.stream()
				.map(BCcDataId::toString)
				.collect(Collectors.joining(", ")));
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.VIEW_PROMOTE_ACTION_TOC_DATA, paramName = PROMOTE_ACTION_VERSION_ID_PARAM_NAME)
	public BCiPromoteActionTocDataOTO getPromoteActionTocData(BCcDataId aPromoteActionVersionId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		BCnPermissionLevel promoteActionTocDataModificationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionTocDataModificationPermissionLevel(
				sessionUser,
				aPromoteActionVersionId);
		BCnPermissionLevel promoteActionTocDocumentGenerationPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionTocDocumentGenerationPermissionLevel(
				sessionUser,
				aPromoteActionVersionId);

		BCcPromoteActionVersionEO promoteActionVersionEO = promoteActionDAO.getPromoteActionVersion(aPromoteActionVersionId, LockMode.NONE);
		Collection<BCcPromoteActionTocTextBlockEO> promoteActionTocTextBlockCollection = promoteActionVersionEO.getPromoteActionTocTextBlockCollection();

		List<BCiPromoteActionTocTextBlockItemOTO> promoteActionTocTextBlockItemOTOList = new ArrayList<>(promoteActionTocTextBlockCollection.size());
		for (BCcPromoteActionTocTextBlockEO promoteActionTocTextBlockEO : promoteActionTocTextBlockCollection) {

			BCiPromoteActionTocTextBlockItemOTO promoteActionTocTextBlockItemOTO = promoteActionTOHelper.fillPromoteActionTocTextBlockItemOTO(
					new BCcgdPromoteActionTocTextBlockItemOTO(),
					promoteActionTocTextBlockEO.getTocTextBlock());
			promoteActionTocTextBlockItemOTOList.add(promoteActionTocTextBlockItemOTO);
		}

		BCiPromoteActionTocDataOTO promoteActionTocDataOTO = promoteActionTOHelper.fillPromoteActionTocDataOTO(
				new BCcgdPromoteActionTocDataOTO(),
				promoteActionVersionEO,
				promoteActionTocTextBlockItemOTOList,
				promoteActionTocDataModificationPermissionLevel,
				promoteActionTocDocumentGenerationPermissionLevel,
				promoteActionTocDocumentGenerationPermissionLevel,
				promoteActionTocDocumentGenerationPermissionLevel);

		return promoteActionTocDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.MODIFY_PROMOTE_ACTION_TOC_DATA, paramName = "aPromoteActionTocDataITO.promoteActionVersionId")
	public void modifyPromoteActionTocData(BCiChangedPromoteActionTocDataITO aPromoteActionTocDataITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();
		BCiTocTextBlockDAO tocTextBlockDAO = daoManager.getTocTextBlockDAO();

		BCcPromoteActionVersionEO promoteActionVersionEO = promoteActionDAO.getPromoteActionVersion(
				aPromoteActionTocDataITO.getPromoteActionVersionId(),
				LockMode.PESSIMISTIC_WRITE);

		boolean changed = updateValue(
				aPromoteActionTocDataITO.getTocDescription(),
				promoteActionVersionEO.getTocDescription(),
				promoteActionVersionEO::setTocDescription,
				false);
		if (changed) {
			BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
			promoteActionVersionEO.setChangedBy(userEO);
			promoteActionVersionEO.setChangedAt(BCsDateTimeUtils.createCurrentDate());
		}

		Map<BCcDataId, BCcPromoteActionTocTextBlockEO> tocTextBlockMap = promoteActionVersionEO.getPromoteActionTocTextBlockCollection().stream()
				.collect(Collectors.toMap(e -> e.getTocTextBlock().getTocTextBlockId(), e -> e));
		Map<BCcPromoteActionTocTextBlockEO, Integer> oldSortOrderMap = new HashMap<>();

		int sortOrder = Integer.max(
				BCsCommonDaoUtils.resolveMaxSortOrder(promoteActionVersionEO.getPromoteActionTocTextBlockCollection()),
				aPromoteActionTocDataITO.getTocTextBlockIdList().size());

		for (BCcDataId tocTextBlockId : aPromoteActionTocDataITO.getTocTextBlockIdList()) {
			sortOrder++;
			BCcPromoteActionTocTextBlockEO promoteActionTocTextBlockEO = tocTextBlockMap.remove(tocTextBlockId);
			if (promoteActionTocTextBlockEO == null) {
				BCcTocTextBlockEO tocTextBlockEO = tocTextBlockDAO.getTocTextBlock(tocTextBlockId, LockMode.NONE);

				if (!tocTextBlockEO.isActive()) {
					throw new IllegalStateException("Cannot add an inactive toc text block to a promote action");
				}

				promoteActionTocTextBlockEO = new BCcPromoteActionTocTextBlockEO();
				promoteActionTocTextBlockEO.setPromoteActionVersion(promoteActionVersionEO);
				promoteActionTocTextBlockEO.setTocTextBlock(tocTextBlockEO);
				promoteActionTocTextBlockEO.setSortOrder(sortOrder);

				promoteActionDAO.insertPromoteActionTocTextBlock(promoteActionTocTextBlockEO);
				changed = true;
			}
			else {
				oldSortOrderMap.put(promoteActionTocTextBlockEO, promoteActionTocTextBlockEO.getSortOrder());
				promoteActionTocTextBlockEO.setSortOrder(sortOrder);
			}
		}

		changed = changed || !tocTextBlockMap.isEmpty();
		tocTextBlockMap.values().forEach(promoteActionDAO::deletePromoteActionTocTextBlock);
		promoteActionDAO.flush();

		AtomicInteger newSortOrder = new AtomicInteger(1);
		promoteActionVersionEO.getPromoteActionTocTextBlockCollection().stream()
				.sorted(Comparator.comparing(BCcPromoteActionTocTextBlockEO::getSortOrder))
				.forEachOrdered(e -> e.setSortOrder(newSortOrder.getAndIncrement()));

		if (!changed) {
			changed = promoteActionVersionEO.getPromoteActionTocTextBlockCollection().stream()
					.anyMatch(e -> !BCsObjectUtils.objectsEqual(e.getSortOrder(), oldSortOrderMap.get(e)));

		}

		if (changed) {
			updateTocSectionDocuments(promoteActionVersionEO);

			BCcPromoteActionSectionEO tocSectionEO = promoteActionVersionEO.getPromoteActionSection(BCnPromoteActionSectionType.TOC);
			resetOfAllPromoteActionApprovals(tocSectionEO);
		}
	}

	private void updateTocSectionDocuments(BCcPromoteActionVersionEO aPromoteActionVersionEO) {

		BCcPromoteActionEO promoteActionEO = aPromoteActionVersionEO.getPromoteAction();
		BCcPromoteActionTypeEO promoteActionTypeEO = promoteActionEO.getPromoteActionType();

		if (!promoteActionTypeEO.isTocTextBlockSupported()) {
			/* The update of the TOC documents based on the text blocks can only be done for the particular promote action types */
			return;
		}

		BCcPromoteActionSectionEO tocSectionEO = aPromoteActionVersionEO.getPromoteActionSection(BCnPromoteActionSectionType.TOC);
		BCcPromoteActionModificationContext promoteActionModificationContext = resolvePromoteActionModificationContext(getSessionUser());

		BCcDataId internalTocDocumentId;
		BCcDataId dealerTocDocumentId;
		BCcDataId customerTocDocumentId;

		if (aPromoteActionVersionEO.getPromoteActionTocTextBlockCollection().isEmpty()) {
			internalTocDocumentId = null;
			dealerTocDocumentId = null;
			customerTocDocumentId = null;
		}
		else {
			internalTocDocumentId = createPromoteActionTocDocument(
					aPromoteActionVersionEO.getPromoteActionVersionId(),
					BCnPromoteActionSectionDocumentType.INTERNAL,
					null);
			dealerTocDocumentId = createPromoteActionTocDocument(
					aPromoteActionVersionEO.getPromoteActionVersionId(),
					BCnPromoteActionSectionDocumentType.DEALER,
					null);
			customerTocDocumentId = createPromoteActionTocDocument(
					aPromoteActionVersionEO.getPromoteActionVersionId(),
					BCnPromoteActionSectionDocumentType.CUSTOMER,
					null);
		}

		updatePromoteActionSectionDocument(
				promoteActionModificationContext,
				internalTocDocumentId,
				tocSectionEO,
				BCnPromoteActionSectionDocumentType.INTERNAL);
		updatePromoteActionSectionDocument(
				promoteActionModificationContext,
				dealerTocDocumentId,
				tocSectionEO,
				BCnPromoteActionSectionDocumentType.DEALER);
		updatePromoteActionSectionDocument(
				promoteActionModificationContext,
				customerTocDocumentId,
				tocSectionEO,
				BCnPromoteActionSectionDocumentType.CUSTOMER);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.MODIFY_PROMOTE_ACTION_TOC_DATA, paramName = PROMOTE_ACTION_VERSION_ID_PARAM_NAME)
	public BCiPromoteActionAvailableTocTextBlockBrowseViewOTO getPromoteActionAvailableTocTextBlockBrowseView(
			BCcDataId aPromoteActionVersionId,
			BCcDataId aTransactionId,
			BCiDataFilterITO<?> aFilter) {

		BCiDaoManager daoManager = getDaoManager();
		BCiTocTextBlockDAO tocTextBlockDAO = daoManager.getTocTextBlockDAO();

		validateTransaction(getSessionUser(), aTransactionId, BCnTransactionContext.PROMOTE_ACTION_TOC_TEXT_BLOCK, aPromoteActionVersionId);

		List<BCiTocTextBlockItemOTO> tocTextBlockItemList = tocTextBlockDAO.getTocTextBlockItemList(aTransactionId, true, aFilter);
		Long tocTextBlockItemCount = tocTextBlockDAO.getTocTextBlockItemCount(aTransactionId, true, aFilter);

		BCiPromoteActionAvailableTocTextBlockBrowseViewOTO promoteActionAvailableTocTextBlockBrowseViewOTO = promoteActionTOHelper.fillPromoteActionAvailableTocTextBlockBrowseViewOTO(
				new BCcgdPromoteActionAvailableTocTextBlockBrowseViewOTO(),
				tocTextBlockItemList,
				tocTextBlockItemCount);

		return promoteActionAvailableTocTextBlockBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.MODIFY_PROMOTE_ACTION_TOC_DATA, paramName = PROMOTE_ACTION_VERSION_ID_PARAM_NAME)
	public BCiGridConfigurationOTO modifyPromoteActionAvailableTocTextBlockGridConfiguration(
			BCcDataId aPromoteActionVersionId,
			BCnPromoteActionAvailableTocTextBlockGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		modifyGridConfiguration(
				aGridConfiguration,
				null,
				Set.of(BCcgTOMetadata.PLANNING_MONETARY_ACTION_TOC_TEXT_BLOCK_ITEM_OTO.ACTIVE),
				null);

		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.MODIFY_PROMOTE_ACTION_TOC_DATA, paramName = PROMOTE_ACTION_VERSION_ID_PARAM_NAME)
	public String getPromoteActionAvailableTocTextBlockBrowseExportAsyncProcess(
			BCcDataId aPromoteActionVersionId, BCcDataId aTransactionId, BCiExportDataFilterITO<?> aFilter) {

		validateTransaction(getSessionUser(), aTransactionId, BCnTransactionContext.PROMOTE_ACTION_TOC_TEXT_BLOCK, aPromoteActionVersionId);
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(aProcessTask -> createPromoteActionAvailableTocTextBlocBrowseExport(
				aTransactionId,
				aFilter,
				aProcessTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.MODIFY_PROMOTE_ACTION_TOC_DATA, paramName = PROMOTE_ACTION_VERSION_ID_PARAM_NAME)
	public BCcDataId getPromoteActionAvailableTocTextBlockBrowseExport(
			BCcDataId aPromoteActionVersionId, BCcDataId aTransactionId, BCiExportDataFilterITO<?> aFilter) {

		validateTransaction(getSessionUser(), aTransactionId, BCnTransactionContext.PROMOTE_ACTION_TOC_TEXT_BLOCK, aPromoteActionVersionId);

		BCcDataId documentId = createPromoteActionAvailableTocTextBlocBrowseExport(
				aTransactionId,
				aFilter,
				null);
		return documentId;
	}

	private BCcDataId createPromoteActionAvailableTocTextBlocBrowseExport(
			BCcDataId aTransactionId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiTocTextBlockDAO tocTextBlockDAO = getDaoManager().getTocTextBlockDAO();
		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter -> tocTextBlockDAO.getTocTextBlockItemList(aTransactionId, true, dataFilter)));

		return exportDocId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.MODIFY_PROMOTE_ACTION_TOC_DATA, paramName = PROMOTE_ACTION_VERSION_ID_PARAM_NAME)
	public BCcDataId startPromoteActionTocTextBlockSelectionTransaction(
			BCcDataId aPromoteActionVersionId,
			List<BCcDataId> aExcludedTocTextBlockIdList) {

		BCiSessionUser sessionUser = getSessionUser();

		BCcTransactionEO transactionEO = createTransaction(
				sessionUser,
				BCnTransactionContext.PROMOTE_ACTION_TOC_TEXT_BLOCK,
				aPromoteActionVersionId);

		BCiTocTextBlockDAO tocTextBlockDAO = getDaoManager().getTocTextBlockDAO();

		for (BCcDataId dataId : aExcludedTocTextBlockIdList) {

			BCcTocTextBlockEO tocTextBlockEO = tocTextBlockDAO.getTocTextBlock(dataId, LockMode.NONE);
			BCcTocTextBlockTransactionEO tocTextBlockTransactionEO = new BCcTocTextBlockTransactionEO();

			tocTextBlockTransactionEO.setTocTextBlock(tocTextBlockEO);
			tocTextBlockTransactionEO.setTransaction(transactionEO);
			tocTextBlockTransactionEO.setSelected(false);
			tocTextBlockTransactionEO.setExcluded(true);

			tocTextBlockDAO.insertTocTextBlockTransaction(tocTextBlockTransactionEO);
		}

		return transactionEO.getTransactionId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.MODIFY_PROMOTE_ACTION_TOC_DATA, paramName = PROMOTE_ACTION_VERSION_ID_PARAM_NAME)
	public void selectPromoteActionTocTextBlock(
			BCcDataId aPromoteActionVersionId,
			BCcDataId aTransactionId,
			BCcDataId aTocTextBlockId) {
		updateTocTextBlockTransaction(aTransactionId, aPromoteActionVersionId, aTocTextBlockId, true);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.MODIFY_PROMOTE_ACTION_TOC_DATA, paramName = PROMOTE_ACTION_VERSION_ID_PARAM_NAME)
	public void deselectPromoteActionTocTextBlock(
			BCcDataId aPromoteActionVersionId,
			BCcDataId aTransactionId,
			BCcDataId aTocTextBlockId) {
		updateTocTextBlockTransaction(aTransactionId, aPromoteActionVersionId, aTocTextBlockId, false);
	}

	private void updateTocTextBlockTransaction(
			BCcDataId aTransactionId,
			BCcDataId aPromoteActionVersionId,
			BCcDataId aTocTextBlockId,
			boolean aSelected) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiTocTextBlockDAO tocTextBlockDAO = daoManager.getTocTextBlockDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.NONE);
		validateTransaction(getSessionUser(), transactionEO, BCnTransactionContext.PROMOTE_ACTION_TOC_TEXT_BLOCK, aPromoteActionVersionId);

		BCcTocTextBlockTransactionEO tocTextBlockTransactionEO = tocTextBlockDAO.findTocTextBlockTransaction(aTocTextBlockId, aTransactionId);

		if (tocTextBlockTransactionEO != null) {
			tocTextBlockTransactionEO.setSelected(aSelected);
			tocTextBlockTransactionEO.setExcluded(false);
		}
		else {
			BCcTocTextBlockEO tocTextBlockEO = tocTextBlockDAO.getTocTextBlock(aTocTextBlockId, LockMode.NONE);

			tocTextBlockTransactionEO = new BCcTocTextBlockTransactionEO();

			tocTextBlockTransactionEO.setTocTextBlock(tocTextBlockEO);
			tocTextBlockTransactionEO.setTransaction(transactionEO);
			tocTextBlockTransactionEO.setSelected(aSelected);
			tocTextBlockTransactionEO.setExcluded(false);

			tocTextBlockDAO.insertTocTextBlockTransaction(tocTextBlockTransactionEO);
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.MODIFY_PROMOTE_ACTION_TOC_DATA, paramName = PROMOTE_ACTION_VERSION_ID_PARAM_NAME)
	public List<BCiPromoteActionTocTextBlockItemOTO> getNewPromoteActionTocTextBlockItemList(
			BCcDataId aPromoteActionVersionId, BCcDataId aTransactionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiTocTextBlockDAO tocTextBlockDAO = daoManager.getTocTextBlockDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.PESSIMISTIC_WRITE);
		validateTransaction(sessionUser, transactionEO, BCnTransactionContext.PROMOTE_ACTION_TOC_TEXT_BLOCK, aPromoteActionVersionId);

		List<BCcTocTextBlockTransactionEO> tocTextBlockTransactionList = tocTextBlockDAO.getTocTextBlockTransactionList(aTransactionId, true);
		List<BCiPromoteActionTocTextBlockItemOTO> list = new ArrayList<>();
		for (BCcTocTextBlockTransactionEO tocTextBlockTransactionEO : tocTextBlockTransactionList) {
			list.add(promoteActionTOHelper.fillPromoteActionTocTextBlockItemOTO(
					new BCcgdPromoteActionTocTextBlockItemOTO(),
					tocTextBlockTransactionEO.getTocTextBlock()));
		}

		systemDAO.deleteTransaction(transactionEO);
		return list;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROMOTE_ACTION_SECURITY_ACTION.MODIFY_PROMOTE_ACTION_TOC_DATA, paramName = PROMOTE_ACTION_VERSION_ID_PARAM_NAME)
	public void rollbackPromoteActionTocTextSelectionTransaction(
			BCcDataId aPromoteActionVersionId, BCcDataId aTransactionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.PESSIMISTIC_WRITE);
		validateTransaction(sessionUser, transactionEO, BCnTransactionContext.PROMOTE_ACTION_TOC_TEXT_BLOCK, aPromoteActionVersionId);

		systemDAO.deleteTransaction(transactionEO);

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiAvailableVolumeBasisVersionOTO> getAvailableVolumeBasisVersionList(
			BCcDataId aPlanningYearId,
			BCnDataSourceType aDataSourceType) {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		BCcPlanningYearEO planningYear = planningDAO.getPlanningYear(aPlanningYearId, LockMode.NONE);

		List<BCcVolumePlanningSheetEO> volumePlanningSheetList = planningDAO.getVolumePlanningSheetList(
				planningYear.getYear(),
				List.of(BCnPlanningInstrumentType.VOLUME_FORECAST, BCnPlanningInstrumentType.VOLUME_BUDGET),
				true,
				null,
				List.of(aDataSourceType),
				null,
				null,
				null);

		List<BCiAvailableVolumeBasisVersionOTO> result = volumePlanningSheetList.stream()
				.sorted(Comparator.comparing(
						(BCcVolumePlanningSheetEO e) -> Optional.of(e.getLastVolumePlanningSheetDwhTransmission())
								.map(BCcVolumePlanningSheetDwhTransmissionEO::getDwhTransmissionDate).orElse(null),
						Comparator.nullsFirst(Comparator.naturalOrder())).reversed())
				.map(aVolumePlanningSheetEO -> promoteActionTOHelper.fillAvailableVolumeBasisVersionOTO(
						new BCcgdAvailableVolumeBasisVersionOTO(),
						aVolumePlanningSheetEO.getPlanningInstrumentVersion(),
						aVolumeBasisVersionOTO -> planningTOResolver.getVolumeBasisVersion(
								aVolumePlanningSheetEO.getPlanningInstrumentVersion(),
								aVolumeBasisVersionOTO),
						volumePlanningSheetTOResolver.getVolumeValueTotalCount(aVolumePlanningSheetEO),
						volumePlanningSheetTOResolver.getVolumeValueTradeCount(aVolumePlanningSheetEO)
				))
				.collect(Collectors.toList());

		return result;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, Integer>> getAvailablePlanningYearList() {
		List<BCiKeyValueOTO<BCcDataId, Integer>> availablePlanningYearList = planningTOResolver.getAvailablePlanningYearList();
		return availablePlanningYearList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnPromoteActionCarBrand> getAvailablePromoteActionCarBrandList(BCcDataId aPlanningYearId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		List<BCnPromoteActionCarBrand> carBrandList = resolveAvailablePromoteActionCarBrandList(
				sessionUser,
				() -> planningDAO.getPlanningYear(aPlanningYearId, LockMode.NONE));
		return carBrandList;
	}

	private List<BCnPromoteActionCarBrand> resolveAvailablePromoteActionCarBrandList(
			BCiSessionUser aSessionUser,
			Supplier<BCcPlanningYearEO> aPlanningYearSupplier) {

		BCiPromoteActionSecurityCondition promoteActionSecurityCondition = promoteActionSecurityResolver.resolvePromoteActionSecurityCondition(
				aSessionUser,
				true);
		BCiCarBrandCondition carBrandCondition = promoteActionSecurityCondition.getCarBrandCondition();
		Set<BCnCarBrand> carBrandSet = carBrandCondition.getCarBrandSet();

		List<BCnPromoteActionCarBrand> carBrandList = Stream.of(BCnPromoteActionCarBrand.values()).filter(e -> {
			if (BCnPromoteActionCarBrand.SEAT_CUPRA.equals(e)) {
				if (BCnMandant.SEAT.equals(aSessionUser.getCurrentMandant())) {
					BCcPlanningYearEO planningYearEO = aPlanningYearSupplier.get();
					Integer year = planningYearEO.getYear();
					return year.compareTo(SEAT_CUPRA_CAR_BRAND_UNSUPPORTED_SINCE) < 0;
				}
				else {
					return false;
				}
			}
			else {
				return carBrandSet.contains(e.getCarBrand());
			}
		}).collect(Collectors.toList());

		return carBrandList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableBaselineBudgetList(
			BCcDataId aPlanningYearId,
			BCnPromoteActionCarBrand aCarBrand) {

		BCiDaoManager daoManager = getDaoManager();
		BCiBudgetDAO budgetDAO = daoManager.getBudgetDAO();

		List<BCcBaselineBudgetEO> baselineBudgetList = budgetDAO.getBaselineBudgetList(aPlanningYearId, aCarBrand.getCarBrand(), null, null);
		List<BCiKeyValueOTO<BCcDataId, String>> resultList = baselineBudgetList.stream().map(e -> promoteActionTOHelper.fillBaselineBudgetKeyValueOTO(
						new BCcgdKeyValueOTO<>(),
						e))
				.sorted(Comparator.comparing(BCiKeyValueOTO::getText))
				.collect(Collectors.toList());

		return resultList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnDataSourceType> getAvailableDataSourceTypeList() {
		return SUPPORTED_DATA_SOURCE_TYPES;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiAvailableCarModelItemOTO> getAvailableCarModelList(
			BCcDataId aVolumeBasisVersionId, BCnDataSourceType aDataSourceType, BCnPromoteActionCarBrand aPromoteActionCarBrand) {

		BCiPlanningDAO planningDAO = getDaoManager().getPlanningDAO();

		BCcPlanningInstrumentVersionEO volumeBasisVersionEO = planningDAO.getPlanningInstrumentVersion(
				aVolumeBasisVersionId,
				LockMode.NONE);
		List<BCcCarModelEO> carModelList = resolveAvailableCarModelList(volumeBasisVersionEO, aDataSourceType, aPromoteActionCarBrand);

		BCnCarBrand carBrand = aPromoteActionCarBrand.getCarBrand();
		Map<BCnCarBrand, List<BCcCarModelEO>> carModelMap;
		if (carBrand == null) {
			carModelMap = carModelList.stream()
					.collect(Collectors.groupingBy(BCcCarModelEO::getCarBrand));
		}
		else {
			carModelMap = Map.of(carBrand, carModelList);
		}

		List<BCiAvailableCarModelItemOTO> result = carModelMap.entrySet().stream()
				.map(aEntry -> {
					List<BCiAvailableCarModelItemOTO> childrenList = aEntry.getValue().stream()
							.sorted(Comparator.comparing(BCcCarModelEO::getSortOrder))
							.map(carModelEO -> promoteActionTOHelper.fillAvailableCarModelItemOTO(
									new BCcgdAvailableCarModelItemOTO(),
									carModelEO))
							.collect(Collectors.toList());

					BCiAvailableCarModelItemOTO availableCarModelItemOTO = promoteActionTOHelper.fillAvailableCarModelItemOTO(
							new BCcgdAvailableCarModelItemOTO(),
							aEntry.getKey(),
							childrenList);
					return availableCarModelItemOTO;
				})
				.collect(Collectors.toList());

		return result;
	}

	private List<BCcCarModelEO> resolveAvailableCarModelList(
			BCcPlanningInstrumentVersionEO aVolumeBasisVersionEO,
			BCnDataSourceType aDataSourceType,
			BCnPromoteActionCarBrand aPromoteActionCarBrand) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcPlanningInstrumentEO planningInstrumentEO = aVolumeBasisVersionEO.getPlanningInstrumentInput().getPlanningInstrument();
		BCcPlanningYearEO planningYearEO = planningInstrumentEO.getPlanningYear();

		final BCiCarModelSetResolver carModelSetResolver = getApplicationContext().getBean(BCiCarModelSetResolver.class);

		BCcDataId carModelSetId = carModelSetResolver.resolveCarModelSetId(
				planningYearEO.getYear(),
				planningInstrumentEO.getPlanningInstrumentType(),
				aDataSourceType);
		List<BCcCarModelEO> carModelList = carDAO.getCarModelList(aPromoteActionCarBrand.getCarBrand(), List.of(carModelSetId), true);
		carModelList = BCsCommonDaoUtils.sortCarModelList(carModelSetId, carModelList);

		return carModelList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiAvailableCustomerCategoryItemOTO> getAvailableCustomerCategoryList(
			BCcDataId aVolumeBasisVersionId,
			BCnDataSourceType aDataSourceType) {

		BCiSessionUser sessionUser = getSessionUser();
		BCnMandant currentMandant = sessionUser.getCurrentMandant();

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		BCcPlanningInstrumentVersionEO planningInstrumentVersionEO = planningDAO.getPlanningInstrumentVersion(
				aVolumeBasisVersionId,
				LockMode.NONE);

		BCcVolumePlanningSheetEO volumePlanningSheetEO = planningDAO.findVolumePlanningSheet(
				planningInstrumentVersionEO.getPlanningInstrumentVersionId(),
				aDataSourceType);

		Set<BCcDataId> planningCustomerCategorySet = volumePlanningSheetTOResolver.getPlanningCustomerCategorySet(volumePlanningSheetEO);
		Set<BCcDataId> relevantCustomerCategorySet = new HashSet<>(planningCustomerCategorySet);

		BCiAvailableCustomerCategoryItemOTO topAvailableCustomerCategoryItemOTO = customerCategoryCoreService.traverseCustomerCategoryStructure(
				volumePlanningSheetEO.getCustomerCategoryStructure().getCustomerCategoryStructureId(),
				(aCustomerCategoryId) -> promoteActionTOHelper.fillAvailableCustomerCategoryItemOTO(
						new BCcgdAvailableCustomerCategoryItemOTO(),
						aCustomerCategoryId,
						null,
						false,
						new LinkedList<>()),
				(aAvailableCustomerCategoryItemOTO, aEffectiveCustomerCategoryStructureEO) -> {

					BCcDataId customerCategoryId = aEffectiveCustomerCategoryStructureEO.getCustomerCategoryId();
					if (customerCategoryId != null) {
						if (!relevantCustomerCategorySet.contains(customerCategoryId)) {
							return false;
						}

						if (aEffectiveCustomerCategoryStructureEO.getParentCustomerCategoryId() != null) {
							relevantCustomerCategorySet.add(aEffectiveCustomerCategoryStructureEO.getParentCustomerCategoryId());
						}
					}

					relevantCustomerCategorySet.add(aEffectiveCustomerCategoryStructureEO.getParentCustomerCategoryId());

					boolean selectable =
							BCnMandant.AUDI.equals(currentMandant) || aEffectiveCustomerCategoryStructureEO.getParentCustomerCategoryId() != null;
					aAvailableCustomerCategoryItemOTO.setCustomerCategoryName(aEffectiveCustomerCategoryStructureEO.getCustomerCategoryName());
					aAvailableCustomerCategoryItemOTO.setSelectable(selectable);
					return true;
				},
				(aParentData, aChildData) -> aParentData.getChildrenList().add(0, aChildData)
		);

		return topAvailableCustomerCategoryItemOTO.getChildrenList();
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiExternalActionKeyValueOTO> getAvailableExternalActionList(
			BCcDataId aPlanningYearId,
			BCnDataSourceType aDataSourceType) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiPromoteActionDAO promoteActionDAO = daoManager.getPromoteActionDAO();

		BCcPlanningYearEO planningYearEO = planningDAO.getPlanningYear(aPlanningYearId, LockMode.NONE);

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(sessionUser.getCurrentTimeZone(), sessionUser.getCurrentLocale());
		calendar.set(planningYearEO.getYear() - 1, Calendar.JANUARY, 1);
		Date startDate = BCsDateTimeUtils.getStartOfMonth(calendar);

		calendar.set(planningYearEO.getYear(), Calendar.DECEMBER, 31);
		Date endDate = BCsDateTimeUtils.getEndOfMonth(calendar);

		List<String> externalVkfNadinCodeList = carDAO.getExternalVkfNadinCodeList(
				BCnDataSourceType.DELIVERY_TO_CUSTOMER.equals(aDataSourceType) ? startDate : null,
				BCnDataSourceType.DELIVERY_TO_CUSTOMER.equals(aDataSourceType) ? endDate : null,
				BCnDataSourceType.DESY_ORDERS.equals(aDataSourceType) ? startDate : null,
				BCnDataSourceType.DESY_ORDERS.equals(aDataSourceType) ? endDate : null,
				BCnDataSourceType.WHOLESALE.equals(aDataSourceType) ? startDate : null,
				BCnDataSourceType.WHOLESALE.equals(aDataSourceType) ? endDate : null,
				false,
				planningYearEO.getYear() - 1,
				planningYearEO.getYear());
		List<BCcExternalNadinActionDefinitionEO> externalNadinActionDefinitionList = promoteActionDAO.getExternalNadinActionDefinitionList(
				planningYearEO.getYear() - 1, planningYearEO.getYear());

		Set<String> codeSet = new HashSet<>();
		List<BCiExternalActionKeyValueOTO> keyValueList = Stream.concat(
						externalNadinActionDefinitionList.stream()
								.map(e -> promoteActionTOHelper.fillExternalActionKeyValueOTO(
										new BCcgdExternalActionKeyValueOTO(),
										e)),
						externalVkfNadinCodeList.stream()
								.map(e -> promoteActionTOHelper.fillExternalActionKeyValueOTO(
										new BCcgdExternalActionKeyValueOTO(),
										new BCcDataId(e),
										e)))
				.filter(e -> codeSet.add(e.getText()))
				.sorted(Comparator.comparing(BCiKeyValueOTO::getText))
				.collect(Collectors.toList());

		return keyValueList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<Integer> getAvailableFilterPlanningYearList() {

		BCiDaoManager daoManager = getDaoManager();
		BCiPlanningDAO planningDAO = daoManager.getPlanningDAO();

		List<BCcPlanningYearEO> planningYearList = planningDAO.getPlanningYearList(null, BCsCommonConsts.MIN_PLANNING_YEAR, null);

		List<Integer> result = planningYearList.stream()
				.sorted(Comparator.comparing(BCcPlanningYearEO::getYear).reversed())
				.map(BCcPlanningYearEO::getYear)
				.collect(Collectors.toList());

		return result;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<String> getAvailableFilterPromoteActionTypeGroupNameList() {

		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();
		List<BCcPromoteActionTypeGroupEO> promoteActionTypeGroupList = promoteActionDAO.getPromoteActionTypeGroupList(null, null);

		List<String> promoteActionTypeGroupNameList = promoteActionTypeGroupList.stream()
				.sorted(Comparator.comparing(BCcPromoteActionTypeGroupEO::getSortOrder))
				.map(BCcPromoteActionTypeGroupEO::getPromoteActionTypeGroupName).collect(Collectors.toList());

		return promoteActionTypeGroupNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<String> getAvailableFilterPromoteActionTypeNameList() {

		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();
		List<BCcPromoteActionTypeGroupEO> promoteActionTypeGroupList = promoteActionDAO.getPromoteActionTypeGroupList(null, null);

		List<String> promoteActionTypeNameList = promoteActionTypeGroupList.stream()
				.sorted(Comparator.comparing(BCcPromoteActionTypeGroupEO::getSortOrder))
				.flatMap(e -> e.getPromoteActionTypeCollection().stream()
						.sorted(Comparator.comparing(BCcPromoteActionTypeEO::getSortOrder))
						.map(BCcPromoteActionTypeEO::getPromoteActionTypeName))
				.collect(Collectors.toList());

		return promoteActionTypeNameList;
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

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		List<BCcCarModelEO> carModelList = carDAO.getCarModelList(null, null);
		List<String> carModelCodeList = carModelList.stream()
				.map(e -> BCsCommonUtils.resolveCarModelCode(e.getCarBrand(), e.getCarModelCode()))
				.sorted()
				.distinct()
				.collect(Collectors.toList());

		return carModelCodeList;
	}

	private BCiKeyValueOTO<BCcDataId, String> resolveVolumeBasisVersionOTO(BCcPlanningSheetEO aPlanningSheetEO) {

		if (aPlanningSheetEO == null) {
			return null;
		}

		BCiKeyValueOTO<BCcDataId, String> volumeBasisVersionOTO = planningTOResolver.getVolumeBasisVersion(aPlanningSheetEO.getPlanningInstrumentVersion());
		return volumeBasisVersionOTO;
	}

	private BCcPromoteActionVersionEO resolvePromoteActionVersion(BCcPromoteActionEO aPromoteActionEO, BCcDataId aPromoteActionVersionId) {

		if (aPromoteActionVersionId == null) {
			return aPromoteActionEO.getCurrentPromoteActionVersion();
		}

		BCiPromoteActionDAO promoteActionDAO = getDaoManager().getPromoteActionDAO();
		BCcPromoteActionVersionEO promoteActionVersionEO = promoteActionDAO.getPromoteActionVersion(aPromoteActionVersionId, LockMode.NONE);

		if (!BCsObjectUtils.objectsEqual(aPromoteActionEO, promoteActionVersionEO.getPromoteAction())) {
			throw new IllegalArgumentException(
					"The´requested promote action version [" + aPromoteActionVersionId + "] is not connected to this action ["
							+ aPromoteActionEO.getPromoteActionId() + "]");
		}

		return promoteActionVersionEO;
	}

	private Date normalizeValidSince(BCiSessionUser aSessionUser, Date aValidSince) {
		return normalizeValidSince(aSessionUser, aValidSince, false);

	}

	private Date normalizeValidUntil(BCiSessionUser aSessionUser, Date aValidUntil) {
		return normalizeValidUntil(aSessionUser, aValidUntil, false);
	}

	private BCcPromoteActionModificationContext resolvePromoteActionModificationContext(BCiSessionUser aSessionUser) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCcPromoteActionModificationContext promoteActionModificationContext = new BCcPromoteActionModificationContext(userEO, currentDate);
		return promoteActionModificationContext;
	}

	private static final class BCcPromoteActionModificationContext {

		private final BCcUserEO currentUser;

		private final Date currentDate;

		private BCcPromoteActionModificationContext(BCcUserEO aCurrentUser, Date aCurrentDate) {
			currentUser = aCurrentUser;
			currentDate = aCurrentDate;
		}

		/**
		 * @return the currentUser
		 */
		public BCcUserEO getCurrentUser() {
			return currentUser;
		}

		/**
		 * @return the currentDate
		 */
		public Date getCurrentDate() {
			return currentDate;
		}
	}

	private static final class BCcCustomerCategoryIdHolder {

		private final BCcDataId customerCategoryId;

		private BCcCustomerCategoryIdHolder(BCcDataId aCustomerCategoryId) {
			this.customerCategoryId = aCustomerCategoryId;
		}

		public BCcDataId getCustomerCategoryId() {
			return customerCategoryId;
		}
	}

	private static final class BCcPromoteActionSectionApprovalData {

		private final BCcUserRoleDefinitionEO userRoleDefinition;

		private final BCcPromoteActionSectionApprovalEO sourcePromoteActionSectionApproval;

		/**
		 * @param aUserRoleDefinition the user role definition
		 * @param aSourcePromoteActionSectionApproval source promote action section approval
		 */
		BCcPromoteActionSectionApprovalData(
				BCcUserRoleDefinitionEO aUserRoleDefinition,
				BCcPromoteActionSectionApprovalEO aSourcePromoteActionSectionApproval) {
			userRoleDefinition = aUserRoleDefinition;
			sourcePromoteActionSectionApproval = aSourcePromoteActionSectionApproval;
		}

		/**
		 * @return the userRole
		 */
		public BCcUserRoleDefinitionEO getUserRoleDefinition() {
			return userRoleDefinition;
		}

		/**
		 * @return the sourcePromoteActionSectionApproval
		 */
		public BCcPromoteActionSectionApprovalEO getSourcePromoteActionSectionApproval() {
			return sourcePromoteActionSectionApproval;
		}
	}

}

