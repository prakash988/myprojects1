package com.bcpraha.prj.psafs.bl.core.extsys.geos.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;

/**
 * <p>
 * Title: {@link BCiGeosCarBody}
 * </p>
 * <p>
 * Description: Geos Car body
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
public interface BCiGeosCarBody extends BCiCarLineDependentGeosData {

	/**
	 * Gets carBodyCode
	 *
	 * @return value of carBodyCode
	 */
	@CSVColumnMapping(names = "C_FAMILLE", ord = 4, wordLengths = 4)
	String getCarLineCode();

	/**
	 * Gets carBodyCode
	 *
	 * @return value of carBodyCode
	 */
	@CSVColumnMapping(names = "C_SILHOUETTE", ord = 5, wordLengths = 2)
	String getCarBodyCode();

	/**
	 * Gets carBodyName
	 *
	 * @return value of carBodyName
	 */
	@CSVColumnMapping(names = "L_SILHOUETTE_AO", ord = 6, wordLengths = 32)
	String getCarBodyName();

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
