package com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiIfdbBonusExcludedCustomer}
 * </p>
 * <p>
 * Description: Ifdb bonus excluded customer
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/9/2021 2:21 PM
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiIfdbBonusExcludedCustomer {

	/**
	 * Gets bonus excluded customer code
	 *
	 * @return the bonus excluded customer code
	 */
	@CSVColumnMapping(names = "ExcludedSubsidiaryId", ord = 1)
	String getBonusExcludedCustomerCode();

	/**
	 * Gets bonus code
	 *
	 * @return the bonus code
	 */
	@CSVColumnMapping(names = "BonusConditionId", ord = 2)
	String getBonusCode();

	/**
	 * Gets customer code
	 *
	 * @return the customer code
	 */
	@CSVColumnMapping(names = "ExcludedAccountId", ord = 3)
	String getCustomerCode();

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
