package com.bcpraha.prj.psafs.bl.core.extsys.fpc.data;

import java.time.LocalDate;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalLanguageDependantData;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalMarketMandantDependantData;

/**
 * <p>
 * Title: {@link BCiFpcVehicleOpt}
 * </p>
 * <p>
 * Description: FPC car model option
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 11.01.2023 11:19
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiFpcVehicleOpt extends BCiCommonFpcData, BCiFpcBmvssIdentification, BCiExternalMarketMandantDependantData,
		BCiExternalLanguageDependantData {

	/**
	 * Gets language code.
	 *
	 * @return the language code
	 */
	@CSVColumnMapping(names = "LanguageCode", ord = 3)
	String getLanguageCode();

	/**
	 * @return mandant code
	 */
	@CSVColumnMapping(names = "VehicleBrandCode", ord = 4)
	String getMandantCode();

	/**
	 * Gets car line code.
	 *
	 * @return the car line code
	 */
	@CSVColumnMapping(names = "ModelCode", ord = 5)
	String getModelCode();

	/**
	 * Gets version code.
	 *
	 * @return the version code
	 */
	@CSVColumnMapping(names = "VersionCode", ord = 6)
	String getVersionCode();

	/**
	 * Gets serie code.
	 *
	 * @return the serie code
	 */
	@CSVColumnMapping(names = "SerieCode", ord = 7)
	String getSerieCode();

	/**
	 * Gets special serie code.
	 *
	 * @return the special serie code
	 */
	@CSVColumnMapping(names = "SpecialSerieCode", ord = 8)
	String getSpecialSerieCode();

	/**
	 * Gets car model option code.
	 *
	 * @return the car model option code
	 */
	@CSVColumnMapping(names = "OptionalCode", ord = 9)
	String getOptionalCode();

	/**
	 * Gets availability type.
	 *
	 * @return the availability type
	 */
	@CSVColumnMapping(names = "AvailabilityType", ord = 10)
	String getAvailabilityType();

	/**
	 * Gets is mandatory.
	 *
	 * @return the is mandatory
	 */
	@CSVColumnMapping(names = "FlagMandatory", ord = 11)
	Boolean getFlagMandatory();

	/**
	 * Gets car model option description.
	 *
	 * @return the car model option description
	 */
	@CSVColumnMapping(names = "OptionalDescription", ord = 12)
	String getOptionalDescription();

	/**
	 * Gets car model option category code.
	 *
	 * @return the car model option category code
	 */
	@CSVColumnMapping(names = "OptionalCategoriesCode", ord = 13)
	String getOptionalCategoriesCode();

	/**
	 * Gets order start date.
	 *
	 * @return the order start date
	 */
	@CSVColumnMapping(names = "StartDateOrder", ord = 14, metadata = "dd-MM-yyyy")
	LocalDate getStartDateOrder();

	/**
	 * Gets order end date.
	 *
	 * @return the order end date
	 */
	@CSVColumnMapping(names = "EndDateOrder", ord = 15, metadata = "dd-MM-yyyy")
	LocalDate getEndDateOrder();

	/**
	 * Gets sale start date.
	 *
	 * @return the sale start date
	 */
	@CSVColumnMapping(names = "StartDateSales", ord = 16, metadata = "dd-MM-yyyy")
	LocalDate getStartDateSales();

	/**
	 * Gets sale end date.
	 *
	 * @return the sale end date
	 */
	@CSVColumnMapping(names = "EndDateSales", ord = 17, metadata = "dd-MM-yyyy")
	LocalDate getEndDateSales();

	/**
	 * Gets data filler 1.
	 *
	 * @return the data filler 1
	 */
	@CSVColumnMapping(names = "FlagVisibilityOnlyDealer", ord = 18)
	String getFlagVisibilityOnlyDealer();

	/**
	 * Gets data filler 2.
	 *
	 * @return the data filler 2
	 */
	@CSVColumnMapping(names = "FamAlternativity", ord = 19)
	String getFamAlternativity();

	/**
	 * Gets is fg grids.
	 *
	 * @return the is fg grids
	 */
	@CSVColumnMapping(names = "Fg_Grids", ord = 20)
	Boolean getFgGrids();

	/**
	 * Gets data filler 3.
	 *
	 * @return the data filler 3
	 */
	@CSVColumnMapping(names = "Fg_SS", ord = 21)
	Boolean getFgSs();

	/**
	 * Gets data filler 5.
	 *
	 * @return the data filler 5
	 */
	@CSVColumnMapping(names = "StartDateVisibility", ord = 22, metadata = "dd-MM-yyyy")
	LocalDate getStartDateVisibility();

	/**
	 * Gets data filler 6.
	 *
	 * @return the data filler 6
	 */
	@CSVColumnMapping(names = "EndDateVisibility", ord = 23, metadata = "dd-MM-yyyy")
	LocalDate getEndDateVisibility();

	/**
	 * Gets data filler 6.
	 *
	 * @return the data filler 6
	 */
	@CSVColumnMapping(names = "Fg_specificOpt", ord = 24)
	Boolean getFgSpecificOpt();

	/**
	 * Gets data filler 7.
	 *
	 * @return the data filler 7
	 */
	@CSVColumnMapping(names = "LongDescr", ord = 25)
	String getLongDescr();

	/**
	 * Gets data filler 8.
	 *
	 * @return the data filler 8
	 */
	@CSVColumnMapping(names = "Fg_OPT_relevant_CO2_NDEC2", ord = 26)
	Boolean getFgOptRelevantCo2Ndec2();

	/**
	 * Gets data filler 9.
	 *
	 * @return the data filler 9
	 */
	@CSVColumnMapping(names = "Fg_Local_Mandatory ", ord = 27)
	Boolean getFgLocalMandatory();
}
