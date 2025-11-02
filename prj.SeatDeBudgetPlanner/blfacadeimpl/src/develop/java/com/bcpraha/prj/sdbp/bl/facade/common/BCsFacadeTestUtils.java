package com.bcpraha.prj.sdbp.bl.facade.common;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcEntityDependentDataId;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCsFacadeTestUtils}
 * </p>
 * <p>
 * Description: Facade test utilities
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
 * @date 8.2.2013 11:16:26
 */
public final class BCsFacadeTestUtils {

	/**
	 * Constructs {@link BCsFacadeTestUtils}
	 */
	private BCsFacadeTestUtils() {
		super();
	}

	/**
	 * Creates user identifier
	 *
	 * @param aUserIdValue Value of the identifier
	 * @return user identifier
	 */
	public static BCcDataId createUserId(Long aUserIdValue) {
		BCcDataId userId = new BCcEntityDependentDataId(aUserIdValue, BCcgMetadata.DSY_USER_ENTITY.USER_ID_ROOT_PRIMARY_KEY);
		return userId;
	}

	/**
	 * Creates planning year identifier
	 *
	 * @param aPlanningYearIdValue Value of the identifier
	 * @return planning year identifier
	 */
	public static BCcDataId createPlanningYearId(Long aPlanningYearIdValue) {
		BCcDataId planningYearId = new BCcEntityDependentDataId(
				aPlanningYearIdValue,
				BCcgMetadata.DPL_PLANNING_YEAR_ENTITY.PLANNING_YEAR_ID_ROOT_PRIMARY_KEY);
		return planningYearId;
	}

	/**
	 * Creates the planning instrument identifier
	 *
	 * @param aPlanningInstrumentIdValue Value of the identifier
	 * @return the planning instrument identifier
	 */
	public static BCcDataId createPlanningInstrumentId(Long aPlanningInstrumentIdValue) {
		BCcDataId planningInstrumentId = new BCcEntityDependentDataId(
				aPlanningInstrumentIdValue,
				BCcgMetadata.DPL_PLANNING_INSTRUMENT_ENTITY.PLANNING_INSTRUMENT_ID_ROOT_PRIMARY_KEY);
		return planningInstrumentId;
	}

	/**
	 * Creates monthly planning instrument identifier
	 *
	 * @param aMonthlyPlanningInstrumentIdValue Value of the identifier
	 * @return monthly planning instrument identifier
	 */
	public static BCcDataId createMonthlyPlanningInstrumentId(Long aMonthlyPlanningInstrumentIdValue) {
		BCcDataId monthlyPlanningInstrumentId = new BCcEntityDependentDataId(
				aMonthlyPlanningInstrumentIdValue,
				BCcgMetadata.DPL_MONTHLY_PI_ENTITY.MONTHLY_PI_ID_ROOT_PRIMARY_KEY);
		return monthlyPlanningInstrumentId;
	}

	/**
	 * Creates forecast planning instrument identifier
	 *
	 * @param aForecastPlanningInstrumentIdValue Value of the identifier
	 * @return forecast planning instrument identifier
	 */
	public static BCcDataId createForecastPlanningInstrumentId(Long aForecastPlanningInstrumentIdValue) {
		BCcDataId forecastPlanningInstrumentId = new BCcEntityDependentDataId(
				aForecastPlanningInstrumentIdValue,
				BCcgMetadata.DPL_FORECAST_PI_ENTITY.FORECAST_PI_ID_ROOT_PRIMARY_KEY);
		return forecastPlanningInstrumentId;
	}

	/**
	 * Creates planning instrument input identifier
	 *
	 * @param aPlanningInstrumentInputIdValue Value of the identifier
	 * @return planning instrument input identifier
	 */
	public static BCcDataId createPlanningInstrumentInputId(Long aPlanningInstrumentInputIdValue) {
		BCcDataId planningInstrumentInputId = new BCcEntityDependentDataId(
				aPlanningInstrumentInputIdValue,
				BCcgMetadata.DPL_PI_INPUT_ENTITY.PI_INPUT_ID_ROOT_PRIMARY_KEY);
		return planningInstrumentInputId;
	}

	/**
	 * Creates planning instrument version identifier
	 *
	 * @param aPlanningInstrumentVersionIdValue Value of the identifier
	 * @return planning instrument version identifier
	 */
	public static BCcDataId createPlanningInstrumentVersionId(Long aPlanningInstrumentVersionIdValue) {
		BCcDataId planningInstrumentVersionId = new BCcEntityDependentDataId(
				aPlanningInstrumentVersionIdValue,
				BCcgMetadata.DPL_PI_VERSION_ENTITY.PI_VERSION_ID_ROOT_PRIMARY_KEY);
		return planningInstrumentVersionId;
	}

