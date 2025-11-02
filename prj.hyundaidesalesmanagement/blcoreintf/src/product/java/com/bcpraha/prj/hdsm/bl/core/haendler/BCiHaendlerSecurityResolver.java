package com.bcpraha.prj.hdsm.bl.core.haendler;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;

/**
 * <p>
 * Title: {@link BCiHaendlerSecurityResolver}
 * </p>
 * <p>
 * Description: BCiHaendlerSecurityResolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 7/16/2020 3:04 PM
 */
public interface BCiHaendlerSecurityResolver extends BCiCommonSecurityResolver<BCnHaendlerSecurityAction> {

	/**
	 * Resolves permission level for the haendler list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the haendler viewing
	 */
	BCnPermissionLevel resolveHaendlerListViewingPermissionLevel(BCiSessionBenutzer aSessionUser);

	/**
	 * Resolves permission level for the haendler creation action
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the haendler detail viewing
	 */
	BCnPermissionLevel resolveHaendlerDetailViewingPermissionLevel(BCiSessionBenutzer aSessionUser, Long aIdHaendler);

	/**
	 * Resolves permission level for the haendler list export action
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the haendler list export action
	 */
  BCnPermissionLevel resolveHaendlerListExportPermissionLevel(BCiSessionBenutzer aSessionUser);

	/**
	 * Resolves haendler modification permission level
	 *
	 * @param aSessionUser Session user
	 * @param aUserId user id
	 * @return permission haendler modification permission level
	 */
	BCnPermissionLevel resolveHaendlerEmailBenachrichtigungModificationPermissionLevel(BCiSessionBenutzer aSessionUser, Long aUserId);
}
