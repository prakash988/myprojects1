package com.bcpraha.prj.sdsc.bl.facade.admin;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiMailingListExpectedExceptions}
 * </p>
 * <p>
 * Description: Mailing list expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author dagmar.kalabova
 * @date 15.03.2024 10:11
 */
public interface BCiMailingListExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return exception
	 */
	Class<?>  getExpectedModifyCommunityNotificationMailingListViewConfigurationException();
}
