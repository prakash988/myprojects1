package com.bcpraha.prj.sdsc.bl.core.community;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcCommunitySecurityResolver}
 * </p>
 * <p>
 * Description: Community security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 17. 10. 2016 10:57:35
 */
public abstract class BCcCommunitySecurityResolver<T extends BCiSecurityAction> extends BCcCommonSecurityResolver<T> {

	/**
	 * Resolves permission level from the security action
	 *
	 * @param aSessionUser the session user
	 * @param aSecurityAction the security action
	 * @return the permission level
	 */
	protected BCnPermissionLevel resolveCommunityPermissionLevel(BCiSessionUser aSessionUser, T aSecurityAction) {

		if (!aSessionUser.isCurrentLastAgreementAccepted()) {
			return BCnPermissionLevel.HIDDEN;
		}

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				aSecurityAction);

		return permissionLevel;
	}
}
