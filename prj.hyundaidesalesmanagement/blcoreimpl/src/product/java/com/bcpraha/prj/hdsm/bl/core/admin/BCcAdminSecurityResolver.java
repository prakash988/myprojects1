package com.bcpraha.prj.hdsm.bl.core.admin;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;

/**
 * <p>
 * Title: {@link BCcAdminSecurityResolver}
 * </p>
 * <p>
 * Description: Security resolver for administration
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
 * @date 22.10.2013 13:34:51
 */

@Service
public class BCcAdminSecurityResolver extends BCcCommonSecurityResolver<BCnAdminSecurityAction> implements BCiAdminSecurityResolver {

	@Override
	public Class<BCnAdminSecurityAction> getSecurityActionClass() {
		return BCnAdminSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionBenutzer aSessionBenutzer, Long aId, BCnAdminSecurityAction aSecurityAction) {

		if (BCnAdminSecurityAction.VIEW_BENUTZER_LIST.equals(aSecurityAction)) {
			return resolveBenutzerModificationPermissionLevel(aSessionBenutzer, aId);
		} else if (BCnAdminSecurityAction.MODIFY_BENUTZER.equals(aSecurityAction)) {
			return resolveBenutzerModificationPermissionLevel(aSessionBenutzer, aSessionBenutzer.getIdBenutzer());
		}
		else if (BCnAdminSecurityAction.VIEW_BENUTZER.equals(aSecurityAction)) {
			return resolveBenutzerListViewingPermissionLevel(aSessionBenutzer);
		}
		else if (BCnAdminSecurityAction.EXPORT_BENUTZER_LIST.equals(aSecurityAction)) {
			return resolveBenutzerListExportPermissionLevel(aSessionBenutzer);
		}

		throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionBenutzer aSessionBenutzer, BCnAdminSecurityAction aSecurityAction) {

		if (BCnAdminSecurityAction.VIEW_BENUTZER_LIST.equals(aSecurityAction)) {
			return resolveBenutzerListViewingPermissionLevel(aSessionBenutzer);
		}
		else if (BCnAdminSecurityAction.MODIFY_BENUTZER.equals(aSecurityAction)) {
			return resolveBenutzerModificationPermissionLevel(aSessionBenutzer, aSessionBenutzer.getIdBenutzer());
		}
		else if (BCnAdminSecurityAction.VIEW_BENUTZER.equals(aSecurityAction)) {
			return resolveBenutzerListViewingPermissionLevel(aSessionBenutzer);
		}
		else if (BCnAdminSecurityAction.EXPORT_BENUTZER_LIST.equals(aSecurityAction)) {
			return resolveBenutzerListExportPermissionLevel(aSessionBenutzer);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}

	}

	/* User management */

	@Override
	public BCnPermissionLevel resolveBenutzerListViewingPermissionLevel(BCiSessionBenutzer aSessionUser) {
		return resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.VIEW_BENUTZER_LIST);
	}

	@Override
	public BCnPermissionLevel resolveBenutzerCreationPermissionLevel(BCiSessionBenutzer aSessionUser) {
		return resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.MODIFY_BENUTZER);
	}

	@Override
	public BCnPermissionLevel resolveBenutzerListExportPermissionLevel(BCiSessionBenutzer aSessionUser) {
		return resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.EXPORT_BENUTZER_LIST);
	}

	@Override
	public BCnPermissionLevel resolveBenutzerModificationPermissionLevel(
			BCiSessionBenutzer aSessionUser, Long aUserId) {
		return  resolveBasicPermissionLevel(aSessionUser, BCnAdminSecurityAction.MODIFY_BENUTZER);
	}

}
