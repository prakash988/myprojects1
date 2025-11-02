package com.bcpraha.prj.psafs.bl.facade.protocol.promocode;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiPromoCodeExpectedExceptions}
 * </p>
 * <p>
 * Description: promo code expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/26/2020 9:11 AM
 */
public interface BCiPromoCodeExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return promo code detail for new expected exception
	 */
	Class<?> getExpectedPromoCodeDetailForNewException();
}
