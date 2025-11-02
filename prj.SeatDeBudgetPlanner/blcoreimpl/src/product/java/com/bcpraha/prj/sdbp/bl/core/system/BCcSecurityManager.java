package com.bcpraha.prj.sdbp.bl.core.system;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.collections4.map.DefaultedMap;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;
import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.lib.customer.common.quartz.bl.common.job.BCnQuartzSecurityAction;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdbp.bl.common.system.BCnMandant;
import com.bcpraha.prj.sdbp.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdbp.bl.core.admin.BCnAdminSecurityAction;
import com.bcpraha.prj.sdbp.bl.core.budget.BCnBudgetSecurityAction;
import com.bcpraha.prj.sdbp.bl.core.car.BCnCarSecurityAction;
import com.bcpraha.prj.sdbp.bl.core.extsys.BCnExternalSystemSecurityAction;
import com.bcpraha.prj.sdbp.bl.core.planning.BCnPlanningSecurityAction;
import com.bcpraha.prj.sdbp.bl.core.planning.monetary.action.BCnPromoteActionSecurityAction;
import com.bcpraha.prj.sdbp.bl.core.planning.monetary.action.extsys.BCnExternalActionSecurityAction;
import com.bcpraha.prj.sdbp.bl.core.planning.volume.BCnPotentialVolumePlanningSecurityAction;
import com.bcpraha.prj.sdbp.bl.core.planning.volume.BCnVolumeForecastPlanningSecurityAction;

/**
 * <p>
 * Title: {@link BCcSecurityManager}
 * </p>
 * <p>
 * Description: Security manager
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev:$
 * @date 4.2.2013 18:29:04
 */
public class BCcSecurityManager implements BCiSecurityManager, Serializable {

	private Map<BCiSecurityAction, Boolean> securityActionMap;

	/**
	 * Constructs {@link BCcSecurityManager}
	 *
	 * @param aUserRole User role
	 * @param aMandant Mandant
	 * @param aIsVolumeForecastPlanningSupported is volume forecast planning supported
	 * @param aIsPotentialVolumePlanningSupported is potential volume planning supported
	 */
	public BCcSecurityManager(
			BCnUserRole aUserRole,
			BCnMandant aMandant,
			boolean aIsVolumeForecastPlanningSupported,
			boolean aIsPotentialVolumePlanningSupported) {
		super();
		initializeSecurityActions(aUserRole, aMandant, aIsVolumeForecastPlanningSupported, aIsPotentialVolumePlanningSupported);
	}

	@Override
	public final boolean isPossibleTo(BCiSecurityAction... aSecurityActions) {
		if (aSecurityActions == null) {
			throw new IllegalArgumentException("Security actions must be specified [null]!");
		}
		if (aSecurityActions.length == 0) {
			throw new IllegalArgumentException("Security actions must be specified [empty array]!");
		}

		for (BCiSecurityAction securityAction : aSecurityActions) {
			Boolean value = securityActionMap.get(securityAction);
			if (value == null) {
				throw new IllegalStateException("Unknown security action [" + securityAction + "]!");
			}
			if (!value) {
				return false;
			}
		}

		return true;
	}

