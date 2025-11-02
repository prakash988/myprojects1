package com.bcpraha.prj.hdsm.bl.core.retailforecast;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;

/**
 * <p>
 * Title: {@link BCiRetailForecastSecurityResolver}
 * </p>
 * <p>
 * Description: BCiRetailForecastSecurityResolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 05.10.2020 10:32
 */
public interface BCiRetailForecastSecurityResolver extends BCiCommonSecurityResolver<BCnRetailForecastSecurityAction> {

	/**
	 * Resolves permission level for VertriebKanal
	 *
	 * @param aSessionBenutzer Session benutzer
	 * @return permission level for view VertriebKanal
	 */
	BCnPermissionLevel resolveVertriebKanalViewingPermissionLevel(BCiSessionBenutzer aSessionBenutzer);

	/**
	 * Resolves permission level for modify VertriebKanal
	 *
	 * @param aSessionBenutzer Session benutzer
	 * @return permission level for modify VertriebKanal
	 */
	BCnPermissionLevel resolveVertriebKanalModifingPermissionLevel(BCiSessionBenutzer aSessionBenutzer);

	/**
	 * Resolves permission level for forecast
	 *
	 * @param aSessionBenutzer Session benutzer
	 * @return permission level for view forecast
	 */
	BCnPermissionLevel resolveForecastViewingPermissionLevel(BCiSessionBenutzer aSessionBenutzer);

	/**
	 * Resolves permission level for modify forecast
	 *
	 * @param aSessionBenutzer Session benutzer
	 * @return permission level for modify forecast
	 */
	BCnPermissionLevel resolveForecastModifingPermissionLevel(BCiSessionBenutzer aSessionBenutzer);


	/**
	 * Resolves permission level for modify forecast - AbgabeDLV
	 *
	 * @param aSessionBenutzer Session benutzer
	 * @return permission level for AbgabeDLV
	 */
	BCnPermissionLevel resolveForecastAbgabeDLV(BCiSessionBenutzer aSessionBenutzer);

	/**
	 * Resolves permission level for modify forecast - ZurueckDLV
	 *
	 * @param aSessionBenutzer Session benutzer
	 * @return permission level for ZurueckDLV
	 */
	BCnPermissionLevel resolveForecastZurueckDLV(BCiSessionBenutzer aSessionBenutzer);

	/**
	 * Resolves permission level for modify forecast - AbgabeRL
	 *
	 * @param aSessionBenutzer Session benutzer
	 * @return permission level for AbgabeRL
	 */
	BCnPermissionLevel resolveForecastAbgabeRL(BCiSessionBenutzer aSessionBenutzer);

	/**
	 * Resolves permission level for modify forecast - ZurueckRL
	 *
	 * @param aSessionBenutzer Session benutzer
	 * @return permission level for ZurueckRL
	 */
	BCnPermissionLevel resolveForecastZurueckRL(BCiSessionBenutzer aSessionBenutzer);

	/**
	 * Resolves permission level for modify forecast - Abschliessen
	 *
	 * @param aSessionBenutzer Session benutzer
	 * @return permission level for Abschliessen
	 */
	BCnPermissionLevel resolveForecastAbschliessen(BCiSessionBenutzer aSessionBenutzer);

	/**
	 * Resolves permission level for RFLimitZiel
	 *
	 * @param aSessionBenutzer Session benutzer
	 * @return permission level for view RFLimitZiel
	 */
	BCnPermissionLevel resolveRFLimitZielViewingPermissionLevel(BCiSessionBenutzer aSessionBenutzer);

	/**
	 * Resolves permission level for modify RFLimitZiel
	 *
	 * @param aSessionBenutzer Session benutzer
	 * @return permission level for modify RFLimitZiel
	 */
	BCnPermissionLevel resolveRFLimitZielModifingPermissionLevel(BCiSessionBenutzer aSessionBenutzer);

	/**
	 * Resolves permission level for the Retail Forecasting portlet viewing
	 *
	 * @param aSessionBenutzer Session user
	 * @return permission level for the Retail Forecasting portlet viewing
	 */
	BCnPermissionLevel resolveRetailForecastPortletPermissionLevel(BCiSessionBenutzer aSessionBenutzer);
}
