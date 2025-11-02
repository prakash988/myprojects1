package com.bcpraha.prj.psafs.bl.core.extsys.fpc.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalLanguageDependantData;

/**
 * <p>
 * Title: {@link BCiFpcExternalColourType}
 * </p>
 * <p>
 * Description: FPC external colour type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.01.2023 13:22
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiFpcExternalColourType extends BCiCommonFpcData, BCiExternalLanguageDependantData {

	/**
	 * Gets language code.
	 *
	 * @return the language code
	 */
	@CSVColumnMapping(names = "LanguageCode", ord = 3)
	String getLanguageCode();

	/**
	 * Gets code type ext color.
	 *
	 * @return the code type ext color
	 */
	@CSVColumnMapping(names = "CodeTypeExtColor", ord = 4)
	String getCodeTypeExtColor();

	/**
	 * Gets description type ext color.
	 *
	 * @return the description type ext color
	 */
	@CSVColumnMapping(names = "DescriptionTypeExtColor", ord = 5)
	String getDescriptionTypeExtColor();

}
