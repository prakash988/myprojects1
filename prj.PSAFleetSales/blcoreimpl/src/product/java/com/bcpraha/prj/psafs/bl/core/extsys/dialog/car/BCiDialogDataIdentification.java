package com.bcpraha.prj.psafs.bl.core.extsys.dialog.car;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;

/**
 * <p>
 * Title: {@link BCiDialogDataIdentification}
 * </p>
 * <p>
 * Description: The marker interface for the DIALOG data identification
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 19. 11. 2015 14:53:54
 */
public interface BCiDialogDataIdentification {

	/**
	 * @return the name of the file
	 */
	@CSVColumnMapping(names = "DATEI", ord = 1, wordLengths = 7)
	String getFileName();

	/**
	 * @return the type of the data identification
	 */
	@CSVColumnMapping(names = "SATZART", ord = 2, wordLengths = 2)
	BCnExternalDialogDataIdentificationType getDataIdentificationType();

	/**
	 * @return the type of the data operation
	 */
	@CSVColumnMapping(names = "GRUPPE", ord = 3, wordLengths = 1)
	BCnExternalDialogDataOperationType getOperationType();

	/**
	 * @return the VIN or other identification depending on the {@link #getDataIdentificationType()}
	 */
	@CSVColumnMapping(names = "NOVIN", ord = 4, wordLengths = 17)
	String getCarIdentification();

	/**
	 * @return the position
	 */
	String getPosition();

}
