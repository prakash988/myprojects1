package com.bcpraha.prj.sdsc.bl.core.community.highlight;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.core.common.BCnSecurityAccessType;
import com.bcpraha.prj.sdsc.bl.core.common.BCsCommonSecurityUtils;
import com.bcpraha.prj.sdsc.bl.core.community.BCcCommunitySecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.dal.dao.community.highlight.BCiHighlightDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.highlight.BCcHighlightEO;

/**
 * <p>
 * Title: {@link BCcHighlightSecurityResolver}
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
 * @date 01.03.2019 12:25
 */
@Service
public class BCcHighlightSecurityResolver extends BCcCommunitySecurityResolver<BCnHighlightSecurityAction> implements
		BCiHighlightSecurityResolver {

	@Override
	public Class<BCnHighlightSecurityAction> getSecurityActionClass() {
		return BCnHighlightSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser, BCcDataId aDataId, BCnHighlightSecurityAction aSecurityAction) {

		if (BCnHighlightSecurityAction.VIEW_HIGHLIGHT.equals(aSecurityAction)) {
			return resolveHighlightViewingPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnHighlightSecurityAction.VIEW_HIGHLIGHT_CONFIGURATION.equals(aSecurityAction)) {
			return resolveHighlightViewingConfigurationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnHighlightSecurityAction.MODIFY_HIGHLIGHT.equals(aSecurityAction)) {
			return resolveHighlightModificationPermissionLevel(aSessionUser, aDataId);
		}
		else if (BCnHighlightSecurityAction.DELETE_HIGHLIGHT.equals(aSecurityAction)) {
			return resolveHighlightDeletionPermissionLevel(aSessionUser, aDataId);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser, BCnHighlightSecurityAction aSecurityAction) {

		if (BCnHighlightSecurityAction.VIEW_HIGHLIGHT_LIST.equals(aSecurityAction)) {
			return resolveHighlightListViewingPermissionLevel(aSessionUser);
		}
		else if (BCnHighlightSecurityAction.CREATE_HIGHLIGHT.equals(aSecurityAction)) {
			return resolveHighlightCreationPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveHighlightViewingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aHighlightId) {

		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnHighlightSecurityAction.VIEW_HIGHLIGHT);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcHighlightEO highlightEO = resolveHighlight(aHighlightId);

		if (!highlightEO.isActive()) {
			return BCnPermissionLevel.HIDDEN;
		}

		permissionLevel = validateHighlightAccess(aSessionUser, highlightEO, false);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveHighlightViewingConfigurationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aHighlightId) {
		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(
				aSessionUser,
				BCnHighlightSecurityAction.VIEW_HIGHLIGHT_CONFIGURATION);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveHighlightListViewingPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnHighlightSecurityAction.VIEW_HIGHLIGHT_LIST);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveHighlightCreationPermissionLevel(BCiSessionUser aSessionUser) {
		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnHighlightSecurityAction.CREATE_HIGHLIGHT);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveHighlightModificationPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aHighlightId) {
		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnHighlightSecurityAction.MODIFY_HIGHLIGHT);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcHighlightEO highlightEO = resolveHighlight(aHighlightId);
		permissionLevel = validateHighlightAccess(aSessionUser, highlightEO, true);

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveHighlightDeletionPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aHighlightId) {
		BCnPermissionLevel permissionLevel = resolveCommunityPermissionLevel(aSessionUser, BCnHighlightSecurityAction.DELETE_HIGHLIGHT);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		BCcHighlightEO highlightEO = resolveHighlight(aHighlightId);
		permissionLevel = validateHighlightAccess(aSessionUser, highlightEO, true);

		return permissionLevel;
	}

	private BCcHighlightEO resolveHighlight(BCcDataId aHighlightId) {
		BCiHighlightDAO highlightDAO = getDaoManager().getHighlightDAO();
		BCcHighlightEO highlightEO = highlightDAO.getHighlight(aHighlightId, LockMode.NONE);
		return highlightEO;
	}

	/**
	 * Validates whether the highlight is accessible for the given user
	 *
	 * @param aSessionUser Session user
	 * @param aHighlightEO Tested highlight
	 * @param aWritableAccess Indicates whether the access mode is for writing or read-only
	 * @return permission level
	 */
	private BCnPermissionLevel validateHighlightAccess(
			BCiSessionUser aSessionUser,
			BCcHighlightEO aHighlightEO,
			boolean aWritableAccess) {

		BCnSecurityAccessType securityAccessType = BCsCommonSecurityUtils.validateDepartmentDependentDataAccess(aSessionUser, aHighlightEO);
		return resolvePermissionLevel(securityAccessType, aWritableAccess);
	}
}
