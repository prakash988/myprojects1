package com.bcpraha.prj.psafs.bl.facade.to.car;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiCarBonusApplicationReportDataOTO}
 * </p>
 * <p>
 * Description: The car bonus application report data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 14. 4. 2014 8:59:12
 */
public interface BCiCarBonusApplicationReportDataOTO extends BCiOutputDataObject {

	/* Dealer data */

	/**
	 * @return the dealer number
	 */
	String getDealerNumber();

	/**
	 * @return the dealer name
	 */
	String getDealerName();

	/**
	 * @return the street
	 */
	String getStreet();

	/**
	 * @return the streetNumber
	 */
	String getStreetNumber();

	/**
	 * @return the city
	 */
	String getCity();

	/**
	 * @return the zip
	 */
	String getZip();

	/**
	 * @return the salesArea
	 */
	String getSalesAreaName();

	/* Customer contract data */

	/**
	 * @return the number of the business customer
	 */
	String getBusinessCustomerNumber();

	/**
	 * @return the name of the customer
	 */
	String getCustomerName();

	/**
	 * @return the name of the customer contract type
	 */
	String getCustomerContractTypeName();

	/**
	 * @return the start date of the contract
	 */
	Date getValidSince();

	/**
	 * @return the start date of the contract
	 */
	Date getValidUntil();

	/* Car bonus application data */

	/**
	 * @return car bonus application number
	 */
	String getCarBonusApplicationNumber();

	/**
	 * @return sales contract date
	 */
	Date getSalesContractDate();

	/**
	 * @return the name of the car model
	 */
	String getCarModelName();

	/**
	 * @return the order number (entered by user)
	 */
	String getOrderNumber();

	/**
	 * @return the VIN (entered by user)
	 */
	String getVin();

	/**
	 * @return the order number (DIALOG)
	 */
	String getExternalOrderNumber();

	/**
	 * @return the VIN (DIALOG)
	 */
	String getExternalVin();

	/**
	 * @return the discount
	 */
	String getDiscount();

	/**
	 * @return the bonus
	 */
	String getBonus();

	/**
	 * @return the buy back type
	 */
	String getBuyBackTypeName();

	/**
	 * @return special bonus list
	 */
	List<String> getCustomerContractSpecialBonusNameList();

	/**
	 * @return original bank product number
	 */
	String getOriginalBankProductNumber();

	/**
	 * @return bank product number
	 */
	String getBankProductNumber();

}
