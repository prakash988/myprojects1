package com.bcpraha.prj.psafs.bl.facade.admin.centralaccount;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiCentralAccountExpectedExceptions}
 * </p>
 * <p>
 * Description: Central account expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 08.07.2024 13:04
 */
public interface BCiCentralAccountExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected central account detail for new exception
	 */
	Class<?> getExpectedCentralAccountDetailForNewException();

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedCentralAccountGetAvailableMarketListException();

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedCentralAccountGetAvailableMandantListException();

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedCentralAccountGetAvailableFilterMarketNameListException();

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedCentralAccountGetAvailableFilterMandantListException();

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedCentralAccountGetAvailableFilterProtocolSalesTypeListException();

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedCentralAccountFindRrdiNumbersException();

}
