package com.bcpraha.prj.psafs.bl.core.extsys.geos.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;

/**
 * <p>
 * Title: {@link BCiGeosCarModelVersionPaintAndTrim}
 * </p>
 * <p>
 * Description: geos car model version paint and trim
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 1/7/2022 10:47 AM
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiGeosCarModelVersionPaintAndTrim extends BCiCarLineDependentGeosData {

	/**
	 * Gets car lcdv code
	 *
	 * @return value of lcdv code
	 */
	@CSVColumnMapping(names = "C_VERSION_16", ord = 4, wordLengths = 16)
	String getLcdvCode();

	/**
	 * Gets car line code
	 *
	 * @return value of car line code
	 */
	@CSVColumnMapping(names = "C_FAMILLE", ord = 5, wordLengths = 4)
	String getCarLineCode();

	/**
	 * Gets car model trim code
	 *
	 * @return value of car model trim code
	 */
	@CSVColumnMapping(names = "HAB_INT", ord = 6, wordLengths = 8)
	String getCarModelTrimCode();

	/**
	 * Gets car model trim name
	 *
	 * @return value of car model trim name
	 */
	@CSVColumnMapping(names = "HAB_INT_LBL", ord = 7, wordLengths = 255)
	String getCarModelTrimName();

	/**
	 * Gets car model paint code
	 *
	 * @return value of car model paint code
	 */
	@CSVColumnMapping(names = "HAB_EXT", ord = 8, wordLengths = 8)
	String getCarModelPaintCode();

	/**
	 * Gets car model paint name
	 *
	 * @return value of car model paint name
	 */
	@CSVColumnMapping(names = "HAB_EXT_LBL", ord = 9, wordLengths = 255)
	String getCarModelPaintName();

	/**
	 * Gets state flag
	 *
	 * @return value of state flag
	 */
	@CSVColumnMapping(names = "F_STATUS", ord = 10, wordLengths = 1)
	BCnCarModelAttributeState getState();

	/**
	 * Gets product brand code
	 *
	 * @return value of product brand code
	 */
	@CSVColumnMapping(names = "PRODUCT_BRAND", ord = 11, wordLengths = 1)
	String getProductBrandCode();

	/**
	 * Gets distribution brand code
	 *
	 * @return value of distribution brand code
	 */
	@CSVColumnMapping(names = "DISTRIBUTION_BRAND", ord = 12, wordLengths = 1)
	String getDistributionBrandCode();
}
