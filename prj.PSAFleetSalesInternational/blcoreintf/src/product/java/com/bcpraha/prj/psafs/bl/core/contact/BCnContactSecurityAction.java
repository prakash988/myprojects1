package com.bcpraha.prj.psafs.bl.core.contact;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnContactSecurityAction}
 * </p>
 * <p>
 * Description: Contact security action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 29.4.2013 19:12:18
 */
public enum BCnContactSecurityAction implements BCiSecurityAction {

	VIEW_CONTACT_LIST,
	EXPORT_CONTACT_LIST,
	VIEW_CONTACT,
	CREATE_CONTACT,
	MODIFY_CONTACT,
	DELETE_CONTACT,
	DELETE_CLOSED_CONTACT,

	DOWNLOAD_CONTACT_DOCUMENT,

	VIEW_CONTACT_PERSON,
	CREATE_CONTACT_PERSON,
	MODIFY_CONTACT_PERSON

}
