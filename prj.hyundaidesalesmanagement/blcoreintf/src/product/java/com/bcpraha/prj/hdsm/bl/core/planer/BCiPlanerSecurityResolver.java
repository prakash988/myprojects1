package com.bcpraha.prj.hdsm.bl.core.planer;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;

/**
 * <p>
 * Title: {@link BCiPlanerSecurityResolver}
 * </p>
 * <p>
 * Description: Dealer security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 4481 $
 * @date 9.2.2013 18:55:13
 */
public interface BCiPlanerSecurityResolver extends BCiCommonSecurityResolver<BCnPlanerSecurityAction> {

	/**
	 * Resolves permission level for haendlers exporting
	 *
	 * @param aSessionBenutzer Session benutzer
	 * @return permission level for haendlers export
	 */
	BCnPermissionLevel resolvePlanerListViewingPermissionLevel(BCiSessionBenutzer aSessionBenutzer);

	/**
	 * Resolves permission level for Planer detail
	 *
	 * @param aSessionBenutzer Session benutzer
	 * @return permission level for haendlers export
	 */
	BCnPermissionLevel resolvePlanerDetailViewingPermissionLevel(BCiSessionBenutzer aSessionBenutzer);

	/**
	 * Resolves permission level for haendlers exporting
	 *
	 * @param aSessionBenutzer Session benutzer
	 * @return permission level for haendlers export
	 */
	BCnPermissionLevel resolvePlanerListExportPermissionLevel(BCiSessionBenutzer aSessionBenutzer);


	/**
	 * Resolves permission level for modify haendler
	 *
	 * @param aSessionBenutzer Session benutzer
	 * @return permission level for haendlers export
	 */
	BCnPermissionLevel resolveModifyPlanerPermissionLevel(BCiSessionBenutzer aSessionBenutzer);

	/**
	 * Resolves permission level for creating Ausnahmegenehmigung
	 *
	 * @param aSessionBenutzer Session benutzer
	 * @return permission level for haendlers export
	 */
	BCnPermissionLevel resolvePlanerCreateAusnahmegenehmigungPermissionLevel(BCiSessionBenutzer aSessionBenutzer);

	/**
	 * Resolves permission level for viewing Ausnahmegenehmigung
	 *
	 * @param aSessionBenutzer Session benutzer
	 * @return permission level for haendlers export
	 */
	BCnPermissionLevel resolvePlanerViewAusnahmegenehmigungPermissionLevel(BCiSessionBenutzer aSessionBenutzer);

	/**
	 * Resolves permission level for modifying Ausnahmegenehmigung
	 *
	 * @param aSessionBenutzer Session benutzer
	 * @return permission level for haendlers export
	 */
	BCnPermissionLevel resolvePlanerModifyAusnahmegenehmigungPermissionLevel(BCiSessionBenutzer aSessionBenutzer, Boolean aIsHauptPoolingOrHauptDealerGroupOrSingle);

	/**
	 * Resolves permission level for modifying JVZ
	 *
	 * @param aSessionBenutzer Session benutzer
	 * @return permission level for JVZ
	 */
	BCnPermissionLevel resolvePlanerModifyJvzPermissionLevel(BCiSessionBenutzer aSessionBenutzer);

	/**
	 * Resolves permission level for searching of haendler in portlet
	 *
	 * @param aSessionBenutzer Session benutzer
	 * @return permission level for searching of haendler in portlet
	 */
	BCnPermissionLevel resolvePortletSearchHaendlerPermissionLevel(BCiSessionBenutzer aSessionBenutzer);

	/**
	 * Resolve permission level for LW-Planer report generation
	 * @param aSessionUser session
	 * @return BCnPermissionLevel
	 */
	BCnPermissionLevel resolvePlanerReportGenerationPermissionLevel(BCiSessionBenutzer aSessionUser);
}
