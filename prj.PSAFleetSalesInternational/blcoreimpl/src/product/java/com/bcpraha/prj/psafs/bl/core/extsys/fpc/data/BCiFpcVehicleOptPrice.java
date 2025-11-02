package com.bcpraha.prj.psafs.bl.core.extsys.fpc.data;

import java.math.BigDecimal;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalMarketMandantDependantData;

/**
 * <p>
 * Title: {@link BCiFpcVehicleOptPrice}
 * </p>
 * <p>
 * Description: Vehicle opt price
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.01.2023 12:57
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiFpcVehicleOptPrice extends BCiCommonFpcData, BCiFpcBmvssIdentification, BCiExternalMarketMandantDependantData {

	/**
	 * @return mandant code
	 */
	@CSVColumnMapping(names = "VehicleBrandCode", ord = 3)
	String getMandantCode();

	/**
	 * Gets car line code.
	 *
	 * @return the car line code
	 */
	@CSVColumnMapping(names = "ModelCode", ord = 4)
	String getModelCode();

	/**
	 * Gets version code.
	 *
	 * @return the version code
	 */
	@CSVColumnMapping(names = "VersionCode", ord = 5)
	String getVersionCode();

	/**
	 * Gets serie code.
	 *
	 * @return the serie code
	 */
	@CSVColumnMapping(names = "SerieCode", ord = 6)
	String getSerieCode();

	/**
	 * Gets special serie code.
	 *
	 * @return the special serie code
	 */
	@CSVColumnMapping(names = "SpecialSerieCode", ord = 7)
	String getSpecialSerieCode();

	/**
	 * Gets car model option code.
	 *
	 * @return the car model option code
	 */
	@CSVColumnMapping(names = "OptionalCode", ord = 8)
	String getOptionalCode();

	/**
	 * Gets price lists categories code.
	 *
	 * @return the price lists categories code
	 */
	@CSVColumnMapping(names = "PriceListsCategoriesCode", ord = 9)
	String getPriceListsCategoriesCode();

	/**
	 * Gets base price.
	 *
	 * @return the base price
	 */
	@CSVColumnMapping(names = "BasePrice", ord = 10)
	BigDecimal getBasePrice();

	/**
	 * Gets price turnkey.
	 *
	 * @return the price turnkey
	 */
	@CSVColumnMapping(names = "PriceTurnkey", ord = 11)
	BigDecimal getPriceTurnkey();

	/**
	 * Gets define 1.
	 *
	 * @return the define 1
	 */
	@CSVColumnMapping(names = "Define1", ord = 12)
	BigDecimal getDefine1();

	/**
	 * Gets define 2.
	 *
	 * @return the define 2
	 */
	@CSVColumnMapping(names = "Define2", ord = 13)
	BigDecimal getDefine2();

	/**
	 * Gets define 3.
	 *
	 * @return the define 3
	 */
	@CSVColumnMapping(names = "Define3", ord = 14)
	BigDecimal getDefine3();

	/**
	 * Gets define 4.
	 *
	 * @return the define 4
	 */
	@CSVColumnMapping(names = "Define4", ord = 15)
	BigDecimal getDefine4();

	/**
	 * Gets define 5.
	 *
	 * @return the define 5
	 */
	@CSVColumnMapping(names = "Define5", ord = 16)
	BigDecimal getDefine5();

	/**
	 * Gets define 6.
	 *
	 * @return the define 6
	 */
	@CSVColumnMapping(names = "Define6", ord = 17)
	BigDecimal getDefine6();

	/**
	 * Gets define 7.
	 *
	 * @return the define 7
	 */
	@CSVColumnMapping(names = "Define7", ord = 18)
	BigDecimal getDefine7();

	/**
	 * Gets define 8.
	 *
	 * @return the define 8
	 */
	@CSVColumnMapping(names = "Define8", ord = 19)
	BigDecimal getDefine8();

	/**
	 * Gets dealer contribution margin.
	 *
	 * @return the dealer contribution margin
	 */
	@CSVColumnMapping(names = "DealerContributionMargin ", ord = 20)
	BigDecimal getDealerContributionMargin();

}
