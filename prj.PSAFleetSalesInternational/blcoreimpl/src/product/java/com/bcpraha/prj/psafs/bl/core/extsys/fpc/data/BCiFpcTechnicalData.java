package com.bcpraha.prj.psafs.bl.core.extsys.fpc.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalLanguageDependantData;

/**
 * <p>
 * Title: {@link BCiFpcTechnicalData}
 * </p>
 * <p>
 * Description: Car model attribute
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.01.2023 13:53
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiFpcTechnicalData extends BCiCommonFpcData, BCiExternalLanguageDependantData {

	/**
	 * @return language code
	 */
	@CSVColumnMapping(names = "LanguageCode", ord = 3)
	String getLanguageCode();

	/**
	 * @return the car model attribute type
	 */
	@CSVColumnMapping(names = "TechnicalDataTypeCode", ord = 4)
	String getTechnicalDataTypeCode();

	/**
	 * @return the car model attribute code
	 */
	@CSVColumnMapping(names = "TechnicalDataCode", ord = 5)
	String getTechnicalDataCode();

	/**
	 * @return the car model attribute name
	 */
	@CSVColumnMapping(names = "TechnicalDataDescription", ord = 6)
	String getTechnicalDataDescription();

}
