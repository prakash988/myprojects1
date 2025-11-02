package com.bcpraha.prj.psafs.bl.facade.bonus;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiBonusPaymentExportSelectionExpectedExceptions}
 * </p>
 * <p>
 * Description: bonus payment export selection expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 4/6/2022 5:49 PM
 */
public interface BCiBonusPaymentExportSelectionExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedBonusPaymentsExportedSelectionPreparationException();
}
