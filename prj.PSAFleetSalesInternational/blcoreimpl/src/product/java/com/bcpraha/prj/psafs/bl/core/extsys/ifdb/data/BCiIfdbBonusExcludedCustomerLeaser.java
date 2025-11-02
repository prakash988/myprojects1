package com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiIfdbBonusExcludedCustomerLeaser}
 * </p>
 * <p>
 * Description: bonus excluded customer leaser
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/10/2021 3:27 PM
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiIfdbBonusExcludedCustomerLeaser {

	/**
	 * Gets bonus excluded customer leaser code
	 *
	 * @return the bonus excluded customer leaser code
	 */
	@CSVColumnMapping(names = "ForBonusExcludedRenterId", ord = 1)
	String getBonusExcludedCustomerLeaserCode();

	/**
	 * Gets protocol code
	 *
	 * @return the protocol code
	 */
	@CSVColumnMapping(names = "OpportunityId", ord = 2)
	String getProtocolCode();

	/**
	 * Gets customer leaser code
	 *
	 * @return the customer leaser code
	 */
	@CSVColumnMapping(names = "ExcludedAccountId", ord = 3)
	String getCustomerLeaserCode();

	/**
	 * Gets event type
	 *
	 * @return the event type
	 */
	@CSVColumnMapping(names = "CMS", ord = 4)
	String getEventType();

	/**
	 * Gets mandant code
	 *
	 * @return mandant code
	 */
	@CSVColumnMapping(names = "BrandTrtt", ord = 5)
	String getMandantCode();

	/**
	 * Gets country code
	 *
	 * @return country code
	 */
	@CSVColumnMapping(names = "CountryTrtt", ord = 6)
	String getMarketCode();
}
