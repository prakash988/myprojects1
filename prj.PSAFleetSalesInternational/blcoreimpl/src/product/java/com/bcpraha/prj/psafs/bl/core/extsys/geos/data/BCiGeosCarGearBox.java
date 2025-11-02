package com.bcpraha.prj.psafs.bl.core.extsys.geos.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;

/**
 * <p>
 * Title: {@link BCiGeosCarGearBox}
 * </p>
 * <p>
 * Description: Geos Car gear box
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
public interface BCiGeosCarGearBox extends BCiCarLineDependentGeosData {

	/**
	 * Gets carDesignCode
	 *
	 * @return value of carDesignCode
	 */
	@CSVColumnMapping(names = "C_FAMILLE", ord = 4, wordLengths = 4)
	String getCarLineCode();

	/**
	 * Gets carDesignCode
	 *
	 * @return value of carDesignCode
	 */
	@CSVColumnMapping(names = "C_BV", ord = 5, wordLengths = 1)
	String getCarGearBoxCode();

	/**
	 * Gets carDesignName
	 *
	 * @return value of carDesignName
	 */
	@CSVColumnMapping(names = "L_BV_AO", ord = 6, wordLengths = 32)
	String getCarGearBoxName();

	/**
	 * Gets state
	 *
	 * @return value of state
	 */
	@CSVColumnMapping(names = "F_STATUS", ord = 7, wordLengths = 1)
	BCnCarModelAttributeState getState();

	/**
	 * Gets sortOrder
	 *
	 * @return value of sortOrder
	 */
	@CSVColumnMapping(names = "N_ORDRE", ord = 8, wordLengths = 4)
	Integer getSortOrder();

	/**
	 * @return product brand code
	 */
	@CSVColumnMapping(names = "PRODUCT_BRAND", ord = 9, wordLengths = 1)
	String getProductBrandCode();

	/**
	 * @return distribution brand code
	 */
	@CSVColumnMapping(names = "DISTRIBUTION_BRAND", ord = 10, wordLengths = 1)
	String getDistributionBrandCode();

}
