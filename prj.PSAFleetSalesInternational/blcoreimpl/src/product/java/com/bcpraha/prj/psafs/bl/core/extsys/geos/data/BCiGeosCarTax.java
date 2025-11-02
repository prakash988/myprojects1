package com.bcpraha.prj.psafs.bl.core.extsys.geos.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiGeosCarTax}
 * </p>
 * <p>
 * Description: Geos Car fuel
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
public interface BCiGeosCarTax extends BCiCommonGeosData {


	/**
	 * Gets carTaxCode
	 *
	 * @return value of carFuelCode
	 */
	@CSVColumnMapping(names = "C_PA", ord = 4, wordLengths = 2)
	String getCarTaxCode();

	/**
	 * Gets carTaxName
	 *
	 * @return value of carTaxName
	 */
	@CSVColumnMapping(names = "L_PF_AO", ord = 5, wordLengths = 20)
	String getCarTaxName();

	/**
	 * @return value
	 */
	@CSVColumnMapping(names = "L_VALEUR_AO", ord = 6, wordLengths = 5)
	String getValue();

	/**
	 * @return product brand code
	 */
	@CSVColumnMapping(names = "PRODUCT_BRAND", ord = 7, wordLengths = 1)
	String getProductBrandCode();

	/**
	 * @return distribution brand code
	 */
	@CSVColumnMapping(names = "DISTRIBUTION_BRAND", ord = 8, wordLengths = 1)
	String getDistributionBrandCode();

}
