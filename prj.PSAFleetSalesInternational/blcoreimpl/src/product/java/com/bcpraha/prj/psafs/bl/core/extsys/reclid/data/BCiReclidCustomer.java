package com.bcpraha.prj.psafs.bl.core.extsys.reclid.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiReclidCustomer}
 * </p>
 * <p>
 * Description: Reclid customer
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
public interface BCiReclidCustomer {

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
	 * Gets customer national ident.
	 *
	 * @return the customer national ident
	 */
	@CSVColumnMapping(names = "NationalIdentifierId", ord = 3, wordLengths = 40)
	String getCustomerNationalIdent();

	/**
	 * Gets customer type.
	 *
	 * @return the customer type
	 */
	@CSVColumnMapping(names = "AccountType", ord = 4, wordLengths = 30)
	String getCustomerBusinessTypeCode();

	/**
	 * Gets master customer code.
	 *
	 * @return the master customer code
	 */
	@CSVColumnMapping(names = "ParentAccountId", ord = 5, wordLengths = 30)
	String getMasterCustomerCode();

	/**
	 * Gets rrdi.
	 *
	 * @return the rrdi
	 */
	@CSVColumnMapping(names = "RRDI7", ord = 6, wordLengths = 40)
	String getRrdiNumber();

	/**
	 * Gets mandant.
	 *
	 * @return the mandant
	 */
	@CSVColumnMapping(names = "Brand", ord = 7, wordLengths = 30)
	String getMandantCode();

	/**
	 * Gets market code.
	 *
	 * @return the market code
	 */
	@CSVColumnMapping(names = "AccountCountry", ord = 8, wordLengths = 30)
	String getCountryCode();

	/**
	 * Gets owner user code.
	 *
	 * @return the owner user code
	 */
	@CSVColumnMapping(names = "UserID", ord = 9, wordLengths = 30)
	String getOwnerUserCode();

	/**
	 * Gets customer activity type.
	 *
	 * @return the customer activity type
	 */
	@CSVColumnMapping(names = "OutOfBusiness", ord = 10, wordLengths = 30)
	String getActivityStateCode();

	/**
	 * Gets invoice type.
	 *
	 * @return the invoice type
	 */
	@CSVColumnMapping(names = "Invoicing", ord = 11, wordLengths = 30)
	String getInvoiceCode();

	/**
	 * Gets buy back type.
	 *
	 * @return the buy back type
	 */
	@CSVColumnMapping(names = "BuyBack", ord = 12, wordLengths = 30)
	String getBuyBackCode();

}
