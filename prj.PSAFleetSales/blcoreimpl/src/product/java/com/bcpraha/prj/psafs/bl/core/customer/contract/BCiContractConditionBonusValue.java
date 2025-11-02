package com.bcpraha.prj.psafs.bl.core.customer.contract;

import java.math.BigDecimal;

/**
 * <p>
 * Title: {@link BCiContractConditionBonusValue}
 * </p>
 * <p>
 * Description: Contract condition bonus value.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date Jul 24, 2014 10:57:53 AM
 * @version $Rev$
 */
public interface BCiContractConditionBonusValue {

	/**
	 * @return bonus value
	 */
	BigDecimal getBonus();

	/**
	 * @return action bonus value
	 */
	BigDecimal getActionBonus();

	/**
	 * @return is default ?
	 */
	boolean isDefault();

	/**
	 * @param aDefault is default ?
	 */
	void setDefault(boolean aDefault);

}
