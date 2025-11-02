package com.bcpraha.prj.hdsm.bl.core.bluelinkaktivierungsrate;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;

/**
 * <p>
 * Title: {@link BCcBluelinkAktivierungsrateSecurityResolver}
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
 * @author radka.kolembusova
 * @date 28.06.2023
 */
@Service
public class BCcBluelinkAktivierungsrateSecurityResolver extends BCcCommonSecurityResolver<BCnBluelinkAktivierungsrateSecurityAction> implements
		BCiBluelinkAktivierungsrateSecurityResolver {

	@Override
	public Class<BCnBluelinkAktivierungsrateSecurityAction> getSecurityActionClass() {
		return BCnBluelinkAktivierungsrateSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionBenutzer aSessionUser, Long aLong, BCnBluelinkAktivierungsrateSecurityAction aSecurityAction) {
		throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionBenutzer aSessionUser, BCnBluelinkAktivierungsrateSecurityAction aSecurityAction) {

		if (BCnBluelinkAktivierungsrateSecurityAction.VIEW_BLUELINKAKTIVIERUNGSRATE_LIST.equals(aSecurityAction)) {
			return resolveBluelinkAktivierungsrateViewingPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveBluelinkAktivierungsrateViewingPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnBluelinkAktivierungsrateSecurityAction.VIEW_BLUELINKAKTIVIERUNGSRATE_LIST);
	}

}
