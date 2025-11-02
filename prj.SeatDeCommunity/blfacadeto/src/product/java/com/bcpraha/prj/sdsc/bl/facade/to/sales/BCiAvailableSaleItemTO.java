package com.bcpraha.prj.sdsc.bl.facade.to.sales;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarBrand;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarType;

/**
 * <p>
 * Title: {@link BCiAvailableSaleItemTO}
 * </p>
 * <p>
 * Description: The salesman sale item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 26. 2. 2016 14:41:35
 */
@PlTO
public interface BCiAvailableSaleItemTO extends BCiOutputDataObject {

	/**
	 * Gets car type
	 *
	 * @return car type
	 */
	BCnCarType getCarType();

	/**
	 * Gets commission number
	 *
	 * @return commission number
	 */
	String getCommissionNumber();

	/**
	 * Gets commission year
	 *
	 * @return commission year
	 */
	Integer getCommissionYear();

	/**
	 * Gets name of the customer or <code>null</code> if the registration is not valid
	 *
	 * @return name of the customer
	 */
	String getCustomerName();

	/**
	 * Gets name of the customer category or <code>null</code> if the registration is not valid
	 *
	 * @return name of the customer category
	 */
	String getCustomerCategory();

	/**
	 * Gets VIN or <code>null</code> if the registration is not valid
	 *
	 * @return VIN car
	 */
	String getVin();

	/**
	 * Get car brand
	 *
	 * @return car brand
	 */
	BCnCarBrand getCarBrand();

	/**
	 * Gets car model code or <code>null</code> if the registration is not valid
	 *
	 * @return car model code
	 */
	String getCarModelCode();

	/**
	 * Gets car selling date or <code>null</code> if the registration is not valid
	 *
	 * @return car selling date
	 */
	Date getSellingDate();

	/**
	 * Gets UPE for the car or <code>null</code> if the registration is not valid
	 *
	 * @return UPE for the car (2 decimal)
	 */
	BigDecimal getUpe();

	/* Action securities */

	/**
	 * @return sale deletion permission level
	 */
	BCnPermissionLevel getAvailableSaleDeletionPermissionLevel();

}
