package com.bcpraha.prj.sdbp.dal.common.common;

import com.bcpraha.prj.sdbp.bl.common.common.BCnTrafficLight;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcTrafficLightEnumUserType}
 * </p>
 * <p>
 * Description: User type for the traffic light enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 17 $
 * @date 04.04.2023 16:09:39
 */
public class BCcTrafficLightEnumUserType extends BCcCommonEnumUserType<BCnTrafficLight> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.common.BCcTrafficLightEnumUserType";

	/**
	 * Constructs {@link BCcTrafficLightEnumUserType}
	 */
	public BCcTrafficLightEnumUserType() {
		super(BCnTrafficLight.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
