package com.bcpraha.prj.sdsc.bl.facade.admin;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcMailingListExpectedExceptions}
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
 * @date 18.03.2024 15:15
 */
public class BCcMailingListExpectedExceptions extends BCcExpectedExceptions implements BCiMailingListExpectedExceptions {

	private final Class<?> expectedModifyCommunityNotificationMailingListViewConfigurationException;

	/**
	 * @param aExceptionClass exception class
	 */
	public BCcMailingListExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedModifyCommunityNotificationMailingListViewConfigurationException = aExceptionClass;
	}

	@Override
	public Class<?> getExpectedModifyCommunityNotificationMailingListViewConfigurationException() {
		return expectedModifyCommunityNotificationMailingListViewConfigurationException;
	}
}
