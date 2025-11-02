package com.bcpraha.prj.psafs.bl.facade.protocol.solicitation;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationFacadeTestParameter}
 * </p>
 * <p>
 * Description: Protocol solicitation facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.03.2023 14:34
 */
public class BCcProtocolSolicitationFacadeTestParameter extends BCcCommonTestParameter
		implements BCiProtocolSolicitationFacadeTestParameter {

	private final BCiProtocolSolicitationTestParameter protocolSolicitationTestParameter;

	/**
	 * Constructs {@link BCcCommonTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aProtocolSolicitationTestParameter test parameter
	 */
	public BCcProtocolSolicitationFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiProtocolSolicitationTestParameter aProtocolSolicitationTestParameter) {
		super(aUserTestParameter);
		protocolSolicitationTestParameter = aProtocolSolicitationTestParameter;
	}

	@Override
	public BCiProtocolSolicitationTestParameter getProtocolSolicitationTestParameter() {
		return protocolSolicitationTestParameter;
	}
}
