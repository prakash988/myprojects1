package com.bcpraha.prj.psafs.bl.core.extsys.geos.data;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;

/**
 * <p>
 * Title: {@link BCcGeosCarCountry}
 * </p>
 * <p>
 * Description: Geos car country
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.07.2018 8:20
 */
public class BCcGeosCarCountry extends BCcCommonGeosData implements BCiGeosCarCountry {

	private String carLineCode;
	private String carCountryCode;
	private String carCountryName;
	private BCnCarModelAttributeState state;
	private String productBrandCode;
	private String distributionBrandCode;

	/**
	 * Constructs {@link BCcGeosCarCountry}
	 */
	public BCcGeosCarCountry() {
		super();
	}

	@Override
	public String getCarLineCode() {
		return carLineCode;
	}

	/**
	 * Sets carLineCode
	 *
	 * @param aCarLineCode carLineCode
	 */
	public void setCarLineCode(String aCarLineCode) {
		carLineCode = aCarLineCode;
	}

	@Override
	public String getCarCountryCode() {
		return carCountryCode;
	}

	@Override
	public String getIdentifier() {
		return getCarCountryCode();
	}

	/**
	 * Sets carCountryCode
	 *
	 * @param aCarCountryCode carCountryCode
	 */
	public void setCarCountryCode(String aCarCountryCode) {
		carCountryCode = aCarCountryCode;
	}

	@Override
	public String getCarCountryName() {
		return carCountryName;
	}

	/**
	 * Sets the carCountryName
	 *
	 * @param aCarCountryName the carCountryName
	 */
	public void setCarCountryName(String aCarCountryName) {
		carCountryName = aCarCountryName;
	}

	@Override
	public BCnCarModelAttributeState getState() {
		return state;
	}

	/**
	 * Sets state
	 *
	 * @param aState state
	 */
	public void setState(BCnCarModelAttributeState aState) {
		state = aState;
	}

	/**
	 * @return the productBrandCode
	 */
	@Override
	public String getProductBrandCode() {
		return productBrandCode;
	}

	/**
	 * @param aProductBrandCode the productBrandCode
	 */
	public void setProductBrandCode(String aProductBrandCode) {
		productBrandCode = aProductBrandCode;
	}

	/**
	 * @return the distributionBrandCode
	 */
	@Override
	public String getDistributionBrandCode() {
		return distributionBrandCode;
	}

	/**
	 * @param aDistributionBrandCode the distributionBrandCode
	 */
	public void setDistributionBrandCode(String aDistributionBrandCode) {
		distributionBrandCode = aDistributionBrandCode;
	}
}
