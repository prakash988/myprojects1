package com.bcpraha.prj.psafs.bl.core.extsys.geos.data;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelOptionType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.csv.BCiDataFiller;

/**
 * <p>
 * Title: {@link BCiGeosCarModelVersionOptionPrice}
 * </p>
 * <p>
 * Description: geos car model version option price
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 1/7/2022 10:47 AM
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiGeosCarModelVersionOptionPrice extends BCiCommonGeosData {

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
	 * Gets client tarif attr
	 *
	 * @return value of client tarif attr
	 */
	@CSVColumnMapping(names = "C_CLIENT_TARIF_ATTR", ord = 8, wordLengths = 1)
	String getClientTarifAttr();

	/**
	 * Gets filler 2
	 *
	 * @return value of filler 2
	 */
	@CSVColumnMapping(names = "FILLER", ord = 9, wordLengths = 2)
	BCiDataFiller getFiller2();

	/**
	 * Gets category tar attr
	 *
	 * @return value of category tar attr
	 */
	@CSVColumnMapping(names = "C_CAT_TAR_ATTR", ord = 10, wordLengths = 3)
	String getCategoryTarAttr();

	/**
	 * Gets valid since
	 *
	 * @return value of valid since
	 */
	@CSVColumnMapping(names = "D_APP_PRIX_ATT", ord = 11, wordLengths = 8, metadata = "yyyyMMdd")
	Date getValidSince();

	/**
	 * Gets valid until
	 *
	 * @return value of valid until
	 */
	@CSVColumnMapping(names = "D_APP_PRIX_ATT_FIN", ord = 12, wordLengths = 8, metadata = "yyyyMMdd")
	Date getValidUntil();

	/**
	 * Gets price
	 *
	 * @return value of price
	 */
	@CSVColumnMapping(names = "P_ATTR_HT_AO_FF", ord = 13, wordLengths = 14)
	BigDecimal getPrice1();

	/**
	 * Gets price
	 *
	 * @return value of price
	 */
	@CSVColumnMapping(names = "P_ATTR_TTC_AO_FF", ord = 14, wordLengths = 14)
	BigDecimal getPrice2();

	/**
	 * Gets price
	 *
	 * @return value of price
	 */
	@CSVColumnMapping(names = "P_ATTR_HT_AO_EURO", ord = 15, wordLengths = 14)
	BigDecimal getPrice3();

	/**
	 * Gets price
	 *
	 * @return value of price
	 */
	@CSVColumnMapping(names = "P_ATTR_TTC_AO_EURO", ord = 16, wordLengths = 14)
	BigDecimal getPrice4();

	/**
	 * Gets attr tva
	 *
	 * @return value of attr tva
	 */
	@CSVColumnMapping(names = "R_ATTR_TVA", ord = 17, wordLengths = 5)
	String getAttrTva();

	/**
	 * Gets tarif code
	 *
	 * @return value of tarif code
	 */
	@CSVColumnMapping(names = "C_CODE_TARIF", ord = 18, wordLengths = 10)
	String getTarifCode();

	/**
	 * Gets product brand code
	 *
	 * @return value of product brand code
	 */
	@CSVColumnMapping(names = "PRODUCT_BRAND", ord = 19, wordLengths = 1)
	String getProductBrandCode();

	/**
	 * Gets distribution brand code
	 *
	 * @return value of distribution brand code
	 */
	@CSVColumnMapping(names = "DISTRIBUTION_BRAND", ord = 20, wordLengths = 1)
	String getDistributionBrandCode();
}
