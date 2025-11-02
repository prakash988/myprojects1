package com.bcpraha.prj.psafs.bl.facade.protocol.condition;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionFacadeTestParameter}
 * </p>
 * <p>
 * Description: protocol facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/26/2020 9:37 AM
 */
public class BCcProtocolBaseConditionFacadeTestParameter extends BCcCommonTestParameter implements
		BCiProtocolBaseConditionFacadeTestParameter {

	private final BCiProtocolBaseConditionTestParameter protocolBaseConditionTestParameter;
	private final BCiProtocolBaseConditionCarModelTestParameter protocolBaseConditionCarModelTestParameter;
	private final BCiProtocolBaseConditionCarModelVersionTestParameter protocolBaseConditionCarModelVersionTestParameter;
	private final BCiProtocolBaseConditionOptionTestParameter protocolBaseConditionOptionTestParameter;

	/**
	 * Constructs {@link BCcProtocolBaseConditionFacadeTestParameter}
	 *  @param aUserTestParameter user test parameter
	 * @param aProtocolBaseConditionTestParameter protocol base condition test parameter
	 * @param aProtocolBaseConditionCarModelTestParameter protocol base condition car model test parameter
	 * @param aProtocolBaseConditionCarModelVersionTestParameter protocol base condition car model version test parameter
	 * @param aProtocolBaseConditionOptionTestParameter protocol base condition option version test parameter
	 */
	public BCcProtocolBaseConditionFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiProtocolBaseConditionTestParameter aProtocolBaseConditionTestParameter,
			BCiProtocolBaseConditionCarModelTestParameter aProtocolBaseConditionCarModelTestParameter,
			BCiProtocolBaseConditionCarModelVersionTestParameter aProtocolBaseConditionCarModelVersionTestParameter,
			BCiProtocolBaseConditionOptionTestParameter aProtocolBaseConditionOptionTestParameter) {
		super(aUserTestParameter);
		protocolBaseConditionTestParameter = aProtocolBaseConditionTestParameter;
		protocolBaseConditionCarModelTestParameter = aProtocolBaseConditionCarModelTestParameter;
		protocolBaseConditionCarModelVersionTestParameter = aProtocolBaseConditionCarModelVersionTestParameter;
		protocolBaseConditionOptionTestParameter = aProtocolBaseConditionOptionTestParameter;
	}

	@Override
	public BCiProtocolBaseConditionTestParameter getProtocolBaseConditionTestParameter() {
		return protocolBaseConditionTestParameter;
	}

	@Override
	public BCiProtocolBaseConditionCarModelTestParameter getProtocolBaseConditionCarModelTestParameter() {
		return protocolBaseConditionCarModelTestParameter;
	}

	@Override
	public BCiProtocolBaseConditionOptionTestParameter getProtocolBaseConditionOptionTestParameter() {
		return protocolBaseConditionOptionTestParameter;
	}

	@Override
	public BCiProtocolBaseConditionCarModelVersionTestParameter getProtocolBaseConditionCarModelVersionTestParameter() {
		return protocolBaseConditionCarModelVersionTestParameter;
	}
}
