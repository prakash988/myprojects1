package com.bcpraha.prj.psafs.bl.core.extsys.reclid.data;

import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiReclidProtocol}
 * </p>
 * <p>
 * Description: Reclid protocol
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
public interface BCiReclidProtocol {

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
	 * Gets valid since.
	 *
	 * @return the valid since
	 */
	@CSVColumnMapping(names = "ValidStartDate", ord = 4, wordLengths = 8, metadata = "dd/MM/yyyy")
	Date getValidSince();

	/**
	 * Gets valid until.
	 *
	 * @return the valid until
	 */
	@CSVColumnMapping(names = "ValidEndDate", ord = 5, wordLengths = 8, metadata = "dd/MM/yyyy")
	Date getValidUntil();

	/**
	 * Gets master customer protocol code.
	 *
	 * @return the master customer protocol code
	 */
	@CSVColumnMapping(names = "ParentOpportunityId", ord = 6, wordLengths = 30)
	String getMasterProtocolCode();

	/**
	 * Gets mandant.
	 *
	 * @return the mandant
	 */
	@CSVColumnMapping(names = "Brand", ord = 7, wordLengths = 30)
	String getMandantCode();

	/**
	 * Gets invoice type.
	 *
	 * @return the invoice type
	 */
	@CSVColumnMapping(names = "Invoicing", ord = 8, wordLengths = 30)
	String getInvoiceCode();

	/**
	 * Gets owner user ident.
	 *
	 * @return the owner user ident
	 */
	@CSVColumnMapping(names = "UserID", ord = 9, wordLengths = 30)
	String getOwnerUserCode();

	/**
	 * Gets rrdi.
	 *
	 * @return the rrdi
	 */
	@CSVColumnMapping(names = "RRDI7", ord = 10, wordLengths = 40)
	String getRrdiNumber();

	/**
	 * Gets protocol name.
	 *
	 * @return the protocol name
	 */
	@CSVColumnMapping(names = "OpportunityName", ord = 11, wordLengths = 40)
	String getProtocolName();

	/**
	 * Gets url.
	 *
	 * @return the url
	 */
	@CSVColumnMapping(names = "URL", ord = 12, wordLengths = 200)
	String getUrl();

	/**
	 * Gets document name.
	 *
	 * @return the document name
	 */
	@CSVColumnMapping(names = "AttachmentName", ord = 13, wordLengths = 200)
	String getDocumentName();

	/**
	 * Gets created at.
	 *
	 * @return the created at
	 */
	@CSVColumnMapping(names = "CreatedDate", ord = 14, wordLengths = 8, metadata = "dd/MM/yyyy HH:mm")
	Date getCreatedAt();

	/**
	 * Gets protocol level.
	 *
	 * @return the protocol level
	 */
	@CSVColumnMapping(names = "OpportunityType", ord = 15, wordLengths = 30)
	String getProtocolTypeCode();

	/**
	 * Gets buy back type.
	 *
	 * @return the buy back type
	 */
	@CSVColumnMapping(names = "BuyBack", ord = 16, wordLengths = 30)
	String getBuyBackCode();

	/**
	 * Gets sales type.
	 *
	 * @return the sales type
	 */
	@CSVColumnMapping(names = "Servi2", ord = 17, wordLengths = 1)
	Boolean getServi2();

}
