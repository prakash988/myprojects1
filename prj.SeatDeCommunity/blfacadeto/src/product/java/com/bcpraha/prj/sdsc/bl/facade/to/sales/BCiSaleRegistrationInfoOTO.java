package com.bcpraha.prj.sdsc.bl.facade.to.sales;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarType;

/**
 * <p>
 * Title: {@link BCiSaleRegistrationInfoOTO}
 * </p>
 * <p>
 * Description: Sale registration info OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.01.2019 11:26
 */
@PlTO
public interface BCiSaleRegistrationInfoOTO extends BCiOutputDataObject {

	/**
	 * Gets identifier of the sale registration
	 *
	 * @return identifier of the sale registration
	 */
	BCcDataId getSaleRegistrationId();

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
	 * Gets the sale reporting date or <code>null</code> if the registration is not valid
	 *
	 * @return the sale reporting date
	 */
	Date getSaleReportingDate();

	/**
	 * Gets UPE for the car or <code>null</code> if the registration is not valid
	 *
	 * @return UPE for the car (2 decimal)
	 */
	BigDecimal getUpe();

}
