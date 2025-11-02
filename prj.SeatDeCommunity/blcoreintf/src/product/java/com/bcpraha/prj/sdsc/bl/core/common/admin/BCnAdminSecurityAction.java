package com.bcpraha.prj.sdsc.bl.core.common.admin;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnAdminSecurityAction}
 * </p>
 * <p>
 * Description: Admin security action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.05.2017 13:49
 */
public enum BCnAdminSecurityAction implements BCiSecurityAction {

	VIEW_USER_ACCOUNT_GROUP_LIST,
	CREATE_USER_ACCOUNT_GROUP,
	DELETE_USER_ACCOUNT_GROUP,

	VIEW_ADMINISTRATION_CONSOLE,
	PERFORM_ADMINISTRATION_CONSOLE_ACTION,

	GENERATE_FORUM_TOPIC_ARTICLE_REPORT,

	VIEW_COMMUNITY_NOTIFICATION_MAILING_LIST,

	VIEW_MAILING_LIST,
	EXPORT_MAILING_LIST,
	CREATE_MAILING_LIST_ITEM,
	MODIFY_MAILING_LIST_ITEM,
	DELETE_MAILING_LIST_ITEM

}
