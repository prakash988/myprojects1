package com.bcpraha.prj.psafs.bl.facade.extsys;

/**
 * <p>
 * Title: {@link BCcExternalSystemExpectedExceptions}
 * </p>
 * <p>
 * Description: External Sustem Epected Exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 21.10.2019 10:26
 */
public class BCcExternalSystemExpectedExceptions implements BCiExternalSystemExpectedExceptions {

	private final Class<?> expectedExternalPsaSsoDataImportingException;
	private final Class<?> expectedExternalPsaBankDataImportingException;
	private final Class<?> expectedExternalProfleetsDataExportingException;
	private final Class<?> expectedExternalEssorDataImportingException;
	private final Class<?> expectedExternalDialogDataImportingException;
	private final Class<?> expectedExternalArcadDataImportingException;
	private final Class<?> expectedExternalAODataImportingException;
	private final Class<?> expectedExternalImportDataReceptionCheckingException;

	/**
	 * @param aExpectedExternalPsaSsoDataImportingException e
	 * @param aExpectedExternalPsaBankDataImportingException e
	 * @param aExpectedExternalProfleetsDataExportingException e
	 * @param aExpectedExternalEssorDataImportingException e
	 * @param aExpectedExternalDialogDataImportingException e
	 * @param aExpectedExternalArcadDataImportingException e
	 * @param aExpectedExternalAODataImportingException e
	 * @param aExpectedExternalImportDataReceptionCheckingException e
	 */
	public BCcExternalSystemExpectedExceptions(
			Class<?> aExpectedExternalPsaSsoDataImportingException,
			Class<?> aExpectedExternalPsaBankDataImportingException,
			Class<?> aExpectedExternalProfleetsDataExportingException,
			Class<?> aExpectedExternalEssorDataImportingException,
			Class<?> aExpectedExternalDialogDataImportingException,
			Class<?> aExpectedExternalArcadDataImportingException,
			Class<?> aExpectedExternalAODataImportingException,
			Class<?> aExpectedExternalImportDataReceptionCheckingException) {
		expectedExternalPsaSsoDataImportingException = aExpectedExternalPsaSsoDataImportingException;
		expectedExternalPsaBankDataImportingException = aExpectedExternalPsaBankDataImportingException;
		expectedExternalProfleetsDataExportingException = aExpectedExternalProfleetsDataExportingException;
		expectedExternalEssorDataImportingException = aExpectedExternalEssorDataImportingException;
		expectedExternalDialogDataImportingException = aExpectedExternalDialogDataImportingException;
		expectedExternalArcadDataImportingException = aExpectedExternalArcadDataImportingException;
		expectedExternalAODataImportingException = aExpectedExternalAODataImportingException;
		expectedExternalImportDataReceptionCheckingException = aExpectedExternalImportDataReceptionCheckingException;
	}

	/**
	 * @param aExceptionClass e
	 */
	public BCcExternalSystemExpectedExceptions(Class<?> aExceptionClass) {
		expectedExternalPsaSsoDataImportingException = aExceptionClass;
		expectedExternalPsaBankDataImportingException = aExceptionClass;
		expectedExternalProfleetsDataExportingException = aExceptionClass;
		expectedExternalEssorDataImportingException = aExceptionClass;
		expectedExternalDialogDataImportingException = aExceptionClass;
		expectedExternalArcadDataImportingException = aExceptionClass;
		expectedExternalAODataImportingException = aExceptionClass;
		expectedExternalImportDataReceptionCheckingException = aExceptionClass;
	}

	@Override
	public Class<?> getExpectedExternalPsaSsoDataImportingException() {
		return expectedExternalPsaSsoDataImportingException;
	}

	@Override
	public Class<?> getExpectedExternalPsaBankDataImportingException() {
		return expectedExternalPsaBankDataImportingException;
	}

	@Override
	public Class<?> getExpectedExternalProfleetsDataExportingException() {
		return expectedExternalProfleetsDataExportingException;
	}

	@Override
	public Class<?> getExpectedExternalEssorDataImportingException() {
		return expectedExternalEssorDataImportingException;
	}

	@Override
	public Class<?> getExpectedExternalDialogDataImportingException() {
		return expectedExternalDialogDataImportingException;
	}

	@Override
	public Class<?> getExpectedExternalArcadDataImportingException() {
		return expectedExternalArcadDataImportingException;
	}

	@Override
	public Class<?> getExpectedExternalAODataImportingException() {
		return expectedExternalAODataImportingException;
	}

	@Override
	public Class<?> getExpectedExternalImportDataReceptionCheckingException() {
		return expectedExternalImportDataReceptionCheckingException;
	}
}
