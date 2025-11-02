package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.analysis;

import java.util.Date;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis.BCnPromoteActionAnalysisType;

/**
 * <p>
 * Title: {@link BCcPromoteActionAnalysisFacadeTestParameter}
 * </p>
 * <p>
 * Description: Promote action analysis facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 31.3.2023
 */
public class BCcPromoteActionAnalysisFacadeTestParameter extends BCcCommonTestParameter
		implements BCiPromoteActionAnalysisFacadeTestParameter {

	private final BCnPromoteActionAnalysisType promoteActionAnalysisType;
	private final Date validSince;
	private final Date validUntil;
	private final Integer year;
	private final BCcDataId promoteActionId;
	private final BCcDataId carModelId;
	private final BCcDataId customerCategoryId;
	private final BCnDataSourceType dataSourceType;
	private final BCcDataId planningSheetAId;
	private final BCcDataId planningSheetBId;
	private final Map<BCnCarBrand, BCcDataId> baselineBudgetMap;

	private final Integer expectedPromoteActionAnalysisItemCount;

	private final BCiPromoteActionAnalysisExpectedExceptions promoteActionAnalysisExpectedExceptions;

	/**
	 * Constructs {@link BCcCommonTestParameter}
	 * @param aUserTestParameter user test parameter
	 * @param aPromoteActionAnalysisType promote action analysis type
	 * @param aValidSince valid since
	 * @param aValidUntil valid until
	 * @param aYear year
	 * @param aPromoteActionId promote action id
	 * @param aCarModelId car model id
	 * @param aCustomerCategoryId customer category id
	 * @param aDataSourceType data source type
	 * @param aPlanningSheetAId the identifier of the planning sheet A
	 * @param aPlanningSheetBId the identifier of the planning sheet B
	 * @param aBaselineBudgetMap the baseline budget map
	 * @param aExpectedPromoteActionAnalysisItemCount expected promote action analysis item count
	 * @param aPromoteActionAnalysisExpectedExceptions promote action analysis expected exceptions
	 */
	public BCcPromoteActionAnalysisFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCnPromoteActionAnalysisType aPromoteActionAnalysisType,
			Date aValidSince,
			Date aValidUntil,
			Integer aYear,
			BCcDataId aPromoteActionId,
			BCcDataId aCarModelId,
			BCcDataId aCustomerCategoryId,
			BCnDataSourceType aDataSourceType,
			BCcDataId aPlanningSheetAId,
			BCcDataId aPlanningSheetBId,
			Map<BCnCarBrand, BCcDataId> aBaselineBudgetMap,
			Integer aExpectedPromoteActionAnalysisItemCount,
			BCiPromoteActionAnalysisExpectedExceptions aPromoteActionAnalysisExpectedExceptions) {

		super(aUserTestParameter);
		promoteActionAnalysisType = aPromoteActionAnalysisType;
		validSince = aValidSince;
		validUntil = aValidUntil;
		year = aYear;
		promoteActionId = aPromoteActionId;
		carModelId = aCarModelId;
		customerCategoryId = aCustomerCategoryId;
		dataSourceType = aDataSourceType;
		planningSheetAId = aPlanningSheetAId;
		planningSheetBId = aPlanningSheetBId;
		baselineBudgetMap = aBaselineBudgetMap;
		expectedPromoteActionAnalysisItemCount = aExpectedPromoteActionAnalysisItemCount;
		promoteActionAnalysisExpectedExceptions = aPromoteActionAnalysisExpectedExceptions;
	}

	@Override
	public BCnPromoteActionAnalysisType getPromoteActionAnalysisType() {
		return promoteActionAnalysisType;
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
	public Integer getYear() {
		return year;
	}

	@Override
	public BCcDataId getPromoteActionId() {
		return promoteActionId;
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
	public BCnDataSourceType getDataSourceType() {
		return dataSourceType;
	}

	@Override
	public BCcDataId getPlanningSheetAId() {
		return planningSheetAId;
	}

	@Override
	public BCcDataId getPlanningSheetBId() {
		return planningSheetBId;
	}

	@Override
	public Map<BCnCarBrand, BCcDataId> getBaselineBudgetMap() {
		return baselineBudgetMap;
	}

	@Override
	public Integer getExpectedPromoteActionAnalysisItemCount() {
		return expectedPromoteActionAnalysisItemCount;
	}

	@Override
	public BCiPromoteActionAnalysisExpectedExceptions getPromoteActionAnalysisExpectedExceptions() {
		return promoteActionAnalysisExpectedExceptions;
	}
}
