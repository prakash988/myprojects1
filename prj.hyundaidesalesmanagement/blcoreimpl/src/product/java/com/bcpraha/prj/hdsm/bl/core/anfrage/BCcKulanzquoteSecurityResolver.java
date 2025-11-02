package com.bcpraha.prj.hdsm.bl.core.anfrage;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;

/**
 * <p>
 * Title: {@link BCcKulanzquoteSecurityResolver}
 * </p>
 * <p>
 * Description: Kulanzquote Security Resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 29-05-2023 09:21
 */
@Service
public class BCcKulanzquoteSecurityResolver extends BCcCommonSecurityResolver<BCnKulanzquoteSecurityAction> implements BCiKulanzquoteSecurityResolver{
	@Override
	public BCnPermissionLevel resolveKulanzquoteViewingPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnKulanzquoteSecurityAction.VIEW_KULANZQUOTE_LIST);
	}

	@Override
	public Class<BCnKulanzquoteSecurityAction> getSecurityActionClass() {
		return BCnKulanzquoteSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionBenutzer aSessionUser, Long aDataId, BCnKulanzquoteSecurityAction aSecurityAction) {
		throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionBenutzer aSessionUser, BCnKulanzquoteSecurityAction aSecurityAction) {
		if (BCnKulanzquoteSecurityAction.VIEW_KULANZQUOTE_LIST.equals(aSecurityAction)) {
			return resolveKulanzquoteViewingPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}
}
