package com.bcpraha.prj.psafs.bl.facade.bonus;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiBonusPaymentExpectedExceptions}
 * </p>
 * <p>
 * Description: bonus payment expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 4/12/2022 12:37 PM
 */
public interface BCiBonusPaymentExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedBonusPaymentAsPaidMarkException();

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedBonusPaymentAsUnpaidMarkException();
}
