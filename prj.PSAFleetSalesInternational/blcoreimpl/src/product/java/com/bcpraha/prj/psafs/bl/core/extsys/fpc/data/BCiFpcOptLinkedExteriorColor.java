package com.bcpraha.prj.psafs.bl.core.extsys.fpc.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalMarketMandantDependantData;

/**
 * <p>
 * Title: {@link BCiFpcOptLinkedExteriorColor}
 * </p>
 * <p>
 * Description: Opt linked exterior color
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.01.2023 13:05
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiFpcOptLinkedExteriorColor extends BCiCommonFpcData, BCiFpcBmvssIdentification, BCiExternalMarketMandantDependantData {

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
	 * Gets exterior color code.
	 *
	 * @return the exterior color code
	 */
	@CSVColumnMapping(names = "ExteriorColorCode", ord = 8)
	String getExteriorColorCode();

	/**
	 * Gets optional liked code.
	 *
	 * @return the optional liked code
	 */
	@CSVColumnMapping(names = "OptionalLinkedCode ", ord = 9)
	String getOptionalLikedCode();

}
