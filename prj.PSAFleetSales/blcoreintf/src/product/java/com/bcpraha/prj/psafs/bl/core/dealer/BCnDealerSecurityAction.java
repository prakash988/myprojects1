package com.bcpraha.prj.psafs.bl.core.dealer;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnDealerSecurityAction}
 * </p>
 * <p>
 * Description: Dealer security action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 9.2.2013 19:12:18
 * @version $Rev$
 */
public enum BCnDealerSecurityAction implements BCiSecurityAction {

	VIEW_DEALER_LIST,
	EXPORT_DEALER_LIST,
	VIEW_DEALER_INFO,
	VIEW_DEALER,
	VIEW_DEALER_OF_OTHER_MANDANT,
	MODIFY_DEALER,
	VIEW_DEALER_CARE_DATA, 
	MODIFY_DEALER_CARE_DATA, 

	VIEW_DEALER_PERSON_LIST,
	EXPORT_DEALER_PERSON_LIST,
	VIEW_DEALER_PERSON,
	MODIFY_DEALER_PERSON,

	VIEW_DEALER_DOCUMENT_LIST,
	EXPORT_DEALER_DOCUMENT_LIST,
	VIEW_DEALER_DOCUMENT,
	CREATE_DEALER_DOCUMENT,
	MODIFY_DEALER_DOCUMENT,
	DELETE_DEALER_DOCUMENT
}
