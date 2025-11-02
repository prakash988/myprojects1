package com.bcpraha.prj.psafs.bl.core.extsys.geos.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.core.extsys.common.csv.BCiDataFiller;

/**
 * <p>
 * Title: ;@link BCiAOCarModelVersion}
 * </p>
 * <p>
 * Description: Geos car model version
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.07.2018 14:54
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiGeosCarModelVersion extends BCiCarLineDependentGeosData {

	/**
	 * @return lcdv code
	 */
	@CSVColumnMapping(names = "C_VERSION_16", ord = 4, wordLengths = 16)
	String getLcdvCode();

	/**
	 * Gets carLineCode
	 *
	 * @return value of carLineCode
	 */
	@CSVColumnMapping(names = "C_FAMILLE", ord = 5, wordLengths = 4)
	String getCarLineCode();

	/**
	 * Gets carBodyCode
	 *
	 * @return value of carBodyCode
	 */
	@CSVColumnMapping(names = "C_SILHOUETTE", ord = 6, wordLengths = 2)
	String getCarBodyCode();

	/**
	 * Gets carDesignCode
	 *
	 * @return value of carDesignCode
	 */
	@CSVColumnMapping(names = "C_FINITION", ord = 7, wordLengths = 1)
	String getCarDesignCode();

	/**
	 * Gets carEngineCode
	 *
	 * @return value of carEngineCode
	 */
	@CSVColumnMapping(names = "C_MOTEUR", ord = 8, wordLengths = 2)
	String getCarEngineCode();

	/**
	 * Gets carGearBoxCode
	 *
	 * @return value of carGearBoxCode
	 */
	@CSVColumnMapping(names = "C_BV", ord = 9, wordLengths = 1)
	String getCarGearBoxCode();

	/**
	 * Gets carCountryCode
	 *
	 * @return value of carCountryCode
	 */
	@CSVColumnMapping(names = "C_BASE", ord = 10, wordLengths = 2)
	String getCarCountryCode();

	/**
	 * Gets carCustomerSegmentCode
	 *
	 * @return value of carCustomerSegmentCode
	 */
	@CSVColumnMapping(names = "C_CLIENTELE", ord = 11, wordLengths = 2)
	String getCarCustomerSegmentCode();

	/**
	 * Gets carModelYearCode
	 *
	 * @return value of carModelYearCode
	 */
	@CSVColumnMapping(names = "C_AM", ord = 12, wordLengths = 1)
	String getCarModelYearCode();

	/**
	 * Gets carModelYearVersionCode
	 *
	 * @return value of carModelYearVersionCode
	 */
	@CSVColumnMapping(names = "C_MODIF_AM", ord = 13, wordLengths = 1)
	String getCarModelYearVersionCode();

	/**
	 * Gets carModelYearName
	 *
	 * @return value of carModelYearName
	 */
	@CSVColumnMapping(names = "L_AM", ord = 14, wordLengths = 7)
	String getCarModelYearName();

	/**
	 * Gets carUtilizationCode
	 *
	 * @return value of carUtilizationCode
	 */
	@CSVColumnMapping(names = "C_VPVU_AO", ord = 15, wordLengths = 2)
	String getCarUtilizationCode();

	/**
	 * Gets carFuelCode
	 *
	 * @return value of carFuelCode
	 */
	@CSVColumnMapping(names = "C_ENERGIE", ord = 16, wordLengths = 2)
	String getCarFuelCode();

	/**
	 * @return filler
	 */
	@CSVColumnMapping(names = "FILLER", ord = 17, wordLengths = 1)
	BCiDataFiller getFiller();

	/**
	 * Gets carTaxCode
	 *
	 * @return value of carTaxCode
	 */
	@CSVColumnMapping(names = "C_PUIS_FISCALE", ord = 18, wordLengths = 2)
	String getCarTaxCode();

	/**
	 * Gets carModelVersionName
	 *
	 * @return value of carModelVersionName
	 */
	@CSVColumnMapping(names = "L_VERSION_AO", ord = 19, wordLengths = 255)
	String getCarModelVersionName();

	/**
	 * @return sort order
	 */
	@CSVColumnMapping(names = "N_ORDRE", ord = 20, wordLengths = 4)
	Integer getSortOrder();

	/**
	 * Gets state
	 *
	 * @return value of state
	 */
	@CSVColumnMapping(names = "F_STATUS", ord = 21, wordLengths = 1)
	BCnCarModelAttributeState getState();

	/**
	 * Gets "mine type"
	 *
	 * @return "mine type"
	 */
	@CSVColumnMapping(names = "L_TYPE_MINE_AO", ord = 22, wordLengths = 20)
	String getMineType();

	/**
	 * Gets significant flag
	 *
	 * @return value of significant flag
	 */
	@CSVColumnMapping(names = "F_SIGNIFICATIF", ord = 23, wordLengths = 1)
	Boolean getSignificant();

	/**
	 * @return product brand code
	 */
	@CSVColumnMapping(names = "PRODUCT_BRAND", ord = 24, wordLengths = 1)
	String getProductBrandCode();

	/**
	 * @return distribution brand code
	 */
	@CSVColumnMapping(names = "DISTRIBUTION_BRAND", ord = 25, wordLengths = 1)
	String getDistributionBrandCode();

}
