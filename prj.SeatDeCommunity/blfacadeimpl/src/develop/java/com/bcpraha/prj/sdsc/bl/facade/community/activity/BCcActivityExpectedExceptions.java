package com.bcpraha.prj.sdsc.bl.facade.community.activity;

/**
 * <p>
 * Title: {@link BCcActivityExpectedExceptions}
 * </p>
 * <p>
 * Description: Activity expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 7. 12. 2016 8:54:32
 * @version $Rev$
 */
public class BCcActivityExpectedExceptions implements BCiActivityExpectedExceptions {

	private final Class<?> expectedActivityListViewException;

//	/**
//	 * Constructs {@link BCcActivityExpectedExceptions}
//	 * 
//	 * @param aExpectedMemberListViewException member list view exception
//	 */
//	public BCcActivityExpectedExceptions(
//			Class<?> aExpectedMemberActivityListViewException) {
//
//		expectedActivityListViewException = aExpectedMemberActivityListViewException;
//	}

	/**
	 * Constructs {@link BCcActivityExpectedExceptions}
	 * 
	 * @param aExceptionClass exception class
	 */
	public BCcActivityExpectedExceptions(Class<?> aExceptionClass) {

		expectedActivityListViewException = aExceptionClass;
	}

	@Override
	public Class<?> getExpectedActivityListViewException() {
		return expectedActivityListViewException;
	}

}
