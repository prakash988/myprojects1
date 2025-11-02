package com.bcpraha.prj.psafs.bl.core.customer;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnCustomerSelectionSecurityAction}
 * </p>
 * <p>
 * Description Customer selection security action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 13.8.2014 22:41:05
 * @version $Rev$
 */
public enum BCnCustomerSelectionSecurityAction implements BCiSecurityAction {
	
	VIEW_CUSTOMER_SELECTION_LIST,
	EXPORT_CUSTOMER_SELECTION_LIST, 
	VIEW_CUSTOMER_SELECTION, 
	CREATE_CUSTOMER_SELECTION,
	MODIFY_CUSTOMER_SELECTION,
	DELETE_CUSTOMER_SELECTION,

	VIEW_CUSTOMER_SELECTION_MEMBER_LIST, 
	EXPORT_CUSTOMER_SELECTION_MEMBER_LIST,
	ADD_CUSTOMER_SELECTION_MEMBER,
	ADD_CUSTOMER_SELECTION_MEMBERS,
	REMOVE_CUSTOMER_SELECTION_MEMBER,
	REMOVE_CUSTOMER_SELECTION_MEMBERS,
	REMOVE_ALL_CUSTOMER_SELECTION_MEMBERS,
	
	MODIFY_CUSTOMER_INTERESTS

}
