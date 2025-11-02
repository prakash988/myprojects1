package com.bcpraha.prj.psafs.bl.core.extsys.geos.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;

/**
 * <p>
 * Title: {@link BCiGeosCarCustomerSegment}
 * </p>
 * <p>
 * Description: Geos Car country
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.07.2018 15:25
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiGeosCarCustomerSegment extends BCiCarLineDependentGeosData {


	/**
	 * Gets carLineCode
	 *
	 * @return value of carLineCode
	 */
	@CSVColumnMapping(names = "C_FAMILLE", ord = 4, wordLengths = 4)
	String getCarLineCode();

	/**
	 * Gets carCountryCode
	 *
	 * @return value of carCountryCode
	 */
	@CSVColumnMapping(names = "C_CLIENTELE", ord = 5, wordLengths = 2)
	String getCarCustomerSegmentCode();

	/**
	 * Gets carCountryName
	 *
	 * @return value of carCountryName
	 */
	@CSVColumnMapping(names = "L_CLIENTELE_AO", ord = 6, wordLengths = 32)
	String getCarCustomerSegmentName();

	/**
	 * Gets state
	 *
	 * @return value of state
	 */
	@CSVColumnMapping(names = "F_STATUS", ord = 7, wordLengths = 1)
	BCnCarModelAttributeState getState();

	/**
	 * @return product brand code
	 */
	@CSVColumnMapping(names = "PRODUCT_BRAND", ord = 8, wordLengths = 1)
	String getProductBrandCode();

	/**
	 * @return distribution brand code
	 */
	@CSVColumnMapping(names = "DISTRIBUTION_BRAND", ord = 9, wordLengths = 1)
	String getDistributionBrandCode();

}
