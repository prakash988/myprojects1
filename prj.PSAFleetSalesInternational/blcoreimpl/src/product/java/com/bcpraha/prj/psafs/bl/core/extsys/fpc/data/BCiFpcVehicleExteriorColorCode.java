package com.bcpraha.prj.psafs.bl.core.extsys.fpc.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalLanguageDependantData;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalMarketMandantDependantData;

/**
 * <p>
 * Title: {@link BCiFpcVehicleExteriorColorCode}
 * </p>
 * <p>
 * Description: Fpc vehicle exterior color code
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.01.2023 13:17
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiFpcVehicleExteriorColorCode extends BCiCommonFpcData, BCiFpcBmvssIdentification, BCiExternalMarketMandantDependantData,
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
	 * Gets exterior color code.
	 *
	 * @return the exterior color code
	 */
	@CSVColumnMapping(names = "ExteriorColorCode", ord = 9)
	String getExteriorColorCode();

	/**
	 * Gets exterior color description.
	 *
	 * @return the exterior color description
	 */
	@CSVColumnMapping(names = "ExteriorColorDescription", ord = 10)
	String getExteriorColorDescription();

	/**
	 * Gets color type code.
	 *
	 * @return the color type code
	 */
	@CSVColumnMapping(names = "ColorTypeCode", ord = 11)
	String getColorTypeCode();

	/**
	 * Gets code category ext color.
	 *
	 * @return the code category ext color
	 */
	@CSVColumnMapping(names = "CodeCategoryExtColor", ord = 12)
	String getCodeCategoryExtColor();

}
