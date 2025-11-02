package com.bcpraha.prj.sdsc.bl.facade.to.competition.sales.report;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiInvalidSaleRegistrationReportItemOTO}
 * </p>
 * <p>
 * Description: Invalid sale registration report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.02.2019 11:26
 */
public interface BCiInvalidSaleRegistrationReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return first name
	 */
	String getFirstName();

	/**
	 * @return last name
	 */
	String getLastName();

	/**
	 * @return the dealerNumber
	 */
	String getDealerNumber();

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
	 * Gets name of the customer category code
	 *
	 * @return name of the customer category
	 */
	String getCustomerCategoryCode();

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
	 * Gets car model name or <code>null</code> if the registration is not valid
	 *
	 * @return car model name
	 */
	String getCarModelName();

	/**
	 * Gets car line code
	 *
	 * @return car line code
	 */
	String getCarLineCode();

	/**
	 * @return the carModelEquipment
	 */
	String getCarModelEquipment();

	/**
	 * Gets car selling date or <code>null</code> if the registration is not valid
	 *
	 * @return car selling date
	 */
	Date getSellingDate();

	/**
	 * Gets catalog UPE
	 *
	 * @return UPE
	 */
	BigDecimal getCatalogUpe();

	/**
	 * Gets invoice UPE
	 *
	 * @return UPE
	 */
	BigDecimal getInvoiceUpe();

	/**
	 * @return invalid registration reason list
	 */
	List<String> getInvalidRegistrationReasonList();

}
