package com.bcpraha.prj.psafs.bl.core.extsys.fpc.data;

/**
 * <p>
 * Title: {@link BCcFpcExternalColourType}
 * </p>
 * <p>
 * Description: Fpc external colour type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.01.2023 13:47
 */
public class BCcFpcExternalColourType extends BCcCommonFpcData implements BCiFpcExternalColourType {

	private String codeTypeExtColor;
	private String descriptionTypeExtColor;
	private String languageCode;

	@Override
	public String getCodeTypeExtColor() {
		return codeTypeExtColor;
	}

	/**
	 * Sets code type ext color.
	 *
	 * @param aCodeTypeExtColor the code type ext color
	 */
	public void setCodeTypeExtColor(String aCodeTypeExtColor) {
		codeTypeExtColor = aCodeTypeExtColor;
	}

	@Override
	public String getDescriptionTypeExtColor() {
		return descriptionTypeExtColor;
	}

	/**
	 * Sets description type ext color.
	 *
	 * @param aDescriptionTypeExtColor the description type ext color
	 */
	public void setDescriptionTypeExtColor(String aDescriptionTypeExtColor) {
		descriptionTypeExtColor = aDescriptionTypeExtColor;
	}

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
}
