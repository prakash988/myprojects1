package com.bcpraha.prj.hdsm.bl.core.haendler;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;

/**
 * <p>
 * Title: {@link BCcHaendlerSecurityResolver}
 * </p>
 * <p>
 * Description: BCcHaendlerSecurityResolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 7/16/2020 3:03 PM
 */
@Service
public class BCcHaendlerSecurityResolver extends BCcCommonSecurityResolver<BCnHaendlerSecurityAction>
		implements BCiHaendlerSecurityResolver {

	@Override
	public Class<BCnHaendlerSecurityAction> getSecurityActionClass() {
		return BCnHaendlerSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionBenutzer aSessionBenutzer,
			Long aId,
			BCnHaendlerSecurityAction aSecurityAction) {

		if (BCnHaendlerSecurityAction.VIEW_HAENDLER_LIST.equals(aSecurityAction)) {
			return resolveHaendlerListViewingPermissionLevel(aSessionBenutzer);
		}
		else if (BCnHaendlerSecurityAction.MODIFY_HAENDLER_EMAILBENACHRICHTIGUNG.equals(aSecurityAction)) {
			return resolveHaendlerEmailBenachrichtigungModificationPermissionLevel(aSessionBenutzer, aId);
		}
		else if (BCnHaendlerSecurityAction.VIEW_HAENDLER.equals(aSecurityAction)) {
			return resolveHaendlerDetailViewingPermissionLevel(aSessionBenutzer, aId);
		}
		else if (BCnHaendlerSecurityAction.EXPORT_HAENDLER_LIST.equals(aSecurityAction)) {
			return resolveHaendlerListExportPermissionLevel(aSessionBenutzer);
		}

		throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionBenutzer aSessionBenutzer, BCnHaendlerSecurityAction aSecurityAction) {

		if (BCnHaendlerSecurityAction.VIEW_HAENDLER_LIST.equals(aSecurityAction)) {
			return resolveHaendlerListViewingPermissionLevel(aSessionBenutzer);
		}
		else if (BCnHaendlerSecurityAction.MODIFY_HAENDLER_EMAILBENACHRICHTIGUNG.equals(aSecurityAction)) {
			return resolveBasicPermissionLevel(aSessionBenutzer, BCnHaendlerSecurityAction.MODIFY_HAENDLER_EMAILBENACHRICHTIGUNG);
		}
		else if (BCnHaendlerSecurityAction.VIEW_HAENDLER.equals(aSecurityAction)) {
			return resolveBasicPermissionLevel(aSessionBenutzer, BCnHaendlerSecurityAction.VIEW_HAENDLER);
		}
		else if (BCnHaendlerSecurityAction.EXPORT_HAENDLER_LIST.equals(aSecurityAction)) {
			return resolveHaendlerListExportPermissionLevel(aSessionBenutzer);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	/* Haendler management */
	@Override
	public BCnPermissionLevel resolveHaendlerListViewingPermissionLevel(BCiSessionBenutzer aSessionUser) {
		return resolveBasicPermissionLevel(aSessionUser, BCnHaendlerSecurityAction.VIEW_HAENDLER_LIST);
	}

	@Override
	public BCnPermissionLevel resolveHaendlerDetailViewingPermissionLevel(BCiSessionBenutzer aSessionUser, Long aIdHaendler) {
		BCnPermissionLevel result =  resolveBasicPermissionLevel(aSessionUser, BCnHaendlerSecurityAction.VIEW_HAENDLER);

		// Dealer can change his own addresses. All other users are not allowed to change dealer's email addresses at all.
		if (BCnPermissionLevel.ENABLED.equals(result) && aSessionUser.getCurrentBenutzerRole().isHaendlerBenutzerRolle()) {
			if (aSessionUser.getCurrentBenutzerRole().isHaendlerBenutzerRolle() && (aIdHaendler != null)
					&& aIdHaendler.equals(aSessionUser.getCurrentIdHaendler())) {
				return BCnPermissionLevel.ENABLED;
			} else {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		return result;
	}

	@Override
	public BCnPermissionLevel resolveHaendlerListExportPermissionLevel(BCiSessionBenutzer aSessionUser) {
		return resolveBasicPermissionLevel(aSessionUser, BCnHaendlerSecurityAction.EXPORT_HAENDLER_LIST);
	}

	@Override
	public BCnPermissionLevel resolveHaendlerEmailBenachrichtigungModificationPermissionLevel(BCiSessionBenutzer aSessionUser, Long aIdHaendler) {
		BCnPermissionLevel result = resolveBasicPermissionLevel(aSessionUser, BCnHaendlerSecurityAction.MODIFY_HAENDLER_EMAILBENACHRICHTIGUNG);

		// Dealer can change his own addresses. All other users are not allowed to change dealer's email addresses at all.
		if (BCnPermissionLevel.ENABLED.equals(result) && aSessionUser.getCurrentBenutzerRole().isHaendlerBenutzerRolle()) {
			if (aSessionUser.getCurrentBenutzerRole().isHaendlerBenutzerRolle() && (aIdHaendler != null)
					&& aIdHaendler.equals(aSessionUser.getCurrentIdHaendler())) {
				return BCnPermissionLevel.ENABLED;
			} else {
				return BCnPermissionLevel.HIDDEN;
			}
		}

		return result;
	}
}
