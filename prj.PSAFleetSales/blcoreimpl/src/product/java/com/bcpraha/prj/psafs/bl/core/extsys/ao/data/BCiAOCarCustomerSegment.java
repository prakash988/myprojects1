package com.bcpraha.prj.psafs.bl.core.extsys.ao.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;

/**
 * <p>
 * Title: {@link BCiAOCarCustomerSegment}
 * </p>
 * <p>
 * Description: AO Car country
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
public interface BCiAOCarCustomerSegment extends BCiCarLineDependentAOData {

	/**
	 * Gets carLineCode
	 *
	 * @return value of carLineCode
	 */
	@CSVColumnMapping(names = "C_FAMILLE", ord = 1, wordLengths = 4)
	String getCarLineCode();

	/**
	 * Gets carCountryCode
	 *
	 * @return value of carCountryCode
	 */
	@CSVColumnMapping(names = "C_CLIENTELE", ord = 2, wordLengths = 2)
	String getCarCustomerSegmentCode();

	/**
	 * Gets carCountryName
	 *
	 * @return value of carCountryName
	 */
	@CSVColumnMapping(names = "L_CLIENTELE_AO", ord = 3, wordLengths = 32)
	String getCarCustomerSegmentName();

	/**
	 * Gets state
	 *
	 * @return value of state
	 */
	@CSVColumnMapping(names = "F_STATUS", ord = 4, wordLengths = 1)
	BCnCarModelAttributeState getState();

}
