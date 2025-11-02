package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.plan;

import org.springframework.security.access.AccessDeniedException;

import com.bcpraha.prj.sdbp.bl.common.BCsCommonConsts;

/**
 * <p>
 * Title: {@link BCcPromoteActionPlanExpectedExceptions}
 * </p>
 * <p>
 * Description: Promote action version expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 2/21/2020 12:56 PM
 */
public class BCcPromoteActionPlanExpectedExceptions implements BCiPromoteActionPlanExpectedExceptions {

	private final Class<?> expectedPromoteActionPlanDataModificationException;
	private final Class<?> expectedAvailablePromoteActionVersionStateListException;
	private final Class<?> expectedPromoteActionApprovalStateModificationException;
	private final Class<?> expectedPromoteActionPlanTemplateGenerationException;
	private final Class<?> expectedPromoteActionTocDocumentGenerationException;
	private final Class<?> expectedViewPromoteActionPlanDataException;

	/**
	 * @param aExceptionClass e
	 */
	public BCcPromoteActionPlanExpectedExceptions(Class<?> aExceptionClass) {
		expectedViewPromoteActionPlanDataException = aExceptionClass;
		expectedPromoteActionPlanDataModificationException = aExceptionClass;
		expectedPromoteActionPlanTemplateGenerationException = aExceptionClass;
		expectedPromoteActionApprovalStateModificationException = aExceptionClass;
		expectedAvailablePromoteActionVersionStateListException = aExceptionClass;
		if (BCsCommonConsts.IS_TOC_ENABLED) {
			expectedPromoteActionTocDocumentGenerationException = aExceptionClass;
		}
		else {
			expectedPromoteActionTocDocumentGenerationException = AccessDeniedException.class;
		}
	}

	/**
	 * @param aExpectedViewPromoteActionPlanDataException e
	 * @param aExpectedPromoteActionPlanDataModificationException e
	 * @param aExpectedPromoteActionPlanTemplateGenerationException e
	 * @param aExpectedPromoteActionApprovalStateModificationException e
	 * @param aExpectedAvailablePromoteActionVersionStateListException e
	 * @param aExpectedPromoteActionTocDocumentGenerationException e
	 */
	public BCcPromoteActionPlanExpectedExceptions(
			Class<?> aExpectedViewPromoteActionPlanDataException,
			Class<?> aExpectedPromoteActionPlanDataModificationException,
			Class<?> aExpectedPromoteActionPlanTemplateGenerationException,
			Class<?> aExpectedPromoteActionApprovalStateModificationException,
			Class<?> aExpectedAvailablePromoteActionVersionStateListException,
			Class<?> aExpectedPromoteActionTocDocumentGenerationException) {
		expectedViewPromoteActionPlanDataException = aExpectedViewPromoteActionPlanDataException;
		expectedPromoteActionPlanDataModificationException = aExpectedPromoteActionPlanDataModificationException;
		expectedPromoteActionPlanTemplateGenerationException = aExpectedPromoteActionPlanTemplateGenerationException;
		expectedPromoteActionApprovalStateModificationException = aExpectedPromoteActionApprovalStateModificationException;
		expectedAvailablePromoteActionVersionStateListException = aExpectedAvailablePromoteActionVersionStateListException;

		if (BCsCommonConsts.IS_TOC_ENABLED) {
			expectedPromoteActionTocDocumentGenerationException = aExpectedPromoteActionTocDocumentGenerationException;
		}
		else {
			expectedPromoteActionTocDocumentGenerationException = AccessDeniedException.class;
		}
	}

	@Override
	public Class<?> getExpectedViewPromoteActionPlanDataException() {
		return expectedViewPromoteActionPlanDataException;
	}

	@Override
	public Class<?> getExpectedPromoteActionPlanDataModificationException() {
		return expectedPromoteActionPlanDataModificationException;
	}

	@Override
	public Class<?> getExpectedPromoteActionPlanTemplateGenerationException() {
		return expectedPromoteActionPlanTemplateGenerationException;
	}

	@Override
	public Class<?> getExpectedPromoteActionTocDocumentGenerationException() {
		return expectedPromoteActionTocDocumentGenerationException;
	}

	@Override
	public Class<?> getExpectedPromoteActionApprovalStateModificationException() {
		return expectedPromoteActionApprovalStateModificationException;
	}

	@Override
	public Class<?> getExpectedAvailablePromoteActionVersionStateListException() {
		return expectedAvailablePromoteActionVersionStateListException;
	}

}
