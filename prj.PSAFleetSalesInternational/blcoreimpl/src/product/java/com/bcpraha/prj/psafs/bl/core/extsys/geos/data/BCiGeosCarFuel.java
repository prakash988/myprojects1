package com.bcpraha.prj.psafs.bl.core.extsys.geos.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.core.extsys.common.csv.BCiDataFiller;

/**
 * <p>
 * Title: {@link BCiGeosCarFuel}
 * </p>
 * <p>
 * Description: Geos Car fuel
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
public interface BCiGeosCarFuel extends BCiCommonGeosData {

	/**
	 * Gets carFuelCode
	 *
	 * @return value of carFuelCode
	 */
	@CSVColumnMapping(names = "C_ENERGIE", ord = 4, wordLengths = 2)
	String getCarFuelCode();

	/**
	 * @return filler
	 */
	@CSVColumnMapping(names = "FILLER", ord = 5, wordLengths = 1)
	BCiDataFiller getFiller();

	/**
	 * Gets carFuelName
	 *
	 * @return value of carFuelName
	 */
	@CSVColumnMapping(names = "L_ENERGIE", ord = 6, wordLengths = 20)
	String getCarFuelName();

	/**
	 * Gets sortOrder
	 *
	 * @return value of sortOrder
	 */
	@CSVColumnMapping(names = "N_ORDRE", ord = 7, wordLengths = 4)
	Integer getSortOrder();

	/**
	 * Gets state
	 *
	 * @return value of state
	 */
	@CSVColumnMapping(names = "F_STATUS", ord = 8, wordLengths = 1)
	BCnCarModelAttributeState getState();

	/**
	 * @return product brand code
	 */
	String getProductBrandCode();

	/**
	 * @return distribution brand code
	 */
	String getDistributionBrandCode();

}
