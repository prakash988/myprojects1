package com.bcpraha.prj.psafs.bl.core.extsys.ao.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;

/**
 * <p>
 * Title: {@link BCiAOCarEngine}
 * </p>
 * <p>
 * Description: AO Car engine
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
public interface BCiAOCarEngine extends BCiCarLineDependentAOData {

	/**
	 * Gets carEngineCode
	 *
	 * @return value of carEngineCode
	 */
	@CSVColumnMapping(names = "C_FAMILLE", ord = 1, wordLengths = 4)
	String getCarLineCode();

	/**
	 * Gets carEngineCode
	 *
	 * @return value of carEngineCode
	 */
	@CSVColumnMapping(names = "C_MOTEUR", ord = 2, wordLengths = 2)
	String getCarEngineCode();

	/**
	 * Gets carEngineName
	 *
	 * @return value of carEngineName
	 */
	@CSVColumnMapping(names = "L_MOT_AO", ord = 3, wordLengths = 32)
	String getCarEngineName();

	/**
	 * Gets state
	 *
	 * @return value of state
	 */
	@CSVColumnMapping(names = "F_STATUS", ord = 4, wordLengths = 1)
	BCnCarModelAttributeState getState();

	/**
	 * Gets sortOrder
	 *
	 * @return value of sortOrder
	 */
	@CSVColumnMapping(names = "N_ORDRE", ord = 5, wordLengths = 4)
	Integer getSortOrder();

}
