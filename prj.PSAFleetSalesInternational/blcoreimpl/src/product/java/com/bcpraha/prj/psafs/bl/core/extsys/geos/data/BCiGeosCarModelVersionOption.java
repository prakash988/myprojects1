package com.bcpraha.prj.psafs.bl.core.extsys.geos.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelOptionType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.csv.BCiDataFiller;

/**
 * <p>
 * Title: {@link BCiGeosCarModelVersionOption}
 * </p>
 * <p>
 * Description: geos car model version option
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 1/7/2022 10:46 AM
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiGeosCarModelVersionOption extends BCiCarLineDependentGeosData {

	/**
	 * Gets car lcdv code
	 *
	 * @return value of lcdv code
	 */
	@CSVColumnMapping(names = "C_VERSION_16", ord = 4, wordLengths = 16)
	String getLcdvCode();

	/**
	 * Gets car option code
	 *
	 * @return value of car option code
	 */
	@CSVColumnMapping(names = "C_ATTRIBUT", ord = 5, wordLengths = 4)
	String getCarModelOptionCode();

	/**
	 * Gets filler
	 *
	 * @return value of filler
	 */
	@CSVColumnMapping(names = "FILLER", ord = 6, wordLengths = 4)
	BCiDataFiller getFiller();

	/**
	 * Gets car option type code
	 *
	 * @return value of car option type code
	 */
	@CSVColumnMapping(names = "C_TYPE_MONTAGE", ord = 7, wordLengths = 1)
	BCnCarModelOptionType getCarModelOptionType();

	/**
	 * Gets car line code
	 *
	 * @return value of car line code
	 */
	@CSVColumnMapping(names = "C_FAMILLE", ord = 8, wordLengths = 4)
	String getCarLineCode();

	/**
	 * Gets type info
	 *
	 * @return value of type info
	 */
	@CSVColumnMapping(names = "TYPE_INFO", ord = 9, wordLengths = 1)
	String getTypeInfo();

	/**
	 * Gets rule flag
	 *
	 * @return value of rule flag
	 */
	@CSVColumnMapping(names = "F_RULE", ord = 10, wordLengths = 1)
	Boolean getRule();

	/**
	 * Gets car option name
	 *
	 * @return value of car option name
	 */
	@CSVColumnMapping(names = "L_ATTRIBUT_AO", ord = 11, wordLengths = 255)
	String getCarModelOptionName();

	/**
	 * Gets significant flag
	 *
	 * @return value of significant flag
	 */
	@CSVColumnMapping(names = "F_SIGNIFICATIF", ord = 12, wordLengths = 1)
	Boolean getSignificant();

	/**
	 * Gets car option oblig flag
	 *
	 * @return value of car option oblig flag
	 */
	@CSVColumnMapping(names = "F_OPT_OBLIG", ord = 13, wordLengths = 1)
	Boolean getCartOptionOblig();

	/**
	 * Gets state flag
	 *
	 * @return value of state flag
	 */
	@CSVColumnMapping(names = "F_STATUS", ord = 14, wordLengths = 1)
	BCnCarModelAttributeState getState();

	/**
	 * Gets sort order
	 *
	 * @return value of sort order
	 */
	@CSVColumnMapping(names = "N_ORDRE", ord = 15, wordLengths = 4)
	Integer getSortOrder();

	/**
	 * Gets grande vente flag
	 *
	 * @return value of grande vente flag
	 */
	@CSVColumnMapping(names = "F_GRANDE_VENTE", ord = 16, wordLengths = 1)
	Boolean getGrandeVente();

	/**
	 * Gets product brand code
	 *
	 * @return value of product brand code
	 */
	@CSVColumnMapping(names = "PRODUCT_BRAND", ord = 17, wordLengths = 1)
	String getProductBrandCode();

	/**
	 * Gets distribution brand code
	 *
	 * @return value of distribution brand code
	 */
	@CSVColumnMapping(names = "DISTRIBUTION_BRAND", ord = 18, wordLengths = 1)
	String getDistributionBrandCode();

}
