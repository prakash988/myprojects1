package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSalesType;

/**
 * <p>
 * Title: {@link BCcPromoteActionTestParameter}
 * </p>
 * <p>
 * Description: promote action test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/5/2019 10:30 AM
 */
public class BCcPromoteActionTestParameter implements BCiPromoteActionTestParameter {

	private final BCcDataId promoteActionId;
	private final BCcDataId promoteActionVersionId;
	private final BCcDataId planningYearId;
	private final BCcDataId baselineBudgetId;
	private final BCcDataId promoteActionTypeId;
	private final BCnDataSourceType dataSourceType;
	private final BCnPromoteActionSalesType promoteActionSalesType;
	private final BCnPromoteActionCarBrand promoteActionCarBrand;
	private final Date publishedSince;
	private final Date publishedUntil;
	private final BCiPromoteActionVersionModificationTestParameter promoteActionVersionCopyingTestParameter;
	private final BCiPromoteActionVersionModificationTestParameter promoteActionVersionModificationTestParameter;
	private final Integer expectedPromoteActionCount;
	private final Integer expectedPublishedPromoteActionCount;
	private final Integer expectedPromoteActionVersionCount;
	private final Integer expectedBudgetPendingApprovalCount;
	private final Integer expectedTocPendingApprovalCount;
	private final Integer expectedAvailableVolumeBasisVersionListSize;
	private final Integer expectedAvailablePlanningYearListSize;
	private final Integer expectedAvailableDataSourceTypeListSize;
	private final Integer expectedAvailableCarModelListSize;
	private final Integer expectedAvailableCustomerCategoryListSize;
	private final Integer expectedAvailableExternalActionListSize;
	private final BCiPromoteActionExpectedExceptions promoteActionExpectedExceptions;

