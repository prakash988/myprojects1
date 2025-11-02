package com.bcpraha.prj.psafs.bl.facade.protocol.authorization;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcProtocolAuthorizationFacadeTestParameter}
 * </p>
 * <p>
 * Description: Protocol authorization facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/11/2021 10:09 AM
 */
public class BCcProtocolAuthorizationFacadeTestParameter extends BCcCommonTestParameter
		implements BCiProtocolAuthorizationFacadeTestParameter {

	private final BCiProtocolAuthorizationTestParameter protocolAuthorizationTestParameter;

	/**
	 * Constructs {@link BCcProtocolAuthorizationFacadeTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aProtocolAuthorizationTestParameter protocol authorization test parameter
	 */
	public BCcProtocolAuthorizationFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiProtocolAuthorizationTestParameter aProtocolAuthorizationTestParameter) {
		super(aUserTestParameter);
		protocolAuthorizationTestParameter = aProtocolAuthorizationTestParameter;
	}

	@Override
	public BCiProtocolAuthorizationTestParameter getProtocolAuthorizationTestParameter() {
		return protocolAuthorizationTestParameter;
	}
}
