package com.bcpraha.prj.psafs.bl.facade.protocol.type;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiProtocolTypeFacadeTestParameter}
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
public interface BCiProtocolTypeFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return protocol type test parameter
	 */
	BCiProtocolTypeTestParameter getProtocolTypeTestParameter();
}
