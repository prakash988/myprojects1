package com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiIfdbProtocol}
 * </p>
 * <p>
 * Description: Ifdb protocol
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.11.2020 12:03
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiIfdbProtocol {

	/**
	 * Gets protocol code.
	 *
	 * @return the protocol code
	 */
	@CSVColumnMapping(names = "OpportunityId", ord = 1, wordLengths = 30)
	String getProtocolCode();

	/**
	 * Gets customer code.
	 *
	 * @return the customer code
	 */
	@CSVColumnMapping(names = "AccountId", ord = 2, wordLengths = 30)
	String getCustomerCode();

	/**
	 * Gets market code.
	 *
	 * @return the market code
	 */
	@CSVColumnMapping(names = "Country", ord = 3, wordLengths = 30)
	String getCountryCode();

	/**
	 * Gets protocol type code.
	 *
	 * @return the protocol type code
	 */
	@CSVColumnMapping(names = "OpportunityType", ord = 4, wordLengths = 30)
	String getProtocolTypeCode();

	/**
	 * Gets valid since.
	 *
	 * @return the valid since
	 */
	@CSVColumnMapping(names = "ValidStartDate", ord = 5, wordLengths = 8, metadata = "dd/MM/yyyy")
	Date getValidSince();

	/**
	 * Gets valid until.
	 *
	 * @return the valid until
	 */
	@CSVColumnMapping(names = "ValidEndDate", ord = 6, wordLengths = 8, metadata = "dd/MM/yyyy")
	Date getValidUntil();

	/**
	 * Gets currency code.
	 *
	 * @return the currency code
	 */
	@CSVColumnMapping(names = "OpportunityCurrency", ord = 7, wordLengths = 3)
	String getCurrencyCode();

	/**
	 * Gets master customer protocol code.
	 *
	 * @return the master customer protocol code
	 */
	@CSVColumnMapping(names = "ParentOpportunityId", ord = 8, wordLengths = 30)
	String getMasterProtocolCode();

	/**
	 * Gets sales monitoring enabled.
	 *
	 * @return the sales monitoring enabled
	 */
	@CSVColumnMapping(names = "SalesMonitoring", ord = 9, wordLengths = 1)
	String getSalesMonitoringCode();

	/**
	 * Gets mandant.
	 *
	 * @return the mandant
	 */
	@CSVColumnMapping(names = "Brand", ord = 10, wordLengths = 30)
	String getMandantCode();

	/**
	 * Gets invoice type.
	 *
	 * @return the invoice type
	 */
	@CSVColumnMapping(names = "Invoicing", ord = 11, wordLengths = 30)
	String getInvoiceCode();

	/**
	 * Gets owner user ident.
	 *
	 * @return the owner user ident
	 */
	@CSVColumnMapping(names = "UserID", ord = 12, wordLengths = 30)
	String getOwnerUserCode();

	/**
	 * Gets discount.
	 *
	 * @return the discount
	 */
	@CSVColumnMapping(names = "CustomerRate", ord = 13, wordLengths = 15, metadata = "#0.##")
	BigDecimal getDiscount();

	/**
	 * Gets financial description.
	 *
	 * @return the financial description
	 */
	@CSVColumnMapping(names = "FinancialDescription", ord = 14, wordLengths = 255)
	String getFinancialDescription();

	/**
	 * Gets subsiding financial rate.
	 *
	 * @return the subsiding financial rate
	 */
	@CSVColumnMapping(names = "SubsidingFinancialRate", ord = 15, wordLengths = 15, metadata = "#0.##")
	BigDecimal getSubsidingFinancialRate();

	/**
	 * Gets services discount.
	 *
	 * @return the services discount
	 */
	@CSVColumnMapping(names = "DiscountOnServices", ord = 16, wordLengths = 15, metadata = "#0.##")
	BigDecimal getServicesDiscount();

}
