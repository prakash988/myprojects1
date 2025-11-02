package com.bcpraha.prj.psafs.bl.facade.protocol.channel;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiSubSubChannelFacadeTestParameter}
 * </p>
 * <p>
 * Description: sub sub channel facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.04.2023 23:11
 */
public interface BCiSubSubChannelFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return sub sub channel test parameter
	 */
	BCiSubSubChannelTestParameter getSubSubChannelTestParameter();
}
