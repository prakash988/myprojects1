package com.bcpraha.prj.hdsm.bl.core.penetrationsRate;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;

/**
 * <p>
 * Title: {@link BCcPenetrationsRateSecurityResolver}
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
public class BCcPenetrationsRateSecurityResolver extends BCcCommonSecurityResolver<BCnPenetrationsRateSecurityAction> implements
		BCiPenetrationsRateSecurityResolver {

	@Override
	public Class<BCnPenetrationsRateSecurityAction> getSecurityActionClass() {
		return BCnPenetrationsRateSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionBenutzer aSessionUser, Long aLong, BCnPenetrationsRateSecurityAction aSecurityAction) {
		throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionBenutzer aSessionUser, BCnPenetrationsRateSecurityAction aSecurityAction) {

		if (BCnPenetrationsRateSecurityAction.VIEW_PENETRATIONSRATE_LIST.equals(aSecurityAction)) {
			return resolvePenetrationsRateViewingPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolvePenetrationsRateViewingPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnPenetrationsRateSecurityAction.VIEW_PENETRATIONSRATE_LIST);
	}

}
