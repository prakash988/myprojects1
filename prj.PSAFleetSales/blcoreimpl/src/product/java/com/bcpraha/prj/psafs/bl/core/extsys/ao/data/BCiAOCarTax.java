package com.bcpraha.prj.psafs.bl.core.extsys.ao.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiAOCarTax}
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
public interface BCiAOCarTax extends BCiCommonAOData {

	/**
	 * Gets carTaxCode
	 *
	 * @return value of carFuelCode
	 */
	@CSVColumnMapping(names = "C_PUIS_FISCALE", ord = 1, wordLengths = 2)
	String getCarTaxCode();

	/**
	 * Gets carTaxName
	 *
	 * @return value of carTaxName
	 */
	@CSVColumnMapping(names = "L_PF_AO", ord = 2, wordLengths = 20)
	String getCarTaxName();

}
