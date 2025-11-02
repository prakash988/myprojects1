package com.bcpraha.prj.psafs.bl.facade.car;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcCarFacadeTestParameter}
 * </p>
 * <p>
 * Description: Car test parameter implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author martin.stepan
 * @date 17.9.2013 8:52:37
 * @version $Rev$
 */
public class BCcCarFacadeTestParameter extends BCcCommonTestParameter implements BCiCarFacadeTestParameter {

	private final BCiCarTestParameter carTestParameter;
	private final BCiCarBonusApplicationTestParameter carBonusApplicationTestParameter;

	/**
	 * Constructs {@link BCcCarFacadeTestParameter}
	 * 
	 * @param aUser user test parameter
	 * @param aCarTestParameter car test parameter
	 * @param aCarBonusApplicationTestParameter car bonus application test parameter
	 */
	public BCcCarFacadeTestParameter(
			BCiUserTestParameter aUser,
			BCiCarTestParameter aCarTestParameter,
			BCiCarBonusApplicationTestParameter aCarBonusApplicationTestParameter) {

		super(aUser);
		this.carTestParameter = aCarTestParameter;
		this.carBonusApplicationTestParameter = aCarBonusApplicationTestParameter;
	}

	@Override
	public BCiCarTestParameter getCarTestParameter() {
		return this.carTestParameter;
	}

	@Override
	public BCiCarBonusApplicationTestParameter getCarBonusApplicationTestParameter() {
		return this.carBonusApplicationTestParameter;
	}

}
