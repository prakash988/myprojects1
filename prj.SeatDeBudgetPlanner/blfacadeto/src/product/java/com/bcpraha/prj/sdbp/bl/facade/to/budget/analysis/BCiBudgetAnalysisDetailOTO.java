package com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Min;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisKpiType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisPromoteActionVersionSelectionType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisVisibilityType;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiBudgetAnalysisDetailOTO}
 * </p>
 * <p>
 * Description: Budget analysis detail.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @version $Rev$
 * @date 29.03.2021 11:46:00
 */
@PlTO
@BlTO
public interface BCiBudgetAnalysisDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return transaction id
	 */
	@Nullable(true)
	BCcDataId getTransactionId();

	/**
	 * @return the identifier of the budget analysis
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.BUDGET_ANALYSIS_ID_NULLABLE)
	BCcDataId getBudgetAnalysisId();

	/**
	 * @return budget analysis type
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.BUDGET_ANALYSIS_TYPE_NULLABLE)
	BCnBudgetAnalysisType getBudgetAnalysisType();

	/**
	 * @return planning year
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.PLANNING_YEAR_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, Integer> getPlanningYear();

	/**
	 * @return the car brand
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.CAR_BRAND_NULLABLE)
	BCnCarBrand getCarBrand();

	/**
	 * @return the budget analysis name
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
	@Valid
	@Nullable(false)
	List<BCiBudgetAnalysisPromoteActionTypeBudgetGroupOTO> getPromoteActionTypeBudgetGroupList();

	/* Source data */

	/**
	 * @return data type
	 */
	@Valid
	@Nullable(value = BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SOURCE_MONETARY_BASIS_TYPE_NULLABLE)
	BCiBudgetAnalysisMonetaryBasisTypeOTO getSourceMonetaryBasisType();

	/**
	 * @return baseline budget
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SOURCE_BASELINE_BUDGET_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getSourceBaselineBudget();

	/**
	 * @return volume basic version
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.SOURCE_VOLUME_BASIS_VERSION_ID_NULLABLE)
	BCiBudgetAnalysisVolumeBasisVersionOTO getSourceVolumeBasisVersion();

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

	/* Target data */

	/**
	 * @return data type
	 */
	@Valid
	@Nullable(value = BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.TARGET_MONETARY_BASIS_TYPE_NULLABLE)
	BCiBudgetAnalysisMonetaryBasisTypeOTO getTargetMonetaryBasisType();

	/**
	 * @return baseline budget
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.TARGET_BASELINE_BUDGET_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getTargetBaselineBudget();

	/**
	 * @return volume basic version
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.TARGET_VOLUME_BASIS_VERSION_ID_NULLABLE)
	BCiBudgetAnalysisVolumeBasisVersionOTO getTargetVolumeBasisVersion();

	/**
	 * @return the data target type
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
	 * @return car model list
	 */
	@Valid
	List<BCiKeyValueOTO<BCcDataId, String>> getCarModelList();

	/**
	 * @return customer category list
	 */
	@Valid
	List<BCiKeyValueOTO<BCcDataId, String>> getCustomerCategoryList();

	/**
	 * @return the grouping type
	 */
	@Valid
	@Nullable(BCcgTOConstraintMetadata.DBU_BUDGET_ANALYSIS_ENTITY.GROUPING_TYPE_NULLABLE)
	BCiBudgetAnalysisGroupingTypeOTO getGroupingType();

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

	/**
	 * @return created by user name
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BASELINE_BUDGET_ENTITY.CREATED_BY_NULLABLE)
	String getCreatedByUserName();

	/**
	 * @return created at
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BASELINE_BUDGET_ENTITY.CREATED_AT_NULLABLE)
	Date getCreatedAt();

	/**
	 * @return changed by user name
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BASELINE_BUDGET_ENTITY.CHANGED_BY_NULLABLE)
	String getChangedByUserName();

	/**
	 * @return changed at
	 */
	@Nullable(BCcgTOConstraintMetadata.DBU_BASELINE_BUDGET_ENTITY.CHANGED_AT_NULLABLE)
	Date getChangedAt();

	/**
	 * @return promote action list
	 */
	@Valid
	List<BCiBudgetAnalysisPromoteActionItemOTO> getPromoteActionList();

	/**
	 * @return budget analysis data
	 */
	@Valid
	BCiBudgetAnalysisDataOTO getBudgetAnalysisData();

	/* Field permission */

	/**
	 * @return promote action type group field permission level
	 */
	BCnPermissionLevel getPromoteActionTypeBudgetGroupFieldPermissionLevel();

	/* Activity permissions */

	/**
	 * @return budget analysis calculation permission level
	 */
	BCnPermissionLevel getBudgetAnalysisCalculationPermissionLevel();

	/**
	 * @return budget analysis copying permission level
	 */
	BCnPermissionLevel getBudgetAnalysisCopyingPermissionLevel();

	/**
	 * Indicates whether "budget analysis" can be modified or not
	 *
	 * @return permission level for the "budget analysis" modification
	 */
	BCnPermissionLevel getBudgetAnalysisModificationPermissionLevel();

	/**
	 * Indicates whether "budget analysis" can be deleted or not
	 *
	 * @return permission level for the "budget analysis" deletion
	 */
	BCnPermissionLevel getBudgetAnalysisDeletionPermissionLevel();

}
