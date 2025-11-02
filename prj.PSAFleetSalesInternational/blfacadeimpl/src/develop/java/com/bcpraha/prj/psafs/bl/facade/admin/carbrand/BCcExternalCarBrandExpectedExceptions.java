package com.bcpraha.prj.psafs.bl.facade.admin.carbrand;

/**
 * <p>
 * Title: {@link BCcExternalCarBrandExpectedExceptions}
 * </p>
 * <p>
 * Description: External Car Brand Expected Exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 26-10-2023 14:53
 */
public class BCcExternalCarBrandExpectedExceptions implements BCiExternalCarBrandExpectedExceptions {

	private final Class<?> expectedExternalCarBrandDataViewingException;
	private final Class<?> expectedExternalCarBrandDataModificationException;

	/**
	 * Constructs {@link BCcCarBrandExpectedExceptions}
	 *
	 * @param aExceptionClass expected exceptions class
	 */
	public BCcExternalCarBrandExpectedExceptions(Class<?> aExceptionClass) {
		expectedExternalCarBrandDataViewingException = aExceptionClass;
		expectedExternalCarBrandDataModificationException = aExceptionClass;
	}

	/**
	 * Constructs {@link BCcCarBrandExpectedExceptions}
	 *
	 * @param aExpectedExternalCarBrandDataViewingException expected exceptions class
	 * @param aExpectedExternalCarBrandDataModificationException expected exceptions class
	 */
	public BCcExternalCarBrandExpectedExceptions(
			Class<?> aExpectedExternalCarBrandDataViewingException,
			Class<?> aExpectedExternalCarBrandDataModificationException) {
		expectedExternalCarBrandDataViewingException = aExpectedExternalCarBrandDataViewingException;
		expectedExternalCarBrandDataModificationException = aExpectedExternalCarBrandDataModificationException;
	}

	@Override
	public Class<?> getExpectedExternalCarBrandDataViewingException() {
		return expectedExternalCarBrandDataViewingException;
	}

	public Class<?> getExpectedExternalCarBrandDataModificationException() {
		return expectedExternalCarBrandDataModificationException;
	}


}
