package com.bcpraha.prj.psafs.bl.core.extsys.fpc.data;

/**
 * <p>
 * Title: {@link BCcFpcOptLinkedExteriorColor}
 * </p>
 * <p>
 * Description: Fpc opt linked exterior color
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.01.2023 13:44
 */
public class BCcFpcOptLinkedExteriorColor extends BCcCommonFpcData implements BCiFpcOptLinkedExteriorColor {

	private String exteriorColorCode;
	private String mandantCode;
	private String modelCode;
	private String optionalLikedCode;
	private String serieCode;
	private String specialSerieCode;
	private String versionCode;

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
	public String getOptionalLikedCode() {
		return optionalLikedCode;
	}

	/**
	 * Sets optional liked code.
	 *
	 * @param aOptionalLikedCode the optional liked code
	 */
	public void setOptionalLikedCode(String aOptionalLikedCode) {
		optionalLikedCode = aOptionalLikedCode;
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
