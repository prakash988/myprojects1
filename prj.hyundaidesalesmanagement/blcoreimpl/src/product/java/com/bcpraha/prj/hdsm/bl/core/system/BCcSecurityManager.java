package com.bcpraha.prj.hdsm.bl.core.system;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;
import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.lib.customers.common.quartz.bl.common.job.BCnQuartzSecurityAction;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonConsts;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMandant;
import com.bcpraha.prj.hdsm.bl.core.admin.BCnAdminSecurityAction;
import com.bcpraha.prj.hdsm.bl.core.anfrage.BCnAnfrageSecurityAction;
import com.bcpraha.prj.hdsm.bl.core.anfrage.BCnKulanzquoteSecurityAction;
import com.bcpraha.prj.hdsm.bl.core.bluelinkaktivierungsrate.BCnBluelinkAktivierungsrateSecurityAction;
import com.bcpraha.prj.hdsm.bl.core.haendler.BCnHaendlerSecurityAction;
import com.bcpraha.prj.hdsm.bl.core.anfrage.BCnAnfrageAnlassSecurityAction;
import com.bcpraha.prj.hdsm.bl.core.kundenauftragsbank.BCnKundenauftragsbankSecurityAction;
import com.bcpraha.prj.hdsm.bl.core.meinefzg.BCnMeineFzgSecurityAction;
import com.bcpraha.prj.hdsm.bl.core.penetrationsRate.BCnPenetrationsRateSecurityAction;
import com.bcpraha.prj.hdsm.bl.core.planer.BCnPlanerSecurityAction;
import com.bcpraha.prj.hdsm.bl.core.reportarchiv.BCnReportArchivSecurityAction;
import com.bcpraha.prj.hdsm.bl.core.retailforecast.BCnRetailForecastSecurityAction;
import com.bcpraha.prj.hdsm.bl.core.vbmonitor.BCnVbMonitorSecurityAction;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerEO;

/**
 * <p>
 * Title: {@link BCcSecurityManager}
 * </p>
 * <p>
 * Description: Security manager
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev:$
 * @date 4.2.2013 18:29:04
 */
public class BCcSecurityManager implements BCiSecurityManager, Serializable {

	private static final long serialVersionUID = 2321542639488055428L;

	private Map<BCiSecurityAction, Boolean> securityActionMap;

	/**
	 * Constructs {@link BCcSecurityManager}
	 *
	 * @param aUserRole User role
	 * @param aMandant Mandant (ignored)
	 * @param aBenutzerEO benutzer
	 */
	public BCcSecurityManager(
			BCnBenutzerRolle aUserRole,
			BCnMandant aMandant,
			BCcBenutzerEO aBenutzerEO) {
		super();

		initializeSecurityActions(aUserRole, aBenutzerEO);
	}

	@Override
	public final boolean isPossibleTo(BCiSecurityAction... aSecurityActions) {
		if (aSecurityActions == null) {
			throw new IllegalArgumentException("Security actions must be specified [null]!");
		}
		if (aSecurityActions.length == 0) {
			throw new IllegalArgumentException("Security actions must be specified [empty array]!");
		}

		for (BCiSecurityAction securityAction : aSecurityActions) {
			Boolean value = securityActionMap.get(securityAction);
			if (value == null) {
				throw new IllegalStateException("Unknown security action [" + securityAction + "]!");
			}
			if (Boolean.FALSE.equals(value)) {
				return false;
			}
		}

		return true;
	}

