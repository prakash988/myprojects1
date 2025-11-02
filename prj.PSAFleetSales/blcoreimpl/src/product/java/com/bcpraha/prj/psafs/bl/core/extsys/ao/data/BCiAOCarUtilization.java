package com.bcpraha.prj.psafs.bl.core.extsys.ao.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiAOCarUtilization}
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
public interface BCiAOCarUtilization extends BCiCommonAOData {

	/**
	 * Gets carFuelCode
	 *
	 * @return value of carFuelCode
	 */
	@CSVColumnMapping(names = "C_VPVU_AO", ord = 1, wordLengths = 2)
	String getCarUtilizationCode();

	/**
	 * Gets carFuelName
	 *
	 * @return value of carFuelName
	 */
	@CSVColumnMapping(names = "L_VPVU_AO", ord = 2, wordLengths = 20)
	String getCarUtilizationName();

	/**
	 * Gets sortOrder
	 *
	 * @return value of sortOrder
	 */
	@CSVColumnMapping(names = "N_ORDRE", ord = 3, wordLengths = 4)
	Integer getSortOrder();

}
