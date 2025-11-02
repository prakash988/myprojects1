package com.bcpraha.prj.psafs.bl.core.protocol.condition.parser;

import java.util.Objects;

import com.bcpraha.common.util.BCsObjectUtils;

/**
 * <p>
 * Title: {@link BCcCarModelKey}
 * </p>
 * <p>
 * Description: Car model identifier
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.07.2018 8:37
 */
public abstract class BCcCarModelKey implements BCiCarModelKey {

	private final String carModelName;
	private final String carModelCode;

	/**
	 * Car model identifier
	 *
	 * @param aCarModelCode car model code
	 * @param aCarModelName car model name
	 */
	public BCcCarModelKey(String aCarModelCode, String aCarModelName) {
		carModelName = aCarModelName;
		carModelCode = aCarModelCode;
	}

	protected abstract String getKeyValue();

	@Override
	public String getCarModelName() {
		return carModelName;
	}

	@Override
	public String getCarModelCode() {
		return carModelCode;
	}

	@Override
	public boolean equals(Object aO) {
		if (this == aO) {
			return true;
		}
		if (aO == null || getClass() != aO.getClass()) {
			return false;
		}
		BCcCarModelKey that = (BCcCarModelKey) aO;
		return BCsObjectUtils.objectsEqual(that.getKeyValue(), this.getKeyValue());
	}

	@Override
	public int hashCode() {
		return Objects.hash(this.getKeyValue());
	}
}