	/**
	 * @param aPromoteActionId promote action id
	 * @param aPromoteActionVersionId promote action version
	 * @param aPlanningYearId planning year id
	 * @param aBaselineBudgetId baseline budget id
	 * @param aPromoteActionTypeId promote action type id
	 * @param aDataSourceType data source type
	 * @param aPromoteActionSalesType promote action sales type
	 * @param aPromoteActionCarBrand promote action car brand
	 * @param aPublishedSince published since
	 * @param aPublishedUntil published until
	 * @param aPromoteActionVersionModificationTestParameter promote action version parameter
	 * @param aPromoteActionVersionCopyingTestParameter copy promote action version parameter
	 * @param aExpectedPromoteActionCount expected promote action count
	 * @param aExpectedPublishedPromoteActionCount expected published promote action count
	 * @param aExpectedPromoteActionVersionCount expected promote action version count
	 * @param aExpectedBudgetPendingApprovalCount expected budget pending approval count
	 * @param aExpectedTocPendingApprovalCount expected toc pending approval count
	 * @param aExpectedAvailableVolumeBasisVersionListSize expected available volume basis version list size
	 * @param aExpectedAvailablePlanningYearListSize expected available planning year list size
	 * @param aExpectedAvailableDataSourceTypeListSize expected available data source type list size
	 * @param aExpectedAvailableCarModelListSize expected available car model list size
	 * @param aExpectedAvailableCustomerCategoryListSize expected available customer category list size
	 * @param aExpectedAvailableExternalActionListSize expected available external action list size
	 * @param aPromoteActionExpectedExceptions promote action expected exceptions
	 */
	public BCcPromoteActionTestParameter(
			BCcDataId aPromoteActionId,
			BCcDataId aPromoteActionVersionId,
			BCcDataId aPlanningYearId,
			BCcDataId aBaselineBudgetId, BCcDataId aPromoteActionTypeId,
			BCnDataSourceType aDataSourceType,
			BCnPromoteActionSalesType aPromoteActionSalesType,
			BCnPromoteActionCarBrand aPromoteActionCarBrand,
			Date aPublishedSince,
			Date aPublishedUntil,
			BCiPromoteActionVersionModificationTestParameter aPromoteActionVersionModificationTestParameter,
			BCiPromoteActionVersionModificationTestParameter aPromoteActionVersionCopyingTestParameter,
			Integer aExpectedPromoteActionCount,
			Integer aExpectedPublishedPromoteActionCount,
			Integer aExpectedPromoteActionVersionCount,
			Integer aExpectedBudgetPendingApprovalCount,
			Integer aExpectedTocPendingApprovalCount,
			Integer aExpectedAvailableVolumeBasisVersionListSize,
			Integer aExpectedAvailablePlanningYearListSize,
			Integer aExpectedAvailableDataSourceTypeListSize,
			Integer aExpectedAvailableCarModelListSize,
			Integer aExpectedAvailableCustomerCategoryListSize,
			Integer aExpectedAvailableExternalActionListSize,
			BCiPromoteActionExpectedExceptions aPromoteActionExpectedExceptions) {
		promoteActionId = aPromoteActionId;
		promoteActionVersionId = aPromoteActionVersionId;
		planningYearId = aPlanningYearId;
		baselineBudgetId = aBaselineBudgetId;
		promoteActionTypeId = aPromoteActionTypeId;
		dataSourceType = aDataSourceType;
		promoteActionSalesType = aPromoteActionSalesType;
		promoteActionCarBrand = aPromoteActionCarBrand;
		publishedSince = aPublishedSince;
		publishedUntil = aPublishedUntil;
		promoteActionVersionModificationTestParameter = aPromoteActionVersionModificationTestParameter;
		promoteActionVersionCopyingTestParameter = aPromoteActionVersionCopyingTestParameter;
		expectedPromoteActionCount = aExpectedPromoteActionCount;
		expectedPublishedPromoteActionCount = aExpectedPublishedPromoteActionCount;
		expectedPromoteActionVersionCount = aExpectedPromoteActionVersionCount;
		expectedBudgetPendingApprovalCount = aExpectedBudgetPendingApprovalCount;
		expectedTocPendingApprovalCount = aExpectedTocPendingApprovalCount;
		expectedAvailableVolumeBasisVersionListSize = aExpectedAvailableVolumeBasisVersionListSize;
		expectedAvailablePlanningYearListSize = aExpectedAvailablePlanningYearListSize;
		expectedAvailableDataSourceTypeListSize = aExpectedAvailableDataSourceTypeListSize;
		expectedAvailableCarModelListSize = aExpectedAvailableCarModelListSize;
		expectedAvailableCustomerCategoryListSize = aExpectedAvailableCustomerCategoryListSize;
		expectedAvailableExternalActionListSize = aExpectedAvailableExternalActionListSize;
		promoteActionExpectedExceptions = aPromoteActionExpectedExceptions;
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
	public BCcDataId getBaselineBudgetId() {
		return baselineBudgetId;
	}

	@Override
	public BCcDataId getPromoteActionTypeId() {
		return promoteActionTypeId;
	}

	@Override
	public BCnDataSourceType getDataSourceType() {
		return dataSourceType;
	}

	@Override
	public BCnPromoteActionSalesType getPromoteActionSalesType() {
		return promoteActionSalesType;
	}

	@Override
	public BCnPromoteActionCarBrand getPromoteActionCarBrand() {
		return promoteActionCarBrand;
	}

	@Override
	public Date getPublishedSince() {
		return publishedSince;
	}

	@Override
	public Date getPublishedUntil() {
		return publishedUntil;
	}

	@Override
	public BCiPromoteActionVersionModificationTestParameter getPromoteActionVersionModificationTestParameter() {
		return promoteActionVersionModificationTestParameter;
	}

	@Override
	public BCiPromoteActionVersionModificationTestParameter gePromoteActionVersionCopyingTestParameter() {
		return promoteActionVersionCopyingTestParameter;
	}

	@Override
	public Integer getExpectedPromoteActionCount() {
		return expectedPromoteActionCount;
	}

	@Override
	public Integer getExpectedPublishedPromoteActionCount() {
		return expectedPublishedPromoteActionCount;
	}

	@Override
	public Integer getExpectedPromoteActionVersionCount() {
		return expectedPromoteActionVersionCount;
	}

	/**
	 * @return the expectedBudgetPendingApprovalCount
	 */
	@Override
	public Integer getExpectedBudgetPendingApprovalCount() {
		return expectedBudgetPendingApprovalCount;
	}

	/**
	 * @return the expectedTocPendingApprovalCount
	 */
	@Override
	public Integer getExpectedTocPendingApprovalCount() {
		return expectedTocPendingApprovalCount;
	}

	@Override
	public Integer getExpectedAvailableVolumeBasisVersionListSize() {
		return expectedAvailableVolumeBasisVersionListSize;
	}

	@Override
	public Integer getExpectedAvailablePlanningYearListSize() {
		return expectedAvailablePlanningYearListSize;
	}

	@Override
	public Integer getExpectedAvailableDataSourceTypeListSize() {
		return expectedAvailableDataSourceTypeListSize;
	}

	@Override
	public Integer getExpectedAvailableCarModelListSize() {
		return expectedAvailableCarModelListSize;
	}

	@Override
	public Integer getExpectedAvailableCustomerCategoryListSize() {
		return expectedAvailableCustomerCategoryListSize;
	}

	@Override
	public Integer getExpectedAvailableExternalActionListSize() {
		return expectedAvailableExternalActionListSize;
	}

	@Override
	public BCiPromoteActionExpectedExceptions getExpectedExceptions() {
		return promoteActionExpectedExceptions;
	}
}
