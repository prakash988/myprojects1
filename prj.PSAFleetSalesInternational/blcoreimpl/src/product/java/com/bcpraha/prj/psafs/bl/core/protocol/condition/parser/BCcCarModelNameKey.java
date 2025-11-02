package com.bcpraha.prj.psafs.bl.core.protocol.condition.parser;

/**
 * <p>
 * Title: {@link BCcCarModelNameKey}
 * </p>
 * <p>
 * Description: Car model name key
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.07.2018 11:59
 */
public class BCcCarModelNameKey extends BCcCarModelKey implements BCiCarModelKey {

	/**
	 * Car model identifier
	 *
	 * @param aCarModelCode car model code
	 * @param aCarModelName car model name
	 */
	public BCcCarModelNameKey(String aCarModelCode, String aCarModelName) {
		super(aCarModelCode, aCarModelName);
	}

	@Override
	public String getKeyValue() {
		return getCarModelName();
	}
}
