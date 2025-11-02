package com.bcpraha.prj.psafs.bl.core.protocol.condition.parser;

import org.apache.commons.lang3.StringUtils;

/**
 * <p>
 * Title: {@link BCcCarModelCodeKey}
 * </p>
 * <p>
 * Description: Car model code key
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.07.2018 14:02
 */
public class BCcCarModelCodeKey extends BCcCarModelKey implements BCiCarModelKey {

	/**
	 * Car model code key
	 *
	 * @param aCarModelCode car model code
	 * @param aCarModelName car model name
	 */
	public BCcCarModelCodeKey(String aCarModelCode, String aCarModelName) {
		super(aCarModelCode, aCarModelName);
	}

	@Override
	public String getKeyValue() {

		String carModelCode = getCarModelCode();
		if (StringUtils.isNotEmpty(carModelCode)) {
			return carModelCode;
		}

		// we need at least some info key - this should be used only in reports text etc.
		String carModelName = getCarModelName();
		return "UNKNOWN CODE (" + carModelName + ")";
	}
}
