package com.bcpraha.prj.psafs.bl.facade.protocol.discount;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiProtocolDiscountExpectedExceptions}
 * </p>
 * <p>
 * Description: protocol discount expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/19/2020 3:11 AM
 */
public interface BCiProtocolDiscountExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected protocol discount data viewing exception
	 */
	Class<?> getExpectedProtocolDiscountDataViewingException();

}