	/**
	 * Creates planning sheet identifier
	 *
	 * @param aPlanningSheetIdValue Value of the identifier
	 * @return planning sheet identifier
	 */
	public static BCcDataId createPlanningSheetId(Long aPlanningSheetIdValue) {
		BCcDataId planningSheetId = new BCcEntityDependentDataId(
				aPlanningSheetIdValue,
				BCcgMetadata.DPL_PLANNING_SHEET_ENTITY.PLANNING_SHEET_ID_ROOT_PRIMARY_KEY);
		return planningSheetId;
	}

	/**
	 * Creates potential volume planning section identifier
	 *
	 * @param aPotentialVolumePlanningSectionIdValue Value of the identifier
	 * @return potential volume planning section identifier
	 */
	public static BCcDataId createPotentialVolumePlanningSectionId(long aPotentialVolumePlanningSectionIdValue) {
		BCcDataId potentialVolumePlanningSectionId = new BCcEntityDependentDataId(
				aPotentialVolumePlanningSectionIdValue,
				BCcgMetadata.DPL_PBV_PLANNING_SECTION_ENTITY.PBV_PLANNING_SECTION_ID_ROOT_PRIMARY_KEY);
		return potentialVolumePlanningSectionId;
	}

	/**
	 * Creates promote action identifier
	 *
	 * @param aPromoteActionIdValue Value of the identifier
	 * @return promote action identifier
	 */
	public static BCcDataId createPromoteActionId(Long aPromoteActionIdValue) {
		BCcDataId promoteActionId = new BCcEntityDependentDataId(
				aPromoteActionIdValue,
				BCcgMetadata.DPA_PROMOTE_ACTION_ENTITY.PROMOTE_ACTION_ID_ROOT_PRIMARY_KEY);
		return promoteActionId;
	}

	/**
	 * Creates promote action version identifier
	 *
	 * @param aPromoteActionVersionIdValue Value of the identifier
	 * @return promote action identifier
	 */
	public static BCcDataId createPromoteActionVersionId(Long aPromoteActionVersionIdValue) {
		BCcDataId promoteActionId = new BCcEntityDependentDataId(
				aPromoteActionVersionIdValue,
				BCcgMetadata.DPA_PROMOTE_ACTION_VERSION_ENTITY.PROMOTE_ACTION_VERSION_ID_ROOT_PRIMARY_KEY);
		return promoteActionId;
	}

	/**
	 * Creates promote action section approval identifier
	 *
	 * @param aPromoteActionSectionApprovalId Value of the identifier
	 * @return promote action identifier
	 */
	public static BCcDataId createPromoteActionSectionApprovalId(Long aPromoteActionSectionApprovalId) {
		BCcDataId promoteActionSectionApprovalId = new BCcEntityDependentDataId(
				aPromoteActionSectionApprovalId,
				BCcgMetadata.DPA_PA_SECTION_APPROVAL_ENTITY.PA_SECTION_APPROVAL_ID_ROOT_PRIMARY_KEY);
		return promoteActionSectionApprovalId;
	}

	/**
	 * Creates promote action type id
	 *
	 * @param aPlanningInstrumentVersionIdValue Value of the identifier
	 * @return promote action type id
	 */
	public static BCcDataId createPromoteActionTypeId(Long aPlanningInstrumentVersionIdValue) {
		BCcDataId planningInstrumentVersionId = new BCcEntityDependentDataId(
				aPlanningInstrumentVersionIdValue,
				BCcgMetadata.LPA_PROMOTE_ACTION_TYPE_ENTITY.PROMOTE_ACTION_TYPE_ID_ROOT_PRIMARY_KEY);
		return planningInstrumentVersionId;
	}

	/**
	 * Creates promote action document identifier
	 *
	 * @param aPromoteActionDocumentIdValue Value of the identifier
	 * @return promote action document identifier
	 */
	public static BCcDataId createPromoteActionDocumentId(Long aPromoteActionDocumentIdValue) {
		BCcDataId promoteActionDocumentId = new BCcEntityDependentDataId(
				aPromoteActionDocumentIdValue,
				BCcgMetadata.DPA_PROMOTE_ACTION_DOCUMENT_ENTITY.PROMOTE_ACTION_DOCUMENT_ID_ROOT_PRIMARY_KEY);
		return promoteActionDocumentId;
	}

	/**
	 * Creates baseline budget identifier
	 *
	 * @param aBaselineBudgetIdValue Value of the identifier
	 * @return baseline budget identifier
	 */
	public static BCcDataId createBaselineBudgetId(Long aBaselineBudgetIdValue) {
		BCcDataId baselineBudgetId = new BCcEntityDependentDataId(
				aBaselineBudgetIdValue,
				BCcgMetadata.DBU_BASELINE_BUDGET_ENTITY.BASELINE_BUDGET_ID_ROOT_PRIMARY_KEY);
		return baselineBudgetId;
	}

