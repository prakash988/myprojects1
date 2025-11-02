package com.bcpraha.prj.hdsm.bl.core.benutzer;

import com.bcpraha.prj.hdsm.bl.common.system.*;
import com.bcpraha.prj.hdsm.bl.core.anfrage.BCnAnfrageAnlassSecurityAction;
import static com.bcpraha.prj.hdsm.bl.common.system.BCnPenetrationsRateRecht.BROWSE;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.system.BCnAusstellungsfahrzeugPlanerRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBluelinkAktivierungsrateRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnFbcVfwPlanerRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnHaendlerRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnKundenauftragsbankRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnLwPlanerRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMeineFahrzeugeRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnPenetrationsRateRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnReportArchivRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnRetailForecastErfassungRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnRetailForecastUebersichRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnRetailForecastVertriebKanalRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnRetailForecastLimitZielRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnVbMonitorRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnVfwFillialenPlanerRecht;
import com.bcpraha.prj.hdsm.bl.common.system.BCnVfwPlanerRecht;
import com.bcpraha.prj.hdsm.bl.core.bluelinkaktivierungsrate.BCnBluelinkAktivierungsrateSecurityAction;
import com.bcpraha.prj.hdsm.bl.core.anfrage.BCnAnfrageSecurityAction;
import com.bcpraha.prj.hdsm.bl.core.anfrage.BCnKulanzquoteSecurityAction;
import com.bcpraha.prj.hdsm.bl.core.kundenauftragsbank.BCnKundenauftragsbankSecurityAction;
import com.bcpraha.prj.hdsm.bl.core.admin.BCnAdminSecurityAction;
import com.bcpraha.prj.hdsm.bl.core.common.BCsRechtHelper;
import com.bcpraha.prj.hdsm.bl.core.haendler.BCnHaendlerSecurityAction;
import com.bcpraha.prj.hdsm.bl.core.meinefzg.BCnMeineFzgSecurityAction;
import com.bcpraha.prj.hdsm.bl.core.penetrationsRate.BCnPenetrationsRateSecurityAction;
import com.bcpraha.prj.hdsm.bl.core.planer.BCnPlanerSecurityAction;
import com.bcpraha.prj.hdsm.bl.core.reportarchiv.BCnReportArchivSecurityAction;
import com.bcpraha.prj.hdsm.bl.core.retailforecast.BCnRetailForecastSecurityAction;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.bl.core.vbmonitor.BCnVbMonitorSecurityAction;
import com.bcpraha.prj.hdsm.common.to.system.BCiRechtItemOTO;

/**
 * <p>`
 * Title: {@link BCcRechtCore}
 * </p>
 * <p>
 * Description: Recht core service responsible for handling of permission
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/8/2019 12:45 PM
 */
@Service
public class BCcRechtCore implements BCiRechtCore {

