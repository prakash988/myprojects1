package com.bcpraha.prj.sdbp.bl.facade.admin.carmodel;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiCarModelSetExpectedExceptions}
 * </p>
 * <p>
 * Description: CarModelSet expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 7/25/2023 1:31 PM
 */
public interface BCiCarModelSetExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * Gets expected exception for test of method getAvailableCarModelSetMembetItemList
	 *
	 * @return expected exception for test of method getAvailableCarModelSetMembetItemList
	 */
	Class<?> getExpectedAvailableCarModelSetMemberItemListException();

	/**
	 * Gets expected exception for test of method getAvailablePlanningInstrumentTypeList
	 *
	 * @return expected exception for test of method getAvailablePlanningInstrumentTypeList
	 */
	Class<?> getExpectedAvailablePlanningInstrumentTypeListException();

	/**
	 * Gets expected exception for test of method getAvailableYearList
	 *
	 * @return expected exception for test of method getAvailableYearList
	 */
	Class<?> getExpectedAvailableYearListException();

}
