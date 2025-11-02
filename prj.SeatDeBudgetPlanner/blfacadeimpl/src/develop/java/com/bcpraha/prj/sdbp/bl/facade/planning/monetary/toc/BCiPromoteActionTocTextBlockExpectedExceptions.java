package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.toc;

/**
 * <p>
 * Title: {@link BCiPromoteActionTocTextBlockExpectedExceptions}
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
 * @date 09.09.2022 11:29
 */
public interface BCiPromoteActionTocTextBlockExpectedExceptions {

	/**
	 * Gets expected promote action toc data getting exception
	 *
	 * @return expected promote action toc data getting exception
	 */
	Class<?> getExpectedPromoteActionTocDataViewingException();

	/**
	 * Gets expected promote action toc data getting exception
	 *
	 * @return expected promote action toc data getting exception
	 */
	Class<?> getExpectedPromoteActionTocDataModificationException();

	/**
	 * Gets expected promote action available toc text block browse view exception
	 *
	 * @return expected promote action available toc text block browse view exception
	 */
	Class<?> getExpectedPromoteActionAvailableTocTextBlockBrowseViewException();

	/**
	 * Gets expected promote action toc text block selection transaction starting exception
	 *
	 * @return expected promote action toc text block selection transaction starting exception
	 */
	Class<?> getExpectedPromoteActionTocTextBlockSelectionTransactionStartingException();

	/**
	 * Gets expected promote action toc text block selecting exception
	 *
	 * @return expected promote action toc text block selecting exception
	 */
	Class<?> getExpectedPromoteActionTocTextBlockSelectingException();

	/**
	 * Gets expected promote action toc text block deselecting exception
	 *
	 * @return expected promote action toc text block deselecting exception
	 */
	Class<?> getExpectedPromoteActionTocTextBlockDeselectingException();

}
