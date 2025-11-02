package com.bcpraha.prj.psafs.bl.core.bonus.payment;

import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusEO;

/**
 * <p>
 * Title: {@link BCiBonusPaymentCalculator}
 * </p>
 * <p>
 * Description: Bonus payment calculator
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.04.2022 14:04
 */
public interface BCiBonusPaymentCalculator {

	/**
	 * @param aBonusEO the bonus id
	 */
	void updateBonusPayments(BCcBonusEO aBonusEO);

}
