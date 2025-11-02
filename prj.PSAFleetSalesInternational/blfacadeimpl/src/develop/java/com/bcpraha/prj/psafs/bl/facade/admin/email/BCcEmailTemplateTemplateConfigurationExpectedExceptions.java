package com.bcpraha.prj.psafs.bl.facade.admin.email;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcEmailTemplateTemplateConfigurationExpectedExceptions}
 * </p>
 * <p>
 * Description: Email Template Configuration Expected Exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.09.2022 10:13
 */
public class BCcEmailTemplateTemplateConfigurationExpectedExceptions extends BCcExpectedExceptions implements
		BCiEmailTemplateConfigurationExpectedExceptions {

	/**
	 * Constructs {@link BCcEmailTemplateTemplateConfigurationExpectedExceptions}.
	 *
	 * @param aExceptionClass exception class
	 */
	public BCcEmailTemplateTemplateConfigurationExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
	}

	/**
	 * Constructs {@link BCcEmailTemplateTemplateConfigurationExpectedExceptions}.
	 *
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 */
	public BCcEmailTemplateTemplateConfigurationExpectedExceptions(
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
