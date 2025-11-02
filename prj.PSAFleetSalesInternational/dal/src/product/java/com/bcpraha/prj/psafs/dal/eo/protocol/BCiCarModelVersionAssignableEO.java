package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.util.Date;

import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelVersionEO;

/**
 * <p>
 * Title: {@link BCiCarModelVersionAssignableEO}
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
public interface BCiCarModelVersionAssignableEO {

	/**
	 * Is selected boolean.
	 *
	 * @return the boolean
	 */
	Boolean getSelected();

	/**
	 * Sets selected.
	 *
	 * @param aSelected the selected
	 */
	void setSelected(Boolean aSelected);

	/**
	 * Gets discount amount.
	 *
	 * @return the discount amount
	 */
	Integer getCarCount();

	/**
	 * Sets discount amount.
	 *
	 * @param aDiscountAmount the discount amount
	 */
	void setCarCount(Integer aDiscountAmount);

	/**
	 * @return change date
	 */
	Date getChangeDate();

	/**
	 * @return car model version
	 */
	BCcCarModelVersionEO getCarModelVersion();

}
