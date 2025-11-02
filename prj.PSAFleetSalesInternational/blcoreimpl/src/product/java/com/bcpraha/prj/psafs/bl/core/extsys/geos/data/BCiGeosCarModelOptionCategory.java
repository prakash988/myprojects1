package com.bcpraha.prj.psafs.bl.core.extsys.geos.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiGeosCarModelOptionCategory}
 * </p>
 * <p>
 * Description: geos car model option category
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
public interface BCiGeosCarModelOptionCategory extends BCiCommonGeosData {

	/**
	 * Gets car option category code
	 *
	 * @return value of car option category code
	 */
	@CSVColumnMapping(names = "C_CAT", ord = 4, wordLengths = 4)
	String getCarModelOptionCategoryCode();

	/**
	 * Gets sort order
	 *
	 * @return value of sort order
	 */
	@CSVColumnMapping(names = "N_ORDRE", ord = 5, wordLengths = 4)
	Integer getSortOrder();

	/**
	 * Gets car option category name
	 *
	 * @return value of car option category name
	 */
	@CSVColumnMapping(names = "L_CAT_AO", ord = 6, wordLengths = 255)
	String getCarModelOptionCategoryName();

	/**
	 * @return product brand code
	 */
	String getProductBrandCode();

	/**
	 * @return distribution brand code
	 */
	String getDistributionBrandCode();
}
