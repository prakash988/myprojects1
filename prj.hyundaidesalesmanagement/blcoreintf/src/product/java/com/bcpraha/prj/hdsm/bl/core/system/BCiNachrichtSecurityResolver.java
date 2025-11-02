package com.bcpraha.prj.hdsm.bl.core.system;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;

/**
 * <p>
 * Title: {@link BCiNachrichtSecurityResolver}
 * </p>
 * <p>
 * Description: BCiNachrichtSecurityResolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 7/1/2020 12:38 PM
 */
public interface BCiNachrichtSecurityResolver extends BCiCommonSecurityResolver<BCnNachrichtSecurityAction> {

	/**
	 * Resolves permission level for Nachricht detail
	 *
	 * @param aSessionBenutzer Session benutzer
	 * @return permission level for view nachricht
	 */
	BCnPermissionLevel resolveNachrichtViewingPermissionLevel(BCiSessionBenutzer aSessionBenutzer);

	/**
	 * Resolves permission level for modify nachricht
	 *
	 * @param aSessionBenutzer Session benutzer
	 * @return permission level for modify nachricht
	 */
	BCnPermissionLevel resolveNachrichtModifingPermissionLevel(BCiSessionBenutzer aSessionBenutzer);
}
