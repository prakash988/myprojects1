package com.bcpraha.prj.sdsc.bl.facade.admin;

import com.bcpraha.prj.sdsc.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcAdminFacadeTestParameter}
 * </p>
 * <p>
 * Description: Admin facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.05.2017 14:55
 */
public class BCcAdminFacadeTestParameter extends BCcCommonTestParameter implements BCiAdminFacadeTestParameter {

	private final BCiUserAccountGroupTestParameter userAccountGroupTestParameter;
	private final BCiAdminConsoleTestParameter adminConsoleTestParameter;
	private final BCiForumTopicArticleReportTestParameter forumTopicArticleReportTestParameter;
	private final BCiCustomWidgetTestParameter customWidgetTestParameter;
	private final BCiMailingListTestParameter mailingListTestParameter;

	/**
	 * @param aUserTestParameter user test parameter
	 * @param aUserAccountGroupTestParameter user account group test parameter
	 * @param aAdminConsoleTestParameter admin console test parameter
	 * @param aForumTopicArticleReportTestParameter forum topic article report test parameter
	 * @param aCustomWidgetTestParameter custom widget test parameter
	 */
	public BCcAdminFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiUserAccountGroupTestParameter aUserAccountGroupTestParameter, BCiAdminConsoleTestParameter aAdminConsoleTestParameter,
			BCiForumTopicArticleReportTestParameter aForumTopicArticleReportTestParameter,
			BCiCustomWidgetTestParameter aCustomWidgetTestParameter,
			BCiMailingListTestParameter aMailingListTestParameter) {
		super(aUserTestParameter);
		adminConsoleTestParameter = aAdminConsoleTestParameter;
		userAccountGroupTestParameter = aUserAccountGroupTestParameter;
		forumTopicArticleReportTestParameter = aForumTopicArticleReportTestParameter;
		customWidgetTestParameter = aCustomWidgetTestParameter;
		mailingListTestParameter = aMailingListTestParameter;
	}

	@Override
	public BCiAdminConsoleTestParameter getAdminConsoleTestParameter() {
		return adminConsoleTestParameter;
	}

	@Override
	public BCiUserAccountGroupTestParameter getUserAccountGroupTestParameter() {
		return userAccountGroupTestParameter;
	}

	@Override
	public BCiForumTopicArticleReportTestParameter getForumTopicArticleReportTestParameter() {
		return forumTopicArticleReportTestParameter;
	}

	@Override
	public BCiCustomWidgetTestParameter getCustomWidgetTestParameter() {
		return customWidgetTestParameter;
	}

	@Override
	public BCiMailingListTestParameter getMailingListTestParameter() {
		return mailingListTestParameter;
	}
}
