package com.bcpraha.prj.hdsm.bl.core.system;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;

/**
 * <p>
 * Title: {@link BCcNachrichtSecurityResolver}
 * </p>
 * <p>
 * Description: BCcNachrichtSecurityResolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 7/1/2020 12:35 PM
 */
@Service
public class BCcNachrichtSecurityResolver extends BCcCommonSecurityResolver<BCnNachrichtSecurityAction>	implements BCiNachrichtSecurityResolver {

	@Override
	public Class<BCnNachrichtSecurityAction> getSecurityActionClass() {
		return BCnNachrichtSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionBenutzer aSessionUser, Long aDataId, BCnNachrichtSecurityAction aSecurityAction) {
		throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionBenutzer aSessionUser, BCnNachrichtSecurityAction aSecurityAction) {

		if (BCnNachrichtSecurityAction.VIEW_NACHRICHT.equals(aSecurityAction)) {
			return resolveNachrichtViewingPermissionLevel(aSessionUser);
		}
		else if (BCnNachrichtSecurityAction.MODIFY_NACHRICHT.equals(aSecurityAction)) {
			return resolveNachrichtModifingPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveNachrichtViewingPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnNachrichtSecurityAction.VIEW_NACHRICHT);
	}

	@Override
	public BCnPermissionLevel resolveNachrichtModifingPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnNachrichtSecurityAction.MODIFY_NACHRICHT);
	}
}
