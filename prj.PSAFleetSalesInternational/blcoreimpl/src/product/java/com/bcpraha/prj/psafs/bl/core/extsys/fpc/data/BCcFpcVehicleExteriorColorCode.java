package com.bcpraha.prj.psafs.bl.core.extsys.fpc.data;

/**
 * <p>
 * Title: {@link BCcFpcVehicleExteriorColorCode}
 * </p>
 * <p>
 * Description: Fpc vehicle exterior color code
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.01.2023 13:42
 */
public class BCcFpcVehicleExteriorColorCode extends BCcCommonFpcData implements BCiFpcVehicleExteriorColorCode {

	private String codeCategoryExtColor;
	private String colorTypeCode;
	private String exteriorColorCode;
	private String exteriorColorDescription;
	private String languageCode;
	private String mandantCode;
	private String modelCode;
	private String serieCode;
	private String specialSerieCode;
	private String versionCode;

	@Override
	public String getCodeCategoryExtColor() {
		return codeCategoryExtColor;
	}

	/**
	 * Sets code category ext color.
	 *
	 * @param aCodeCategoryExtColor the code category ext color
	 */
	public void setCodeCategoryExtColor(String aCodeCategoryExtColor) {
		codeCategoryExtColor = aCodeCategoryExtColor;
	}

	@Override
	public String getColorTypeCode() {
		return colorTypeCode;
	}

	/**
	 * Sets color type code.
	 *
	 * @param aColorTypeCode the color type code
	 */
	public void setColorTypeCode(String aColorTypeCode) {
		colorTypeCode = aColorTypeCode;
	}

	@Override
	public String getExteriorColorCode() {
		return exteriorColorCode;
	}

	/**
	 * Sets exterior color code.
	 *
	 * @param aExteriorColorCode the exterior color code
	 */
	public void setExteriorColorCode(String aExteriorColorCode) {
		exteriorColorCode = aExteriorColorCode;
	}

	@Override
	public String getExteriorColorDescription() {
		return exteriorColorDescription;
	}

	/**
	 * Sets exterior color description.
	 *
	 * @param aExteriorColorDescription the exterior color description
	 */
	public void setExteriorColorDescription(String aExteriorColorDescription) {
		exteriorColorDescription = aExteriorColorDescription;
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

	@Override
	public String getModelCode() {
		return modelCode;
	}

	/**
	 * Sets model code.
	 *
	 * @param aModelCode the model code
	 */
	public void setModelCode(String aModelCode) {
		modelCode = aModelCode;
	}

	@Override
	public String getSerieCode() {
		return serieCode;
	}

	/**
	 * Sets serie code.
	 *
	 * @param aSerieCode the serie code
	 */
	public void setSerieCode(String aSerieCode) {
		serieCode = aSerieCode;
	}

	@Override
	public String getSpecialSerieCode() {
		return specialSerieCode;
	}

	/**
	 * Sets special serie code.
	 *
	 * @param aSpecialSerieCode the special serie code
	 */
	public void setSpecialSerieCode(String aSpecialSerieCode) {
		specialSerieCode = aSpecialSerieCode;
	}

	@Override
	public String getVersionCode() {
		return versionCode;
	}

	/**
	 * Sets version code.
	 *
	 * @param aVersionCode the version code
	 */
	public void setVersionCode(String aVersionCode) {
		versionCode = aVersionCode;
	}
}
