package com.bcpraha.prj.psafs.bl.core.extsys.pv.car;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.prj.psafs.bl.core.extsys.pv.BCnExternalPvDataType;

/**
 * <p>
 * Title: {@link BCiPvDataIdentification}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author d.priyanka
 * @date 22-11-2023 11:41
 */
public interface BCiPvDataIdentification {
	/**
	 * @return the name of the file
	 */
	@CSVColumnMapping(names = "DATEI", ord = 1, wordLengths = 7)
	String getFileName();

	/**
	 * @return the type of the data identification
	 */
//	@CSVColumnMapping(names = "SATZART", ord = 2, wordLengths = 2)
//	BCnExternalPvDataType getDataIdentificationType();

	/**
	 * @return the type of the data operation
	 */
	@CSVColumnMapping(names = "GRUPPE", ord = 3, wordLengths = 1)
	BCnExternalPvDataType getDataType();

//	/**
//	 * @return the VIN or other identification depending on the {@link #getDataIdentificationType()}
//	 */
	@CSVColumnMapping(names = "NOVIN", ord = 4, wordLengths = 17)
	String getCarIdentification();

	/**
	 * @return the position
	 */
	String getPosition();
}