	/**
	 * Initializes security actions
	 *
	 * @param aUserRole the user role
	 */
	private void initializeSecurityActions(BCnBenutzerRolle aUserRole, BCcBenutzerEO aBenutzerEO) {

		securityActionMap = new HashMap<>();

		boolean isForInternalAdmin = BCnBenutzerRolle.INTERNAL_DEPARTMENTS_ADMIN.equals(aUserRole);
		boolean isForInternalPraemien = BCnBenutzerRolle.INTERNAL_DEPARTMENTS_PRAEMIEN.equals(aUserRole);
		boolean isForInternalAdminOrInternalPraemien = BCnBenutzerRolle.INTERNAL_DEPARTMENTS_ADMIN.equals(aUserRole) || BCnBenutzerRolle.INTERNAL_DEPARTMENTS_PRAEMIEN.equals(aUserRole);
		boolean isForSysAdminOrInternalAdmin = BCnBenutzerRolle.SYS_ADM.equals(aUserRole) || isForInternalAdmin;
		boolean isForAllRolesButNotDealer = BCnBenutzerRolle.REGION_DIRECTOR.equals(aUserRole)
				|| BCnBenutzerRolle.DISTRICT_DIRECTOR.equals(aUserRole)
				|| BCnBenutzerRolle.INTERNAL_DEPARTMENTS_READ_ONLY.equals(aUserRole)
				|| isForSysAdminOrInternalAdmin
				|| isForInternalPraemien;

		boolean isForAllRoles = BCnBenutzerRolle.DEALER.equals(aUserRole)
				|| isForAllRolesButNotDealer;

		boolean isForDealerOnly = BCnBenutzerRolle.DEALER.equals(aUserRole);
		boolean isForDealerOrInternalAdmin = isForDealerOnly || isForInternalAdmin;
		boolean isRetailForecastViewing = isForAllRolesButNotDealer;

		//boolean isKundenauftragsbankViewing = isForAllRoles;
		//boolean isKundenauftragsbankViewing = false;
		boolean isKundenauftragsbankViewing = isForAllRolesButNotDealer;


		boolean isRetailForecastModify = isForSysAdminOrInternalAdmin
				//|| BCnBenutzerRolle.DEALER.equals(aUserRole)
				|| BCnBenutzerRolle.DISTRICT_DIRECTOR.equals(aUserRole)
				|| BCnBenutzerRolle.REGION_DIRECTOR.equals(aUserRole);
		boolean isRetailForecastKanaleViewing = isForSysAdminOrInternalAdmin
				|| BCnBenutzerRolle.INTERNAL_DEPARTMENTS_READ_ONLY.equals(aUserRole);
		boolean isForAdminOrRegionDirectorOrDistriktDirector = isForSysAdminOrInternalAdmin
				|| BCnBenutzerRolle.REGION_DIRECTOR.equals(aUserRole)
				|| BCnBenutzerRolle.DISTRICT_DIRECTOR.equals(aUserRole);
		boolean isForAdminOrRegionDirector = isForSysAdminOrInternalAdmin || BCnBenutzerRolle.REGION_DIRECTOR.equals(aUserRole);
		boolean isForInternalAdminOrRegionDirectorOrDistriktDirectorOrInternalPraemien = isForInternalAdmin ||isForInternalPraemien
				|| BCnBenutzerRolle.REGION_DIRECTOR.equals(aUserRole)
				|| BCnBenutzerRolle.DISTRICT_DIRECTOR.equals(aUserRole);


		boolean isBluelinkAktivierungsrateViewing = isForAllRoles;
		boolean isPenetrationsRateViewing = isForAllRoles;
		//boolean isPenetrationsRateViewing = false;

		securityActionMap.put(BCnAdminSecurityAction.VIEW_BENUTZER_LIST, isForSysAdminOrInternalAdmin);
		securityActionMap.put(BCnAdminSecurityAction.EXPORT_BENUTZER_LIST, isForSysAdminOrInternalAdmin);
		securityActionMap.put(BCnAdminSecurityAction.VIEW_BENUTZER, isForSysAdminOrInternalAdmin);
		securityActionMap.put(BCnAdminSecurityAction.MODIFY_BENUTZER, isForSysAdminOrInternalAdmin);
		securityActionMap.put(BCnAdminSecurityAction.DELETE_BENUTZER, false);

		///////////////////////////////////////////////////////////////////////////
		// Händler
		///////////////////////////////////////////////////////////////////////////

		securityActionMap.put(BCnHaendlerSecurityAction.VIEW_HAENDLER_LIST, isForAllRolesButNotDealer);
		securityActionMap.put(BCnHaendlerSecurityAction.EXPORT_HAENDLER_LIST, isForAllRolesButNotDealer);
		securityActionMap.put(BCnHaendlerSecurityAction.VIEW_HAENDLER, isForAllRoles);
		securityActionMap.put(BCnHaendlerSecurityAction.MODIFY_HAENDLER_EMAILBENACHRICHTIGUNG, isForDealerOrInternalAdmin);
		securityActionMap.put(BCnHaendlerSecurityAction.DELETE_HAENDLER, false);

		///////////////////////////////////////////////////////////////////////////
		// Planer
		///////////////////////////////////////////////////////////////////////////

		securityActionMap.put(BCnPlanerSecurityAction.LW_VIEW_PLANER_LIST, isForAllRolesButNotDealer && BCsCommonConsts.LW_PLANNER_ENABLED);
		securityActionMap.put(BCnPlanerSecurityAction.LW_VIEW_PLANER_DETAIL, true && BCsCommonConsts.LW_PLANNER_ENABLED);

		securityActionMap.put(BCnPlanerSecurityAction.AUSSTELLUNGSFAHRZEUG_VIEW_PLANER_LIST, false);
		securityActionMap.put(BCnPlanerSecurityAction.AUSSTELLUNGSFAHRZEUG_VIEW_PLANER_DETAIL, false);

		securityActionMap.put(BCnPlanerSecurityAction.VIEW_PLANER_LIST, isForAllRolesButNotDealer);
		securityActionMap.put(BCnPlanerSecurityAction.EXPORT_PLANER_LIST, isForAllRolesButNotDealer);
		securityActionMap.put(BCnPlanerSecurityAction.MODIFY_PLANER, isForAllRolesButNotDealer);
		securityActionMap.put(BCnPlanerSecurityAction.VIEW_PLANER_DETAIL, true);
		securityActionMap.put(BCnPlanerSecurityAction.SEARCH_HAENDLER_IN_PORTLET, isForAllRolesButNotDealer);
		securityActionMap.put(BCnPlanerSecurityAction.CREATE_AUSNAHMEGENEHMIGUNG, isForInternalAdminOrInternalPraemien);
		securityActionMap.put(BCnPlanerSecurityAction.VIEW_AUSNAHMEGENEHMIGUNG, isForInternalAdminOrRegionDirectorOrDistriktDirectorOrInternalPraemien);
		securityActionMap.put(BCnPlanerSecurityAction.MODIFY_AUSNAHMEGENEHMIGUNG, isForInternalAdminOrInternalPraemien);

		securityActionMap.put(BCnPlanerSecurityAction.MODIFY_JVZ, isForInternalAdmin);

		securityActionMap.put(BCnPlanerSecurityAction.PLANER_REPORT_GENERATION, isForSysAdminOrInternalAdmin);

		///////////////////////////////////////////////////////////////////////////
		// VB monitor
		///////////////////////////////////////////////////////////////////////////

		boolean viewVbMonitorList = isForAllRolesButNotDealer;

		// temporary menu item deactivation (the following line)
		viewVbMonitorList = false;

		securityActionMap.put(BCnVbMonitorSecurityAction.VIEW_VB_MONITOR_LIST, viewVbMonitorList);
		securityActionMap.put(BCnVbMonitorSecurityAction.EXPORT_VB_MONITOR_LIST, viewVbMonitorList);
		securityActionMap.put(BCnVbMonitorSecurityAction.VIEW_IHRE_EINSTUFUNG, viewVbMonitorList);
		securityActionMap.put(BCnVbMonitorSecurityAction.MODIFY_JVZ, isForInternalAdmin);

		///////////////////////////////////////////////////////////////////////////
		// Report Archiv
		///////////////////////////////////////////////////////////////////////////

		boolean viewReportArchiv = isForAllRolesButNotDealer;

		securityActionMap.put(BCnReportArchivSecurityAction.VIEW_REPORT_ARCHIV_LIST, viewReportArchiv);
		securityActionMap.put(BCnReportArchivSecurityAction.EXPORT_REPORT_ARCHIV, viewReportArchiv);
		securityActionMap.put(BCnReportArchivSecurityAction.VIEW_REPORT_ARCHIV_PORTLET, viewReportArchiv);

		///////////////////////////////////////////////////////////////////////////
		// Meine Fahrzeuge
		///////////////////////////////////////////////////////////////////////////

		boolean viewMeineFahrzeuge = isForAllRolesButNotDealer; // temporary request from HMD, later it will be changed to isForAllRoles;

		/////////////////////////////////////////////
		// HMDSMS-437 Temporally added permission only for Hdl. 2005
		if (aBenutzerEO.getHandler() != null) {
			viewMeineFahrzeuge = viewMeineFahrzeuge || (aBenutzerEO.getHandler().getNummer().equals("2005"));
		}
		/////////////////////////////////////////////

		securityActionMap.put(BCnMeineFzgSecurityAction.VIEW_BROWSE, viewMeineFahrzeuge);
		securityActionMap.put(BCnMeineFzgSecurityAction.EXPORT_BROWSE, viewMeineFahrzeuge);
		securityActionMap.put(BCnMeineFzgSecurityAction.VIEW_MEINE_FAHRZEUGE_PORTLET, viewMeineFahrzeuge);
		securityActionMap.put(BCnMeineFzgSecurityAction.FILTER_BY_REGION_IN_PORTLET, isForAllRolesButNotDealer);
		securityActionMap.put(BCnMeineFzgSecurityAction.FILTER_BY_DISTRICT_IN_PORTLET, isForAllRolesButNotDealer);
		securityActionMap.put(BCnMeineFzgSecurityAction.SEARCH_HAENDLER_IN_PORTLET, viewMeineFahrzeuge);


		///////////////////////////////////////////////////////////////////////////
		// Nachricht
		///////////////////////////////////////////////////////////////////////////
		securityActionMap.put(BCnNachrichtSecurityAction.VIEW_NACHRICHT, isForSysAdminOrInternalAdmin);
		securityActionMap.put(BCnNachrichtSecurityAction.MODIFY_NACHRICHT, isForSysAdminOrInternalAdmin);

		///////////////////////////////////////////////////////////////////////////
		// RetailForecast
		///////////////////////////////////////////////////////////////////////////
		securityActionMap.put(BCnRetailForecastSecurityAction.VIEW_VERTRIEBKANAL_LIST, isRetailForecastKanaleViewing);
		securityActionMap.put(BCnRetailForecastSecurityAction.MODIFY_VERTRIEBKANAL_LIST, isForSysAdminOrInternalAdmin);
		securityActionMap.put(BCnRetailForecastSecurityAction.VIEW_FORECAST_LIST, isRetailForecastViewing);
		securityActionMap.put(BCnRetailForecastSecurityAction.MODIFY_FORECAST_LIST, isRetailForecastModify);
		securityActionMap.put(BCnRetailForecastSecurityAction.ABGABE_DLV, isForAdminOrRegionDirectorOrDistriktDirector);
		securityActionMap.put(BCnRetailForecastSecurityAction.ZURUECK_DLV, isForAdminOrRegionDirector);
		securityActionMap.put(BCnRetailForecastSecurityAction.ABGABE_RL, isForAdminOrRegionDirector);
		securityActionMap.put(BCnRetailForecastSecurityAction.ZURUECK_RL, isForSysAdminOrInternalAdmin);
		securityActionMap.put(BCnRetailForecastSecurityAction.ABSCHLIESSEN, isForSysAdminOrInternalAdmin);
		securityActionMap.put(BCnRetailForecastSecurityAction.VIEW_RF_LIMIT_ZIEL_LIST, isRetailForecastKanaleViewing);
		securityActionMap.put(BCnRetailForecastSecurityAction.MODIFY_RF_LIMIT_ZIEL_LIST, isForSysAdminOrInternalAdmin);

		///////////////////////////////////////////////////////////////////////////
		// Kundenauftragsbank
		///////////////////////////////////////////////////////////////////////////
		securityActionMap.put(BCnKundenauftragsbankSecurityAction.VIEW_KUNDENAUFTRAGSBANK_LIST, isKundenauftragsbankViewing);

		///////////////////////////////////////////////////////////////////////////
		// Quartz
		///////////////////////////////////////////////////////////////////////////
		securityActionMap.put(BCnQuartzSecurityAction.VIEW_QUARTZ_JOB_LIST, isForSysAdminOrInternalAdmin);
		securityActionMap.put(BCnQuartzSecurityAction.VIEW_QUARTZ_JOB, isForSysAdminOrInternalAdmin);
		securityActionMap.put(BCnQuartzSecurityAction.MODIFY_QUARTZ_JOB, isForSysAdminOrInternalAdmin);
		securityActionMap.put(BCnQuartzSecurityAction.EXECUTE_QUARTZ_JOB, isForSysAdminOrInternalAdmin);

		///////////////////////////////////////////////////////////////////////////
		// AnfrageAnlass
		///////////////////////////////////////////////////////////////////////////
		securityActionMap.put(BCnAnfrageAnlassSecurityAction.VIEW_ANFRAGE_ANLASS_LIST, isForAllRolesButNotDealer);
		securityActionMap.put(BCnAnfrageAnlassSecurityAction.MODIFY_ANFRAGE_ANLASS, isForAllRolesButNotDealer);
		securityActionMap.put(BCnAnfrageAnlassSecurityAction.DELETE_ANFRAGE_ANLASS, isForAllRolesButNotDealer);

		///////////////////////////////////////////////////////////////////////////
		// Anfrage
		///////////////////////////////////////////////////////////////////////////
		securityActionMap.put(BCnAnfrageSecurityAction.VIEW_ANFRAGE_LIST, isForAllRoles);
		securityActionMap.put(BCnAnfrageSecurityAction.MODIFY_ANFRAGE, isForAllRoles);
		securityActionMap.put(BCnAnfrageSecurityAction.DELETE_ANFRAGE, isForAllRoles);

		///////////////////////////////////////////////////////////////////////////
		// Kulanzquote
		///////////////////////////////////////////////////////////////////////////
		securityActionMap.put(BCnKulanzquoteSecurityAction.VIEW_KULANZQUOTE_LIST, isForAllRoles);

		///////////////////////////////////////////////////////////////////////////
		// BluelinkAktivierungsrate
		///////////////////////////////////////////////////////////////////////////
		securityActionMap.put(BCnBluelinkAktivierungsrateSecurityAction.VIEW_BLUELINKAKTIVIERUNGSRATE_LIST, isBluelinkAktivierungsrateViewing);

		securityActionMap.put(BCnPenetrationsRateSecurityAction.VIEW_PENETRATIONSRATE_LIST, isPenetrationsRateViewing);
	}




}
