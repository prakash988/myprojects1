package com.bcpraha.prj.hdsm.bl.core.meinefzg;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;

/**
 * <p>
 * Title: {@link BCcMeineFzgSecurityResolver}
 * </p>
 * <p>
 * Description: Meine Fahrzeuge security resolver.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 29.10.2019 11:49:09
 */
@Service
public class BCcMeineFzgSecurityResolver extends BCcCommonSecurityResolver<BCnMeineFzgSecurityAction> implements
		BCiMeineFzgSecurityResolver {

	@Override
	public BCnPermissionLevel resolveMeineFahrzeugeViewBrowsePermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnMeineFzgSecurityAction.VIEW_BROWSE);
	}

	@Override
	public BCnPermissionLevel resolveMeineFahrzeugeExportBrowsePermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnMeineFzgSecurityAction.EXPORT_BROWSE);
	}

	@Override
	public BCnPermissionLevel resolveMeineFahrzeugePortletPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnMeineFzgSecurityAction.VIEW_MEINE_FAHRZEUGE_PORTLET);
	}

	@Override
	public BCnPermissionLevel resolveMeineFahrzeugeFilteringByRegionPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnMeineFzgSecurityAction.FILTER_BY_REGION_IN_PORTLET);
	}

	@Override
	public BCnPermissionLevel resolveMeineFahrzeugeFilteringByDistrictPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnMeineFzgSecurityAction.FILTER_BY_DISTRICT_IN_PORTLET);
	}

	@Override
	public BCnPermissionLevel resolveMeineFahrzeugeSearchHaendlerInPortletPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnMeineFzgSecurityAction.SEARCH_HAENDLER_IN_PORTLET);
	}

	@Override
	public Class<BCnMeineFzgSecurityAction> getSecurityActionClass() {
		return BCnMeineFzgSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionBenutzer aBCiSessionBenutzer, Long aLong, BCnMeineFzgSecurityAction aBCnMeineFzgSecurityAction) {
		return null;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionBenutzer aBCiSessionBenutzer, BCnMeineFzgSecurityAction aBCnMeineFzgSecurityAction) {
		if (BCnMeineFzgSecurityAction.VIEW_BROWSE.equals(aBCnMeineFzgSecurityAction)) {
			return resolveMeineFahrzeugeViewBrowsePermissionLevel(aBCiSessionBenutzer);
		} else if(BCnMeineFzgSecurityAction.EXPORT_BROWSE.equals(aBCnMeineFzgSecurityAction)) {
			return resolveMeineFahrzeugeExportBrowsePermissionLevel(aBCiSessionBenutzer);
		} else if (BCnMeineFzgSecurityAction.VIEW_MEINE_FAHRZEUGE_PORTLET.equals(aBCnMeineFzgSecurityAction)) {
			return resolveMeineFahrzeugePortletPermissionLevel(aBCiSessionBenutzer);
		} else if (BCnMeineFzgSecurityAction.FILTER_BY_REGION_IN_PORTLET.equals(aBCnMeineFzgSecurityAction)) {
			return resolveMeineFahrzeugeFilteringByRegionPermissionLevel(aBCiSessionBenutzer);
		} else if (BCnMeineFzgSecurityAction.FILTER_BY_DISTRICT_IN_PORTLET.equals(aBCnMeineFzgSecurityAction)) {
			return resolveMeineFahrzeugeFilteringByDistrictPermissionLevel(aBCiSessionBenutzer);
		} else if (BCnMeineFzgSecurityAction.SEARCH_HAENDLER_IN_PORTLET.equals(aBCnMeineFzgSecurityAction)) {
			return resolveMeineFahrzeugeSearchHaendlerInPortletPermissionLevel(aBCiSessionBenutzer);
		}	else {
			throw new IllegalArgumentException("Unknown security action [" + aBCnMeineFzgSecurityAction + "]!");
		}
	}

}
