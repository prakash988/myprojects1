package com.bcpraha.prj.hdsm.bl.core.admin;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnAdminSecurityAction}
 * </p>
 * <p>
 * Description: Security action for administration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @version $Rev$
 * @date 22.10.2013 13:25:59
 */
public enum BCnAdminSecurityAction implements BCiSecurityAction {

	VIEW_BENUTZER_LIST,
	EXPORT_BENUTZER_LIST,
	VIEW_BENUTZER,
	MODIFY_BENUTZER,
	DELETE_BENUTZER
}
