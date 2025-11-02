package com.bcpraha.prj.hdsm.bl.core.retailforecast;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.bl.core.system.BCiNachrichtSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.system.BCnNachrichtSecurityAction;

/**
 * <p>
 * Title: {@link BCcRetailForecastSecurityResolver}
 * </p>
 * <p>
 * Description: BCcRetailForecastSecurityResolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 05.10.2020 10:41
 */
@Service
public class BCcRetailForecastSecurityResolver extends BCcCommonSecurityResolver<BCnRetailForecastSecurityAction> implements BCiRetailForecastSecurityResolver {

	@Override
	public Class<BCnRetailForecastSecurityAction> getSecurityActionClass() {
		return BCnRetailForecastSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionBenutzer aSessionUser, Long aLong, BCnRetailForecastSecurityAction aSecurityAction) {
		throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionBenutzer aSessionUser, BCnRetailForecastSecurityAction aSecurityAction) {

		if (BCnRetailForecastSecurityAction.VIEW_VERTRIEBKANAL_LIST.equals(aSecurityAction)) {
			return resolveVertriebKanalViewingPermissionLevel(aSessionUser);
		}
		else if (BCnRetailForecastSecurityAction.MODIFY_VERTRIEBKANAL_LIST.equals(aSecurityAction)) {
			return resolveVertriebKanalModifingPermissionLevel(aSessionUser);
		}
		else if (BCnRetailForecastSecurityAction.VIEW_FORECAST_LIST.equals(aSecurityAction)) {
			return resolveForecastViewingPermissionLevel(aSessionUser);
		}
		else if (BCnRetailForecastSecurityAction.MODIFY_FORECAST_LIST.equals(aSecurityAction)) {
			return resolveForecastModifingPermissionLevel(aSessionUser);
		}
		else if (BCnRetailForecastSecurityAction.ABGABE_DLV.equals(aSecurityAction)) {
			return resolveForecastModifingPermissionLevel(aSessionUser);
		}
		else if (BCnRetailForecastSecurityAction.ZURUECK_DLV.equals(aSecurityAction)) {
			return resolveForecastModifingPermissionLevel(aSessionUser);
		}
		else if (BCnRetailForecastSecurityAction.ABGABE_RL.equals(aSecurityAction)) {
			return resolveForecastModifingPermissionLevel(aSessionUser);
		}
		else if (BCnRetailForecastSecurityAction.ZURUECK_RL.equals(aSecurityAction)) {
			return resolveForecastModifingPermissionLevel(aSessionUser);
		}
		else if (BCnRetailForecastSecurityAction.ABSCHLIESSEN.equals(aSecurityAction)) {
			return resolveForecastModifingPermissionLevel(aSessionUser);
		}
		else if (BCnRetailForecastSecurityAction.VIEW_RF_LIMIT_ZIEL_LIST.equals(aSecurityAction)) {
			return resolveRFLimitZielViewingPermissionLevel(aSessionUser);
		}
		else if (BCnRetailForecastSecurityAction.MODIFY_RF_LIMIT_ZIEL_LIST.equals(aSecurityAction)) {
			return resolveRFLimitZielModifingPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveVertriebKanalViewingPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnRetailForecastSecurityAction.VIEW_VERTRIEBKANAL_LIST);
	}

	@Override
	public BCnPermissionLevel resolveVertriebKanalModifingPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnRetailForecastSecurityAction.MODIFY_VERTRIEBKANAL_LIST);
	}

	@Override
	public BCnPermissionLevel resolveForecastViewingPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnRetailForecastSecurityAction.VIEW_FORECAST_LIST);
	}

	@Override
	public BCnPermissionLevel resolveForecastModifingPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnRetailForecastSecurityAction.MODIFY_FORECAST_LIST);
	}

	@Override
	public BCnPermissionLevel resolveForecastAbgabeDLV(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnRetailForecastSecurityAction.ABGABE_DLV);
	}

	@Override
	public	BCnPermissionLevel resolveForecastZurueckDLV(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnRetailForecastSecurityAction.ZURUECK_DLV);
	}

	@Override
	public	BCnPermissionLevel resolveForecastAbgabeRL(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnRetailForecastSecurityAction.ABGABE_RL);
	}

	@Override
	public BCnPermissionLevel resolveForecastZurueckRL(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnRetailForecastSecurityAction.ZURUECK_RL);
	}

	@Override
	public BCnPermissionLevel resolveForecastAbschliessen(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnRetailForecastSecurityAction.ABSCHLIESSEN);
	}

	@Override
	public BCnPermissionLevel resolveRFLimitZielViewingPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnRetailForecastSecurityAction.VIEW_RF_LIMIT_ZIEL_LIST);
	}

	@Override
	public BCnPermissionLevel resolveRFLimitZielModifingPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnRetailForecastSecurityAction.MODIFY_RF_LIMIT_ZIEL_LIST);
	}

	@Override
	public BCnPermissionLevel resolveRetailForecastPortletPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnRetailForecastSecurityAction.VIEW_FORECAST_LIST);
	}
}