	/**
	 * Initializes security actions
	 *
	 * @param aUserRole the user role
	 */
	private void initializeSecurityActions(
			BCnUserRole aUserRole,
			BCnMandant aMandant,
			boolean aIsVolumeForecastPlanningSupported,
			boolean aIsPotentialVolumePlanningSupported) {

		if (aUserRole.equals(BCnUserRole.AUTHORIZED_USER)) {
			securityActionMap = new DefaultedMap<>(false);
			return;
		}

		securityActionMap = new HashMap<>();

		boolean isUserRoleSupported = aUserRole.isSupported();
		boolean isAdminUser = isUserRoleSupported && BCnUserRole.ADMINISTRATOR.equals(aUserRole);
		boolean isPromoteActionManager = isUserRoleSupported
				&& (isAdminUser || BCnUserRole.PROMOTION_MANAGER.equals(aUserRole) || BCnUserRole.PROMOTION.equals(aUserRole));
		boolean isPotentialVolumePlanningManager = isUserRoleSupported
				&& (isAdminUser || BCnUserRole.DISPOSITION.equals(aUserRole));

		initializePromoteActionSecurityActions(securityActionMap, aUserRole, isUserRoleSupported, isPromoteActionManager);
		initializeExternalActionSecurityActions(securityActionMap, isUserRoleSupported);
		initializeBudgetSecurityActions(securityActionMap, aUserRole, isUserRoleSupported);
		initializeAdminSecurityActions(
				securityActionMap,
				aUserRole,
				aMandant,
				isUserRoleSupported,
				isPotentialVolumePlanningManager,
				aIsPotentialVolumePlanningSupported,
				isPromoteActionManager);
		initializeCarSecurityActions(
				securityActionMap,
				aMandant,
				isUserRoleSupported,
				isPotentialVolumePlanningManager,
				aIsPotentialVolumePlanningSupported);
		initializePlanningSecurityActions(
				securityActionMap,
				aMandant,
				isUserRoleSupported,
				isPotentialVolumePlanningManager,
				aIsVolumeForecastPlanningSupported,
				aIsPotentialVolumePlanningSupported);
		initializePotentialVolumePlanningSecurityActions(
				securityActionMap,
				aMandant,
				isUserRoleSupported,
				isPotentialVolumePlanningManager,
				aIsPotentialVolumePlanningSupported);
		initializeVolumeForecastPlanningSecurityActions(securityActionMap, aMandant, isUserRoleSupported, aIsVolumeForecastPlanningSupported);
		initializeSystemSecurityActions(securityActionMap, isAdminUser);
		initializeJobSecurityActions(securityActionMap, isAdminUser);
	}

