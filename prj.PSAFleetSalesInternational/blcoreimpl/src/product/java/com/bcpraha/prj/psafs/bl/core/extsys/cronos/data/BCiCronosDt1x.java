package com.bcpraha.prj.psafs.bl.core.extsys.cronos.data;

import java.math.BigDecimal;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.core.extsys.common.csv.BCcPercentageCsvTypeConverter;

/**
 * <p>
 * Title: {@link BCiCronosDt1x}
 * </p>
 * <p>
 * Description: CRONOS DT1X
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.01.2021 17:05
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiCronosDt1x extends BCiCommonCronosC39Data {

	/**
	 * Gets dt id.
	 *
	 * @return the dt id
	 */
	@CSVColumnMapping(names = "DT_ID", ord = 8, wordLengths = 20)
	String getDtId();

	/**
	 * Gets dt code.
	 *
	 * @return the dt code
	 */
	@CSVColumnMapping(names = "DT_CODE", ord = 9, wordLengths = 16)
	String getDtCode();

	/**
	 * Gets dt label.
	 *
	 * @return the dt label
	 */
	@CSVColumnMapping(names = "DT_LABEL", ord = 10, wordLengths = 256)
	String getDtLabel();

	/**
	 * Gets dt price.
	 *
	 * @return the dt price
	 */
	@CSVColumnMapping(names = "DT_PRICE", metadata = BCcPercentageCsvTypeConverter.PERCENTAGE_FORMAT_CODE, ord = 11, wordLengths = 11)
	BigDecimal getDtPrice();

	/**
	 * Gets dt discount.
	 *
	 * @return the dt discount
	 */
	@CSVColumnMapping(names = "DT_DISCOUNT", metadata = BCcPercentageCsvTypeConverter.PERCENTAGE_FORMAT_CODE, ord = 12, wordLengths = 11)
	BigDecimal getDtDiscount();

	/**
	 * Gets dt od number.
	 *
	 * @return the dt od number
	 */
	@CSVColumnMapping(names = "DT_OD_NUMBER", ord = 13, wordLengths = 10)
	String getDtOdNumber();

	/**
	 * Gets dt dl number.
	 *
	 * @return the dt dl number
	 */
	@CSVColumnMapping(names = "DT_DL_NUMBER", ord = 14, wordLengths = 5)
	String getDtDlNumber();

}
