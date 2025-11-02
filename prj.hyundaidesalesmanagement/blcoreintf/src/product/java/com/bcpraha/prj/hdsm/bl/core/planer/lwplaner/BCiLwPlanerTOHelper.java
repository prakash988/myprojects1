package com.bcpraha.prj.hdsm.bl.core.planer.lwplaner;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.scheduler.BCiEventOTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnBestellungWertungTyp;
import com.bcpraha.prj.hdsm.bl.core.planer.BCiPlanerToHelper;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPlanerErgebnisDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPortletDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerAktuelleAnzahlOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerErgebnisDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerPortletModellSetDetailOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPortletDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerAusnahmegenehmigungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerSubTabDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerSubTabDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerUebersichtResourceOTO;
import com.bcpraha.prj.hdsm.common.to.planer.lwplaner.browse.BCiLwPlanerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.planer.lwplaner.browse.BCigdLwPlanerBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiAktuelleReportModellSetDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiHaendlerReportStateOTO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeErgebnisEO;

/**
 * <p>
 * Title: {@link BCiLwPlanerTOHelper}
 * </p>
 * <p>
 * Description: LW planer TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 03.12.2019 15:48:36
 */
public interface BCiLwPlanerTOHelper extends BCiPlanerToHelper {

//	/**
//	 * Fill portlet transfer object
//	 *
//	 * @param aBCcgdPortletDataOTO object to fill
//	 * @param aPortletModellSetDetailOTOList planer portlet modell set detail list
//	 * @param aPositive number of positive stichtags
//	 * @param aNegative number of negative stichtags
//	 * @param aExceptionalResult number of exception result
//	 * @return filled portlet TO
//	 */
//	BCiPortletDataOTO fillPortletData(
//			BCcgdPortletDataOTO aBCcgdPortletDataOTO,
//			List<BCiPlanerPortletModellSetDetailOTO> aPortletModellSetDetailOTOList,
//			int aPositive,
//			int aNegative,
//			int aExceptionalResult,
//			String aInsteadOfResourcesMessage);

	/**
	 * Fills {@link BCigdLwPlanerBrowseViewOTO}
	 *
	 * @param aLwPlanerBrowseViewOTO TO to fill
	 * @param aBrowseViewItemList List of haendler items
	 * @param aTotalCount total count
	 * @param aHaendlerListExportPermissionLevel permission level
	 * @param aPlanerManuallyRecalculationPermissionLevel permission level
	 * @return Filled TO
	 */
	BCigdLwPlanerBrowseViewOTO fillPlanerBrowseViewOTO(
			BCigdLwPlanerBrowseViewOTO aLwPlanerBrowseViewOTO,
			List<BCiLwPlanerBrowseViewItemOTO> aBrowseViewItemList,
			Long aTotalCount,
			BCnPermissionLevel aHaendlerListExportPermissionLevel,
			BCnPermissionLevel aPlanerManuallyRecalculationPermissionLevel);

	/**
	 * Fill full scheduler data for 2019 jahr
	 *
	 * @param aLwPlanerDataOTO OTO object to fill
	 * @param aCalculationDate for that day was calculation executed
	 * @param aBCiPlanerSubTabDataOTOS List which contains sub tab data
	 * @param aAktuelleMessungGesamt aktuelle messung gesamt data
	 * @param aStichtagPeriodeErgebnis stichtag period ergebnis
	 * @param aPlanerStichtagAusnahmegenehmigungMap planer stichtag Ausnahmegenehmigung map
	 * @param aAusnahmegenehmigungCreatePermissionLevel Ausnahmegenehmigung creation permission level
	 * @param aAusnahmegenehmigungModificationPermissionLevel Ausnahmegenehmigung modification permission level
	 * @param aAusnahmegenehmigungViewPermissionLevel Ausnahmegenehmigung view permission level
	 * @return Filled {@link BCiPlanerDataOTO} object
	 */
	BCiPlanerDataOTO fillLwFullSchedulerData2019(
			BCigdPlanerDataOTO aLwPlanerDataOTO,
			Date aCalculationDate,
			List<BCiPlanerSubTabDataOTO> aBCiPlanerSubTabDataOTOS,
			BCigdPlanerUebersichtResourceOTO aAktuelleMessungGesamt,
			List<BCcPlanerStichtagPeriodeErgebnisEO> aStichtagPeriodeErgebnis,
			Map<Long, BCiPlanerAusnahmegenehmigungOTO> aPlanerStichtagAusnahmegenehmigungMap,
			BCnPermissionLevel aAusnahmegenehmigungCreatePermissionLevel,
			BCnPermissionLevel aAusnahmegenehmigungModificationPermissionLevel,
			BCnPermissionLevel aAusnahmegenehmigungViewPermissionLevel
	);

