package com.bcpraha.prj.psafs.bl.facade.protocol.authorization;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiProtocolAuthorizationFacadeTestParameter}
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
 * @date 10/11/2021 10:04 AM
 */
public interface BCiProtocolAuthorizationFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return protocol authorization test parameter
	 */
	BCiProtocolAuthorizationTestParameter getProtocolAuthorizationTestParameter();
}
