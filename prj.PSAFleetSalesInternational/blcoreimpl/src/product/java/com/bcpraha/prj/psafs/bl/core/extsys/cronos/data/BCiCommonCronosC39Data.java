package com.bcpraha.prj.psafs.bl.core.extsys.cronos.data;

import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalMarketMandantDependantData;

/**
 * <p>
 * Title: {@link BCiCommonCronosC39Data}
 * </p>
 * <p>
 * Description: Common CRONOS 39 data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.01.2021 13:50
 */
public interface BCiCommonCronosC39Data extends BCiExternalMarketMandantDependantData {

	/**
	 * @return data type
	 */
	@CSVColumnMapping(names = "CODEMVT", ord = 1, wordLengths = 4)
	BCnExternalCronosDataType getDataType();

	/**
	 * Gets marque.
	 *
	 * @return the marque
	 */
	@CSVColumnMapping(names = "MARQUE", ord = 2, wordLengths = 2)
	String getMarque();

	/**
	 * Gets code pays.
	 *
	 * @return the code pays
	 */
	@CSVColumnMapping(names = "PAYS", ord = 3, wordLengths = 2)
	String getPays();

	/**
	 * @return top appli
	 */
	@CSVColumnMapping(names = "TOP_APPLI", ord = 4, wordLengths = 50)
	String getTopAppli();

	/**
	 * @return date extraction
	 */
	@CSVColumnMapping(names = "DATE_EXTRACTION", metadata = "yyyyMMdd", ord = 5, wordLengths = 8)
	Date getDateExtraction();

	/**
	 * @return mode
	 */
	@CSVColumnMapping(names = "MODE", ord = 6, wordLengths = 1)
	String getMode();

	/**
	 * @return action
	 */
	@CSVColumnMapping(names = "ACTION", ord = 7, wordLengths = 1)
	String getAction();

	@Override
	default String getMandantCode() {
		return getMarque();
	}

	@Override
	default String getMarketCode() {
		return getPays();
	}
}
