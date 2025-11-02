package com.bcpraha.prj.psafs.bl.facade.admin.carsegment;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcCarSegmentFacadeTestParameter}
 * </p>
 * <p>
 * Description: Car segment facade test parameter implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 03/02/2021 11:22
 */
public class BCcCarSegmentFacadeTestParameter extends BCcCommonTestParameter implements BCiCarSegmentFacadeTestParameter {

	private final BCiCarSegmentConfigurationTestParameter carSegmentConfigurationTestParameter;
	private final BCiCarSegmentTestParameter carSegmentTestParameter;

	/**
	 * Constructs {@link BCcCarSegmentFacadeTestParameter}.
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aCarSegmentConfigurationTestParameter car segment configuration test parameter
	 * @param aCarSegmentTestParameter car segment test parameter
	 */
	public BCcCarSegmentFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiCarSegmentConfigurationTestParameter aCarSegmentConfigurationTestParameter,
			BCiCarSegmentTestParameter aCarSegmentTestParameter) {

		super(aUserTestParameter);
		carSegmentConfigurationTestParameter = aCarSegmentConfigurationTestParameter;
		carSegmentTestParameter = aCarSegmentTestParameter;
	}

	@Override
	public BCiCarSegmentConfigurationTestParameter getCarSegmentConfigurationTestParameter() {
		return carSegmentConfigurationTestParameter;
	}

	@Override
	public BCiCarSegmentTestParameter getCarSegmentTestParameter() {
		return carSegmentTestParameter;
	}
}
