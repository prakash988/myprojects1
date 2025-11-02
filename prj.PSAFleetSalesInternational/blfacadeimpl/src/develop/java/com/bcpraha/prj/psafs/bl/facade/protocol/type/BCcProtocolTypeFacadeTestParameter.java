package com.bcpraha.prj.psafs.bl.facade.protocol.type;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcProtocolTypeFacadeTestParameter}
 * </p>
 * <p>
 * Description: protocol type facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/18/2020 3:39 PM
 */
public class BCcProtocolTypeFacadeTestParameter extends BCcCommonTestParameter implements BCiProtocolTypeFacadeTestParameter {

	private final BCiProtocolTypeTestParameter protocolTypeTestParameter;

	/**
	 * Constructs {@link BCcProtocolTypeFacadeTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aProtocolTypeTestParameter protocol type test parameter
	 */
	public BCcProtocolTypeFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiProtocolTypeTestParameter aProtocolTypeTestParameter) {
		super(aUserTestParameter);
		protocolTypeTestParameter = aProtocolTypeTestParameter;
	}

	@Override
	public BCiProtocolTypeTestParameter getProtocolTypeTestParameter() {
		return protocolTypeTestParameter;
	}
}
