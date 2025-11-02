package com.bcpraha.prj.psafs.bl.core.extsys.fpc.data;

/**
 * <p>
 * Title: {@link BCcFpcCommercialVersion}
 * </p>
 * <p>
 * Description: Fpc commercial car model version
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.01.2023 16:00
 */
public class BCcFpcCommercialVersion extends BCcCommonFpcData implements BCiFpcCommercialVersion {

	private String commercialModelCode;
	private String commercialVersionCode;
	private String commercialVersionDescription;
	private String languageCode;
	private String mandantCode;

	@Override
	public String getCommercialModelCode() {
		return commercialModelCode;
	}

	/**
	 * Sets commercial car model code.
	 *
	 * @param aCommercialModelCode the commercial car model code
	 */
	public void setCommercialModelCode(String aCommercialModelCode) {
		commercialModelCode = aCommercialModelCode;
	}

	@Override
	public String getCommercialVersionCode() {
		return commercialVersionCode;
	}

	/**
	 * Sets commercial car model version code.
	 *
	 * @param aCommercialVersionCode the commercial car model version code
	 */
	public void setCommercialVersionCode(String aCommercialVersionCode) {
		commercialVersionCode = aCommercialVersionCode;
	}

	@Override
	public String getCommercialVersionDescription() {
		return commercialVersionDescription;
	}

	/**
	 * Sets commercial car model version name.
	 *
	 * @param aCommercialVersionDescription the commercial car model version name
	 */
	public void setCommercialVersionDescription(String aCommercialVersionDescription) {
		commercialVersionDescription = aCommercialVersionDescription;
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

	@Override
	public String getMandantCode() {
		return mandantCode;
	}

	/**
	 * Sets mandant code.
	 *
	 * @param aMandantCode the mandant code
	 */
	public void setMandantCode(String aMandantCode) {
		mandantCode = aMandantCode;
	}
}
