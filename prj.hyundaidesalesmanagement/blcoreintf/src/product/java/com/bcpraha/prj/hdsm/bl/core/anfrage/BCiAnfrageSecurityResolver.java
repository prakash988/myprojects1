package com.bcpraha.prj.hdsm.bl.core.anfrage;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;

/**
 * <p>
 * Title: {@link BCiAnfrageSecurityResolver}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 17-05-2023 18:15
 */
public interface BCiAnfrageSecurityResolver extends BCiCommonSecurityResolver<BCnAnfrageSecurityAction>
{
	/**
	 * Resolves permission level for Anfrage
	 *
	 * @param aSessionBenutzer Session benutzer
	 * @return permission level for view anfrage anlass
	 */
	BCnPermissionLevel resolveAnfrageViewingPermissionLevel(BCiSessionBenutzer aSessionBenutzer);

	/**
	 * Resolves permission level for Anfrage
	 *
	 * @param aSessionBenutzer Session benutzer
	 * @return permission level for modify anfrage anlass
	 */
	BCnPermissionLevel resolveAnfrageModifyPermissionLevel(BCiSessionBenutzer aSessionBenutzer);

	/**
	 * Resolves permission level for Anfrage
	 *
	 * @param aSessionBenutzer Session benutzer
	 * @return permission level for delete anfrage anlass
	 */
	BCnPermissionLevel resolveAnfrageDeletePermissionLevel(BCiSessionBenutzer aSessionBenutzer);

}
