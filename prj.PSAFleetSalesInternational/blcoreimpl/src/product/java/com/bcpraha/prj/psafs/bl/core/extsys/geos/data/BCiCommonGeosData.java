package com.bcpraha.prj.psafs.bl.core.extsys.geos.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.BCnExternalGeosDataType;

/**
 * <p>
 * Title: {@link BCiCommonGeosData}
 * </p>
 * <p>
 * Description: Common Geos data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.07.2018 14:18
 */
public interface BCiCommonGeosData {

	/**
	 * @return unique identifier
	 */
	String getIdentifier();

	/**
	 * @return data type
	 */
	@CSVColumnMapping(names = "CODEMVT", ord = 1, wordLengths = 4)
	BCnExternalGeosDataType getDataType();

	/**
	 * @return mandant code
	 */
	@CSVColumnMapping(names = "SUBSIDIARY_ID_MANDANT_PART", ord = 2, wordLengths = 2)
	String getMandantCode();

	/**
	 * @return market code
	 */
	@CSVColumnMapping(names = "SUBSIDIARY_ID_MARKET_PART", ord = 3, wordLengths = 2)
	String getMarketCode();

	/**
	 * @return product brand code
	 */
	String getProductBrandCode();

	/**
	 * @return distribution brand code
	 */
	String getDistributionBrandCode();

	/**
	 * @param aDistributionBrandCode code
	 */
	void setDistributionBrandCode(String aDistributionBrandCode);

}
