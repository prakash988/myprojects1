package com.bcpraha.prj.sdbp.bl.core.planning.monetary.action.extsys;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnExternalActionSecurityAction}
 * </p>
 * <p>
 * Description: External system security action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.04.2020 17:02
 */
public enum BCnExternalActionSecurityAction implements BCiSecurityAction {

	VIEW_EXTERNAL_INCENTIVE_ACTION_LIST,
	EXPORT_EXTERNAL_INCENTIVE_ACTION_LIST,

	VIEW_EXTERNAL_BANK_ACTION_LIST,
	EXPORT_EXTERNAL_BANK_ACTION_LIST,

	UPDATE_EXTERNAL_ACTION_DATA,
	UPDATE_ALL_EXTERNAL_ACTION_DATA
}
