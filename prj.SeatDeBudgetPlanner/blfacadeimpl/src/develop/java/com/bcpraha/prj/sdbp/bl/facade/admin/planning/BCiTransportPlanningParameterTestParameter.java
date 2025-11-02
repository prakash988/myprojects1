package com.bcpraha.prj.sdbp.bl.facade.admin.planning;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiTransportPlanningParameterTestParameter}
 * </p>
 * <p>
 * Description: Transport planning test parameter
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
public interface BCiTransportPlanningParameterTestParameter extends BCiExpectedExceptionsProvider<BCiExpectedExceptions> {

	/**
	 * @return transport planning parameter id
	 */
	BCcDataId getTransportPlanningParameterId();

	/**
	 * @return valid since
	 */
	Date getValidSince();

	/**
	 * @return valid until
	 */
	Date getValidUntil();

	/**
	 * @return car model id list
	 */
	List<BCcDataId> getCarModelIdList();

	/**
	 * @return expected transport planning parameters
	 */
	Integer getExpectedTransportPlanningParameterCount();
}
