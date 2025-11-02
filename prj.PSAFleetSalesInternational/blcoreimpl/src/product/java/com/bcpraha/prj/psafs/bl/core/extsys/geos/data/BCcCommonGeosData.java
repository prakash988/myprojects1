package com.bcpraha.prj.psafs.bl.core.extsys.geos.data;

import com.bcpraha.prj.psafs.bl.core.extsys.geos.BCnExternalGeosDataType;

/**
 * <p>
 * Title: {@link BCcCommonGeosData}
 * </p>
 * <p>
 * Description: Common GEOS data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.10.2020 9:25
 */
public abstract class BCcCommonGeosData implements BCiCommonGeosData {

	private BCnExternalGeosDataType dataType;
	private String marketCode;
	private String mandantCode;

	/**
	 * @return the dataType
	 */
	@Override
	public BCnExternalGeosDataType getDataType() {
		return dataType;
	}

	/**
	 * @param aDataType the dataType
	 */
	public void setDataType(BCnExternalGeosDataType aDataType) {
		dataType = aDataType;
	}

	/**
	 * @return the marketCode
	 */
	@Override
	public String getMarketCode() {
		return marketCode;
	}

	/**
	 * @param aMarketCode the marketCode
	 */
	public void setMarketCode(String aMarketCode) {
		marketCode = aMarketCode;
	}

	/**
	 * @return the mandantCode
	 */
	@Override
	public String getMandantCode() {
		return mandantCode;
	}

	/**
	 * @param aMandantCode the mandantCode
	 */
	public void setMandantCode(String aMandantCode) {
		mandantCode = aMandantCode;
	}

}
