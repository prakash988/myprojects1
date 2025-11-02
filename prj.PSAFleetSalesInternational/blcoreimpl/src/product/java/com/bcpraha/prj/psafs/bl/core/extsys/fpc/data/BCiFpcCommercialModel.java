package com.bcpraha.prj.psafs.bl.core.extsys.fpc.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalLanguageDependantData;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalMarketMandantDependantData;

/**
 * <p>
 * Title: {@link BCiFpcCommercialModel}
 * </p>
 * <p>
 * Description: Commercial car model
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.01.2023 15:44
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiFpcCommercialModel extends BCiCommonFpcData, BCiExternalMarketMandantDependantData, BCiExternalLanguageDependantData {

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
	 * Gets commercial car model code.
	 *
	 * @return the commercial car model code
	 */
	@CSVColumnMapping(names = "CommercialModelsCode", ord = 5)
	String getCommercialModelCode();

	/**
	 * Gets commercial car model code.
	 *
	 * @return the commercial car model code
	 */
	@CSVColumnMapping(names = "CommercialModelsCodeDescription", ord = 6)
	String getCommercialModelsCodeDescription();

	/**
	 * Gets car utilization type.
	 *
	 * @return the car utilization type
	 */
	@CSVColumnMapping(names = "VehicleTypeCode", ord = 7)
	String getVehicleTypeCode();

	/**
	 * Gets sort order.
	 *
	 * @return the sort order
	 */
	@CSVColumnMapping(names = "Index", ord = 8)
	Integer getSortOrder();

	/**
	 * Gets is limited series.
	 *
	 * @return the is limited series
	 */
	@CSVColumnMapping(names = "Flag_LimitedSeries", ord = 9)
	Boolean getFlagLimitedSeries();

}
