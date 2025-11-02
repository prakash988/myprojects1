package com.bcpraha.prj.psafs.bl.facade.dealer;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiDealerExpectedExceptions}
 * </p>
 * <p>
 * Description: Customer expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 28. 11. 2013 18:55:10
 */
public interface BCiDealerExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected dealer view info exception
	 */
	Class<?> getExpectedDealerInfoViewException();

	/**
	 * @return expected dealers updating exception
	 */
	Class<?> getExpectedDealersUpdatingException();
}
