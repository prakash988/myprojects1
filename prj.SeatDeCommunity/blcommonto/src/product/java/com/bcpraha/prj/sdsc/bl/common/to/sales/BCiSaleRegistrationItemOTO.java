package com.bcpraha.prj.sdsc.bl.common.to.sales;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarBrand;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarType;

/**
 * <p>
 * Title: {@link BCiSaleRegistrationItemOTO}
 * </p>
 * <p>
 * Description: Salesman sale registration item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.01.2019 11:47
 */
@BlTO
@PlTO(idProperty = "saleRegistrationId")
public interface BCiSaleRegistrationItemOTO extends BCiOutputDataObject {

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
	 * Gets date of registration
	 *
	 * @return date of registration
	 */
	Date getRegistrationDate();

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
	 * Gets car brand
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
	 * Gets car model name or <code>null</code> if the registration is not valid
	 *
	 * @return car model name
	 */
	String getCarModelName();

	/**
	 * Gets car line name or <code>null</code> if the registration is not valid
	 *
	 * @return car line name
	 */
	String getCarLineName();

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
