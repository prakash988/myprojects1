package com.bcpraha.prj.hdsm.bl.core.haendler;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnHaendlerSecurityAction}
 * </p>
 * <p>
 * Description: BCnHaendlerSecurityAction
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 7/16/2020 3:00 PM
 */
public enum BCnHaendlerSecurityAction implements BCiSecurityAction {

	VIEW_HAENDLER_LIST,
	EXPORT_HAENDLER_LIST,
	VIEW_HAENDLER,
	MODIFY_HAENDLER_EMAILBENACHRICHTIGUNG,
	DELETE_HAENDLER
}

