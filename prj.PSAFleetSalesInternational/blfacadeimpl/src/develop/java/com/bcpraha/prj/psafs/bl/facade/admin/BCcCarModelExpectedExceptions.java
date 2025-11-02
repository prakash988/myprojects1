package com.bcpraha.prj.psafs.bl.facade.admin;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcCarModelExpectedExceptions}
 * </p>
 * <p>
 * Description: Car model expected exception
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.08.2018 15:11
 */
public class BCcCarModelExpectedExceptions extends BCcExpectedExceptions implements BCiCarModelExpectedExceptions {

	private final Class<?> expectedAffectedCarModelVersionCodesReportGenerationException;

	/**
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 * @param aExpectedAffectedCarModelVersionCodesReportGenerationException expected exception
	 */
	public BCcCarModelExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedAffectedCarModelVersionCodesReportGenerationException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedAffectedCarModelVersionCodesReportGenerationException = aExpectedAffectedCarModelVersionCodesReportGenerationException;
	}

	/**
	 * @param aExceptionClass expected exception
	 */
	public BCcCarModelExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);

		expectedAffectedCarModelVersionCodesReportGenerationException = aExceptionClass;
	}

	/**
	 * @return expected report generation exception
	 */
	@Override
	public Class<?> getExpectedAffectedCarModelVersionCodesReportGenerationException() {
		return expectedAffectedCarModelVersionCodesReportGenerationException;
	}
}
