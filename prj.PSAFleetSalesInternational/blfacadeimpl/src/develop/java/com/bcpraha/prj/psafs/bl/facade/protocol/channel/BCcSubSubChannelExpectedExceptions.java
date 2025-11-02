package com.bcpraha.prj.psafs.bl.facade.protocol.channel;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcSubSubChannelExpectedExceptions}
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
 * @date 20.04.2023 23:14
 */
public class BCcSubSubChannelExpectedExceptions extends BCcExpectedExceptions implements BCiSubSubChannelExpectedExceptions {

	private final Class<?> expectedSubSubChannelTerminatingException;

	/**
	 * Constructs {@link BCcSubSubChannelExpectedExceptions}
	 *
	 * @param aExceptionClass exception class
	 */
	public BCcSubSubChannelExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedSubSubChannelTerminatingException = aExceptionClass;
	}

	/**
	 * @param aBrowseViewExceptionClass exception class
	 * @param aBrowseExportExceptionClass exception class
	 * @param aViewDetailExceptionClass exception class
	 * @param aCreationExceptionClass exception class
	 * @param aModificationExceptionClass exception class
	 * @param aDeletionExceptionClass exception class
	 * @param aExpectedSubSubChannelTerminatingException ...
	 */
	public BCcSubSubChannelExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedSubSubChannelTerminatingException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedSubSubChannelTerminatingException = aExpectedSubSubChannelTerminatingException;
	}

	@Override
	public Class<?> getExpectedSubSubChannelTerminatingException() {
		return expectedSubSubChannelTerminatingException;
	}
}
