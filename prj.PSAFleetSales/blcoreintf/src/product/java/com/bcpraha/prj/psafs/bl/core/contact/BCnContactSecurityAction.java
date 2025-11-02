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
 * @date 29.4.2013 19:12:18
 * @version $Rev$
 */
public enum BCnContactSecurityAction implements BCiSecurityAction {

	VIEW_CONTACT_OVERVIEW,
	VIEW_CONTACT_LIST, 
	EXPORT_CONTACT_LIST, 
	VIEW_CONTACT, 
	VIEW_CONTACT_OF_OTHER_MANDANT,
	CREATE_CONTACT, 
	MODIFY_CONTACT, 
	DELETE_CONTACT,
	DELETE_CLOSED_CONTACT,
	OVERVIEW_CONTACTS_OF_OTHER_USERS,
	LINK_CONTACT_WITH_OTHER_MANDANT,
	COPY_AND_LINK_CONTACT_DATA_WITH_OTHER_MANDANT,
	GENERATE_CONTACT_REPORT,
	GENERATE_CUSTOMER_CONTACT_LIST_REPORT,
	GENERATE_CONTACT_FREQUENCY_REPORT,
	GENERATE_CONTACT_FREQUENCY_PER_CUSTOMER_REPORT,
	
	VIEW_CONTACT_PERSON,
	CREATE_CONTACT_PERSON,
	MODIFY_CONTACT_PERSON

}
