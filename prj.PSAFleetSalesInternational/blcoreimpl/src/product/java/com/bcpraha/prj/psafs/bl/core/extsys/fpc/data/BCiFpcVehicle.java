package com.bcpraha.prj.psafs.bl.core.extsys.fpc.data;

import java.time.LocalDate;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalLanguageDependantData;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalMarketMandantDependantData;

/**
 * <p>
 * Title: {@link BCiFpcVehicle}
 * </p>
 * <p>
 * Description: FPC car model version
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.01.2023 14:57
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiFpcVehicle extends BCiCommonFpcData, BCiFpcBmvssIdentification, BCiExternalMarketMandantDependantData,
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
	 * Gets car model version name.
	 *
	 * @return the car model version name
	 */
	@CSVColumnMapping(names = "DescrVehicle", ord = 9)
	String getDescrVehicle();

	/**
	 * Gets commercial car model code.
	 *
	 * @return the commercial car model code
	 */
	@CSVColumnMapping(names = "CommercialModelCode", ord = 10)
	String getCommercialModelCode();

	/**
	 * Gets commercial car model version code.
	 *
	 * @return the commercial car model version code
	 */
	@CSVColumnMapping(names = "CommercialVersionCode", ord = 11)
	String getCommercialVersionCode();

	/**
	 * Gets car utilization type.
	 *
	 * @return the car utilization type
	 */
	@CSVColumnMapping(names = "VehicleTypeCode", ord = 12)
	String getVehicleTypeCode();

	/**
	 * Gets sort order.
	 *
	 * @return the sort order
	 */
	@CSVColumnMapping(names = "Index ", ord = 13)
	Integer getSortOrder();

	/**
	 * Gets hidden.
	 *
	 * @return the hidden
	 */
	@CSVColumnMapping(names = "Flag_hidden", ord = 14)
	Boolean getFlagHidden();

	/**
	 * Gets order start date.
	 *
	 * @return the order start date
	 */
	@CSVColumnMapping(names = "StartDateOrder", ord = 15, metadata = "dd-MM-yyyy")
	LocalDate getStartDateOrder();

	/**
	 * Gets order end date.
	 *
	 * @return the order end date
	 */
	@CSVColumnMapping(names = "EndDateOrder", ord = 16, metadata = "dd-MM-yyyy")
	LocalDate getEndDateOrder();

	/**
	 * Gets sale start date.
	 *
	 * @return the sale start date
	 */
	@CSVColumnMapping(names = "StartDateSales", ord = 17, metadata = "dd-MM-yyyy")
	LocalDate getStartDateSales();

	/**
	 * Gets sale end date.
	 *
	 * @return the sale end date
	 */
	@CSVColumnMapping(names = "EndDateSales", ord = 18, metadata = "dd-MM-yyyy")
	LocalDate getEndDateSales();

	/**
	 * Gets data filler 1.
	 *
	 * @return the data filler 1
	 */
	@CSVColumnMapping(names = "Fam prog", ord = 19)
	String getFamProg();

	/**
	 * Gets data filler 1.
	 *
	 * @return the data filler 1
	 */
	@CSVColumnMapping(names = "Fam budget", ord = 20)
	String getFamBudget();

	/**
	 * Gets data filler 2.
	 *
	 * @return the data filler 2
	 */
	@CSVColumnMapping(names = "Flag Focus", ord = 21)
	Boolean getFlagFocus();

	/**
	 * Gets data filler 3.
	 *
	 * @return the data filler 3
	 */
	@CSVColumnMapping(names = "Flag body car", ord = 22)
	Boolean getFlagBodyCar();

	/**
	 * Gets data filler 4.
	 *
	 * @return the data filler 4
	 */
	@CSVColumnMapping(names = "EndDatevalstk", ord = 23, metadata = "dd-MM-yyyy")
	LocalDate getEndDateValstk();

	/**
	 * Gets data filler 5.
	 *
	 * @return the data filler 5
	 */
	@CSVColumnMapping(names = "StartDateVisibility", ord = 24, metadata = "dd-MM-yyyy")
	LocalDate getStartDateVisibility();

	/**
	 * Gets data filler 6.
	 *
	 * @return the data filler 6
	 */
	@CSVColumnMapping(names = "EndDateVisibility", ord = 25, metadata = "dd-MM-yyyy")
	LocalDate getEndDateVisibility();

	/**
	 * Gets is stock.
	 *
	 * @return the is stock
	 */
	@CSVColumnMapping(names = "FlagStock", ord = 26)
	Boolean getFlagStock();

	/**
	 * Gets is tablet.
	 *
	 * @return the is tablet
	 */
	@CSVColumnMapping(names = "FlagTablet", ord = 27)
	Boolean getFlagTablet();

}
