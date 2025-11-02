package com.bcpraha.prj.hdsm.bl.core.kundenauftragsbank;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;

/**
 * <p>
 * Title: {@link BCcKundenauftragsbankSecurityResolver}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 26.10.2022 11:46
 */
@Service
public class BCcKundenauftragsbankSecurityResolver extends BCcCommonSecurityResolver<BCnKundenauftragsbankSecurityAction> implements BCiKundenauftragsbankSecurityResolver {

	@Override
	public Class<BCnKundenauftragsbankSecurityAction> getSecurityActionClass() {
		return BCnKundenauftragsbankSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionBenutzer aSessionUser, Long aLong, BCnKundenauftragsbankSecurityAction aSecurityAction) {
		throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionBenutzer aSessionUser, BCnKundenauftragsbankSecurityAction aSecurityAction) {

		if (BCnKundenauftragsbankSecurityAction.VIEW_KUNDENAUFTRAGSBANK_LIST.equals(aSecurityAction)) {
			return resolveKundenauftragsbankViewingPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveKundenauftragsbankViewingPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnKundenauftragsbankSecurityAction.VIEW_KUNDENAUFTRAGSBANK_LIST);
	}

}