	/**
	 * Creates budgetAnalysis budget identifier
	 *
	 * @param aBudgetAnalysisBudgetIdValue Value of the identifier
	 * @return budgetAnalysis budget identifier
	 */
	public static BCcDataId createBudgetAnalysisId(Long aBudgetAnalysisBudgetIdValue) {
		BCcDataId budgetAnalysisBudgetId = new BCcEntityDependentDataId(
				aBudgetAnalysisBudgetIdValue,
				BCcgMetadata.DBU_BUDGET_ANALYSIS_ENTITY.BUDGET_ANALYSIS_ID_ROOT_PRIMARY_KEY);
		return budgetAnalysisBudgetId;
	}

	/**
	 * Creates document identifier
	 *
	 * @param aDocumentIdValue Valued of the identifier
	 * @return document identifier
	 */
	public static BCcDataId createDocumentId(Long aDocumentIdValue) {
		BCcDataId documentId = new BCcEntityDependentDataId(
				aDocumentIdValue,
				BCcgMetadata.DRE_DOCUMENT_ENTITY.DOCUMENT_ID_ROOT_PRIMARY_KEY);
		return documentId;
	}

	/**
	 * Creates car model identifier
	 *
	 * @param aCarModelIdValue Value of the identifier
	 * @return car model identifier
	 */
	public static BCcDataId createCarModelId(Long aCarModelIdValue) {
		BCcDataId carModelId = new BCcEntityDependentDataId(
				aCarModelIdValue,
				BCcgMetadata.LCA_CAR_MODEL_ENTITY.CAR_MODEL_ID_ROOT_PRIMARY_KEY);
		return carModelId;
	}

	/**
	 * Creates car model set identifier
	 *
	 * @param aCarModelSetIdValue Value of the identifier
	 * @return car model set identifier
	 */
	public static BCcDataId createCarModelSetId(Long aCarModelSetIdValue) {
		BCcDataId carModelSetId = new BCcEntityDependentDataId(
				aCarModelSetIdValue,
				BCcgMetadata.LCA_CAR_MODEL_SET_ENTITY.CAR_MODEL_SET_ID_ROOT_PRIMARY_KEY);
		return carModelSetId;
	}

	/**
	 * Creates customer category identifier
	 *
	 * @param aCustomerCategoryIdValue Value of the identifier
	 * @return customer category identifier
	 */
	public static BCcDataId createCustomerCategoryId(Long aCustomerCategoryIdValue) {
		BCcDataId customerCategoryId = new BCcEntityDependentDataId(
				aCustomerCategoryIdValue,
				BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY);
		return customerCategoryId;
	}

	/**
	 * Creates customer category structure identifier
	 *
	 * @param aCustomerCategoryIdValue identifier value
	 * @return customer category structure identifier
	 */
	public static BCcDataId createCustomerCategoryStructureId(Long aCustomerCategoryIdValue) {
		BCcDataId customerCategoryStructureId = new BCcEntityDependentDataId(
				aCustomerCategoryIdValue,
				BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CC_STRUCTURE_ID_ROOT_PRIMARY_KEY);
		return customerCategoryStructureId;
	}

	/**
	 * Creates customer category structure item identifier
	 *
	 * @param aCustomerCategoryStructureItemIdValue customer category structure item id value
	 * @return customer category structure item identifier
	 */
	public static BCcDataId createCustomerCategoryStructureItemId(Long aCustomerCategoryStructureItemIdValue) {
		BCcDataId customerCategoryStructureItemId = new BCcEntityDependentDataId(
				aCustomerCategoryStructureItemIdValue,
				BCcgMetadata.LCU_CC_STRUCTURE_ITEM_ENTITY.CC_STRUCTURE_ITEM_ID_ROOT_PRIMARY_KEY);
		return customerCategoryStructureItemId;
	}

	/**
	 * Creates customer cluster ID
	 *
	 * @param aCustomerClusterIdValue customer cluster ID value
	 * @return customer cluster ID
	 */
	public static BCcDataId createCustomerClusterId(Long aCustomerClusterIdValue) {
		BCcDataId customerClusterId = new BCcEntityDependentDataId(
				aCustomerClusterIdValue,
				BCcgMetadata.LCU_CUSTOMER_CLUSTER_ENTITY.CUSTOMER_CLUSTER_ID_ROOT_PRIMARY_KEY);
		return customerClusterId;
	}

