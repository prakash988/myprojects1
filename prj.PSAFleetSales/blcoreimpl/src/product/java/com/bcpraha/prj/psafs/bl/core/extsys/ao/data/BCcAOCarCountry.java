package com.bcpraha.prj.psafs.bl.core.extsys.ao.data;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;

/**
 * <p>
 * Title: {@link BCcAOCarCountry}
 * </p>
 * <p>
 * Description: AO car country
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
public class BCcAOCarCountry implements BCiAOCarCountry {

	private String carLineCode;
	private String carCountryCode;
	private String carCountryName;
	private BCnCarModelAttributeState state;

	/**
	 * Constructs {@link BCcAOCarCountry}
	 */
	public BCcAOCarCountry() {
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

}
