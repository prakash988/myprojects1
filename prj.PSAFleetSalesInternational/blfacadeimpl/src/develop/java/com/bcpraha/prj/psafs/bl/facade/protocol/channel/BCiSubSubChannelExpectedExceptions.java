package com.bcpraha.prj.psafs.bl.facade.protocol.channel;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiSubSubChannelExpectedExceptions}
 * </p>
 * <p>
 * Description: sub sub channel expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.04.2023 23:13
 */
public interface BCiSubSubChannelExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected sub sub channel terminating exception
	 */
	Class<?> getExpectedSubSubChannelTerminatingException();
}
