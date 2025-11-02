package com.bcpraha.prj.psafs.bl.facade.protocol.solicitation.analysis;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationAnalysisExpectedExceptions}
 * </p>
 * <p>
 * Description: Protocol solicitation analysis expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 14.11.2023 11:29
 */
public class BCcProtocolSolicitationAnalysisExpectedExceptions extends BCcExpectedExceptions
		implements BCiProtocolSolicitationAnalysisExpectedExceptions {

	private final Class<?> expectedProtocolSolicitationAnalysisTreeDataViewingException;

	/**
	 * @param aExceptionClass e
	 */
	public BCcProtocolSolicitationAnalysisExpectedExceptions(
			Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedProtocolSolicitationAnalysisTreeDataViewingException = aExceptionClass;
	}

	/**
	 * @param aBrowseViewExceptionClass e
	 * @param aBrowseExportExceptionClass e
	 * @param aViewDetailExceptionClass e
	 * @param aCreationExceptionClass e
	 * @param aModificationExceptionClass e
	 * @param aDeletionExceptionClass e
	 * @param aExpectedProtocolSolicitationAnalysisTreeDataViewingException e
	 */
	public BCcProtocolSolicitationAnalysisExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedProtocolSolicitationAnalysisTreeDataViewingException) {
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
		expectedProtocolSolicitationAnalysisTreeDataViewingException = aExpectedProtocolSolicitationAnalysisTreeDataViewingException;
	}

	/**
	 * @return the expectedProtocolSolicitationAnalysisTreeDataViewingException
	 */
	@Override
	public Class<?> getExpectedProtocolSolicitationAnalysisTreeDataViewingException() {
		return expectedProtocolSolicitationAnalysisTreeDataViewingException;
	}
}
