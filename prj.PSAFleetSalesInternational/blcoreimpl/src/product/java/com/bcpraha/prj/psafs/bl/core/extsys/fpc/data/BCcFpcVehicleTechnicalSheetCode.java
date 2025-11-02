package com.bcpraha.prj.psafs.bl.core.extsys.fpc.data;

/**
 * <p>
 * Title: {@link BCcFpcVehicleTechnicalSheetCode}
 * </p>
 * <p>
 * Description: Car model attribute assignment
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.01.2023 16:40
 */
public class BCcFpcVehicleTechnicalSheetCode extends BCcCommonFpcData implements BCiFpcVehicleTechnicalSheetCode {

	private String mandantCode;
	private String modelCode;
	private String versionCode;
	private String serieCode;
	private String specialSerieCode;
	private String technicalDataTypeCode;
	private String technicalDataCode;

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
	public String getTechnicalDataTypeCode() {
		return technicalDataTypeCode;
	}

	/**
	 * Sets technical data type code.
	 *
	 * @param aTechnicalDataTypeCode the technical data type code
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
	 * @param aTechnicalDataCode the technical data code
	 */
	public void setTechnicalDataCode(String aTechnicalDataCode) {
		technicalDataCode = aTechnicalDataCode;
	}
}
