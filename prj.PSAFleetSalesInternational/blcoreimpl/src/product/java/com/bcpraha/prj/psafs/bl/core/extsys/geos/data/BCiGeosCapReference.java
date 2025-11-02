package com.bcpraha.prj.psafs.bl.core.extsys.geos.data;

import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiGeosCapReference}
 * </p>
 * <p>
 * Description: geos cap reference
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 1/31/2022 1:10 PM
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiGeosCapReference extends BCiCommonGeosData {

	/**
	 * Gets car lcdv code
	 *
	 * @return value of lcdv code
	 */
	@CSVColumnMapping(names = "VERSION_CODE", ord = 4, wordLengths = 16)
	String getLcdvCode();

	/**
	 * Gets cap effective date
	 *
	 * @return value of cap effective date
	 */
	@CSVColumnMapping(names = "CAP_EFFECT_DATE", ord = 5, wordLengths = 8, metadata = "yyyyMMdd")
	Date getCapEffectiveDate();

	/**
	 * Gets cap id
	 *
	 * @return value of cap id
	 */
	@CSVColumnMapping(names = "CAP_ID", ord = 6, wordLengths = 6)
	String getCapId();

	/**
	 * Gets cap code
	 *
	 * @return value of cap code
	 */
	@CSVColumnMapping(names = "CAP_CODE", ord = 7, wordLengths = 20)
	String getCapCode();

	/**
	 * Gets cap manufacturer
	 *
	 * @return value of cap manufacturer
	 */
	@CSVColumnMapping(names = "CAP_MANUFACTURER", ord = 8, wordLengths = 10)
	String getCapManufacturer();

	/**
	 * Gets cap model description
	 *
	 * @return value of cap model description
	 */
	@CSVColumnMapping(names = "CAP_MODEL_DESC", ord = 9, wordLengths = 255)
	String getCapModelDescription();

	/**
	 * Gets cap derivative description
	 *
	 * @return value of cap derivative description
	 */
	@CSVColumnMapping(names = "CAP_DERIVATIVE_DESC", ord = 10, wordLengths = 255)
	String getCapDerivativeDescription();

	/**
	 * Gets cap latest model year
	 *
	 * @return value of cap latest model year
	 */
	@CSVColumnMapping(names = "CAP_LATEST_AM", ord = 11, wordLengths = 255)
	String getCapLatestModelYear();

	/**
	 * Gets product brand code
	 *
	 * @return value of product brand code
	 */
	String getProductBrandCode();

	/**
	 * Gets distribution brand code
	 *
	 * @return value of distribution brand code
	 */
	String getDistributionBrandCode();
}
