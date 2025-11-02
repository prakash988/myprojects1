package com.bcpraha.prj.sdsc.bl.core.community.search;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.core.community.BCcCommunitySecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcSearchSecurityResolver}
 * </p>
 * <p>
 * Description: Search security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.05.2017 13:46
 */
@Service
public class BCcSearchSecurityResolver extends BCcCommunitySecurityResolver<BCnSearchSecurityAction> implements BCiSearchSecurityResolver {

	@Override
	public Class<BCnSearchSecurityAction> getSecurityActionClass() {
		return BCnSearchSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aDataId, BCnSearchSecurityAction aSecurityAction) {

		throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser, BCnSearchSecurityAction aSecurityAction) {

		if (BCnSearchSecurityAction.VIEW_SEARCH_RESULT.equals(aSecurityAction)) {
			return resolveSearchResultViewingPermissionLevel(aSessionUser);
		}
		else if (BCnSearchSecurityAction.VIEW_SEARCH_HISTORY.equals(aSecurityAction)) {
			return resolveSearchHistoryViewingPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveSearchResultViewingPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnSearchSecurityAction.VIEW_SEARCH_RESULT);

		return permissionLevel;

	}

	@Override
	public BCnPermissionLevel resolveSearchHistoryViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnSearchSecurityAction.VIEW_SEARCH_HISTORY);

		return permissionLevel;
	}

}
