package com.bcpraha.prj.sdbp.bl.facade.budget.analysis;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisGroupingType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisKpiType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisMonetaryBasisType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisPromoteActionVersionSelectionType;
import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisType;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcBudgetAnalysisTestParameter}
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
public class BCcBudgetAnalysisTestParameter extends BCcCommonTestParameter implements BCiBudgetAnalysisTestParameter {

	private final BCcDataId budgetAnalysisId;
	private final BCcDataId promoteActionId;
	private final BCcDataId promoteActionVersionId;
	private final BCcDataId volumeBasisVersionId;
	private final BCcDataId targetVolumeBasisVersionId;
	private final BCcDataId carModelId;
	private final BCcDataId customerCategoryId;
	private final Date validSince;
	private final Date validUntil;
	private final Boolean isSelected;
	private final Boolean isBudgetAnalysisPromoteActionTransactionCommitExpected;
	private final BCcDataId planningYearId;
	private final BCnCarBrand carBrand;
	private final BCnBudgetAnalysisPromoteActionVersionSelectionType selectionType;
	private final BCnDataSourceType sourceDataSourceType;
	private final BCcDataId sourceBaselineBudgetId;
	private final BCnBudgetAnalysisMonetaryBasisType sourceMonetaryBasisType;
	private final BigDecimal sourcePenetrationPercentage;
	private final BCnDataSourceType targetDataSourceType;
	private final BCcDataId targetBaselineBudgetId;
	private final BCnBudgetAnalysisMonetaryBasisType targetMonetaryBasisType;
	private final BigDecimal targetPenetrationPercentage;
	private final Date promoteActionValidSince;
	private final Date promoteActionValidUntil;
	private final BCnBudgetAnalysisType budgetAnalysisType;
	private final BCnBudgetAnalysisGroupingType budgetAnalysisGroupingType;
	private final BCnBudgetAnalysisKpiType kpiType;
	private final Integer expectedBudgetAnalysisCount;
	private final Integer expectedBudgetAnalysisPromoteActionCount;
	private final Integer expectedAvailablePlanningYearCount;
	private final Integer expectedAvailableBaselineBudgetCount;
	private final Integer expectedAvailableBudgetAnalysisMonetaryBasisTypeCount;
	private final Integer expectedAvailableVolumeBasisVersionCount;
	private final Integer expectedAvailableDataSourceTypeCount;
	private final Integer expectedAvailableCarModelCount;
	private final Integer expectedAvailableCustomerCategoryCount;
	private final Integer expectedAvailablePromoteActionVersionCount;
	private final Integer expectedAvailableBudgetAnalysisGroupingTypeCount;
	private final Integer expectedAvailableBudgetAnalysisKpiTypeCount;

	private final BCiBudgetAnalysisExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcCommonTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aBudgetAnalysisId budget analysis id
	 * @param aPromoteActionId promote action id
	 * @param aPromoteActionVersionId promote action version id
	 * @param aVolumeBasisVersionId volume basis version id
	 * @param aTargetVolumeBasisVersionId target volume basis version id
	 * @param aCarModelId car model id
	 * @param aCustomerCategoryId customer category id
	 * @param aPlanningYearId planning year id
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aIsSelected is selected
	 * @param aIsBudgetAnalysisPromoteActionTransactionCommitExpected to commit budget analysis promote action transaction
	 * @param aCarBrand car brand
	 * @param aSelectionType selection type
	 * @param aSourceDataSourceType source data source type
	 * @param aSourceBaselineBudgetId source base line budget id
	 * @param aSourceMonetaryBasisType source monetary basis type
	 * @param aSourcePenetrationPercentage source penetration percentage
	 * @param aTargetDataSourceType target data source type
	 * @param aTargetBaselineBudgetId target base line budget id
	 * @param aTargetMonetaryBasisType target monetary basis type
	 * @param aTargetPenetrationPercentage target penetration percentage
	 * @param aPromoteActionValidSince valid since date for promote action
	 * @param aPromoteActionValidUntil valid until date for promote action
	 * @param aBudgetAnalysisType budget analysis type
	 * @param aBudgetAnalysisGroupingType budget analysis grouping type
	 * @param aKpiType kpi type
	 * @param aExpectedBudgetAnalysisCount expected budget analysis count
	 * @param aExpectedBudgetAnalysisPromoteActionCount expected budget analysis promote action count
	 * @param aExpectedAvailablePlanningYearCount expected available planning year count
	 * @param aExpectedAvailableBaselineBudgetCount expected available baseline budget count
	 * @param aExpectedAvailableBudgetAnalysisMonetaryBasisTypeCount expected available budget analysis monetary basis type count
	 * @param aExpectedAvailableVolumeBasisVersionCount expected available volume basis version count
	 * @param aExpectedAvailableDataSourceTypeCount expected available data source type count
	 * @param aExpectedAvailableCarModelCount expected available car model count
	 * @param aExpectedAvailableCustomerCategoryCount expected available customer category count
	 * @param aExpectedAvailablePromoteActionVersionCount expected available promote action version count
	 * @param aExpectedAvailableBudgetAnalysisGroupingTypeCount expected available budget analysis grouping type count
	 * @param aExpectedAvailableBudgetAnalysisKpiTypeCount expected available budget analysis kpi type count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcBudgetAnalysisTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aBudgetAnalysisId,
			BCcDataId aPromoteActionId,
			BCcDataId aPromoteActionVersionId,
			BCcDataId aVolumeBasisVersionId,
			BCcDataId aTargetVolumeBasisVersionId,
			BCcDataId aCarModelId,
			BCcDataId aCustomerCategoryId,
			BCcDataId aPlanningYearId,
			Date aValidSince,
			Date aValidUntil,
			boolean aIsSelected,
			boolean aIsBudgetAnalysisPromoteActionTransactionCommitExpected,
			BCnCarBrand aCarBrand,
			BCnBudgetAnalysisPromoteActionVersionSelectionType aSelectionType,
			BCnDataSourceType aSourceDataSourceType,
			BCcDataId aSourceBaselineBudgetId,
			BCnBudgetAnalysisMonetaryBasisType aSourceMonetaryBasisType,
			BigDecimal aSourcePenetrationPercentage,
			BCnDataSourceType aTargetDataSourceType,
			BCcDataId aTargetBaselineBudgetId,
			BCnBudgetAnalysisMonetaryBasisType aTargetMonetaryBasisType,
			BigDecimal aTargetPenetrationPercentage,
			Date aPromoteActionValidSince,
			Date aPromoteActionValidUntil,
			BCnBudgetAnalysisType aBudgetAnalysisType,
			BCnBudgetAnalysisGroupingType aBudgetAnalysisGroupingType,
			BCnBudgetAnalysisKpiType aKpiType,
			Integer aExpectedBudgetAnalysisCount,
			Integer aExpectedBudgetAnalysisPromoteActionCount,
			Integer aExpectedAvailablePlanningYearCount,
			Integer aExpectedAvailableBaselineBudgetCount,
			Integer aExpectedAvailableBudgetAnalysisMonetaryBasisTypeCount,
			Integer aExpectedAvailableVolumeBasisVersionCount,
			Integer aExpectedAvailableDataSourceTypeCount,
			Integer aExpectedAvailableCarModelCount,
			Integer aExpectedAvailableCustomerCategoryCount,
			Integer aExpectedAvailablePromoteActionVersionCount,
			Integer aExpectedAvailableBudgetAnalysisGroupingTypeCount,
			Integer aExpectedAvailableBudgetAnalysisKpiTypeCount,
			BCiBudgetAnalysisExpectedExceptions aExpectedExceptions) {

		super(aUserTestParameter);
		budgetAnalysisId = aBudgetAnalysisId;
		promoteActionId = aPromoteActionId;
		promoteActionVersionId = aPromoteActionVersionId;
		volumeBasisVersionId = aVolumeBasisVersionId;
		targetVolumeBasisVersionId = aTargetVolumeBasisVersionId;
		carModelId = aCarModelId;
		customerCategoryId = aCustomerCategoryId;
		planningYearId = aPlanningYearId;
		validSince = aValidSince;
		validUntil = aValidUntil;
		isSelected = aIsSelected;
		isBudgetAnalysisPromoteActionTransactionCommitExpected = aIsBudgetAnalysisPromoteActionTransactionCommitExpected;
		carBrand = aCarBrand;
		selectionType = aSelectionType;
		sourceDataSourceType = aSourceDataSourceType;
		sourceBaselineBudgetId = aSourceBaselineBudgetId;
		sourceMonetaryBasisType = aSourceMonetaryBasisType;
		sourcePenetrationPercentage = aSourcePenetrationPercentage;
		targetDataSourceType = aTargetDataSourceType;
		targetBaselineBudgetId = aTargetBaselineBudgetId;
		targetMonetaryBasisType = aTargetMonetaryBasisType;
		targetPenetrationPercentage = aTargetPenetrationPercentage;
		promoteActionValidSince = aPromoteActionValidSince;
		promoteActionValidUntil = aPromoteActionValidUntil;
		budgetAnalysisType = aBudgetAnalysisType;
		budgetAnalysisGroupingType = aBudgetAnalysisGroupingType;
		kpiType = aKpiType;
		expectedBudgetAnalysisCount = aExpectedBudgetAnalysisCount;
		expectedBudgetAnalysisPromoteActionCount = aExpectedBudgetAnalysisPromoteActionCount;
		expectedAvailablePlanningYearCount = aExpectedAvailablePlanningYearCount;
		expectedAvailableBaselineBudgetCount = aExpectedAvailableBaselineBudgetCount;
		expectedAvailableBudgetAnalysisMonetaryBasisTypeCount = aExpectedAvailableBudgetAnalysisMonetaryBasisTypeCount;
		expectedAvailableVolumeBasisVersionCount = aExpectedAvailableVolumeBasisVersionCount;
		expectedAvailableDataSourceTypeCount = aExpectedAvailableDataSourceTypeCount;
		expectedAvailableCarModelCount = aExpectedAvailableCarModelCount;
		expectedAvailableCustomerCategoryCount = aExpectedAvailableCustomerCategoryCount;
		expectedAvailablePromoteActionVersionCount = aExpectedAvailablePromoteActionVersionCount;
		expectedAvailableBudgetAnalysisGroupingTypeCount = aExpectedAvailableBudgetAnalysisGroupingTypeCount;
		expectedAvailableBudgetAnalysisKpiTypeCount = aExpectedAvailableBudgetAnalysisKpiTypeCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCiBudgetAnalysisExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

	@Override
	public BCcDataId getBudgetAnalysisId() {
		return budgetAnalysisId;
	}

	@Override
	public BCcDataId getPromoteActionId() {
		return promoteActionId;
	}

	@Override
	public BCcDataId getPromoteActionVersionId() {
		return promoteActionVersionId;
	}

	@Override
	public BCcDataId getPlanningYearId() {
		return planningYearId;
	}

	@Override
	public BCcDataId getVolumeBasisVersionId() {
		return volumeBasisVersionId;
	}

	@Override
	public BCcDataId getTargetVolumeBasisVersionId() {
		return targetVolumeBasisVersionId;
	}

	@Override
	public BCcDataId getCarModelId() {
		return carModelId;
	}

	@Override
	public BCcDataId getCustomerCategoryId() {
		return customerCategoryId;
	}

	@Override
	public Date getValidSince() {
		return validSince;
	}

	@Override
	public Date getValidUntil() {
		return validUntil;
	}

	@Override
	public boolean isSelected() {
		return isSelected;
	}

	@Override
	public boolean isBudgetAnalysisPromoteActionTransactionCommitExpected() {
		return isBudgetAnalysisPromoteActionTransactionCommitExpected;
	}

	@Override
	public BCnCarBrand getCarBrand() {
		return carBrand;
	}

	@Override
	public BCnBudgetAnalysisPromoteActionVersionSelectionType getSelectionType() {
		return selectionType;
	}

	@Override
	public BCnDataSourceType getSourceDataSourceType() {
		return sourceDataSourceType;
	}

	@Override
	public BCcDataId getSourceBaselineBudgetId() {
		return sourceBaselineBudgetId;
	}

	@Override
	public BCnBudgetAnalysisMonetaryBasisType getSourceMonetaryBasisType() {
		return sourceMonetaryBasisType;
	}

	@Override
	public BigDecimal getSourcePenetrationPercentage() {
		return sourcePenetrationPercentage;
	}

	@Override
	public BCnDataSourceType getTargetDataSourceType() {
		return targetDataSourceType;
	}

	@Override
	public BCcDataId getTargetBaselineBudgetId() {
		return targetBaselineBudgetId;
	}

	@Override
	public BCnBudgetAnalysisMonetaryBasisType getTargetMonetaryBasisType() {
		return targetMonetaryBasisType;
	}

	@Override
	public BigDecimal getTargetPenetrationPercentage() {
		return targetPenetrationPercentage;
	}

	@Override
	public Date getPromoteActionValidSince() {
		return promoteActionValidSince;
	}

	@Override
	public Date getPromoteActionValidUntil() {
		return promoteActionValidUntil;
	}

	@Override
	public BCnBudgetAnalysisType getBudgetAnalysisType() {
		return budgetAnalysisType;
	}

	@Override
	public BCnBudgetAnalysisGroupingType getBudgetAnalysisGroupingType() {
		return budgetAnalysisGroupingType;
	}

	@Override
	public BCnBudgetAnalysisKpiType getKpiType() {
		return kpiType;
	}

	@Override
	public Integer getExpectedBudgetAnalysisCount() {
		return expectedBudgetAnalysisCount;
	}

	@Override
	public Integer getExpectedBudgetAnalysisPromoteActionCount() {
		return expectedBudgetAnalysisPromoteActionCount;
	}

	@Override
	public Integer getExpectedAvailablePlanningYearCount() {
		return expectedAvailablePlanningYearCount;
	}

	@Override
	public Integer getExpectedAvailableBaselineBudgetCount() {
		return expectedAvailableBaselineBudgetCount;
	}

	@Override
	public Integer getExpectedAvailableBudgetAnalysisMonetaryBasisTypeCount() {
		return expectedAvailableBudgetAnalysisMonetaryBasisTypeCount;
	}

	@Override
	public Integer getExpectedAvailableVolumeBasisVersionCount() {
		return expectedAvailableVolumeBasisVersionCount;
	}

	@Override
	public Integer getExpectedAvailableDataSourceTypeCount() {
		return expectedAvailableDataSourceTypeCount;
	}

	@Override
	public Integer getExpectedAvailableCarModelCount() {
		return expectedAvailableCarModelCount;
	}

	@Override
	public Integer getExpectedAvailableCustomerCategoryCount() {
		return expectedAvailableCustomerCategoryCount;
	}

	@Override
	public Integer getExpectedAvailablePromoteActionVersionCount() {
		return expectedAvailablePromoteActionVersionCount;
	}

	@Override
	public Integer getExpectedAvailableBudgetAnalysisGroupingTypeCount() {
		return expectedAvailableBudgetAnalysisGroupingTypeCount;
	}

	@Override
	public Integer getExpectedAvailableBudgetAnalysisKpiTypeCount() {
		return expectedAvailableBudgetAnalysisKpiTypeCount;
	}
}
