package com.bcpraha.prj.psafs.bl.facade.system;

/**
 * <p>
 * Title: {@link BCcSystemExpectedExceptions}
 * </p>
 * <p>
 * Description: System expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Tomas Zvara
 * @version $Rev$
 * @date 25.5.2018 15:52
 */
public class BCcSystemExpectedExceptions implements BCiSystemExpectedExceptions {

	private final Class<?> expectedCleanDatabaseException;
	private final Class<?> expectedTaskUpdateException;

	/**
	 * Constructs {@link BCcSystemExpectedExceptions}
	 *
	 * @param aExpectedCleanDatabaseException expected exception
	 * @param aExpectedTaskUpdateException expected exception
	 */
	public BCcSystemExpectedExceptions(
			Class<?> aExpectedCleanDatabaseException,
			Class<?> aExpectedTaskUpdateException) {
		expectedCleanDatabaseException = aExpectedCleanDatabaseException;
		expectedTaskUpdateException = aExpectedTaskUpdateException;
	}

	@Override
	public Class<?> getExpectedCleanDatabaseException() {
		return expectedCleanDatabaseException;
	}

	@Override
	public Class<?> getExpectedTaskUpdateException() {
		return expectedTaskUpdateException;
	}
}
