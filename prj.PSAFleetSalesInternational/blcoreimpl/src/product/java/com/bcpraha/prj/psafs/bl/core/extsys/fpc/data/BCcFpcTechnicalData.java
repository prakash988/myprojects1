package com.bcpraha.prj.psafs.bl.core.extsys.fpc.data;

/**
 * <p>
 * Title: {@link BCcFpcTechnicalData}
 * </p>
 * <p>
 * Description: Fpc car model attribute
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.01.2023 13:58
 */
public class BCcFpcTechnicalData extends BCcCommonFpcData implements BCiFpcTechnicalData {

	private String languageCode;
	private String technicalDataTypeCode;
	private String technicalDataCode;
	private String technicalDataDescription;

	@Override
	public String getLanguageCode() {
		return languageCode;
	}

	/**
	 * Sets language code.
	 *
	 * @param aLanguageCode the a language code
	 */
	public void setLanguageCode(String aLanguageCode) {
		languageCode = aLanguageCode;
	}

	@Override
	public String getTechnicalDataTypeCode() {
		return technicalDataTypeCode;
	}

	/**
	 * Sets technical data type code.
	 *
	 * @param aTechnicalDataTypeCode the a technical data type code
	 */
	public void setTechnicalDataTypeCode(String aTechnicalDataTypeCode) {
		technicalDataTypeCode = aTechnicalDataTypeCode;
	}

	@Override
	public String getTechnicalDataCode() {
		return technicalDataCode;
	}

	/**
	 * Sets technical data code.
	 *
	 * @param aTechnicalDataCode the a technical data code
	 */
	public void setTechnicalDataCode(String aTechnicalDataCode) {
		technicalDataCode = aTechnicalDataCode;
	}

	@Override
	public String getTechnicalDataDescription() {
		return technicalDataDescription;
	}

	/**
	 * Sets technical data description.
	 *
	 * @param aTechnicalDataDescription the a technical data description
	 */
	public void setTechnicalDataDescription(String aTechnicalDataDescription) {
		technicalDataDescription = aTechnicalDataDescription;
	}
}
