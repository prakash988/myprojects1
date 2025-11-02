package com.bcpraha.prj.hdsm.bl.core.anfrage;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;

/**
 * <p>
 * Title: {@link BCcAnfrageSecurityResolver}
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
 * @date 19-05-2023 10:22
 */
@Service
public class BCcAnfrageSecurityResolver extends BCcCommonSecurityResolver<BCnAnfrageSecurityAction> implements BCiAnfrageSecurityResolver {

	@Override
	public Class<BCnAnfrageSecurityAction> getSecurityActionClass() {
		return BCnAnfrageSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionBenutzer aSessionUser, Long aDataId, BCnAnfrageSecurityAction aSecurityAction) {
		throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionBenutzer aSessionUser, BCnAnfrageSecurityAction aSecurityAction) {

		if (BCnAnfrageSecurityAction.VIEW_ANFRAGE_LIST.equals(aSecurityAction)) {
			return resolveAnfrageViewingPermissionLevel(aSessionUser);
		}
		if (BCnAnfrageSecurityAction.MODIFY_ANFRAGE.equals(aSecurityAction)) {
			return resolveAnfrageModifyPermissionLevel(aSessionUser);
		}
		if (BCnAnfrageSecurityAction.DELETE_ANFRAGE.equals(aSecurityAction)) {
			return resolveAnfrageDeletePermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveAnfrageViewingPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnAnfrageSecurityAction.VIEW_ANFRAGE_LIST);
	}

	@Override
	public BCnPermissionLevel resolveAnfrageModifyPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnAnfrageSecurityAction.MODIFY_ANFRAGE);
	}

	@Override
	public BCnPermissionLevel resolveAnfrageDeletePermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnAnfrageSecurityAction.DELETE_ANFRAGE);
	}
}
