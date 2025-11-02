package com.bcpraha.prj.psafs.bl.core.protocol.condition;

import java.math.BigDecimal;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionBonusValue}
 * </p>
 * <p>
 * Description: Protocol base condition bonus value implementation.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date Jul 24, 2014 10:58:17 AM
 */
public class BCcProtocolBaseConditionBonusValue implements BCiProtocolBaseConditionBonusValue {

	private final BigDecimal discount;
	private final BigDecimal dealerRestMargin;
	private final BigDecimal dealerRestMarginAmount;

	/**
	 * Constructs {@link BCcProtocolBaseConditionBonusValue}
	 *
	 * @param aDiscount discount
	 * @param aDealerRestMargin dealer rest margin %
	 * @param aDealerRestMarginAmount dealer rest margin amount
	 */
	public BCcProtocolBaseConditionBonusValue(
			BigDecimal aDiscount,
			BigDecimal aDealerRestMargin,
			BigDecimal aDealerRestMarginAmount) {
		discount = aDiscount;
		dealerRestMargin = aDealerRestMargin;
		dealerRestMarginAmount = aDealerRestMarginAmount;
	}

	@Override
	public BigDecimal getDiscount() {
		return discount;
	}

	@Override
	public BigDecimal getDealerRestMargin() {
		return dealerRestMargin;
	}

	@Override
	public BigDecimal getDealerRestMarginAmount() {
		return dealerRestMarginAmount;
	}

}
