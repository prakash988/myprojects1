package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.analysis;

/**
 * <p>
 * Title: {@link BCcPromoteActionAnalysisExpectedExceptions}
 * </p>
 * <p>
 * Description: promote action analysis expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 31.3.2023
 */
public class BCcPromoteActionAnalysisExpectedExceptions implements BCiPromoteActionAnalysisExpectedExceptions {

	private final Class<?> expectedGetPromoteActionAnalysisReportException;
	private final Class<?> promoteActionAnalysisDataException;

	/**
	 * Constructs BCcPromoteActionAnalysisExpectedExceptions
	 *
	 * @param aExpectedGetPromoteActionAnalysisReportException e
	 * @param aPromoteActionAnalysisDataException e
	 */
	public BCcPromoteActionAnalysisExpectedExceptions(Class<?> aExpectedGetPromoteActionAnalysisReportException, Class<?> aPromoteActionAnalysisDataException) {
		expectedGetPromoteActionAnalysisReportException = aExpectedGetPromoteActionAnalysisReportException;
		promoteActionAnalysisDataException = aPromoteActionAnalysisDataException;
	}

	@Override
	public Class<?> getExpectedGetPromoteActionAnalysisReportException() {
		return expectedGetPromoteActionAnalysisReportException;
	}

	@Override
	public Class<?> getPromoteActionAnalysisDataException() {
		return promoteActionAnalysisDataException;
	}

}
