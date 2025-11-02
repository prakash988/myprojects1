package com.bcpraha.prj.psafs.bl.core.customer.contract;

import java.math.BigDecimal;

/**
 * <p>
 * Title: {@link BCiCustomerContractBonusData}
 * </p>
 * <p>
 * Description: customer contract bonus data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/4/2019 2:45 PM
 */
public interface BCiCustomerContractBonusData {

	/**
	 * @return car model comment
	 */
	String getCarModelComment();

	/**
	 * @return car count
	 */
	Integer getCarCount();

	/**
	 * @return discount
	 */
	BigDecimal getDiscount();

	/**
	 * @return bonus
	 */
	BigDecimal getBonus();

	/**
	 * @return volume bonus
	 */
	BigDecimal getVolumeBonus();

	/**
	 * @return action bonus
	 */
	BigDecimal getActionBonus();

	/**
	 * @return bonus comment
	 */
	String getBonusComment();
}