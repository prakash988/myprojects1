package com.bcpraha.prj.sdbp.bl.facade.admin.planning;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiStockPlanningParameterTestParameter}
 * </p>
 * <p>
 * Description: Stock planning test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.05.2021 14:31
 */
public interface BCiStockPlanningParameterTestParameter extends BCiExpectedExceptionsProvider<BCiExpectedExceptions> {

	/**
	 * @return expected stock planning parameter count
	 */
	Integer getExpectedStockPlanningParameterCount();

	/**
	 * @return stock planning parameter id
	 */
	BCcDataId getStockPlanningParameterId();

	/**
	 * @return car model id list
	 */
	List<BCcDataId> getCarModelIdList();

	/**
	 * @return customer category id list
	 */
	List<BCcDataId> getCustomerCategoryIdList();

	/**
	 * @return valid since
	 */
	Date getValidSince();

	/**
	 * @return valid until
	 */
	Date getValidUntil();
}
