package com.bcpraha.prj.sdbp.bl.facade.budget.analysis;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisGroupingType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisKpiType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisMonetaryBasisType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisPromoteActionVersionSelectionType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisType;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;

/**
 * <p>
 * Title: {@link BCiBudgetAnalysisTestParameter}
 * </p>
 * <p>
 * Description: budget analysis test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 29.03.2021 10:25
 */
public interface BCiBudgetAnalysisTestParameter
		extends BCiCommonTestParameter, BCiExpectedExceptionsProvider<BCiBudgetAnalysisExpectedExceptions> {

	/**
	 * @return budget analysis id
	 */
	BCcDataId getBudgetAnalysisId();

	/**
	 * @return promote action id
	 */
	BCcDataId getPromoteActionId();

	/**
	 * @return promote action version id
	 */
	BCcDataId getPromoteActionVersionId();

	/**
	 * @return planning year id
	 */
	BCcDataId getPlanningYearId();

	/**
	 * @return (source) volume basis version id
	 */
	BCcDataId getVolumeBasisVersionId();

	/**
	 * @return target volume basis version id
	 */
	BCcDataId getTargetVolumeBasisVersionId();

	/**
	 * @return car model id
	 */
	BCcDataId getCarModelId();

	/**
	 * @return customer category id
	 */
	BCcDataId getCustomerCategoryId();

	/**
	 * @return valid since date
	 */
	Date getValidSince();

	/**
	 * @return valid until date
	 */
	Date getValidUntil();

	/**
	 * @return is selected
	 */
	boolean isSelected();

	/**
	 * @return to commit budget analysis promote action transaction
	 */
	boolean isBudgetAnalysisPromoteActionTransactionCommitExpected();

	/**
	 * @return car brand
	 */
	BCnCarBrand getCarBrand();

	/**
	 * @return selection type
	 */
	BCnBudgetAnalysisPromoteActionVersionSelectionType getSelectionType();

	/**
	 * @return source data source type
	 */
	BCnDataSourceType getSourceDataSourceType();

	/**
	 * @return source base line budget id
	 */
	BCcDataId getSourceBaselineBudgetId();

	/**
	 * @return source monetary basis type
	 */
	BCnBudgetAnalysisMonetaryBasisType getSourceMonetaryBasisType();

	/**
	 * @return source penetration percentage
	 */
	BigDecimal getSourcePenetrationPercentage();

	/**
	 * @return target data source type
	 */
	BCnDataSourceType getTargetDataSourceType();

	/**
	 * @return target base line budget id
	 */
	BCcDataId getTargetBaselineBudgetId();

	/**
	 * @return target monetary basis type
	 */
	BCnBudgetAnalysisMonetaryBasisType getTargetMonetaryBasisType();

	/**
	 * @return target penetration percentage
	 */
	BigDecimal getTargetPenetrationPercentage();

	/**
	 * @return valid since date for {@code getAvailablePromoteActionVersionList}
	 */
	Date getPromoteActionValidSince();

	/**
	 * @return valid until date {@code getAvailablePromoteActionVersionList}
	 */
	Date getPromoteActionValidUntil();

	/**
	 * @return budget analysis type
	 */
	BCnBudgetAnalysisType getBudgetAnalysisType();

	/**
	 * @return budget analysis grouping type
	 */
	BCnBudgetAnalysisGroupingType getBudgetAnalysisGroupingType();

	/**
	 * @return kpi type
	 */
	BCnBudgetAnalysisKpiType getKpiType();

	/**
	 * @return expected budget analysis count
	 */
	Integer getExpectedBudgetAnalysisCount();

	/**
	 * @return expected budget analysis promote action count
	 */
	Integer getExpectedBudgetAnalysisPromoteActionCount();

	/**
	 * @return expected available planning year count
	 */
	Integer getExpectedAvailablePlanningYearCount();

	/**
	 * @return expected available baseline budget count
	 */
	Integer getExpectedAvailableBaselineBudgetCount();

	/**
	 * @return Expected Available Budget Analysis Monetary Basis Type Count
	 */
	Integer getExpectedAvailableBudgetAnalysisMonetaryBasisTypeCount();

	/**
	 * @return Expected Available Volume Basis Version Count
	 */
	Integer getExpectedAvailableVolumeBasisVersionCount();

	/**
	 * @return Expected Available Data Source Type Count
	 */
	Integer getExpectedAvailableDataSourceTypeCount();

	/**
	 * @return Expected Available Car Model Count
	 */
	Integer getExpectedAvailableCarModelCount();

	/**
	 * @return Expected Available Customer Category Count
	 */
	Integer getExpectedAvailableCustomerCategoryCount();

	/**
	 * @return Expected Available Promote Action Version Count
	 */
	Integer getExpectedAvailablePromoteActionVersionCount();

	/**
	 * @return Expected Available Budget Analysis Grouping Type Count
	 */
	Integer getExpectedAvailableBudgetAnalysisGroupingTypeCount();

	/**
	 * @return Expected Available Budget Analysis Kpi Type Count
	 */
	Integer getExpectedAvailableBudgetAnalysisKpiTypeCount();
}
