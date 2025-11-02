package com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data;

import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiIfdbBonusProtocol}
 * </p>
 * <p>
 * Description: ifdb bonus protocol
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/11/2021 10:23 AM
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiIfdbBonusProtocol {

	/**
	 * Gets protocol code
	 *
	 * @return the protocol code
	 */
	@CSVColumnMapping(names = "OpportunityId", ord = 1)
	String getProtocolCode();

	/**
	 * Gets customer code
	 *
	 * @return the customer code
	 */
	@CSVColumnMapping(names = "AccountId", ord = 2)
	String getCustomerCode();

	/**
	 * Gets country
	 *
	 * @return the country
	 */
	@CSVColumnMapping(names = "Country", ord = 3)
	String getCountry();

	/**
	 * Gets protocol type code
	 *
	 * @return the protocol type code
	 */
	@CSVColumnMapping(names = "OpportunityType", ord = 4)
	String getProtocolTypeCode();

	/**
	 * Gets valid since
	 *
	 * @return the valid since
	 */
	@CSVColumnMapping(names = "ValidStartDate", ord = 5, metadata = "dd/MM/yyyy")
	Date getValidSince();

	/**
	 * Gets valid until
	 *
	 * @return the valid until
	 */
	@CSVColumnMapping(names = "ValidEndDate", ord = 6, metadata = "dd/MM/yyyy")
	Date getValidUntil();

	/**
	 * Gets currency code
	 *
	 * @return the currency code
	 */
	@CSVColumnMapping(names = "OpportunityCurrency", ord = 7)
	String getCurrencyCode();

	/**
	 * Gets filler
	 *
	 * @return the filler
	 */
	@CSVColumnMapping(names = "ParentOpportunityId", ord = 8)
	String getFiller();

	/**
	 * Gets sales monitoring enabled
	 *
	 * @return the sales monitoring enabled
	 */
	@CSVColumnMapping(names = "SalesMonitoring", ord = 9)
	String getSalesMonitoringCode();

	/**
	 * Gets owner user ident
	 *
	 * @return the owner user ident
	 */
	@CSVColumnMapping(names = "UserID", ord = 10)
	String getOwnerUserCode();

	/**
	 * Gets filler1
	 *
	 * @return the filler1
	 */
	@CSVColumnMapping(names = "StartDateForExcludedRenter", ord = 11)
	String getFiller1();

	/**
	 * Gets filler2
	 *
	 * @return the filler2
	 */
	@CSVColumnMapping(names = "EndDateForExcludedRenter", ord = 12)
	String getFiller2();

	/**
	 * Gets filler3
	 *
	 * @return the filler3
	 */
	@CSVColumnMapping(names = "TypologyForExcludedRenter", ord = 13)
	String getFiller3();

	/**
	 * Gets filler4
	 *
	 * @return the filler4
	 */
	@CSVColumnMapping(names = "StartDateForExcludedCountry", ord = 14)
	String getFiller4();

	/**
	 * Gets filler5
	 *
	 * @return the filler5
	 */
	@CSVColumnMapping(names = "EndDateForExcludedCountry", ord = 15)
	String getFiller5();

	/**
	 * Gets filler6
	 *
	 * @return the filler6
	 */
	@CSVColumnMapping(names = "TypologyForExcludedCountry", ord = 16)
	String getFiller6();

	/**
	 * Gets filler7
	 *
	 * @return the filler7
	 */
	@CSVColumnMapping(names = "ExcludedCountry", ord = 17)
	String getFiller7();

	/**
	 * Gets bonus PSA
	 *
	 * @return the bonus PSA
	 */
	@CSVColumnMapping(names = "BonusPSA", ord = 18)
	Boolean getBonusPsa();

	/**
	 * Gets mandant code
	 *
	 * @return the mandant code
	 */
	@CSVColumnMapping(names = "BrandTrtt", ord = 19)
	String getMandantCode();

	/**
	 * Gets country code
	 *
	 * @return the country code
	 */
	@CSVColumnMapping(names = "CountryTrtt", ord = 20)
	String getMarketCode();
}
