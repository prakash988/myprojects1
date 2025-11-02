package com.bcpraha.prj.psafs.bl.core.extsys.isis.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalMarketMandantDependantData;

/**
 * <p>
 * Title: {@link BCiIsisCoft}
 * </p>
 * <p>
 * Description: ISIS COFT
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/8/2022 2:28 PM
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiIsisCoft extends BCiExternalMarketMandantDependantData {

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
	 * @return or number
	 */
	@CSVColumnMapping(names = "OR_NUMBER", ord = 9, wordLengths = 15)
	String getOrNumber();

	/**
	 * @return or customer code
	 */
	@CSVColumnMapping(names = "OR_CUSTOMER_CODE", ord = 10, wordLengths = 10)
	String getOrCustomerCode();
}
