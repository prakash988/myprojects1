package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>
 * Title: {@link BCiCarModelOptionAssignableEO}
 * </p>
 * <p>
 * Description: Car model version assignable
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.03.2022 13:18
 */
public interface BCiCarModelOptionAssignableEO {

	/**
	 * Is selected boolean.
	 *
	 * @return the boolean
	 */
	Boolean getSelected();

	/**
	 * Gets discount.
	 *
	 * @return the discount
	 */
	BigDecimal getDiscount();

	/**
	 * Sets discount.
	 *
	 * @param aDiscount the discount
	 */
	void setDiscount(BigDecimal aDiscount);

	/**
	 * Gets discount amount.
	 *
	 * @return the discount amount
	 */
	BigDecimal getDiscountAmount();

	/**
	 * Sets discount amount.
	 *
	 * @param aDiscountAmount the discount amount
	 */
	void setDiscountAmount(BigDecimal aDiscountAmount);

	/**
	 * Gets change date.
	 *
	 * @return change date
	 */
	Date getChangeDate();

}
