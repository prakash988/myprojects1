package com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiIfdbBonusCarModel}
 * </p>
 * <p>
 * Description: ifdb bonus car model
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/10/2021 2:02 PM
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiIfdbBonusCarModel {

	/**
	 * Gets bonus car model code
	 *
	 * @return the bonus car model code
	 */
	@CSVColumnMapping(names = "InclExlCarFamilyId", ord = 1)
	String getBonusCarModelCode();

	/**
	 * Gets bonus code
	 *
	 * @return the bonus code
	 */
	@CSVColumnMapping(names = "BonusConditionId", ord = 2)
	String getBonusCode();

	/**
	 * Gets car model code
	 *
	 * @return the car model code
	 */
	@CSVColumnMapping(names = "IncExclProductId", ord = 3)
	String getCarModelCode();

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
