package com.bcpraha.prj.sdsc.bl.facade.admin;

/**
 * <p>
 * Title: {@link BCcForumTopicArticleReportExpectedExceptions}
 * </p>
 * <p>
 * Description: forum topic article report exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 12/5/2019 3:50 PM
 */
public class BCcForumTopicArticleReportExpectedExceptions implements BCiForumTopicArticleReportExpectedExceptions {

	private final Class<?> expectedForumTopicArticleReportGenerationException;

	/**
	 * @param aExpectedForumTopicArticleReportGenerationException exception
	 */
	public BCcForumTopicArticleReportExpectedExceptions(
			Class<?> aExpectedForumTopicArticleReportGenerationException) {
		expectedForumTopicArticleReportGenerationException = aExpectedForumTopicArticleReportGenerationException;
	}

	@Override
	public Class<?> getExpectedForumTopicArticleReportGenerationException() {
		return expectedForumTopicArticleReportGenerationException;
	}
}