	/**
	 * Fill aktuelle messung gesamt resource OTO object
	 *
	 * @param aAktuelleMessungGesamtEvents aktuelle messung gesamt events
	 * @param aName name of resource
	 * @param aMinAnzahl min anzahl
	 * @param aAktuelleAnzahl actual count of cars
	 * @return filled object
	 */
	BCigdPlanerUebersichtResourceOTO fillAktuelleMessungGesamt(
			List<BCiEventOTO> aAktuelleMessungGesamtEvents,
			String aName,
			int aMinAnzahl,
			int aAktuelleAnzahl);

	/**
	 * Fill sub tab header info in to sub tab data OTO
	 *
	 * @param aSubTabDataOTO sub tab OTO to fill
	 * @param aCalculationDate for that day was calculation executed
	 * @param aModellSetEO modell set EO
	 * @return filled object
	 */
	BCigdPlanerSubTabDataOTO fillSubTabDataHeaderInfo(BCigdPlanerSubTabDataOTO aSubTabDataOTO, Date aCalculationDate, BCcModellSetEO aModellSetEO);

	/**
	 * Fill planer ergebnis transfer object
	 *
	 * @param aBccPlanerErgebnisDataOTO object to fill
	 * @param aAktuelleAnzahlPerModellSet key value list with data
	 * @param aPositive number of positive stichtags
	 * @param aNegative number of negative stichtags
	 * @param aExceptionalResult number of exception result
	 * @param aModellSetAusnahmegenehmigungMap modell set ausnahmegenehmigung map
	 * @param aModellSetAusnahmegenehmigungListForToday modell set ausnahmegenehmigung list evaluated for today
	 * @param aStichtagAusnahmegenehmigungMap stichtag ausnahmegenehmigung map
	 * @param aModellSetBestellungMap modell set bestellung map
	 * @param aBestellungWertungMap bestellung wertung map
	 * @return filled planer ergebnis TO
	 */
	BCiPlanerErgebnisDataOTO fillPlanerErgebnisDataOTO(
			BCcgdPlanerErgebnisDataOTO aBccPlanerErgebnisDataOTO,
			Map<Long, BCiPlanerAktuelleAnzahlOTO> aAktuelleAnzahlPerModellSet,
			int aPositive,
			int aNegative,
			int aExceptionalResult,
			Map<Long, List<BCiPlanerAusnahmegenehmigungOTO>> aModellSetAusnahmegenehmigungMap,
			List<BCiPlanerAusnahmegenehmigungOTO> aModellSetAusnahmegenehmigungListForToday,
			Map<Long, BCiPlanerAusnahmegenehmigungOTO> aStichtagAusnahmegenehmigungMap,
			Map<Long, List<Long>> aModellSetBestellungMap,
			Map<Long, BCnBestellungWertungTyp> aBestellungWertungMap);

/* LPTASK ladislav.nagy 02.05.2020 12:29 Delete the method.It is never used. */
//	/**
//	 * Fill key value data for portlet
//	 *
//	 * @param aModellSet modell set name
//	 * @param aValue value
//	 * @return keyValueOTO
//	 */
//	BCiKeyValueOTO<String, Integer> fillKeyValueForPortlet(String aModellSet, int aValue);

	/**
	 * Fill OTO for aktuelle anzahl.
	 *
	 * @param aAktuelleAnzahl actual count of bestellung
	 * @param aUnterschiedlicherModelle actual count of different car models in modell set
	 * @return keyValueOTO
	 */
	BCiPlanerAktuelleAnzahlOTO fillAktuelleAnzahl(BCcModellSetEO aModellSetEO, int aAktuelleAnzahl, int aUnterschiedlicherModelle);

	/**
	 * Fill {@link BCiAktuelleReportModellSetDataOTO} OTO object
	 *
	 * @param aZusaetzlichZuErsetzenForAllModellSet zusaetzlich zu ersetzen for all modell set
	 * @param aReportStateOTOS report state oto
	 * @return filled {@link BCiAktuelleReportModellSetDataOTO}
	 */
	BCiAktuelleReportModellSetDataOTO fillAktuelleReportDataOTO(
			int aZusaetzlichZuErsetzenForAllModellSet,
			List<BCiHaendlerReportStateOTO> aReportStateOTOS);

}
