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
	 * @return Expected External Psa Sso Data Importing Exception
	 */
	Class<?> getExpectedExternalPsaSsoDataImportingException();

	/**
	 * @return Expected External Psa Bank Data Importing Exception
	 */
	Class<?> getExpectedExternalPsaBankDataImportingException();

	/**
	 * @return Expected External Profleets Data Exporting Exception
	 */
	Class<?> getExpectedExternalProfleetsDataExportingException();

	/**
	 * @return Expected External Essor Data Importing Exception
	 */
	Class<?> getExpectedExternalEssorDataImportingException();

	/**
	 * @return Expected External Dialog Data Importing Exception
	 */
	Class<?> getExpectedExternalDialogDataImportingException();

	/**
	 * @return Expected External Arcad Data Importing Exception
	 */
	Class<?> getExpectedExternalArcadDataImportingException();

	/**
	 * @return Expected External AO Data Importing Exception
	 */
	Class<?> getExpectedExternalAODataImportingException();

	/**
	 * @return expected external import data reception checking exception
	 */
	Class<?> getExpectedExternalImportDataReceptionCheckingException();
}
