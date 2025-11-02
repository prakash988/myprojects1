package com.bcpraha.prj.sdbp.bl.facade.admin.carmodel;

import com.bcpraha.prj.sdbp.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcCarModelFacadeTestParameter}
 * </p>
 * <p>
 * Description: Car model facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 7/13/2023 10:22 AM
 */
public class BCcCarModelFacadeTestParameter extends BCcCommonTestParameter implements BCiCarModelFacadeTestParameter {

	private final BCiCarModelTestParameter carModelTestParameter;

	private final BCiCarModelSetTestParameter carModelSetTestParameter;

	/**
	 * Constructs {@link BCcCarModelFacadeTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aCarModelTestParameter car model test parameter
	 * @param aCarModelSetTestParameter car model set test parameter
	 */
	public BCcCarModelFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiCarModelTestParameter aCarModelTestParameter,
			BCiCarModelSetTestParameter aCarModelSetTestParameter) {
		super(aUserTestParameter);
		carModelTestParameter = aCarModelTestParameter;
		carModelSetTestParameter = aCarModelSetTestParameter;
	}

	@Override
	public BCiCarModelTestParameter getCarModelTestParameter() {
		return carModelTestParameter;
	}

	@Override
	public BCiCarModelSetTestParameter getCarModelSetTestParameter() {
		return carModelSetTestParameter;
	}

}
