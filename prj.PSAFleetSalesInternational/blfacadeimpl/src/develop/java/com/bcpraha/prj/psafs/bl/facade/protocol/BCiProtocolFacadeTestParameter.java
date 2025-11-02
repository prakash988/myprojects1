package com.bcpraha.prj.psafs.bl.facade.protocol;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiProtocolFacadeTestParameter}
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
 * @date 8/26/2020 9:15 AM
 */
public interface BCiProtocolFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return protocol test parameter
	 */
	BCiProtocolTestParameter getProtocolTestParameter();

	/**
	 * @return protocol history test parameter
	 */
	BCiProtocolHistoryTestParameter getProtocolHistoryTestParameter();
}
