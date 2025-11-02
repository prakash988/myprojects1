package com.bcpraha.prj.psafs.bl.core.extsys.fpc.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalLanguageDependantData;

/**
 * <p>
 * Title: {@link BCiFpcOptionalCategoryData}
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
 * @author simon.kohout
 * @date 27.01.2023 15:13
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiFpcOptionalCategoryData extends BCiCommonFpcData, BCiExternalLanguageDependantData {

	/**
	 * @return language code
	 */
	@CSVColumnMapping(names = "LanguageCode", ord = 3)
	String getLanguageCode();

	/**
	 * @return category code
	 */
	@CSVColumnMapping(names = "OptionalCategoriesCode", ord = 4)
	String getOptionalCategoriesCode();

	/**
	 * @return category description
	 */
	@CSVColumnMapping(names = "OptionalCategoriesDescription", ord = 5)
	String getOptionalCategoriesDescription();

}
