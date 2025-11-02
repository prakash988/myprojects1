package com.bcpraha.prj.psafs.bl.core.extsys.cronos.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiCronosEn1x}
 * </p>
 * <p>
 * Description: CRONOS EN1X
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.01.2021 17:10
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiCronosEn1x extends BCiCommonCronosC39Data {

	/**
	 * Gets code enti.
	 *
	 * @return the code enti
	 */
	@CSVColumnMapping(names = "CODE_ENTI", ord = 8, wordLengths = 7)
	String getCodeEnti();

	/**
	 * Gets raison sociale.
	 *
	 * @return the raison sociale
	 */
	@CSVColumnMapping(names = "RAISON_SOCIALE", ord = 9, wordLengths = 128)
	String getRaisonSociale();

	/**
	 * Gets id fiscal.
	 *
	 * @return the id fiscal
	 */
	@CSVColumnMapping(names = "ID_FISCAL", ord = 10, wordLengths = 16)
	String getIdFiscal();

}
