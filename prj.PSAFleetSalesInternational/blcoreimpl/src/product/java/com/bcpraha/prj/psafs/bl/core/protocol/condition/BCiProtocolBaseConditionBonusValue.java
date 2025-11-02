package com.bcpraha.prj.psafs.bl.core.protocol.condition;

import java.math.BigDecimal;

/**
 * <p>
 * Title: {@link BCiProtocolBaseConditionBonusValue}
 * </p>
 * <p>
 * Description: Protocol base condition bonus value.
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
 * @date Jul 24, 2014 10:57:53 AM
 */
public interface BCiProtocolBaseConditionBonusValue {

	/**
	 * @return discount
	 */
	BigDecimal getDiscount();

	/**
	 * @return dealer rest margin %
	 */
	BigDecimal getDealerRestMargin();

	/**
	 * @return dealer rest margin amount
	 */
	BigDecimal getDealerRestMarginAmount();

}
