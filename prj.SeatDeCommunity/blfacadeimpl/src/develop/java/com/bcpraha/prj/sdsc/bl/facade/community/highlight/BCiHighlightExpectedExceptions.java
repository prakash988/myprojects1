package com.bcpraha.prj.sdsc.bl.facade.community.highlight;

/**
 * <p>
 * Title: {@link BCiHighlightExpectedExceptions}
 * </p>
 * <p>
 * Description: Expected exceptions for HighlightFacade test case.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/5/2019 12:35 PM
 */
public interface BCiHighlightExpectedExceptions {

	/**
	 * @return expected exception for the method highlight browse view.
	 */
	Class<?> getExpectedHighlightListViewException();

	/**
	 * @return expected exception for the method highlight browse export.
	 */
	Class<?> getExpectedHighlightListExportException();

	/**
	 * @return expected exception for the method highlight configuration
	 */
	Class<?> getExpectedHighlightConfigurationViewException();

	/**
	 * @return expected exception for data configuration for a "new" highlight
	 */
	Class<?> getExpectedHighlightConfigurationDataForNewHighlightViewException();

	/**
	 * @return expected exception for "new" highlight
	 */
	Class<?> getExpectedHighlightCreationException();

	/**
	 * @return expected exception for highlight modification
	 */
	Class<?> getExpectedHighlightModificationException();

	/**
	 * @return expected exception for highlight deletion
	 */
	Class<?> getExpectedHighlightDeletionException();

	/**
	 * @return expected exception for highlight view
	 */
	Class<?> getExpectedHighlightViewException();
}
