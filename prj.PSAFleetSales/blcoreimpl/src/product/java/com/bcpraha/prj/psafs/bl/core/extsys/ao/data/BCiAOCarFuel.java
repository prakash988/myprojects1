package com.bcpraha.prj.psafs.bl.core.extsys.ao.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;

/**
 * <p>
 * Title: {@link BCiAOCarFuel}
 * </p>
 * <p>
 * Description: AO Car fuel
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
public interface BCiAOCarFuel extends BCiCommonAOData {

	/**
	 * Gets carFuelCode
	 *
	 * @return value of carFuelCode
	 */
	@CSVColumnMapping(names = "C_ENERGIE", ord = 1, wordLengths = 3)
	String getCarFuelCode();

	/**
	 * Gets carFuelName
	 *
	 * @return value of carFuelName
	 */
	@CSVColumnMapping(names = "L_ENERGIE", ord = 2, wordLengths = 20)
	String getCarFuelName();

	/**
	 * Gets sortOrder
	 *
	 * @return value of sortOrder
	 */
	@CSVColumnMapping(names = "N_ORDRE", ord = 3, wordLengths = 4)
	Integer getSortOrder();

	/**
	 * Gets state
	 *
	 * @return value of state
	 */
	@CSVColumnMapping(names = "F_STATUS", ord = 4, wordLengths = 1)
	BCnCarModelAttributeState getState();

}
