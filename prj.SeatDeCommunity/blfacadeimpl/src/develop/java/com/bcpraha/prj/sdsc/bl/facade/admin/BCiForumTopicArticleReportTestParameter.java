package com.bcpraha.prj.sdsc.bl.facade.admin;

import java.util.Date;

/**
 * <p>
 * Title: {@link BCiForumTopicArticleReportTestParameter}
 * </p>
 * <p>
 * Description: forum topica article report test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 12/5/2019 2:49 PM
 */
public interface BCiForumTopicArticleReportTestParameter {

	/**
	 * @return the filter start date
	 */
	Date getFilterStartDate();

	/**
	 * @return the filter end date
	 */
	Date getFilterEndDate();

	/**
	 * @return expected forum topic article report exceptions
	 */
	BCiForumTopicArticleReportExpectedExceptions getExpectedExceptions();

}