	@Override
	public BCiRechtItemOTO resolvePermissionLevel(String aModuleName, String aRechtCode, BCiSessionBenutzer aSessionBenutzer) {

		BCnPermissionLevel permissionLevel = this.resolvePermissionLevelEnum(aModuleName, aRechtCode, aSessionBenutzer);
		return BCsRechtHelper.createRechtItem(permissionLevel);
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevelEnum(String aModuleName, String aRechtCode, BCiSessionBenutzer aSessionBenutzer) {

		BCnPermissionLevel permissionLevel = BCnPermissionLevel.HIDDEN;

		if (BCnBenutzerRecht.getRechtModuleType().equals(aModuleName)) {
			return aSessionBenutzer.getCurrentSecurityManager().isPossibleTo(BCnAdminSecurityAction.VIEW_BENUTZER_LIST)
					? BCnPermissionLevel.ENABLED
					: BCnPermissionLevel.HIDDEN;
		}
		else  if (BCnHaendlerRecht.getRechtModuleType().equals(aModuleName) && (BCnHaendlerRecht.BROWSE.getItemCode().equals(aRechtCode))) {
			return aSessionBenutzer.getCurrentSecurityManager().isPossibleTo(BCnHaendlerSecurityAction.VIEW_HAENDLER_LIST)
					? BCnPermissionLevel.ENABLED
					: BCnPermissionLevel.HIDDEN;
		}
		else  if (BCnHaendlerRecht.getRechtModuleType().equals(aModuleName) && (BCnHaendlerRecht.ACCESS.getItemCode().equals(aRechtCode))) {
			return aSessionBenutzer.getCurrentSecurityManager().isPossibleTo(BCnHaendlerSecurityAction.VIEW_HAENDLER)
					? BCnPermissionLevel.ENABLED
					: BCnPermissionLevel.HIDDEN;
		}
		else if (BCnLwPlanerRecht.getRechtModuleType().equals(aModuleName)) {
			BCnPlanerSecurityAction securityAction = BCnLwPlanerRecht.BROWSE == BCnLwPlanerRecht.findItem(aRechtCode)
					? BCnPlanerSecurityAction.LW_VIEW_PLANER_LIST
					: BCnPlanerSecurityAction.LW_VIEW_PLANER_DETAIL;

			return aSessionBenutzer.getCurrentSecurityManager().isPossibleTo(securityAction)
					? BCnPermissionLevel.ENABLED
					: BCnPermissionLevel.HIDDEN;
		}
		else if (BCnAusstellungsfahrzeugPlanerRecht.getRechtModuleType().equals(aModuleName)) {
			BCnPlanerSecurityAction securityAction = BCnAusstellungsfahrzeugPlanerRecht.BROWSE == BCnAusstellungsfahrzeugPlanerRecht.findItem(aRechtCode)
					? BCnPlanerSecurityAction.AUSSTELLUNGSFAHRZEUG_VIEW_PLANER_LIST
					: BCnPlanerSecurityAction.AUSSTELLUNGSFAHRZEUG_VIEW_PLANER_DETAIL;

			return aSessionBenutzer.getCurrentSecurityManager().isPossibleTo(securityAction)
					? BCnPermissionLevel.ENABLED
					: BCnPermissionLevel.HIDDEN;
		}
		else if (BCnVfwPlanerRecht.getRechtModuleType().equals(aModuleName)) {

			BCnPlanerSecurityAction securityAction = BCnVfwPlanerRecht.BROWSE == BCnVfwPlanerRecht.findItem(aRechtCode)
					? BCnPlanerSecurityAction.VIEW_PLANER_LIST
					: BCnPlanerSecurityAction.VIEW_PLANER_DETAIL;

			return aSessionBenutzer.getCurrentSecurityManager().isPossibleTo(securityAction)
					? BCnPermissionLevel.ENABLED
					: BCnPermissionLevel.HIDDEN;
		}
		else if (BCnVfwFillialenPlanerRecht.getRechtModuleType().equals(aModuleName)) {

			BCnPlanerSecurityAction securityAction = BCnVfwFillialenPlanerRecht.BROWSE == BCnVfwFillialenPlanerRecht.findItem(aRechtCode)
					? BCnPlanerSecurityAction.VIEW_PLANER_LIST
					: BCnPlanerSecurityAction.VIEW_PLANER_DETAIL;

			return aSessionBenutzer.getCurrentSecurityManager().isPossibleTo(securityAction)
					? BCnPermissionLevel.ENABLED
					: BCnPermissionLevel.HIDDEN;
		}
		else if (BCnFbcVfwPlanerRecht.getRechtModuleType().equals(aModuleName)) {

			/* HPTASK tomas.vinkler 11/23/2021 7:54 AM  TODO: COMMENT/UNCOMMENT THIS CODE for installing fbcVfw planer to prod enviroment */
			BCnPlanerSecurityAction securityAction = BCnFbcVfwPlanerRecht.BROWSE == BCnFbcVfwPlanerRecht.findItem(aRechtCode)
					? BCnPlanerSecurityAction.VIEW_PLANER_LIST
					: BCnPlanerSecurityAction.VIEW_PLANER_DETAIL;

			return aSessionBenutzer.getCurrentSecurityManager().isPossibleTo(securityAction)
					? BCnPermissionLevel.ENABLED
					: BCnPermissionLevel.HIDDEN;
		} else if (BCnVbMonitorRecht.getRechtModuleType().equals(aModuleName)) {
			BCnVbMonitorSecurityAction securityAction = BCnVbMonitorRecht.BROWSE == BCnVbMonitorRecht.findItem(aRechtCode)
					? BCnVbMonitorSecurityAction.VIEW_VB_MONITOR_LIST
					: BCnVbMonitorSecurityAction.VIEW_VB_MONITOR_LIST; /* HPTASK Richard Lipka 7/19/2019 4:36 PM  Should be DETAIL in future */

			return aSessionBenutzer.getCurrentSecurityManager().isPossibleTo(securityAction)
					? BCnPermissionLevel.ENABLED
					: BCnPermissionLevel.HIDDEN;
		} else if (BCnReportArchivRecht.getRechtModuleType().equals(aModuleName)) {
			BCnReportArchivSecurityAction securityAction = BCnReportArchivRecht.BROWSE == BCnReportArchivRecht.findItem(aRechtCode)
					? BCnReportArchivSecurityAction.VIEW_REPORT_ARCHIV_LIST
					: null;
			return securityAction != null && aSessionBenutzer.getCurrentSecurityManager().isPossibleTo(securityAction)
					? BCnPermissionLevel.ENABLED
					: BCnPermissionLevel.HIDDEN;
		} else  if (BCnMeineFahrzeugeRecht.getRechtModuleType().equals(aModuleName)) {
			BCnMeineFzgSecurityAction securityAction = BCnMeineFahrzeugeRecht.BROWSE == BCnMeineFahrzeugeRecht.findItem(aRechtCode)
					? BCnMeineFzgSecurityAction.VIEW_BROWSE
					: BCnMeineFzgSecurityAction.VIEW_BROWSE; /* HPTASK Stefan Felber 05.12 16:34:00 Should be DETAIL in future */
			return securityAction != null && aSessionBenutzer.getCurrentSecurityManager().isPossibleTo(securityAction)
					? BCnPermissionLevel.ENABLED
					: BCnPermissionLevel.HIDDEN;
		} else if (BCnRetailForecastVertriebKanalRecht.getRechtModuleType().equals(aModuleName)) {
			BCnRetailForecastSecurityAction securityAction = BCnRetailForecastVertriebKanalRecht.BROWSE == BCnRetailForecastVertriebKanalRecht.findItem(aRechtCode)
					? BCnRetailForecastSecurityAction.VIEW_VERTRIEBKANAL_LIST
					: BCnRetailForecastSecurityAction.MODIFY_VERTRIEBKANAL_LIST;
			return securityAction != null && aSessionBenutzer.getCurrentSecurityManager().isPossibleTo(securityAction)
					? BCnPermissionLevel.ENABLED
					: BCnPermissionLevel.HIDDEN;
		} else if (BCnRetailForecastUebersichRecht.getRechtModuleType().equals(aModuleName)) {

			BCnRetailForecastSecurityAction securityAction = BCnRetailForecastSecurityAction.VIEW_FORECAST_LIST;

			switch (BCnRetailForecastUebersichRecht.findItem(aRechtCode)) {
			case BROWSE:
				securityAction = BCnRetailForecastSecurityAction.VIEW_FORECAST_LIST;
				break;
			default:
				throw BCsExceptionFactory.illegalArgumentException("Unsupported security action.", null);
			}

			return securityAction != null && aSessionBenutzer.getCurrentSecurityManager().isPossibleTo(securityAction)
					? BCnPermissionLevel.ENABLED
					: BCnPermissionLevel.HIDDEN;
		} else if (BCnKundenauftragsbankRecht.getRechtModuleType().equals(aModuleName)) {

			BCnKundenauftragsbankSecurityAction securityAction = BCnKundenauftragsbankSecurityAction.VIEW_KUNDENAUFTRAGSBANK_LIST;

			switch (BCnKundenauftragsbankRecht.findItem(aRechtCode)) {
			case BROWSE:
				securityAction = BCnKundenauftragsbankSecurityAction.VIEW_KUNDENAUFTRAGSBANK_LIST;
				break;
			default:
				throw BCsExceptionFactory.illegalArgumentException("Unsupported security action.", null);
			}

			return securityAction != null && aSessionBenutzer.getCurrentSecurityManager().isPossibleTo(securityAction)
					? BCnPermissionLevel.ENABLED
					: BCnPermissionLevel.HIDDEN;
		} else if (BCnAnfrageAnlassRecht.getRechtModuleType().equals(aModuleName)) {
			BCnAnfrageAnlassSecurityAction securityAction = BCnAnfrageAnlassSecurityAction.VIEW_ANFRAGE_ANLASS_LIST;
			switch (BCnAnfrageAnlassRecht.findItem(aRechtCode)) {
				case BROWSE:
					securityAction = BCnAnfrageAnlassSecurityAction.VIEW_ANFRAGE_ANLASS_LIST;
					break;
				default:
					throw BCsExceptionFactory.illegalArgumentException("Unsupported security action.", null);
			}

			return securityAction != null && aSessionBenutzer.getCurrentSecurityManager().isPossibleTo(securityAction)
					? BCnPermissionLevel.ENABLED
					: BCnPermissionLevel.HIDDEN;
		}
		else if (BCnAnfrageRecht.getRechtModuleType().equals(aModuleName)) {
			BCnAnfrageSecurityAction securityAction = BCnAnfrageSecurityAction.VIEW_ANFRAGE_LIST;
			switch (BCnAnfrageRecht.findItem(aRechtCode)) {
			case BROWSE:
				securityAction = BCnAnfrageSecurityAction.VIEW_ANFRAGE_LIST;
				break;
			default:
				throw BCsExceptionFactory.illegalArgumentException("Unsupported security action.", null);
			}

			return securityAction != null && aSessionBenutzer.getCurrentSecurityManager().isPossibleTo(securityAction)
					? BCnPermissionLevel.ENABLED
					: BCnPermissionLevel.HIDDEN;
		}
		else if (BCnKulanzquoteRecht.getRechtModuleType().equals(aModuleName)) {
			BCnKulanzquoteSecurityAction securityAction = BCnKulanzquoteSecurityAction.VIEW_KULANZQUOTE_LIST;
			switch (BCnKulanzquoteRecht.findItem(aRechtCode)) {
			case BROWSE:
				securityAction = BCnKulanzquoteSecurityAction.VIEW_KULANZQUOTE_LIST;
				break;
			default:
				throw BCsExceptionFactory.illegalArgumentException("Unsupported security action.", null);
			}

			return securityAction != null && aSessionBenutzer.getCurrentSecurityManager().isPossibleTo(securityAction)
					? BCnPermissionLevel.ENABLED
					: BCnPermissionLevel.HIDDEN;
		}
		else if (BCnRetailForecastErfassungRecht.getRechtModuleType().equals(aModuleName)) {

			BCnRetailForecastSecurityAction securityAction = BCnRetailForecastSecurityAction.VIEW_FORECAST_LIST;

			switch (BCnRetailForecastErfassungRecht.findItem(aRechtCode)) {
			case BROWSE:
				securityAction = BCnRetailForecastSecurityAction.VIEW_FORECAST_LIST;
				break;
			case ACCESS:
				securityAction = BCnRetailForecastSecurityAction.MODIFY_FORECAST_LIST;
				break;
				/*
			case ABGABE_DLV:
				securityAction = BCnRetailForecastSecurityAction.ABGABE_DLV;
				break;
			case ABGABE_RL:
				securityAction = BCnRetailForecastSecurityAction.ABGABE_RL;
				break;
			case ABSCHLIESSEN:
				securityAction = BCnRetailForecastSecurityAction.ABSCHLIESSEN;
				break;
			case ZURUECK_DLV:
				securityAction = BCnRetailForecastSecurityAction.ZURUECK_DLV;
				break;
			case ZURUECK_RL:
				securityAction = BCnRetailForecastSecurityAction.ZURUECK_RL;
				break;
				*/
			default:
				throw BCsExceptionFactory.illegalArgumentException("Unsupported security action.", null);
			}

  		return securityAction != null && aSessionBenutzer.getCurrentSecurityManager().isPossibleTo(securityAction)
					? BCnPermissionLevel.ENABLED
					: BCnPermissionLevel.HIDDEN;
		} else if (BCnRetailForecastLimitZielRecht.getRechtModuleType().equals(aModuleName)) {
			BCnRetailForecastSecurityAction securityAction = BCnRetailForecastLimitZielRecht.BROWSE == BCnRetailForecastLimitZielRecht.findItem(aRechtCode)
					? BCnRetailForecastSecurityAction.VIEW_RF_LIMIT_ZIEL_LIST
					: BCnRetailForecastSecurityAction.MODIFY_RF_LIMIT_ZIEL_LIST;
			return securityAction != null && aSessionBenutzer.getCurrentSecurityManager().isPossibleTo(securityAction)
					? BCnPermissionLevel.ENABLED
					: BCnPermissionLevel.HIDDEN;
		}
		else if (BCnBluelinkAktivierungsrateRecht.getRechtModuleType().equals(aModuleName)) {

			BCnBluelinkAktivierungsrateSecurityAction securityAction = null;

			switch (BCnBluelinkAktivierungsrateRecht.findItem(aRechtCode)) {
			case BROWSE:
				securityAction = BCnBluelinkAktivierungsrateSecurityAction.VIEW_BLUELINKAKTIVIERUNGSRATE_LIST;
				break;
			default:
				throw BCsExceptionFactory.illegalArgumentException("Unsupported security action.", null);
			}

			return securityAction != null && aSessionBenutzer.getCurrentSecurityManager().isPossibleTo(securityAction)
					? BCnPermissionLevel.ENABLED
					: BCnPermissionLevel.HIDDEN;
		}
		else if (BCnPenetrationsRateRecht.getRechtModuleType().equals(aModuleName)) {

			BCnPenetrationsRateSecurityAction securityAction = null;

			switch (BCnPenetrationsRateRecht.findItem(aRechtCode)) {
			case BROWSE:
				securityAction = BCnPenetrationsRateSecurityAction.VIEW_PENETRATIONSRATE_LIST;
				break;
			default:
				throw BCsExceptionFactory.illegalArgumentException("Unsupported security action.", null);
			}

			return securityAction != null && aSessionBenutzer.getCurrentSecurityManager().isPossibleTo(securityAction)
					? BCnPermissionLevel.ENABLED
					: BCnPermissionLevel.HIDDEN;
		}

		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(final BCnPermissionLevel aPermissionLevel) {
		return aPermissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveEnabledDisabledPermissionLevel(final boolean aEnabled) {
		return resolvePermissionLevel(aEnabled ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED);
	}

	@Override
	public BCnPermissionLevel resolveEnabledHiddenPermissionLevel( final boolean aEnabled) {
		return resolvePermissionLevel(aEnabled ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED);
	}


}
