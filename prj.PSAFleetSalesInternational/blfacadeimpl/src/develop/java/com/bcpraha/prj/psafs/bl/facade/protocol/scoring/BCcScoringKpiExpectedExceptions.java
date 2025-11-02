package com.bcpraha.prj.psafs.bl.facade.protocol.scoring;

import com.bcpraha.common.test.param.BCcExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcScoringKpiExpectedExceptions}
 * </p>
 * <p>
 * Description: ScoringKpiExpectedExceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 18-08-2023 17:12
 */
public class BCcScoringKpiExpectedExceptions  extends BCcExpectedExceptions implements BCiScoringKpiExpectedExceptions {

	private final Class<?> expectedScoringKpiDetailForNewException;

	/**
	 * Constructs {@link BCcScoringKpiExpectedExceptions}.
	 *
	 * @param aExceptionClass exception to be set to all the expected exceptions at once
	 */
	public BCcScoringKpiExpectedExceptions(Class<?> aExceptionClass) {
		super(aExceptionClass);
		expectedScoringKpiDetailForNewException = aExceptionClass;
	}

	/**
	 * Constructs {@link BCcScoringKpiExpectedExceptions}.
	 *
	 * @param aBrowseViewExceptionClass browse view expected exception
	 * @param aBrowseExportExceptionClass browse export expected exception
	 * @param aViewDetailExceptionClass view detail expected exception
	 * @param aCreationExceptionClass create expected exception
	 * @param aModificationExceptionClass modify expected exception
	 * @param aDeletionExceptionClass delete expected exception
	 * @param aExpectedScoringKpiDetailForNewException  Detail For New expected exception
	 */
	public BCcScoringKpiExpectedExceptions(
			Class<?> aBrowseViewExceptionClass,
			Class<?> aBrowseExportExceptionClass,
			Class<?> aViewDetailExceptionClass,
			Class<?> aCreationExceptionClass,
			Class<?> aModificationExceptionClass,
			Class<?> aDeletionExceptionClass,
			Class<?> aExpectedScoringKpiDetailForNewException)
	{
		super(
				aBrowseViewExceptionClass,
				aBrowseExportExceptionClass,
				aViewDetailExceptionClass,
				aCreationExceptionClass,
				aModificationExceptionClass,
				aDeletionExceptionClass);
				expectedScoringKpiDetailForNewException = aExpectedScoringKpiDetailForNewException;
	}

	@Override
	public Class<?> getExpectedScoringKpiValueDetailForNewException() {
		return expectedScoringKpiDetailForNewException;
	}
}
