package com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.validation.constraints.Min;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisGroupingType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisKpiType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisMonetaryBasisType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisPromoteActionVersionSelectionType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisVisibilityType;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiBudgetAnalysisITO}
 * </p>
 * <p>
 * Description: Budget analysis ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 29.03.2021 14:46
 */
@PlTO
public interface BCiBudgetAnalysisITO extends BCiInputDataObject {

	/**
	 * @return transaction id
	 */
	@Nullable(true)
	BCcDataId getTransactionId();

	/**
	 * @return planning year id
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.PLANNING_YEAR_ID_NULLABLE)
	BCcDataId getPlanningYearId();

	/**
	 * @return car brand
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.CAR_BRAND_NULLABLE)
	BCnCarBrand getCarBrand();

	/**
	 * @return baseline budget name
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.BUDGET_ANALYSIS_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.BUDGET_ANALYSIS_NAME_LENGTH)
	String getBudgetAnalysisName();

	/**
	 * @return the start date of the wave
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * @return the end date of the wave
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();

	/**
	 * @return visibility type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.VISIBILITY_TYPE_NULLABLE)
	BCnBudgetAnalysisVisibilityType getVisibilityType();

	/**
	 * @return promote action type group list
	 */
	@Nullable(false)
	List<BCcDataId> getPromoteActionTypeBudgetGroupList();

	/**
	 * @return monetary basis type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SOURCE_MONETARY_BASIS_TYPE_NULLABLE)
	BCnBudgetAnalysisMonetaryBasisType getSourceMonetaryBasisType();

	/**
	 * @return baseline budget
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SOURCE_BASELINE_BUDGET_ID_NULLABLE)
	BCcDataId getSourceBaselineBudgetId();

	/**
	 * @return volume basic version
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SOURCE_VOLUME_BASIS_VERSION_ID_NULLABLE)
	BCcDataId getSourceVolumeBasisVersionId();

	/**
	 * @return the data source type
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SOURCE_DATA_SOURCE_TYPE_NULLABLE)
	BCnDataSourceType getSourceDataSourceType();

	/**
	 * @return source penetration percentage
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SOURCE_PENETRATION_PERCENTAGE_NULLABLE)
	@Min(0)
	BigDecimal getSourcePenetrationPercentage();

	/**
	 * @return monetary basis type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.TARGET_MONETARY_BASIS_TYPE_NULLABLE)
	BCnBudgetAnalysisMonetaryBasisType getTargetMonetaryBasisType();

	/**
	 * @return baseline budget
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.TARGET_BASELINE_BUDGET_ID_NULLABLE)
	BCcDataId getTargetBaselineBudgetId();

	/**
	 * @return volume basic version
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.TARGET_VOLUME_BASIS_VERSION_ID_NULLABLE)
	BCcDataId getTargetVolumeBasisVersionId();

	/**
	 * @return the data source type
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.TARGET_DATA_SOURCE_TYPE_NULLABLE)
	BCnDataSourceType getTargetDataSourceType();

	/**
	 * @return target penetration percentage
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.TARGET_PENETRATION_PERCENTAGE_NULLABLE)
	@Min(0)
	BigDecimal getTargetPenetrationPercentage();

	/**
	 * @return customer category
	 */
	List<BCcDataId> getCarModelList();

	/**
	 * @return customer category
	 */
	List<BCcDataId> getCustomerCategoryList();

	/**
	 * @return the grouping type
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.GROUPING_TYPE_NULLABLE)
	BCnBudgetAnalysisGroupingType getGroupingType();

	/**
	 * @return the KPI type
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.KPI_TYPE_NULLABLE)
	BCnBudgetAnalysisKpiType getKpiType();

	/**
	 * @return selection type
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.PA_VERSION_SELECTION_TYPE_NULLABLE)
	BCnBudgetAnalysisPromoteActionVersionSelectionType getPromoteActionVersionSelectionType();

}
