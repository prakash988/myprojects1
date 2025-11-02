package com.bcpraha.prj.psafs.bl.core.extsys.geos.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.core.extsys.common.csv.BCiDataFiller;

/**
 * <p>
 * Title: {@link BCiGeosCarModelOption}
 * </p>
 * <p>
 * Description: geos car model option
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 1/7/2022 10:46 AM
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiGeosCarModelOption extends BCiCarLineDependentGeosData {

	/**
	 * Gets car line code
	 *
	 * @return value of car line code
	 */
	@CSVColumnMapping(names = "C_FAMILLE", ord = 4, wordLengths = 4)
	String getCarLineCode();

	/**
	 * Gets car option code
	 *
	 * @return value of car option code
	 */
	@CSVColumnMapping(names = "C_ATTRIBUT", ord = 5, wordLengths = 4)
	String getCarModelOptionCode();

	/**
	 * Gets filler
	 *
	 * @return value of filler
	 */
	@CSVColumnMapping(names = "FILLER", ord = 6, wordLengths = 4)
	BCiDataFiller getFiller();

	/**
	 * Gets car option category code
	 *
	 * @return value of car option category code
	 */
	@CSVColumnMapping(names = "C_CAT", ord = 7, wordLengths = 4)
	String getCarModelOptionCategoryCode();

	/**
	 * Gets sort order
	 *
	 * @return value of sort order
	 */
	@CSVColumnMapping(names = "N_ORDRE", ord = 8, wordLengths = 4)
	Integer getSortOrder();

	/**
	 * Gets car option name
	 *
	 * @return value of car option name
	 */
	@CSVColumnMapping(names = "L_ATTRIBUT_AO", ord = 9, wordLengths = 255)
	String getCarModelOptionName();

	/**
	 * Gets product brand code
	 *
	 * @return value of product brand code
	 */
	@CSVColumnMapping(names = "PRODUCT_BRAND", ord = 10, wordLengths = 1)
	String getProductBrandCode();

	/**
	 * Gets distribution brand code
	 *
	 * @return value of distribution brand code
	 */
	@CSVColumnMapping(names = "DISTRIBUTION_BRAND", ord = 11, wordLengths = 1)
	String getDistributionBrandCode();
}
