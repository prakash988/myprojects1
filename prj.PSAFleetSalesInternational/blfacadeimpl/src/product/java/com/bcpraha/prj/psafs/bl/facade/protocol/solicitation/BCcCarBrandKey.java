package com.bcpraha.prj.psafs.bl.facade.protocol.solicitation;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;

import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBrandEO;

/**
 * <p>
 * Title: {@link BCcCarBrandKey}
 * </p>
 * <p>
 * Description: Car brand key
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.09.2023 16:03
 */
public class BCcCarBrandKey {

	private final BCcCarBrandEO carBrand;
	private final String carBrandName;
	private final boolean isOtherCarBrand;

	/**
	 * @param aCarBrandEO car brand name
	 * @param aCarBrandName car brand name
	 * @param aIsOtherCarBrand is other car brand
	 */
	public BCcCarBrandKey(BCcCarBrandEO aCarBrandEO, String aCarBrandName, boolean aIsOtherCarBrand) {
		if (aCarBrandEO != null) {
			carBrand = aCarBrandEO;
			carBrandName = null;
			isOtherCarBrand = false;
		}
		else {
			carBrand = null;
			carBrandName = aCarBrandName;
			isOtherCarBrand = aIsOtherCarBrand;
		}

	}

	/**
	 * @param aCarBrandEO car brand
	 */
	public BCcCarBrandKey(BCcCarBrandEO aCarBrandEO) {
		if (aCarBrandEO == null) {
			throw new IllegalArgumentException("Car brand is null");
		}
		carBrand = aCarBrandEO;
		carBrandName = null;
		isOtherCarBrand = false;
	}

	/**
	 * @return car brand
	 */
	public BCcCarBrandEO getCarBrand() {
		return carBrand;
	}

	/**
	 * @return car brand name
	 */
	public String getCarBrandName() {
		return carBrandName;
	}

	/**
	 * @return is other car brand
	 */
	public boolean isOtherCarBrand() {
		return isOtherCarBrand;
	}

	@Override
	public boolean equals(Object aO) {
		if (this == aO) {
			return true;
		}

		if (aO == null || getClass() != aO.getClass()) {
			return false;
		}

		BCcCarBrandKey that = (BCcCarBrandKey) aO;

		return new EqualsBuilder().append(isOtherCarBrand, that.isOtherCarBrand).append(
				carBrand,
				that.carBrand).append(carBrandName, that.carBrandName).isEquals();
	}

	@Override
	public int hashCode() {
		return new HashCodeBuilder(17, 37).append(carBrand).append(carBrandName).append(isOtherCarBrand).toHashCode();
	}
}
