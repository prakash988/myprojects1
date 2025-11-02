package com.bcpraha.prj.sdsc.bl.core.system;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnSystemSecurityAction}
 * </p>
 * <p>
 * Description: System security action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 939 $
 * @date 15.4.2014 19:12:18
 */
public enum BCnSystemSecurityAction implements BCiSecurityAction {

	VIEW_SALESMAN_CONTEXT_SELECTION,

	UPDATE_USER_STATE,
	WITHDRAW_INACTIVE_USER,
	UPDATE_SALESMAN_DATA,
	IMPORT_DEALER_DATA,

	VIEW_USER_ACCOUNT_GROUP_EXISTENCE_NOTIFICATION
}
