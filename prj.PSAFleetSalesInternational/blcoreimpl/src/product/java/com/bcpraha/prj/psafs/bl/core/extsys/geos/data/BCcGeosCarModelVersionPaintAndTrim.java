package com.bcpraha.prj.psafs.bl.core.extsys.geos.data;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;

/**
 * <p>
 * Title: {@link BCcGeosCarModelVersionPaintAndTrim}
 * </p>
 * <p>
 * Description: geos car model version paint and trim
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 1/10/2022 9:59 AM
 */
public class BCcGeosCarModelVersionPaintAndTrim extends BCcCommonGeosData implements BCiGeosCarModelVersionPaintAndTrim {

	private String lcdvCode;
	private String carLineCode;
	private String carModelTrimCode;
	private String carModelTrimName;
	private String carModelPaintCode;
	private String carModelPaintName;
	private BCnCarModelAttributeState state;
	private String productBrandCode;
	private String distributionBrandCode;

	@Override
	public String getIdentifier() {
		return getLcdvCode();
	}

	@Override
	public String getLcdvCode() {
		return lcdvCode;
	}

	/**
	 * Sets car lcdv code
	 *
	 * @param aLcdvCode value of lcdv code
	 */
	public void setLcdvCode(String aLcdvCode) {
		lcdvCode = aLcdvCode;
	}

	@Override
	public String getCarLineCode() {
		return carLineCode;
	}

	/**
	 * Sets car line code
	 *
	 * @param aCarLineCode value of car line code
	 */
	public void setCarLineCode(String aCarLineCode) {
		carLineCode = aCarLineCode;
	}

	@Override
	public String getCarModelTrimCode() {
		return carModelTrimCode;
	}

	/**
	 * Sets car model trim code
	 *
	 * @param aCarModelTrimCode value of car model trim code
	 */
	public void setCarModelTrimCode(String aCarModelTrimCode) {
		carModelTrimCode = aCarModelTrimCode;
	}

	@Override
	public String getCarModelTrimName() {
		return carModelTrimName;
	}

	/**
	 * Sets car model trim name
	 *
	 * @param aCarModelTrimName value of car model trim name
	 */
	public void setCarModelTrimName(String aCarModelTrimName) {
		carModelTrimName = aCarModelTrimName;
	}

	@Override
	public String getCarModelPaintCode() {
		return carModelPaintCode;
	}

	/**
	 * Sets car model paint code
	 *
	 * @param aCarModelPaintCode value of car model paint code
	 */
	public void setCarModelPaintCode(String aCarModelPaintCode) {
		carModelPaintCode = aCarModelPaintCode;
	}

	@Override
	public String getCarModelPaintName() {
		return carModelPaintName;
	}

	/**
	 * Sets car model paint name
	 *
	 * @param aCarModelPaintName value of car model paint name
	 */
	public void setCarModelPaintName(String aCarModelPaintName) {
		carModelPaintName = aCarModelPaintName;
	}

	@Override
	public BCnCarModelAttributeState getState() {
		return state;
	}

	/**
	 * Sets state flag
	 *
	 * @param aState value of state flag
	 */
	public void setState(BCnCarModelAttributeState aState) {
		state = aState;
	}

	@Override
	public String getProductBrandCode() {
		return productBrandCode;
	}

	/**
	 * Sets product brand code
	 *
	 * @param aProductBrandCode value of product brand code
	 */
	public void setProductBrandCode(String aProductBrandCode) {
		productBrandCode = aProductBrandCode;
	}

	@Override
	public String getDistributionBrandCode() {
		return distributionBrandCode;
	}

	@Override
	public void setDistributionBrandCode(String aDistributionBrandCode) {
		distributionBrandCode = aDistributionBrandCode;
	}
}
