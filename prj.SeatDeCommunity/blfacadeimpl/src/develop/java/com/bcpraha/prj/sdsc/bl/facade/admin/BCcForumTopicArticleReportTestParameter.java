package com.bcpraha.prj.sdsc.bl.facade.admin;

import java.util.Date;

/**
 * <p>
 * Title: {@link BCcForumTopicArticleReportTestParameter}
 * </p>
 * <p>
 * Description: forum topic article report test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 12/5/2019 2:53 PM
 */
public class BCcForumTopicArticleReportTestParameter implements BCiForumTopicArticleReportTestParameter {

	private final Date filterStartDate;
	private final Date filterEndDate;
	private final BCiForumTopicArticleReportExpectedExceptions forumTopicArticleReportExpectedExceptions;

	/**
	 * @param aFilterStartDate filter starting date
	 * @param aFilterEndDate filter ending date
	 * @param aForumTopicArticleReportExpectedExceptions expected exceptions
	 */
	public BCcForumTopicArticleReportTestParameter(
			Date aFilterStartDate,
			Date aFilterEndDate,
			BCiForumTopicArticleReportExpectedExceptions aForumTopicArticleReportExpectedExceptions) {
		filterStartDate = aFilterStartDate;
		filterEndDate = aFilterEndDate;
		forumTopicArticleReportExpectedExceptions = aForumTopicArticleReportExpectedExceptions;
	}

	@Override
	public Date getFilterStartDate() {
		return filterStartDate;
	}

	@Override
	public Date getFilterEndDate() {
		return filterEndDate;
	}

	@Override
	public BCiForumTopicArticleReportExpectedExceptions getExpectedExceptions() {
		return forumTopicArticleReportExpectedExceptions;
	}
}
