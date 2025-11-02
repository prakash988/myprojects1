package com.bcpraha.prj.sdbp.bl.core.common;

import com.bcpraha.prj.sdbp.bl.common.car.BCiCarBrandCondition;

/**
 * <p>
 * Title: {@link BCcGeneralCarBrandSecurityCondition}
 * </p>
 * <p>
 * Description: The general car brand security condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 28.03.2022 22:46
 */
public class BCcGeneralCarBrandSecurityCondition implements BCiGeneralCarBrandSecurityCondition {

	private final BCiCarBrandCondition carBrandCondition;

	/**
	 * Constructs {@link BCcGeneralCarBrandSecurityCondition}
	 *
	 * @param aCarBrandCondition the car brand condition
	 */
	public BCcGeneralCarBrandSecurityCondition(BCiCarBrandCondition aCarBrandCondition) {
		carBrandCondition = aCarBrandCondition;
	}

	@Override
	public BCiCarBrandCondition getCarBrandCondition() {
		return carBrandCondition;
	}
}
