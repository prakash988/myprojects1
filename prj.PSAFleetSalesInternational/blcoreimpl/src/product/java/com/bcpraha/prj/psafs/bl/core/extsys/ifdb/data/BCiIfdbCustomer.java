package com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data;

import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiIfdbCustomer}
 * </p>
 * <p>
 * Description: Ifdb customer
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.10.2020 11:41
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiIfdbCustomer {

	/**
	 * Gets customer code.
	 *
	 * @return the customer code
	 */
	@CSVColumnMapping(names = "AccountId", ord = 1, wordLengths = 30)
	String getCustomerCode();

	/**
	 * Gets customer name.
	 *
	 * @return the customer name
	 */
	@CSVColumnMapping(names = "AccountNameLegal", ord = 2, wordLengths = 100)
	String getCustomerLegalName();

	/**
	 * Gets country.
	 *
	 * @return the country
	 */
	@CSVColumnMapping(names = "Country", ord = 3, wordLengths = 30)
	String getCountry();

	/**
	 * Gets customer national ident.
	 *
	 * @return the customer national ident
	 */
	@CSVColumnMapping(names = "NationalIdentifierId", ord = 4, wordLengths = 40)
	String getCustomerNationalIdent();

	/**
	 * Gets customer type.
	 *
	 * @return the customer type
	 */
	@CSVColumnMapping(names = "AccountType", ord = 5, wordLengths = 30)
	String getCustomerBusinessTypeCode();

	/**
	 * Gets customer type.
	 *
	 * @return the customer type
	 */
	@CSVColumnMapping(names = "BusinessClassification", ord = 6, wordLengths = 30)
	String getCustomerBusinessClassificationCode();

	/**
	 * @return currency
	 */
	@CSVColumnMapping(names = "AccountCurrency", ord = 7, wordLengths = 3)
	String getCurrencyCode();

	/**
	 * Gets master customer code.
	 *
	 * @return the master customer code
	 */
	@CSVColumnMapping(names = "ParentAccountId", ord = 8, wordLengths = 30)
	String getMasterCustomerCode();

	/**
	 * Gets rrdi.
	 *
	 * @return the rrdi
	 */
	@CSVColumnMapping(names = "RRDI7", ord = 9, wordLengths = 40)
	String getRrdiNumber();

	/**
	 * Gets mandant.
	 *
	 * @return the mandant
	 */
	@CSVColumnMapping(names = "Brand", ord = 10, wordLengths = 30)
	String getMandantCode();

	/**
	 * Gets market code.
	 *
	 * @return the market code
	 */
	@CSVColumnMapping(names = "AccountCountry", ord = 11, wordLengths = 30)
	String getCountryCode();

	/**
	 * Gets owner user code.
	 *
	 * @return the owner user code
	 */
	@CSVColumnMapping(names = "UserID", ord = 12, wordLengths = 30)
	String getOwnerUserCode();

	/**
	 * Gets international perimeter code.
	 *
	 * @return the international perimeter code
	 */
	@CSVColumnMapping(names = "AccountIntPerimeter", ord = 13, wordLengths = 30)
	String getInternationalPerimeterCode();

	/**
	 * Gets national perimeter code.
	 *
	 * @return the national perimeter code
	 */
	@CSVColumnMapping(names = "AccountNatPerimeter", ord = 14, wordLengths = 30)
	String getNationalPerimeterCode();

	/**
	 * Gets customer category code.
	 *
	 * @return the customer category code
	 */
	@CSVColumnMapping(names = "AccountCategory", ord = 15, wordLengths = 30)
	String getCustomerCategoryCode();

	/**
	 * Gets customer branch code.
	 *
	 * @return the customer branch code
	 */
	@CSVColumnMapping(names = "Industry", ord = 16, wordLengths = 50)
	String getCustomerBranchCode();

	/**
	 * Gets national activity code.
	 *
	 * @return the national activity code
	 */
	@CSVColumnMapping(names = "NationalActivitycode", ord = 17, wordLengths = 40)
	String getNationalActivityCode();

	/**
	 * Gets customer activity type.
	 *
	 * @return the customer activity type
	 */
	@CSVColumnMapping(names = "OutOfBusiness", ord = 18, wordLengths = 30)
	String getActivityStateCode();

	/**
	 * Gets first contact date.
	 *
	 * @return the first contact date
	 */
	@CSVColumnMapping(names = "FirstContactDate", ord = 19, wordLengths = 8, metadata = "dd/MM/yyyy")
	Date getFirstContactDate();

	/**
	 * Gets international customer type code.
	 *
	 * @return the international customer type code
	 */
	@CSVColumnMapping(names = "AccountInternationalStatus", ord = 20, wordLengths = 8)
	String getInternationalCustomerTypeCode();

	/**
	 * Gets international classification code.
	 *
	 * @return the international classification code
	 */
	@CSVColumnMapping(names = "InternationalPriority", ord = 21, wordLengths = 30)
	String getInternationalClassificationCode();

	/**
	 * Gets international traffic light code.
	 *
	 * @return the international traffic light code
	 */
	@CSVColumnMapping(names = "InternationalPriority", ord = 22, wordLengths = 30)
	String getInternationalTrafficLightCode();

	/**
	 * Gets national customer type code.
	 *
	 * @return the national customer type code
	 */
	@CSVColumnMapping(names = "AccountNationalStatus", ord = 23, wordLengths = 30)
	String getNationalCustomerTypeCode();

	/**
	 * Gets national classification code.
	 *
	 * @return the national classification code
	 */
	@CSVColumnMapping(names = "NationalPriority", ord = 24, wordLengths = 30)
	String getNationalClassificationCode();

	/**
	 * Gets national traffic light code.
	 *
	 * @return the national traffic light code
	 */
	@CSVColumnMapping(names = "NatTrafficLight", ord = 25, wordLengths = 30)
	String getNationalTrafficLightCode();

	/**
	 * Gets customer origin code.
	 *
	 * @return the customer origin code
	 */
	@CSVColumnMapping(names = "AccountSource", ord = 26, wordLengths = 30)
	String getCustomerOriginCode();

	/**
	 * Gets invoice type.
	 *
	 * @return the invoice type
	 */
	@CSVColumnMapping(names = "Invoicing", ord = 27, wordLengths = 30)
	String getInvoiceCode();

	/**
	 * Gets phone.
	 *
	 * @return the phone
	 */
	@CSVColumnMapping(names = "Telephone", ord = 28, wordLengths = 40)
	String getPhone();

	/**
	 * Gets street and number.
	 *
	 * @return the street and number
	 */
	@CSVColumnMapping(names = "Address1", ord = 29, wordLengths = 200)
	String getStreetAndNumber();

	/**
	 * Gets customer address 1.
	 *
	 * @return the customer address 1
	 */
	@CSVColumnMapping(names = "Address2", ord = 30, wordLengths = 100)
	String getCustomerAddress1();

	/**
	 * Gets customer address 2.
	 *
	 * @return the customer address 2
	 */
	@CSVColumnMapping(names = "Address3", ord = 31, wordLengths = 100)
	String getCustomerAddress2();

	/**
	 * Gets zip.
	 *
	 * @return the zip
	 */
	@CSVColumnMapping(names = "AddressZIP", ord = 32, wordLengths = 30)
	String getZip();

	/**
	 * Gets city.
	 *
	 * @return the citz
	 */
	@CSVColumnMapping(names = "AddressCity", ord = 33, wordLengths = 50)
	String getCity();

	/**
	 * Gets province.
	 *
	 * @return the province
	 */
	@CSVColumnMapping(names = "AddressProvince", ord = 34, wordLengths = 50)
	String getProvince();

}
