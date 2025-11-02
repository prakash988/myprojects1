package com.bcpraha.prj.sdsc.bl.core.community.member;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnMemberSecurityAction}
 * </p>
 * <p>
 * Description: Member security action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 939 $
 * @date 17.10.2016 10:51:18
 */
public enum BCnMemberSecurityAction implements BCiSecurityAction {

	VIEW_MEMBER_LIST,
	VIEW_MEMBER_CONTACT_LIST,
	VIEW_LOGGED_IN_MEMBER_LIST,
	VIEW_NEW_MEMBER_LIST,
	VIEW_MEMBER,
	CREATE_MEMBER,
	MODIFY_MEMBER_IMAGE,
	MODIFY_MEMBER_HOBBY_DESCRIPTION,
	MODIFY_MEMBER_SIGNATURE,
	MODIFY_MEMBER_EMAIL_NOTIFICATION_TYPE,
	SEND_EMAIL,
	SEND_MEMBER_CONTACT_REQUEST,
	ACCEPT_MEMBER_CONTACT_REQUEST,
	REFUSE_MEMBER_CONTACT_REQUEST,
	DELETE_MEMBER_CONTACT,
	VIEW_MEMBER_SEARCH_RESULT

}
