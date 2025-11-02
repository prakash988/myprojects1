package com.bcpraha.prj.psafs.bl.core.extsys.fpc.data;

/**
 * <p>
 * Title: {@link BCcFpcOptionalCategoryData}
 * </p>
 * <p>
 * Description: FPC optional category data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.01.2023 15:15
 */
public class BCcFpcOptionalCategoryData extends BCcCommonFpcData implements BCiFpcOptionalCategoryData {

	private String languageCode;
	private String optionalCategoriesCode;
	private String optionalCategoriesDescription;

	@Override
	public String getLanguageCode() {
		return languageCode;
	}

	/**
	 * Sets language code.
	 *
	 * @param aLanguageCode the language code
	 */
	public void setLanguageCode(String aLanguageCode) {
		languageCode = aLanguageCode;
	}

	@Override
	public String getOptionalCategoriesCode() {
		return optionalCategoriesCode;
	}

	/**
	 * Sets optional categories code.
	 *
	 * @param aOptionalCategoriesCode the optional categories code
	 */
	public void setOptionalCategoriesCode(String aOptionalCategoriesCode) {
		optionalCategoriesCode = aOptionalCategoriesCode;
	}

	@Override
	public String getOptionalCategoriesDescription() {
		return optionalCategoriesDescription;
	}

	/**
	 * Sets optional categories description.
	 *
	 * @param aOptionalCategoriesDescription the optional categories description
	 */
	public void setOptionalCategoriesDescription(String aOptionalCategoriesDescription) {
		optionalCategoriesDescription = aOptionalCategoriesDescription;
	}
}
