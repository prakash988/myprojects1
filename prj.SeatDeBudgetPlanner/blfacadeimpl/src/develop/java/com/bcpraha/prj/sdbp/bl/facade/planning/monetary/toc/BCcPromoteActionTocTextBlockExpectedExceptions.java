package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.toc;

import org.springframework.security.access.AccessDeniedException;

import com.bcpraha.prj.sdbp.bl.common.BCsCommonConsts;

/**
 * <p>
 * Title: {@link BCcPromoteActionTocTextBlockExpectedExceptions}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.09.2022 11:45
 */
public class BCcPromoteActionTocTextBlockExpectedExceptions implements BCiPromoteActionTocTextBlockExpectedExceptions {

	private final Class<?> expectedPromoteActionTocDataViewingException;
	private final Class<?> expectedPromoteActionTocDataModificationException;
	private final Class<?> expectedPromoteActionAvailableTocTextBlockBrowseViewException;
	private final Class<?> expectedPromoteActionTocTextBlockSelectionTransactionStartingException;
	private final Class<?> expectedPromoteActionTocTextBlockSelectingException;
	private final Class<?> expectedPromoteActionTocTextBlockDeselectingException;

	/**
	 * @param aExpectedPromoteActionTocDataViewingException exception
	 * @param aExpectedPromoteActionTocDataModificationException exception
	 * @param aExpectedPromoteActionAvailableTocTextBlockBrowseViewException exception
	 * @param aExpectedPromoteActionTocTextBlockSelectionTransactionStartingException exception
	 * @param aExpectedPromoteActionTocTextBlockSelectingException exception
	 * @param aExpectedPromoteActionTocTextBlockDeselectingException exception
	 */
	public BCcPromoteActionTocTextBlockExpectedExceptions(
			Class<?> aExpectedPromoteActionTocDataViewingException,
			Class<?> aExpectedPromoteActionTocDataModificationException,
			Class<?> aExpectedPromoteActionAvailableTocTextBlockBrowseViewException,
			Class<?> aExpectedPromoteActionTocTextBlockSelectionTransactionStartingException,
			Class<?> aExpectedPromoteActionTocTextBlockSelectingException,
			Class<?> aExpectedPromoteActionTocTextBlockDeselectingException) {

		if (BCsCommonConsts.IS_TOC_ENABLED) {
			expectedPromoteActionTocDataViewingException = aExpectedPromoteActionTocDataViewingException;
			expectedPromoteActionTocDataModificationException = aExpectedPromoteActionTocDataModificationException;
			expectedPromoteActionAvailableTocTextBlockBrowseViewException = aExpectedPromoteActionAvailableTocTextBlockBrowseViewException;
			expectedPromoteActionTocTextBlockSelectionTransactionStartingException = aExpectedPromoteActionTocTextBlockSelectionTransactionStartingException;
			expectedPromoteActionTocTextBlockSelectingException = aExpectedPromoteActionTocTextBlockSelectingException;
			expectedPromoteActionTocTextBlockDeselectingException = aExpectedPromoteActionTocTextBlockDeselectingException;
		}
		else {
			expectedPromoteActionTocDataViewingException = AccessDeniedException.class;
			expectedPromoteActionTocDataModificationException = AccessDeniedException.class;
			expectedPromoteActionAvailableTocTextBlockBrowseViewException = AccessDeniedException.class;
			expectedPromoteActionTocTextBlockSelectionTransactionStartingException = AccessDeniedException.class;
			expectedPromoteActionTocTextBlockSelectingException = AccessDeniedException.class;
			expectedPromoteActionTocTextBlockDeselectingException = AccessDeniedException.class;

		}

	}

	@Override
	public Class<?> getExpectedPromoteActionTocDataViewingException() {
		return expectedPromoteActionTocDataViewingException;
	}

	@Override
	public Class<?> getExpectedPromoteActionTocDataModificationException() {
		return expectedPromoteActionTocDataModificationException;
	}

	@Override
	public Class<?> getExpectedPromoteActionAvailableTocTextBlockBrowseViewException() {
		return expectedPromoteActionAvailableTocTextBlockBrowseViewException;
	}

	@Override
	public Class<?> getExpectedPromoteActionTocTextBlockSelectionTransactionStartingException() {
		return expectedPromoteActionTocTextBlockSelectionTransactionStartingException;
	}

	@Override
	public Class<?> getExpectedPromoteActionTocTextBlockSelectingException() {
		return expectedPromoteActionTocTextBlockSelectingException;
	}

	@Override
	public Class<?> getExpectedPromoteActionTocTextBlockDeselectingException() {
		return expectedPromoteActionTocTextBlockDeselectingException;
	}
}