	private void initializePromoteActionSecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnUserRole aUserRole,
			boolean aIsUserRoleSupported,
			boolean aIsPromoteActionManager) {

		boolean possibleToViewAndManageDocuments = aIsUserRoleSupported && (aIsPromoteActionManager
				|| BCnUserRole.PREMIUM_MANAGER.equals(aUserRole) || BCnUserRole.PREMIUM.equals(aUserRole)
				|| BCnUserRole.FINANCE_MANAGER.equals(aUserRole) || BCnUserRole.FINANCE.equals(aUserRole)
				|| BCnUserRole.SALES_MANAGER.equals(aUserRole) || BCnUserRole.RETAIL_SALES.equals(aUserRole)
				|| BCnUserRole.WHOLESALE_MANAGER.equals(aUserRole) || BCnUserRole.WHOLESALE.equals(aUserRole));

		aSecurityActionMap.put(BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_LIST, aIsUserRoleSupported);
		aSecurityActionMap.put(BCnPromoteActionSecurityAction.EXPORT_PROMOTE_ACTION_LIST, aIsUserRoleSupported);
		aSecurityActionMap.put(BCnPromoteActionSecurityAction.VIEW_PUBLISHED_PROMOTE_ACTION_OVERVIEW, aIsUserRoleSupported);

		aSecurityActionMap.put(BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_VERSION_LIST, aIsUserRoleSupported);
		aSecurityActionMap.put(BCnPromoteActionSecurityAction.EXPORT_PROMOTE_ACTION_VERSION_LIST, aIsUserRoleSupported);
		aSecurityActionMap.put(BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_VERSION_OVERVIEW, aIsUserRoleSupported);

		aSecurityActionMap.put(BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION, aIsUserRoleSupported);
		aSecurityActionMap.put(BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_DATA, aIsUserRoleSupported);
		aSecurityActionMap.put(BCnPromoteActionSecurityAction.CREATE_PROMOTE_ACTION, aIsPromoteActionManager);
		aSecurityActionMap.put(BCnPromoteActionSecurityAction.DELETE_PROMOTE_ACTION, false);

		aSecurityActionMap.put(BCnPromoteActionSecurityAction.CREATE_PROMOTE_ACTION_VERSION, aIsPromoteActionManager);
		aSecurityActionMap.put(BCnPromoteActionSecurityAction.MODIFY_PROMOTE_ACTION_VERSION, aIsPromoteActionManager);
		aSecurityActionMap.put(BCnPromoteActionSecurityAction.COPY_PROMOTE_ACTION_VERSION, aIsPromoteActionManager);

		aSecurityActionMap.put(BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_PLAN_DATA, aIsUserRoleSupported);
		aSecurityActionMap.put(BCnPromoteActionSecurityAction.MODIFY_PROMOTE_ACTION_PLAN_DATA, aIsPromoteActionManager);
		aSecurityActionMap.put(BCnPromoteActionSecurityAction.GENERATE_PROMOTE_ACTION_BUDGET_PLAN_TEMPLATE, aIsPromoteActionManager);
		aSecurityActionMap.put(
				BCnPromoteActionSecurityAction.GENERATE_PROMOTE_ACTION_TOC_DOCUMENT,
				aIsPromoteActionManager && BCsCommonConsts.IS_TOC_ENABLED);
		aSecurityActionMap.put(
				BCnPromoteActionSecurityAction.MODIFY_PROMOTE_ACTION_APPROVAL_STATE,
				aIsUserRoleSupported);

		aSecurityActionMap.put(BCnPromoteActionSecurityAction.DOWNLOAD_PROMOTE_ACTION_SECTION_DOCUMENT, aIsUserRoleSupported);

		aSecurityActionMap.put(BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_STATISTICS_OVERVIEW, aIsUserRoleSupported);
		aSecurityActionMap.put(BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_STATISTICS_DATA, aIsUserRoleSupported);
		aSecurityActionMap.put(BCnPromoteActionSecurityAction.GENERATE_PROMOTE_ACTION_STATISTICS_REPORT, aIsUserRoleSupported);

		aSecurityActionMap.put(BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_DOCUMENT_LIST, possibleToViewAndManageDocuments);
		aSecurityActionMap.put(BCnPromoteActionSecurityAction.EXPORT_PROMOTE_ACTION_DOCUMENT_LIST, possibleToViewAndManageDocuments);
		aSecurityActionMap.put(BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_DOCUMENT, possibleToViewAndManageDocuments);
		aSecurityActionMap.put(BCnPromoteActionSecurityAction.CREATE_PROMOTE_ACTION_DOCUMENT, possibleToViewAndManageDocuments);
		aSecurityActionMap.put(BCnPromoteActionSecurityAction.MODIFY_PROMOTE_ACTION_DOCUMENT, possibleToViewAndManageDocuments);
		aSecurityActionMap.put(BCnPromoteActionSecurityAction.DELETE_PROMOTE_ACTION_DOCUMENT, possibleToViewAndManageDocuments);
		aSecurityActionMap.put(BCnPromoteActionSecurityAction.DOWNLOAD_PROMOTE_ACTION_DOCUMENT, possibleToViewAndManageDocuments);

		/* HPTASK vojtech.foret 07.09.2022 9:13 are these permissions right? */
		boolean viewPromoteActionTocData = aIsUserRoleSupported && BCsCommonConsts.IS_TOC_ENABLED;
		boolean managePromoteActionTocData = viewPromoteActionTocData && aIsPromoteActionManager;

		aSecurityActionMap.put(BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_TOC_DATA, viewPromoteActionTocData);
		aSecurityActionMap.put(BCnPromoteActionSecurityAction.MODIFY_PROMOTE_ACTION_TOC_DATA, managePromoteActionTocData);

		aSecurityActionMap.put(BCnPromoteActionSecurityAction.VIEW_PROMOTE_ACTION_ANALYSIS_DATA, aIsUserRoleSupported);
		aSecurityActionMap.put(BCnPromoteActionSecurityAction.GENERATE_PROMOTE_ACTION_ANALYSIS_REPORT, aIsUserRoleSupported);
	}

	private void initializeExternalActionSecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			boolean aIsUserRoleSupported) {

		aSecurityActionMap.put(BCnExternalActionSecurityAction.VIEW_EXTERNAL_INCENTIVE_ACTION_LIST, aIsUserRoleSupported);
		aSecurityActionMap.put(BCnExternalActionSecurityAction.EXPORT_EXTERNAL_INCENTIVE_ACTION_LIST, aIsUserRoleSupported);
		aSecurityActionMap.put(BCnExternalActionSecurityAction.VIEW_EXTERNAL_BANK_ACTION_LIST, aIsUserRoleSupported);
		aSecurityActionMap.put(BCnExternalActionSecurityAction.EXPORT_EXTERNAL_BANK_ACTION_LIST, aIsUserRoleSupported);

		aSecurityActionMap.put(
				BCnExternalActionSecurityAction.UPDATE_EXTERNAL_ACTION_DATA,
				aIsUserRoleSupported);
	}

	private void initializeBudgetSecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnUserRole aUserRole, boolean aIsUserRoleSupported) {

		boolean viewBaselineBudgetData = aIsUserRoleSupported;
		boolean manageBaselineBudgetData =
				viewBaselineBudgetData && (BCnUserRole.ADMINISTRATOR.equals(aUserRole) || BCnUserRole.PROMOTION_MANAGER.equals(aUserRole)
						|| BCnUserRole.PROMOTION.equals(aUserRole) || BCnUserRole.FINANCE_MANAGER.equals(aUserRole)
						|| BCnUserRole.FINANCE.equals(aUserRole)
						|| BCnUserRole.SALES_MANAGER.equals(aUserRole));

		aSecurityActionMap.put(BCnBudgetSecurityAction.VIEW_BASELINE_BUDGET_OVERVIEW, viewBaselineBudgetData);
		aSecurityActionMap.put(BCnBudgetSecurityAction.VIEW_BASELINE_BUDGET_LIST, viewBaselineBudgetData);
		aSecurityActionMap.put(BCnBudgetSecurityAction.EXPORT_BASELINE_BUDGET_LIST, viewBaselineBudgetData);
		aSecurityActionMap.put(BCnBudgetSecurityAction.VIEW_BASELINE_BUDGET, viewBaselineBudgetData);
		aSecurityActionMap.put(BCnBudgetSecurityAction.COPY_BASELINE_BUDGET, manageBaselineBudgetData);
		aSecurityActionMap.put(BCnBudgetSecurityAction.CREATE_BASELINE_BUDGET, manageBaselineBudgetData);
		aSecurityActionMap.put(BCnBudgetSecurityAction.CREATE_BASELINE_BUDGET_VERSION, manageBaselineBudgetData);
		aSecurityActionMap.put(BCnBudgetSecurityAction.MODIFY_BASELINE_BUDGET, manageBaselineBudgetData);
		aSecurityActionMap.put(BCnBudgetSecurityAction.DELETE_BASELINE_BUDGET, manageBaselineBudgetData);
		aSecurityActionMap.put(BCnBudgetSecurityAction.GENERATE_BASELINE_BUDGET_PLAN_TEMPLATE, manageBaselineBudgetData);
		aSecurityActionMap.put(BCnBudgetSecurityAction.DOWNLOAD_BASELINE_BUDGET_DOCUMENT, viewBaselineBudgetData);

		boolean viewBudgetAnalysisData = aIsUserRoleSupported && BCsCommonConsts.IS_BUDGET_ANALYSIS_ENABLED;

		aSecurityActionMap.put(BCnBudgetSecurityAction.VIEW_BUDGET_ANALYSIS_OVERVIEW, viewBudgetAnalysisData);
		aSecurityActionMap.put(BCnBudgetSecurityAction.VIEW_BUDGET_ANALYSIS_LIST, viewBudgetAnalysisData);
		aSecurityActionMap.put(BCnBudgetSecurityAction.EXPORT_BUDGET_ANALYSIS_LIST, viewBudgetAnalysisData);
		aSecurityActionMap.put(BCnBudgetSecurityAction.VIEW_BUDGET_ANALYSIS, viewBudgetAnalysisData);
		aSecurityActionMap.put(BCnBudgetSecurityAction.CREATE_BUDGET_ANALYSIS, viewBudgetAnalysisData);
		aSecurityActionMap.put(BCnBudgetSecurityAction.MODIFY_BUDGET_ANALYSIS, viewBudgetAnalysisData);
		aSecurityActionMap.put(BCnBudgetSecurityAction.DELETE_BUDGET_ANALYSIS, viewBudgetAnalysisData);

		aSecurityActionMap.put(BCnBudgetSecurityAction.CALCULATE_BUDGET_ANALYSIS, viewBudgetAnalysisData);
	}

	private void initializeAdminSecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnUserRole aUserRole,
			BCnMandant aMandant,
			boolean aIsUserRoleSupported,
			boolean aIsPotentialVolumePlanningManager,
			boolean aIsPotentialVolumePlanningSupported,
			boolean aIsPromoteActionManager) {

		boolean viewPlanningParameters = aIsUserRoleSupported && aIsPotentialVolumePlanningSupported;
		boolean managePlanningParameters = viewPlanningParameters && aIsPotentialVolumePlanningManager;

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_TRANSPORT_PLANNING_PARAMETER_LIST, viewPlanningParameters);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_TRANSPORT_PLANNING_PARAMETER_LIST, viewPlanningParameters);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_TRANSPORT_PLANNING_PARAMETER, viewPlanningParameters);
		aSecurityActionMap.put(BCnAdminSecurityAction.CREATE_TRANSPORT_PLANNING_PARAMETER, managePlanningParameters);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_TRANSPORT_PLANNING_PARAMETER, managePlanningParameters);
		aSecurityActionMap.put(BCnAdminSecurityAction.DELETE_TRANSPORT_PLANNING_PARAMETER, false);

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_STOCK_PLANNING_PARAMETER_LIST, viewPlanningParameters);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_STOCK_PLANNING_PARAMETER_LIST, viewPlanningParameters);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_STOCK_PLANNING_PARAMETER, viewPlanningParameters);
		aSecurityActionMap.put(BCnAdminSecurityAction.CREATE_STOCK_PLANNING_PARAMETER, managePlanningParameters);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_STOCK_PLANNING_PARAMETER, managePlanningParameters);
		aSecurityActionMap.put(BCnAdminSecurityAction.DELETE_STOCK_PLANNING_PARAMETER, false);

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_CORRECTION_PLANNING_PARAMETER_LIST, viewPlanningParameters);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_CORRECTION_PLANNING_PARAMETER_LIST, viewPlanningParameters);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_CORRECTION_PLANNING_PARAMETER, viewPlanningParameters);
		aSecurityActionMap.put(BCnAdminSecurityAction.CREATE_CORRECTION_PLANNING_PARAMETER, managePlanningParameters);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_CORRECTION_PLANNING_PARAMETER, managePlanningParameters);
		aSecurityActionMap.put(BCnAdminSecurityAction.DELETE_CORRECTION_PLANNING_PARAMETER, false);

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_PLANNING_PARAMETERS_STATISTICS, viewPlanningParameters);

		boolean viewTocTextBlocks = aIsUserRoleSupported && BCsCommonConsts.IS_TOC_ENABLED;
		boolean manageTocTextBlocks = viewTocTextBlocks && aIsPromoteActionManager;

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_TOC_TEXT_BLOCK_LIST, viewTocTextBlocks);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_TOC_TEXT_BLOCK_LIST, viewTocTextBlocks);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_TOC_TEXT_BLOCK, viewTocTextBlocks);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_TOC_TEXT_BLOCK, manageTocTextBlocks);
		aSecurityActionMap.put(BCnAdminSecurityAction.CREATE_TOC_TEXT_BLOCK, manageTocTextBlocks);
		aSecurityActionMap.put(BCnAdminSecurityAction.DELETE_TOC_TEXT_BLOCK, manageTocTextBlocks);

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_TOC_TEXT_BLOCK_PROMOTE_ACTION_LIST, viewTocTextBlocks);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_TOC_TEXT_BLOCK_PROMOTE_ACTION_LIST, viewTocTextBlocks);

		boolean viewMasterData = aIsUserRoleSupported && BCsCommonConsts.IS_MASTER_DATA_MANAGEMENT_ENABLED;
		boolean manageMasterData = viewMasterData && (BCnUserRole.ADMINISTRATOR.equals(aUserRole)) || BCnUserRole.DISPOSITION.equals(aUserRole);

		boolean viewCarModelData = viewMasterData;
		boolean manageCarModelData = viewCarModelData && manageMasterData;

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_CAR_MODEL_LIST, viewCarModelData);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_CAR_MODEL_LIST, viewCarModelData);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_CAR_MODEL, viewCarModelData);
		aSecurityActionMap.put(BCnAdminSecurityAction.CREATE_CAR_MODEL, manageCarModelData);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_CAR_MODEL, manageCarModelData);
		aSecurityActionMap.put(BCnAdminSecurityAction.DELETE_CAR_MODEL, manageCarModelData);

		boolean viewCarModelSetData = viewMasterData;
		boolean manageCarModelSetData = viewCarModelSetData && manageMasterData;

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_CAR_MODEL_SET_LIST, viewCarModelSetData);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_CAR_MODEL_SET_LIST, viewCarModelSetData);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_CAR_MODEL_SET, viewCarModelSetData);
		aSecurityActionMap.put(BCnAdminSecurityAction.CREATE_CAR_MODEL_SET, manageCarModelSetData);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_CAR_MODEL_SET, manageCarModelSetData);
		aSecurityActionMap.put(BCnAdminSecurityAction.DELETE_CAR_MODEL_SET, manageCarModelSetData);

		boolean viewCustomerCategoryData = viewMasterData;
		boolean manageCustomerCategoryData = viewCustomerCategoryData && manageMasterData;

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_CUSTOMER_CATEGORY_STRUCTURE_LIST, viewCustomerCategoryData);
		aSecurityActionMap.put(BCnAdminSecurityAction.EXPORT_CUSTOMER_CATEGORY_STRUCTURE_LIST, viewCustomerCategoryData);
		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_CUSTOMER_CATEGORY_STRUCTURE, viewCustomerCategoryData);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_CUSTOMER_CATEGORY_STRUCTURE, manageCustomerCategoryData);
		aSecurityActionMap.put(BCnAdminSecurityAction.CREATE_CUSTOMER_CATEGORY_STRUCTURE, false);
		aSecurityActionMap.put(BCnAdminSecurityAction.DELETE_CUSTOMER_CATEGORY_STRUCTURE, manageCustomerCategoryData);
		aSecurityActionMap.put(BCnAdminSecurityAction.COPY_CUSTOMER_CATEGORY_STRUCTURE, manageCustomerCategoryData);

		aSecurityActionMap.put(BCnAdminSecurityAction.VIEW_CUSTOMER_CATEGORY_STRUCTURE_MEMBER, viewCustomerCategoryData);
		aSecurityActionMap.put(BCnAdminSecurityAction.MODIFY_CUSTOMER_CATEGORY_STRUCTURE_MEMBER, manageCustomerCategoryData);
		aSecurityActionMap.put(BCnAdminSecurityAction.CREATE_CUSTOMER_CATEGORY_STRUCTURE_MEMBER, manageCustomerCategoryData);
		aSecurityActionMap.put(BCnAdminSecurityAction.DELETE_CUSTOMER_CATEGORY_STRUCTURE_MEMBER, false);
		aSecurityActionMap.put(BCnAdminSecurityAction.ORDER_CUSTOMER_CATEGORY_STRUCTURE_MEMBERS, manageCustomerCategoryData);
		aSecurityActionMap.put(
				BCnAdminSecurityAction.MODIFY_CUSTOMER_CATEGORY_STRUCTURE_PLANNING_LEVELS,
				manageCustomerCategoryData);

	}

	private void initializeCarSecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnMandant aMandant,
			boolean aIsUserRoleSupported,
			boolean aIsPotentialVolumePlanningManager,
			boolean aIsPotentialVolumePlanningSupported) {

		boolean viewCarList = aIsPotentialVolumePlanningSupported && aIsUserRoleSupported;
		boolean manageCars = viewCarList && aIsPotentialVolumePlanningManager;

		aSecurityActionMap.put(BCnCarSecurityAction.VIEW_CAR_LIST, viewCarList);
		aSecurityActionMap.put(BCnCarSecurityAction.EXPORT_CAR_LIST, viewCarList);
		aSecurityActionMap.put(BCnCarSecurityAction.BULK_MODIFY_CAR_DATA, manageCars);

		aSecurityActionMap.put(BCnCarSecurityAction.VIEW_CAR, viewCarList);
		aSecurityActionMap.put(BCnCarSecurityAction.VIEW_CAR_BASIC_DATA, viewCarList);
		aSecurityActionMap.put(BCnCarSecurityAction.VIEW_CAR_ORDER_DATA, viewCarList);
		aSecurityActionMap.put(BCnCarSecurityAction.VIEW_CAR_PLANNING_DATA, viewCarList);
		aSecurityActionMap.put(BCnCarSecurityAction.MODIFY_CAR_PLANNING_DATA, manageCars);

	}

	private void initializePlanningSecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnMandant aMandant,
			boolean aIsUserRoleSupported,
			boolean aIsPotentialVolumePlanningManager,
			boolean aIsVolumeForecastPlanningSupported,
			boolean aIsPotentialVolumePlanningSupported) {

		boolean viewPlanningData = aIsUserRoleSupported && (aIsVolumeForecastPlanningSupported || aIsPotentialVolumePlanningSupported);
		boolean managePotentialVolumePlanningData =
				viewPlanningData && aIsPotentialVolumePlanningSupported && aIsPotentialVolumePlanningManager;
		boolean manageForecastPlanningData = viewPlanningData && aIsVolumeForecastPlanningSupported;
		boolean manageCommonPlanningData = managePotentialVolumePlanningData || manageForecastPlanningData;

		aSecurityActionMap.put(BCnPlanningSecurityAction.VIEW_PLANNING_DATA, viewPlanningData);
		aSecurityActionMap.put(BCnPlanningSecurityAction.CREATE_PLANNING_YEAR, manageCommonPlanningData);
		aSecurityActionMap.put(BCnPlanningSecurityAction.CREATE_MONTHLY_PLANNING_INSTRUMENT_INPUT, managePotentialVolumePlanningData);
		aSecurityActionMap.put(BCnPlanningSecurityAction.MODIFY_MONTHLY_PLANNING_INSTRUMENT_INPUT, managePotentialVolumePlanningData);
		aSecurityActionMap.put(BCnPlanningSecurityAction.CREATE_FORECAST_PLANNING_INSTRUMENT_INPUT, manageForecastPlanningData);
		aSecurityActionMap.put(BCnPlanningSecurityAction.MODIFY_FORECAST_PLANNING_INSTRUMENT_INPUT, manageForecastPlanningData);
		aSecurityActionMap.put(BCnPlanningSecurityAction.TOGGLE_PLANNING_SHEET_FAVOURITE_FLAG, viewPlanningData);
		aSecurityActionMap.put(BCnPlanningSecurityAction.VISIT_PLANNING_SHEET, viewPlanningData);
	}

	private void initializePotentialVolumePlanningSecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnMandant aMandant,
			boolean aIsUserRoleSupported,
			boolean aIsPotentialVolumePlanningManager,
			boolean aIsPotentialVolumePlanningSupported) {

		boolean viewPotentialVolumePlan = aIsPotentialVolumePlanningSupported && aIsUserRoleSupported;
		boolean managePotentialVolumePlan = viewPotentialVolumePlan && aIsPotentialVolumePlanningManager;

		aSecurityActionMap.put(BCnPotentialVolumePlanningSecurityAction.VIEW_POTENTIAL_VOLUME_PLAN_OVERVIEW, viewPotentialVolumePlan);
		aSecurityActionMap.put(BCnPotentialVolumePlanningSecurityAction.CREATE_POTENTIAL_VOLUME_PLAN, managePotentialVolumePlan);
		aSecurityActionMap.put(BCnPotentialVolumePlanningSecurityAction.VIEW_POTENTIAL_VOLUME_PLAN, viewPotentialVolumePlan);
		aSecurityActionMap.put(BCnPotentialVolumePlanningSecurityAction.VIEW_POTENTIAL_VOLUME_PLAN_TOTAL_DATA, viewPotentialVolumePlan);
		aSecurityActionMap.put(BCnPotentialVolumePlanningSecurityAction.FREEZE_POTENTIAL_VOLUME_PLAN, managePotentialVolumePlan);
		aSecurityActionMap.put(BCnPotentialVolumePlanningSecurityAction.PUBLISH_POTENTIAL_VOLUME_PLAN, managePotentialVolumePlan);
		aSecurityActionMap.put(BCnPotentialVolumePlanningSecurityAction.VALIDATE_POTENTIAL_VOLUME_PLAN, managePotentialVolumePlan);
		aSecurityActionMap.put(BCnPotentialVolumePlanningSecurityAction.CALCULATE_POTENTIAL_VOLUME_PLAN_DATA, managePotentialVolumePlan);
		aSecurityActionMap.put(BCnPotentialVolumePlanningSecurityAction.GENERATE_POTENTIAL_VOLUME_PLAN_REPORT, viewPotentialVolumePlan);

		aSecurityActionMap.put(BCnPotentialVolumePlanningSecurityAction.VIEW_POTENTIAL_VOLUME_PLAN_SECTION_DATA, viewPotentialVolumePlan);
		aSecurityActionMap.put(BCnPotentialVolumePlanningSecurityAction.CREATE_POTENTIAL_VOLUME_PLAN_SECTION, managePotentialVolumePlan);
		aSecurityActionMap.put(BCnPotentialVolumePlanningSecurityAction.MODIFY_POTENTIAL_VOLUME_PLAN_SECTION_DATA, managePotentialVolumePlan);
		aSecurityActionMap.put(BCnPotentialVolumePlanningSecurityAction.DELETE_POTENTIAL_VOLUME_PLAN_SECTION, managePotentialVolumePlan);
	}

	private void initializeVolumeForecastPlanningSecurityActions(
			Map<BCiSecurityAction, Boolean> aSecurityActionMap,
			BCnMandant aMandant,
			boolean aIsUserRoleSupported,
			boolean aIsVolumeForecastPlanningSupported) {

		boolean viewVolumeForecastPlan = aIsVolumeForecastPlanningSupported && aIsUserRoleSupported;
		boolean manageVolumeForecastPlan = viewVolumeForecastPlan;

		aSecurityActionMap.put(BCnVolumeForecastPlanningSecurityAction.VIEW_VOLUME_FORECAST_PLAN, viewVolumeForecastPlan);
		aSecurityActionMap.put(BCnVolumeForecastPlanningSecurityAction.CREATE_VOLUME_FORECAST_PLAN, manageVolumeForecastPlan);
		aSecurityActionMap.put(BCnVolumeForecastPlanningSecurityAction.PUBLISH_VOLUME_FORECAST_PLAN, viewVolumeForecastPlan);
		aSecurityActionMap.put(BCnVolumeForecastPlanningSecurityAction.EXPORT_VOLUME_FORECAST_PLAN_DATA, viewVolumeForecastPlan);

	}

	private void initializeSystemSecurityActions(Map<BCiSecurityAction, Boolean> aSecurityActionMap, boolean aIsAdminUser) {

		aSecurityActionMap.put(BCnQuartzSecurityAction.VIEW_QUARTZ_JOB_LIST, aIsAdminUser);
		aSecurityActionMap.put(BCnQuartzSecurityAction.VIEW_QUARTZ_JOB, aIsAdminUser);
		aSecurityActionMap.put(BCnQuartzSecurityAction.MODIFY_QUARTZ_JOB, aIsAdminUser);
		aSecurityActionMap.put(BCnQuartzSecurityAction.EXECUTE_QUARTZ_JOB, aIsAdminUser);
	}

	private void initializeJobSecurityActions(Map<BCiSecurityAction, Boolean> aSecurityActionMap, boolean aIsAdminUser) {
		aSecurityActionMap.put(BCnSystemSecurityAction.CLEAN_DATABASE, aIsAdminUser);
		aSecurityActionMap.put(BCnExternalActionSecurityAction.UPDATE_ALL_EXTERNAL_ACTION_DATA, aIsAdminUser);
		aSecurityActionMap.put(BCnPromoteActionSecurityAction.UPDATE_PROMOTE_ACTION_BUDGET_PLANS, aIsAdminUser);
		aSecurityActionMap.put(BCnExternalSystemSecurityAction.IMPORT_DWH_DATA, aIsAdminUser);
		aSecurityActionMap.put(BCnExternalSystemSecurityAction.DOWNLOAD_EXTERNAL_SYSTEM_LOG_DOCUMENT, aIsAdminUser);
	}

	private static final long serialVersionUID = 1L;

}
