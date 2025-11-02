package com.bcpraha.prj.hdsm.bl.core.meinefzg;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;

/**
 * <p>
 * Title: {@link BCiMeineFzgSecurityResolver}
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
 * @date 29.10.2019 11:46:55
 */
public interface BCiMeineFzgSecurityResolver extends BCiCommonSecurityResolver<BCnMeineFzgSecurityAction> {

	/**
	 * Resolves permission level for the Meine Fahrzeuge browse viewing
	 *
	 * @param aSessionBenutzer Session user
	 * @return permission level for the Meine Fahrzeuge browse viewing
	 */
	BCnPermissionLevel resolveMeineFahrzeugeViewBrowsePermissionLevel(BCiSessionBenutzer aSessionBenutzer);

	/**
	 * Resolves permission level for the Meine Fahrzeuge browse list exporting
	 *
	 * @param aSessionBenutzer Session user
	 * @return permission level for the Meine Fahrzeuge browse list exporting
	 */
	BCnPermissionLevel resolveMeineFahrzeugeExportBrowsePermissionLevel(BCiSessionBenutzer aSessionBenutzer);

	/**
	 * Resolves permission level for the Meine Fahrzeuge portlet viewing
	 *
	 * @param aSessionBenutzer Session user
	 * @return permission level for the Meine Fahrzeuge portlet viewing
	 */
	BCnPermissionLevel resolveMeineFahrzeugePortletPermissionLevel(BCiSessionBenutzer aSessionBenutzer);

	/**
	 * Resolves permission level for the filtering by Region in Meine Fahrzeuge portlet
	 *
	 * @param aSessionBenutzer Session user
	 * @return permission level for filtering in the Meine Fahrzeuge portlet
	 */
	BCnPermissionLevel resolveMeineFahrzeugeFilteringByRegionPermissionLevel(BCiSessionBenutzer aSessionBenutzer);

	/**
	 * Resolves permission level for the filtering by District in Meine Fahrzeuge portlet
	 *
	 * @param aSessionBenutzer Session user
	 * @return permission level for filtering in the Meine Fahrzeuge portlet
	 */
	BCnPermissionLevel resolveMeineFahrzeugeFilteringByDistrictPermissionLevel(BCiSessionBenutzer aSessionBenutzer);

	/**
	 * Resolves permission level for searching haendler in Meine Fahrzeuge portlet
	 *
	 * @param aSessionBenutzer Session user
	 * @return permission level for searching in the Meine Fahrzeuge portlet
	 */
	BCnPermissionLevel 	resolveMeineFahrzeugeSearchHaendlerInPortletPermissionLevel(BCiSessionBenutzer aSessionBenutzer);

}
