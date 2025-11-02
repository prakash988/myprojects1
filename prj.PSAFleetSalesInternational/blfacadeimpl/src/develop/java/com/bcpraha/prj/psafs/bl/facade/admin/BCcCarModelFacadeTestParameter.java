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
	private final BCiCarModelVersionTestParameter carModelVersionTestParameter;
	private final BCiCarModelSetTestParameter carModelSetTestParameter;
	private final BCiCarModelHistoryTestParameter carModelHistoryTestParameter;
	private final BCiCapReferenceTestParameter capReferenceTestParameter;

	/**
	 * Constructs {@link BCcCarModelFacadeTestParameter}
	 *
	 * @param aUserTestParameter user parameter
	 * @param aCarModelTestParameter car model test parameter
	 * @param aCarModelVersionTestParameter car model version test parmeter
	 * @param aCarModelSetTestParameter car model set test parameter
	 * @param aCarModelHistoryTestParameter car model history test parameter
	 * @param aCapReferenceTestParameter CAP reference test parameter
	 */
	public BCcCarModelFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiCarModelTestParameter aCarModelTestParameter,
			BCiCarModelVersionTestParameter aCarModelVersionTestParameter,
			BCiCarModelSetTestParameter aCarModelSetTestParameter,
			BCiCarModelHistoryTestParameter aCarModelHistoryTestParameter,
			BCiCapReferenceTestParameter aCapReferenceTestParameter) {

		super(aUserTestParameter);
		carModelTestParameter = aCarModelTestParameter;
		carModelVersionTestParameter = aCarModelVersionTestParameter;
		carModelSetTestParameter = aCarModelSetTestParameter;
		carModelHistoryTestParameter = aCarModelHistoryTestParameter;
		capReferenceTestParameter = aCapReferenceTestParameter;
	}

	@Override
	public BCiCarModelTestParameter getCarModelTestParameter() {
		return carModelTestParameter;
	}

	@Override
	public BCiCarModelVersionTestParameter getCarModelVersionTestParameter() {
		return carModelVersionTestParameter;
	}

	@Override
	public BCiCarModelSetTestParameter getCarModelSetTestParameter() {
		return carModelSetTestParameter;
	}

	@Override
	public BCiCarModelHistoryTestParameter getCarModelHistoryTestParameter() {
		return carModelHistoryTestParameter;
	}

	@Override
	public BCiCapReferenceTestParameter getCapReferenceTestParameter() {
		return capReferenceTestParameter;
	}
}
