package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSalesType;

/**
 * <p>
 * Title: {@link BCiPromoteActionTestParameter}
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
 * @date 8/5/2019 11:41 AM
 */
public interface BCiPromoteActionTestParameter extends BCiExpectedExceptionsProvider<BCiPromoteActionExpectedExceptions> {

	/**
	 * @return promote action Id
	 */
	BCcDataId getPromoteActionId();

	/**
	 * @return promote action version Id
	 */
	BCcDataId getPromoteActionVersionId();

	/**
	 * @return planning year Id
	 */
	BCcDataId getPlanningYearId();

	/**
	 * @return baseline budget
	 */
	BCcDataId getBaselineBudgetId();

	/**
	 * @return promote action type id
	 */
	BCcDataId getPromoteActionTypeId();

	/**
	 * @return data source type
	 */
	BCnDataSourceType getDataSourceType();

	/**
	 * @return promote action sales type
	 */
	BCnPromoteActionSalesType getPromoteActionSalesType();

	/**
	 * @return promote action car brand
	 */
	BCnPromoteActionCarBrand getPromoteActionCarBrand();

	/**
	 * @return published since
	 */
	Date getPublishedSince();

	/**
	 * @return published until
	 */
	Date getPublishedUntil();

	/**
	 * @return promote action version parameter
	 */
	BCiPromoteActionVersionModificationTestParameter getPromoteActionVersionModificationTestParameter();

	/**
	 * @return copy promote action version parameter
	 */
	BCiPromoteActionVersionModificationTestParameter gePromoteActionVersionCopyingTestParameter();

	/**
	 * @return expected promote action count
	 */
	Integer getExpectedPromoteActionCount();

	/**
	 * @return expected published promote action count
	 */
	Integer getExpectedPublishedPromoteActionCount();

	/**
	 * @return expected promote action version count
	 */
	Integer getExpectedPromoteActionVersionCount();

	/**
	 * @return expected pending budget approval count
	 */
	Integer getExpectedBudgetPendingApprovalCount();

	/**
	 * @return expected pending toc approval count
	 */
	Integer getExpectedTocPendingApprovalCount();

	/**
	 * @return expected available volume basis version list size
	 */
	Integer getExpectedAvailableVolumeBasisVersionListSize();

	/**
	 * @return expected available planning year list size
	 */
	Integer getExpectedAvailablePlanningYearListSize();

	/**
	 * @return expected available data source type list size
	 */
	Integer getExpectedAvailableDataSourceTypeListSize();

	/**
	 * @return expected available car model list size
	 */
	Integer getExpectedAvailableCarModelListSize();

	/**
	 * @return expected available customer category list size
	 */
	Integer getExpectedAvailableCustomerCategoryListSize();

	/**
	 * @return expected available external action list size
	 */
	Integer getExpectedAvailableExternalActionListSize();

}
