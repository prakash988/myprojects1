package com.bcpraha.prj.psafs.bl.facade.customer.contract;

import java.math.BigDecimal;

/**
 * <p>
 * Title: {@link BCiCustomerContractConditionCarModelBonusData}
 * </p>
 * <p>
 * Description: The customer contract condition car model bonus data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 29. 12. 2014 14:55:07
 * @version $Rev: $
 */
public interface BCiCustomerContractConditionCarModelBonusData {

	/**
	 * @return indicates whether bonus data exists 
	 */
	boolean isBonusFound();
	
	/**
	 * @return the dependent value
	 */
	BigDecimal getDependentValue();

	/**
	 * @return the bonus
	 */
	BigDecimal getBonus();

	/**
	 * @return the action bonus
	 */
	BigDecimal getActionBonus();

}
