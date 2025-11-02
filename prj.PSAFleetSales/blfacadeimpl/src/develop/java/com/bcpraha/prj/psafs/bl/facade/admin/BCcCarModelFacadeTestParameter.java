package com.bcpraha.prj.psafs.bl.facade.admin;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcCarModelFacadeTestParameter}
 * </p>
 * <p>
 * Description: Car model facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Tomas Zvara
 * @version $Rev$
 * @date 31.5.2018 12:54
 */
public class BCcCarModelFacadeTestParameter extends BCcCommonTestParameter implements BCiCarModelFacadeTestParameter {

	private final BCiCarModelTestParameter carModelTestParameter;
	private final BCiCarModelSetTestParameter carModelSetTestParameter;

	/**
	 * Constructs {@link BCcCarModelFacadeTestParameter}
	 *
	 * @param aUserTestParameter user parameter
	 * @param aCarModelTestParameter admin user test parameter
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
