package com.bcpraha.prj.psafs.bl.facade.protocol.condition;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionOptionExpectedExceptions}
 * </p>
 * <p>
 * Description: protocolBaseConditionOptionExpectedExceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 05.09.2022 10:52
 */
public class BCcProtocolBaseConditionOptionExpectedExceptions extends BCcExpectedExceptions
		implements BCiProtocolBaseConditionOptionExpectedExceptions {

	/**
	 * Constructs {@link BCcProtocolBaseConditionOptionExpectedExceptions}
	 *
	 * @param aExceptionClass exception class
	 */
	public BCcProtocolBaseConditionOptionExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
	}

	/**
	 * Constructs {@link BCcProtocolBaseConditionOptionExpectedExceptions}
	 *
	 * @param aBrowseViewExceptionClass exception class
	 * @param aBrowseExportExceptionClass exception class
	 * @param aViewDetailExceptionClass exception class
	 * @param aCreationExceptionClass exception class
	 * @param aModificationExceptionClass exception class
	 * @param aDeletionExceptionClass exception class
	 */
	public BCcProtocolBaseConditionOptionExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
	}
}