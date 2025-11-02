package com.bcpraha.prj.sdsc.bl.facade.admin;

import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiAdminFacadeTestParameter}
 * </p>
 * <p>
 * Description: The admin test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.05.2017 14:54
 */
public interface BCiAdminFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return admin console test parameter
	 */
	BCiAdminConsoleTestParameter getAdminConsoleTestParameter();

	/**
	 * @return user account group test parameter
	 */
	BCiUserAccountGroupTestParameter getUserAccountGroupTestParameter();

	/**
	 * @return forum topic article report test parameter
	 */
	BCiForumTopicArticleReportTestParameter getForumTopicArticleReportTestParameter();

	/**
	 * @return custom widget test parameter
	 */
	BCiCustomWidgetTestParameter getCustomWidgetTestParameter();

	/**
	 * @return mailing list test parameter
	 */
	BCiMailingListTestParameter getMailingListTestParameter();

}
