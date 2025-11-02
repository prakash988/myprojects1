package com.bcpraha.prj.psafs.bl.core.extsys.ao.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;

/**
 * <p>
 * Title: {@link BCiAOCarLine}
 * </p>
 * <p>
 * Description: AO Car line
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
public interface BCiAOCarLine extends BCiCarLineDependentAOData {

	/**
	 * Gets carLineCode
	 *
	 * @return value of carLineCode
	 */
	@CSVColumnMapping(names = "C_FAMILLE", ord = 1, wordLengths = 4)
	String getCarLineCode();

	/**
	 * Gets carLineName
	 *
	 * @return value of carLineName
	 */
	@CSVColumnMapping(names = "L_FAMILLE_AO", ord = 2, wordLengths = 32)
	String getCarLineName();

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
