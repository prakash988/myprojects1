package com.bcpraha.prj.sdbp.bl.core.car;

import java.util.Set;

import com.bcpraha.prj.sdbp.bl.common.car.BCiCarBrandCondition;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;

/**
 * <p>
 * Title: {@link BCcCarBrandCondition}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 28.03.2022 22:42
 */
public class BCcCarBrandCondition implements BCiCarBrandCondition {

	private final Set<BCnCarBrand> carBrandSet;

	/**
	 * Constructs {@link BCcCarBrandCondition}
	 *
	 * @param aCarBrandSet the car brand set
	 */
	public BCcCarBrandCondition(Set<BCnCarBrand> aCarBrandSet) {
		carBrandSet = aCarBrandSet;
	}

	@Override
	public Set<BCnCarBrand> getCarBrandSet() {
		return carBrandSet;
	}
}
