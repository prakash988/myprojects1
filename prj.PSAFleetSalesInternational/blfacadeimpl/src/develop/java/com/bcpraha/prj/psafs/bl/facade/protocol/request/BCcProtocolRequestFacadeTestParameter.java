package com.bcpraha.prj.psafs.bl.facade.protocol.request;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcProtocolRequestFacadeTestParameter}
 * </p>
 * <p>
 * Description: protocol request facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/20/2020 10:13 AM
 */
public class BCcProtocolRequestFacadeTestParameter extends BCcCommonTestParameter implements BCiProtocolRequestFacadeTestParameter {

	private final BCiProtocolRequestTestParameter protocolRequestTestParameter;
	private final BCiProtocolRequestAssignmentTestParameter protocolRequestAssignmentTestParameter;
	private final BCiProtocolRequestCarModelTestParameter protocolRequestCarModelTestParameter;
	private final BCiProtocolRequestCarModelOptionTestParameter protocolRequestCarModelOptionTestParameter;
	private final BCiProtocolRequestCarModelVersionTestParameter protocolRequestCarModelVersionTestParameter;

	/**
	 * @param aUserTestParameter user test parameter
	 * @param aProtocolRequestTestParameter protocol request test parameter
	 * @param aProtocolRequestAssignmentTestParameter protocol request assignment test parameter
	 * @param aProtocolRequestCarModelTestParameter protocol request car model test parameter
	 * @param aProtocolRequestCarModelOptionTestParameter protocol request car model option test parameter
	 * @param aProtocolRequestCarModelVersionTestParameter protocol request car model version test parameter
	 */
	public BCcProtocolRequestFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiProtocolRequestTestParameter aProtocolRequestTestParameter,
			BCiProtocolRequestAssignmentTestParameter aProtocolRequestAssignmentTestParameter,
			BCiProtocolRequestCarModelTestParameter aProtocolRequestCarModelTestParameter,
			BCiProtocolRequestCarModelOptionTestParameter aProtocolRequestCarModelOptionTestParameter,
			BCiProtocolRequestCarModelVersionTestParameter aProtocolRequestCarModelVersionTestParameter) {
		super(aUserTestParameter);
		protocolRequestTestParameter = aProtocolRequestTestParameter;
		protocolRequestAssignmentTestParameter = aProtocolRequestAssignmentTestParameter;
		protocolRequestCarModelTestParameter = aProtocolRequestCarModelTestParameter;
		protocolRequestCarModelOptionTestParameter = aProtocolRequestCarModelOptionTestParameter;
		protocolRequestCarModelVersionTestParameter = aProtocolRequestCarModelVersionTestParameter;
	}

	@Override
	public BCiProtocolRequestTestParameter getProtocolRequestTestParameter() {
		return protocolRequestTestParameter;
	}

	@Override
	public BCiProtocolRequestAssignmentTestParameter getProtocolRequestAssignmentTestParameter() {
		return protocolRequestAssignmentTestParameter;
	}

	@Override
	public BCiProtocolRequestCarModelTestParameter getProtocolRequestCarModelTestParameter() {
		return protocolRequestCarModelTestParameter;
	}

	@Override
	public BCiProtocolRequestCarModelOptionTestParameter getProtocolRequestCarModelOptionTestParameter() {
		return protocolRequestCarModelOptionTestParameter;
	}

	@Override
	public BCiProtocolRequestCarModelVersionTestParameter getProtocolRequestCarModelVersionTestParameter() {
		return protocolRequestCarModelVersionTestParameter;
	}
}
