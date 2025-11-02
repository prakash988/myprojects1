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

	private final Class<?> expectedExternalSystemDataExportSchedulingException;
	private final Class<?> expectedExternalFadDataExportSchedulingException;
	private final Class<?> expectedExternalIfdbDataExportingException;
	private final Class<?> expectedExternalCronosDataImportingException;
	private final Class<?> expectedExternalIsisDataImportingException;
	private final Class<?> expectedExternalArcadDataUpdatingException;
	private final Class<?> expectedExternalArcadDataImportingException;
	private final Class<?> expectedExternalGeosDataImportingException;
	private final Class<?> expectedExternalFpcDataImportingException;
	private final Class<?> expectedExternalReclidDataExportingException;
	private final Class<?> expectedExternalFtDataExportingException;
	private final Class<?> expectedExternalFadDataExportingException;
	private final Class<?> expectedExternalFadDataImportingException;
	private final Class<?> expectedExternalC1stInitDataExportingException;

	/**
	 * @param aExpectedExternalSystemDataExportSchedulingException e
	 * @param aExpectedExternalFadDataExportSchedulingException e
	 * @param aExpectedExternalIfdbDataExportingException e
	 * @param aExpectedExternalCronosDataImportingException e
	 * @param aExpectedExternalIsisDataImportingException e
	 * @param aExpectedExternalArcadDataUpdatingException e
	 * @param aExpectedExternalArcadDataImportingException e
	 * @param aExpectedExternalGeosDataImportingException e
	 * @param aExpectedExternalFpcDataImportingException e
	 * @param aExpectedExternalReclidDataExportingException e
	 * @param aExpectedExternalFtDataExportingException e
	 * @param aExpectedExternalFadDataExportingException e
	 * @param aExpectedExternalFadDataImportingException e
	 * @param aExpectedExternalC1stInitDataExportingException e
	 */
	public BCcExternalSystemExpectedExceptions(
			Class<?> aExpectedExternalSystemDataExportSchedulingException,
			Class<?> aExpectedExternalFadDataExportSchedulingException,
			Class<?> aExpectedExternalIfdbDataExportingException,
			Class<?> aExpectedExternalCronosDataImportingException,
			Class<?> aExpectedExternalIsisDataImportingException,
			Class<?> aExpectedExternalArcadDataUpdatingException,
			Class<?> aExpectedExternalArcadDataImportingException,
			Class<?> aExpectedExternalGeosDataImportingException,
			Class<?> aExpectedExternalFpcDataImportingException,
			Class<?> aExpectedExternalReclidDataExportingException,
			Class<?> aExpectedExternalFtDataExportingException,
			Class<?> aExpectedExternalFadDataExportingException,
			Class<?> aExpectedExternalFadDataImportingException,
			Class<?> aExpectedExternalC1stInitDataExportingException) {
		expectedExternalSystemDataExportSchedulingException = aExpectedExternalSystemDataExportSchedulingException;
		expectedExternalFadDataExportSchedulingException = aExpectedExternalFadDataExportSchedulingException;
		expectedExternalIfdbDataExportingException = aExpectedExternalIfdbDataExportingException;
		expectedExternalCronosDataImportingException = aExpectedExternalCronosDataImportingException;
		expectedExternalIsisDataImportingException = aExpectedExternalIsisDataImportingException;
		expectedExternalArcadDataUpdatingException = aExpectedExternalArcadDataUpdatingException;
		expectedExternalArcadDataImportingException = aExpectedExternalArcadDataImportingException;
		expectedExternalGeosDataImportingException = aExpectedExternalGeosDataImportingException;
		expectedExternalFpcDataImportingException = aExpectedExternalFpcDataImportingException;
		expectedExternalReclidDataExportingException = aExpectedExternalReclidDataExportingException;
		expectedExternalFtDataExportingException = aExpectedExternalFtDataExportingException;
		expectedExternalFadDataExportingException = aExpectedExternalFadDataExportingException;
		expectedExternalFadDataImportingException = aExpectedExternalFadDataImportingException;
		expectedExternalC1stInitDataExportingException = aExpectedExternalC1stInitDataExportingException;
	}

	/**
	 * @param aExceptionClass e
	 */
	public BCcExternalSystemExpectedExceptions(Class<?> aExceptionClass) {
		expectedExternalSystemDataExportSchedulingException = aExceptionClass;
		expectedExternalFadDataExportSchedulingException = aExceptionClass;
		expectedExternalIfdbDataExportingException = aExceptionClass;
		expectedExternalCronosDataImportingException = aExceptionClass;
		expectedExternalIsisDataImportingException = aExceptionClass;
		expectedExternalArcadDataUpdatingException = aExceptionClass;
		expectedExternalArcadDataImportingException = aExceptionClass;
		expectedExternalGeosDataImportingException = aExceptionClass;
		expectedExternalFpcDataImportingException = aExceptionClass;
		expectedExternalReclidDataExportingException = aExceptionClass;
		expectedExternalFtDataExportingException = aExceptionClass;
		expectedExternalFadDataExportingException = aExceptionClass;
		expectedExternalFadDataImportingException = aExceptionClass;
		expectedExternalC1stInitDataExportingException = aExceptionClass;
	}

	@Override
	public Class<?> getExpectedExternalSystemDataExportSchedulingException() {
		return expectedExternalSystemDataExportSchedulingException;
	}

	@Override
	public Class<?> getExpectedExternalFadDataExportSchedulingException() {
		return expectedExternalFadDataExportSchedulingException;
	}

	@Override
	public Class<?> getExpectedExternalIfdbDataExportingException() {
		return expectedExternalIfdbDataExportingException;
	}

	@Override
	public Class<?> getExpectedExternalCronosDataImportingException() {
		return expectedExternalCronosDataImportingException;
	}

	@Override
	public Class<?> getExpectedExternalIsisDataImportingException() {
		return expectedExternalIsisDataImportingException;
	}

	@Override
	public Class<?> getExpectedExternalArcadDataUpdatingException() {
		return expectedExternalArcadDataUpdatingException;
	}

	@Override
	public Class<?> getExpectedExternalArcadDataImportingException() {
		return expectedExternalArcadDataImportingException;
	}

	@Override
	public Class<?> getExpectedExternalGeosDataImportingException() {
		return expectedExternalGeosDataImportingException;
	}

	@Override
	public Class<?> getExpectedExternalFpcDataImportingException() {
		return expectedExternalFpcDataImportingException;
	}

	@Override
	public Class<?> getExpectedExternalReclidDataExportingException() {
		return expectedExternalReclidDataExportingException;
	}

	@Override
	public Class<?> getExpectedExternalFtDataExportingException() {
		return expectedExternalFtDataExportingException;
	}

	@Override
	public Class<?> getExpectedExternalFadDataExportingException() {
		return expectedExternalFadDataExportingException;
	}

	@Override
	public Class<?> getExpectedExternalFadDataImportingException() {
		return expectedExternalFadDataImportingException;
	}

	@Override
	public Class<?> getExpectedExternalC1stInitDataExportingException() {
		return expectedExternalC1stInitDataExportingException;
	}
}
