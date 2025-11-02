package com.bcpraha.prj.psafs.bl.facade.protocol;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcProtocolFacadeTestParameter}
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
public class BCcProtocolFacadeTestParameter extends BCcCommonTestParameter implements BCiProtocolFacadeTestParameter {

	private final BCiProtocolTestParameter protocolTestParameter;
	private final BCiProtocolHistoryTestParameter protocolHistoryTestParameter;

	/**
	 * Constructs {@link BCcProtocolFacadeTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aProtocolTestParameter protocol test parameter
	 * @param aProtocolHistoryTestParameter protocol history test parameter
	 */
	public BCcProtocolFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiProtocolTestParameter aProtocolTestParameter,
			BCiProtocolHistoryTestParameter aProtocolHistoryTestParameter) {
		super(aUserTestParameter);
		protocolTestParameter = aProtocolTestParameter;
		protocolHistoryTestParameter = aProtocolHistoryTestParameter;
	}

	@Override
	public BCiProtocolTestParameter getProtocolTestParameter() {
		return protocolTestParameter;
	}

	@Override
	public BCiProtocolHistoryTestParameter getProtocolHistoryTestParameter() {
		return protocolHistoryTestParameter;
	}
}
