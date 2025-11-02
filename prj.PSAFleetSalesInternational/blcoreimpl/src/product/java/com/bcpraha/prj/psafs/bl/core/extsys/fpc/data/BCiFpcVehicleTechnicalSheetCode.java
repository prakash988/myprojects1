package com.bcpraha.prj.psafs.bl.core.extsys.fpc.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalMarketMandantDependantData;

/**
 * <p>
 * Title: {@link BCiFpcVehicleTechnicalSheetCode}
 * </p>
 * <p>
 * Description: FPC car model attribute assignment
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.01.2023 16:24
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiFpcVehicleTechnicalSheetCode
		extends BCiCommonFpcData, BCiFpcBmvssIdentification, BCiExternalMarketMandantDependantData {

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
	 * Gets car model attribute type.
	 *
	 * @return the car model attribute type
	 */
	@CSVColumnMapping(names = "TechnicalDataTypeCode", ord = 8)
	String getTechnicalDataTypeCode();

	/**
	 * Gets car model attribute code.
	 *
	 * @return the car model attribute code
	 */
	@CSVColumnMapping(names = "TechnicalDataCode", ord = 9)
	String getTechnicalDataCode();

}
