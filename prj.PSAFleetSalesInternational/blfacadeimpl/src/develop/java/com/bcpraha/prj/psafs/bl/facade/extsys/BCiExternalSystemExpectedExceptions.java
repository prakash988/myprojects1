package com.bcpraha.prj.psafs.bl.facade.extsys;

/**
 * <p>
 * Title: {@link BCiExternalSystemExpectedExceptions}
 * </p>
 * <p>
 * Description: External System Excepted Exceptions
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
public interface BCiExternalSystemExpectedExceptions {

	/**
	 * @return Expected External system data export scheduling Exception
	 */
	Class<?> getExpectedExternalSystemDataExportSchedulingException();

	/**
	 * @return exception
	 */
	Class<?> getExpectedExternalFadDataExportSchedulingException();

	/**
	 * @return Expected External Profleets Data Exporting Exception
	 */
	Class<?> getExpectedExternalIfdbDataExportingException();

	/**
	 * @return Expected External Dialog Data Importing Exception
	 */
	Class<?> getExpectedExternalCronosDataImportingException();

	/**
	 * @return Expected External Isis Data Importing Exception
	 */
	Class<?> getExpectedExternalIsisDataImportingException();

	/**
	 * @return Expected External Arcad Data Updating Exception
	 */
	Class<?> getExpectedExternalArcadDataUpdatingException();

	/**
	 * @return Expected External Arcad Data Importing Exception
	 */
	Class<?> getExpectedExternalArcadDataImportingException();

	/**
	 * @return Expected External AO Data Importing Exception
	 */
	Class<?> getExpectedExternalGeosDataImportingException();

	/**
	 * @return Expected External FPC Data Importing Exception
	 */
	Class<?> getExpectedExternalFpcDataImportingException();

	/**
	 * @return Expected External Profleets Data Exporting Exception
	 */
	Class<?> getExpectedExternalReclidDataExportingException();

	/**
	 * Gets expected external ft data exporting exception
	 *
	 * @return expected external ft data exporting exception
	 */
	Class<?> getExpectedExternalFtDataExportingException();

	/**
	 * Gets expected external FAD data exporting exception
	 *
	 * @return expected external FAD data exporting exception
	 */
	Class<?> getExpectedExternalFadDataExportingException();

	/**
	 * Gets expected external FAD data importing exception
	 *
	 * @return expected external FAD data importing exception
	 */
	Class<?> getExpectedExternalFadDataImportingException();

	/**
	 * @return expected exception
	 */
	Class<?> getExpectedExternalC1stInitDataExportingException();
}