	/**
	 * Creates customer category kpi ID
	 *
	 * @param aCustomerCategoryKpiIdValue customer category kpi ID value
	 * @return customer category kpi ID
	 */
	public static BCcDataId createCustomerCategoryKpiId(Long aCustomerCategoryKpiIdValue) {
		BCcDataId customerCategoryKpiId = new BCcEntityDependentDataId(
				aCustomerCategoryKpiIdValue,
				BCcgMetadata.LCU_CUSTOMER_CATEGORY_KPI_ENTITY.CUSTOMER_CATEGORY_KPI_ID_ROOT_PRIMARY_KEY);
		return customerCategoryKpiId;
	}

	/**
	 * Creates transport planning parameter identifier
	 *
	 * @param aTransportPlanningParameterId Value of the identifier
	 * @return transport planning parameter identifier
	 */
	public static BCcDataId createTransportPlanningParameterId(Long aTransportPlanningParameterId) {
		BCcDataId transportPlanningParameterId = new BCcEntityDependentDataId(
				aTransportPlanningParameterId,
				BCcgMetadata.DPL_TRANSPORT_PP_ENTITY.TRANSPORT_PLANNING_PARAM_ID_ROOT_PRIMARY_KEY);
		return transportPlanningParameterId;
	}

	/**
	 * Creates the stock planning parameter identifier
	 *
	 * @param aStockPlanningParameterIdValue Value of the identifier
	 * @return the stock planning parameter identifier
	 */
	public static BCcDataId createStockPlanningParameterId(long aStockPlanningParameterIdValue) {
		BCcDataId stockPlanningParameterId = new BCcEntityDependentDataId(
				aStockPlanningParameterIdValue,
				BCcgMetadata.DPL_STOCK_PP_ENTITY.STOCK_PLANNING_PARAM_ID_ROOT_PRIMARY_KEY);
		return stockPlanningParameterId;
	}

	/**
	 * Creates correction planning parameter identifier
	 *
	 * @param aCorrectionPlanningParameterId Value of the identifier
	 * @return correction planning parameter identifier
	 */
	public static BCcDataId createCorrectionPlanningParameterId(long aCorrectionPlanningParameterId) {
		BCcDataId correctionPlanningParameterId = new BCcEntityDependentDataId(
				aCorrectionPlanningParameterId,
				BCcgMetadata.DPL_CORRECTION_PP_ENTITY.CORRECTION_PLANNING_PARAM_ID_ROOT_PRIMARY_KEY);
		return correctionPlanningParameterId;
	}

	/**
	 * Creates car  identifier
	 *
	 * @param aCarModelIdValue Value of the identifier
	 * @return car  identifier
	 */
	public static BCcDataId createCarId(Long aCarModelIdValue) {
		BCcDataId dataId = new BCcEntityDependentDataId(
				aCarModelIdValue,
				BCcgMetadata.DCA_CAR_ENTITY.CAR_ID_ROOT_PRIMARY_KEY);
		return dataId;
	}

	/**
	 * Creates toc text block identifier
	 *
	 * @param aTocTextBlockIdValue Value of the identifier
	 * @return toc text block identifier
	 */
	public static BCcDataId createTocTextBlockId(Long aTocTextBlockIdValue) {
		BCcDataId dataId = new BCcEntityDependentDataId(
				aTocTextBlockIdValue,
				BCcgMetadata.DPA_TOC_TEXT_BLOCK_ENTITY.TOC_TEXT_BLOCK_ID_ROOT_PRIMARY_KEY);
		return dataId;
	}

	/**
	 * Creates toc category identifier
	 *
	 * @param aTocCategoryIdValue Value of the identifier
	 * @return toc category identifier
	 */
	public static BCcDataId createTocCategoryId(Long aTocCategoryIdValue) {
		BCcDataId dataId = new BCcEntityDependentDataId(
				aTocCategoryIdValue,
				BCcgMetadata.DPA_TOC_CATEGORY_ENTITY.TOC_CATEGORY_ID_ROOT_PRIMARY_KEY);
		return dataId;
	}

	/**
	 * Creates promote action toc text block identifier
	 *
	 * @param aPromoteActionTocTextBlockIdValue Value of the identifier
	 * @return promote action toc text block identifier
	 */
	public static BCcDataId createPromoteActionTocTextBlockId(Long aPromoteActionTocTextBlockIdValue) {
		BCcDataId dataId = new BCcEntityDependentDataId(
				aPromoteActionTocTextBlockIdValue,
				BCcgMetadata.DPA_PA_TOC_TEXT_BLOCK_ENTITY.PA_TOC_TEXT_BLOCK_ID_ROOT_PRIMARY_KEY);
		return dataId;
	}
}
