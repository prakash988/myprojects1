package com.bcpraha.prj.psafs.bl.core.extsys.cronos.data;

import java.math.BigDecimal;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.core.extsys.common.csv.BCcPercentageCsvTypeConverter;

/**
 * <p>
 * Title: {@link BCiCronosDp1x}
 * </p>
 * <p>
 * Description: Cronos DP1X
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.01.2021 17:15
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiCronosDp1x extends BCiCommonCronosC39Data {

	/**
	 * Gets dp id.
	 *
	 * @return the dp id
	 */
	@CSVColumnMapping(names = "DP_ID", ord = 8, wordLengths = 20)
	String getDpId();

	/**
	 * Gets dp rd code.
	 *
	 * @return the dp rd code
	 */
	@CSVColumnMapping(names = "DP_RD_CODE", ord = 9, wordLengths = 16)
	String getDpRdCode();

	/**
	 * Gets dp ld value.
	 *
	 * @return the dp ld value
	 */
	@CSVColumnMapping(names = "DP_LD_VALUE", ord = 10, wordLengths = 256)
	String getDpLdValue();

	/**
	 * Gets dp purchasing price.
	 *
	 * @return the dp purchasing price
	 */
	@CSVColumnMapping(names = "DP_PURCHASING_PRICE", metadata = BCcPercentageCsvTypeConverter.PERCENTAGE_FORMAT_CODE, ord = 11, wordLengths = 11)
	BigDecimal getDpPurchasingPrice();

	/**
	 * Gets dp selling price.
	 *
	 * @return the dp selling price
	 */
	@CSVColumnMapping(names = "DP_SELLING_PRICE", metadata = BCcPercentageCsvTypeConverter.PERCENTAGE_FORMAT_CODE, ord = 12, wordLengths = 11)
	BigDecimal getDpSellingPrice();

	/**
	 * Gets dp outgoings.
	 *
	 * @return the dp outgoings
	 */
	@CSVColumnMapping(names = "DP_OUTGOINGS", ord = 13, wordLengths = 10)
	String getDpOutgoings();

	/**
	 * Gets dp eotp.
	 *
	 * @return the dp eotp
	 */
	@CSVColumnMapping(names = "DP_EOTP", ord = 14, wordLengths = 30)
	String getDpEotp();

	/**
	 * Gets dp od number.
	 *
	 * @return the dp od number
	 */
	@CSVColumnMapping(names = "DP_OD_NUMBER", ord = 15, wordLengths = 10)
	String getDpOdNumber();

	/**
	 * Gets dp dl number.
	 *
	 * @return the dp dl number
	 */
	@CSVColumnMapping(names = "DP_DL_NUMBER", ord = 16, wordLengths = 5)
	String getDpDlNumber();

}
