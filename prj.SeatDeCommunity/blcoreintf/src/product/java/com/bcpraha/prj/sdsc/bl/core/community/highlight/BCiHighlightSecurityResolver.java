package com.bcpraha.prj.sdsc.bl.core.community.highlight;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiHighlightSecurityResolver}
 * </p>
 * <p>
 * Description: Highlight security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.03.2019 12:24
 */
public interface BCiHighlightSecurityResolver extends BCiCommonSecurityResolver<BCnHighlightSecurityAction> {

	/**
	 * Resolves permission level for the highlight viewing
	 *
	 * @param aSessionUser Session user
	 * @param aHighlightId highlight id
	 * @return permission level for the highlight viewing
	 */
	BCnPermissionLevel resolveHighlightViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aHighlightId);

	/**
	 * Resolves permission level for the highlight configuration viewing
	 *
	 * @param aSessionUser Session user
	 * @param aHighlightId highlight id
	 * @return permission level for the highlight configuration viewing
	 */
	BCnPermissionLevel resolveHighlightViewingConfigurationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aHighlightId);

	/**
	 * Resolves permission level for the highlight list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the highlight list viewing
	 */
	BCnPermissionLevel resolveHighlightListViewingPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the highlight creation
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the highlight creation
	 */
	BCnPermissionLevel resolveHighlightCreationPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for the highlight modification
	 *
	 * @param aSessionUser Session user
	 * @param aHighlightId highlight id
	 * @return permission level for the highlight modification
	 */
	BCnPermissionLevel resolveHighlightModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aHighlightId);

	/**
	 * Resolves permission level for the highlight deletion
	 *
	 * @param aSessionUser Session user
	 * @param aHighlightId highlight id
	 * @return permission level for the highlight modification
	 */
	BCnPermissionLevel resolveHighlightDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aHighlightId);

}
