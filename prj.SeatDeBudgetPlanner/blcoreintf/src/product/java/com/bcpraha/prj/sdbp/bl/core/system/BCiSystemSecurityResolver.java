package com.bcpraha.prj.sdbp.bl.core.system;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiSystemSecurityResolver}
 * </p>
 * <p>
 * Description: System security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.09.2017 19:01
 */
public interface BCiSystemSecurityResolver extends BCiCommonSecurityResolver<BCnSystemSecurityAction> {

	/**
	 * Resolves permission level for clean database
	 *
	 * @param aSessionUser Session user
	 * @return permission level for clean database
	 */
	BCnPermissionLevel resolveDatabaseCleaningPermissionLevel(BCiSessionUser aSessionUser);
}
