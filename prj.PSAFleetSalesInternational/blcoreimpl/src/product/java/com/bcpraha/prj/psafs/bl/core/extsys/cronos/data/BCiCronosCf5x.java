package com.bcpraha.prj.psafs.bl.core.extsys.cronos.data;

import java.math.BigDecimal;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.core.extsys.common.csv.BCcPercentageCsvTypeConverter;

/**
 * <p>
 * Title: {@link BCiCronosCf5x}
 * </p>
 * <p>
 * Description: cronos cf5x
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/2/2022 8:59 AM
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiCronosCf5x extends BCiCommonCronosC39Data{

	/**
	 * @return ccf
	 */
	@CSVColumnMapping(names = "CCF_NUM", ord = 8, wordLengths = 8)
	String getCcf();

	/**
	 * @return ccf type
	 */
	@CSVColumnMapping(names = "CCF_TYPE", ord = 9, wordLengths = 2)
	String getCcfType();

	/**
	 * @return lcdv code
	 */
	@CSVColumnMapping(names = "LCDV_CODE", ord = 10, wordLengths = 30)
	String getLcdvCode();

	/**
	 * @return discount percentage
	 */
	@CSVColumnMapping(names = "DISC_PERCENTAGE", metadata = BCcPercentageCsvTypeConverter.PERCENTAGE_FORMAT_CODE, ord = 11, wordLengths = 11)
	BigDecimal getDiscountPercentage();

	/**
	 * @return discount amount with vat
	 */
	@CSVColumnMapping(names = "DISC_AMOUNT_WITH_VAT", metadata = BCcPercentageCsvTypeConverter.PERCENTAGE_FORMAT_CODE, ord = 12, wordLengths = 11)
	BigDecimal getDiscountAmountWithVat();

	/**
	 * @return discount amount without vat
	 */
	@CSVColumnMapping(names = "DISC_AMOUNT_NO_VAT", metadata = BCcPercentageCsvTypeConverter.PERCENTAGE_FORMAT_CODE, ord = 13, wordLengths = 11)
	BigDecimal getDiscountAmountWithoutVat();

	/**
	 * @return original price with vat
	 */
	@CSVColumnMapping(names = "ORIG_PRICE_WITH_VAT", metadata = BCcPercentageCsvTypeConverter.PERCENTAGE_FORMAT_CODE, ord = 14, wordLengths = 11)
	BigDecimal getOriginalPriceWithVat();

	/**
	 * @return original price without vat
	 */
	@CSVColumnMapping(names = "ORIG_PRICE_NO_VAT", metadata = BCcPercentageCsvTypeConverter.PERCENTAGE_FORMAT_CODE, ord = 15, wordLengths = 11)
	BigDecimal getOriginalPriceWithoutVat();

}
