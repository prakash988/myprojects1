package com.bcpraha.prj.psafs.bl.core.extsys.isis.data;

import java.math.BigDecimal;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalMarketMandantDependantData;
import com.bcpraha.prj.psafs.bl.core.extsys.common.csv.BCcPercentageCsvTypeConverter;

/**
 * <p>
 * Title: {@link BCiIsisEfft}
 * </p>
 * <p>
 * Description: ISIS EFFT
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/8/2022 2:27 PM
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiIsisEfft extends BCiExternalMarketMandantDependantData {

	/**
	 * @return data type
	 */
	@CSVColumnMapping(names = "CODMOUVF", ord = 1, wordLengths = 4)
	BCnExternalIsisDataType getDataType();

	/**
	 * Gets pays
	 *
	 * @return the pays
	 */
	@CSVColumnMapping(names = "CT_CODE", ord = 2, wordLengths = 2)
	String getPays();

	/**
	 * Gets marque
	 *
	 * @return the marque
	 */
	@CSVColumnMapping(names = "BR_CODE", ord = 3, wordLengths = 2)
	String getMarque();

	/**
	 * Gets ind init delta
	 *
	 * @return the ind init delta
	 */
	@CSVColumnMapping(names = "IND_INIT_DELTA", ord = 4, wordLengths = 1)
	String getIndInitDelta();

	/**
	 * @return ind appli
	 */
	@CSVColumnMapping(names = "IND_APPLI", ord = 5, wordLengths = 40)
	String getIndAppli();

	/**
	 * @return do type
	 */
	@CSVColumnMapping(names = "DO_TYPE", ord = 6, wordLengths = 1)
	String getDoType();

	/**
	 * @return do number
	 */
	@CSVColumnMapping(names = "DO_NUMBER", ord = 7, wordLengths = 50)
	String getDoNumber();

	/**
	 * @return vin
	 */
	@CSVColumnMapping(names = "VE_NUM", ord = 8, wordLengths = 17)
	String getVin();

	/**
	 * @return ce element code
	 */
	@CSVColumnMapping(names = "CE_ELEMENT_CODE", ord = 9, wordLengths = 16)
	String getCeElementCode();

	/**
	 * @return ce element type
	 */
	@CSVColumnMapping(names = "CE_ELEMENT_TYPE", ord = 10, wordLengths = 1)
	String getCeElementType();

	/**
	 * @return ce element type det
	 */
	@CSVColumnMapping(names = "CE_ELEMENT_TYPE_DET", ord = 11, wordLengths = 1)
	String getCeElementTypeDet();

	/**
	 * @return ce bt catalog amount
	 */
	@CSVColumnMapping(names = "CE_BT_CATALOG_AMOUNT", metadata = BCcPercentageCsvTypeConverter.PERCENTAGE_FORMAT_CODE, ord = 12, wordLengths = 16)
	BigDecimal getCeBtCatalogAmount();

	/**
	 * @return ce bt amount
	 */
	@CSVColumnMapping(names = "CE_BT_AMOUNT", metadata = BCcPercentageCsvTypeConverter.PERCENTAGE_FORMAT_CODE, ord = 13, wordLengths = 16)
	BigDecimal getCeBtAmount();

	/**
	 * @return ce discount percentage
	 */
	@CSVColumnMapping(names = "CE_MAIN_DISC_RATE", metadata = BCcPercentageCsvTypeConverter.PERCENTAGE_FORMAT_CODE, ord = 14, wordLengths = 16)
	BigDecimal getCeDiscountPercentage();

	/**
	 * @return ce discount amount
	 */
	@CSVColumnMapping(names = "CE_MAIN_DISC_AMOUNT", metadata = BCcPercentageCsvTypeConverter.PERCENTAGE_FORMAT_CODE, ord = 15, wordLengths = 16)
	BigDecimal getCeDiscountAmount();

}
