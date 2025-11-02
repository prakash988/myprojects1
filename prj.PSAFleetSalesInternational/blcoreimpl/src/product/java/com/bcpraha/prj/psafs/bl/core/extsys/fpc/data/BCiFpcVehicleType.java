package com.bcpraha.prj.psafs.bl.core.extsys.fpc.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalLanguageDependantData;

/**
 * <p>
 * Title: {@link BCiFpcVehicleType}
 * </p>
 * <p>
 * Description: Car utilization
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.01.2023 16:32
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiFpcVehicleType extends BCiCommonFpcData, BCiExternalLanguageDependantData {

	/**
	 * @return language code
	 */
	@CSVColumnMapping(names = "LanguageCode", ord = 3)
	String getLanguageCode();

	/**
	 * @return car utilization code
	 */
	@CSVColumnMapping(names = "VehicleTypeCode", ord = 4)
	String getVehicleTypeCode();

	/**
	 * @return car utilization name
	 */
	@CSVColumnMapping(names = "VehicleTypeDescription", ord = 5)
	String getVehicleTypeDescription();

}
