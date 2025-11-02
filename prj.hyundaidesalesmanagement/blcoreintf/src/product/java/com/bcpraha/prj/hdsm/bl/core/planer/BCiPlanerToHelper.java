package com.bcpraha.prj.hdsm.bl.core.planer;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.scheduler.BCiEventOTO;
import com.bcpraha.common.common.scheduler.BCiTimeLineOTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnPlanerEventColor;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnStichtagPeriodeErgebnisQuelle;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCigdPortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerAusnahmegenehmigungEventOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerAusnahmegenehmigungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerResourceOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerStichtagmessungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCcgdHaendlerReportStateOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCcgdLwPlanerReportOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCcgdReportHaendlerOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiAktuelleReportStichtagDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiHaendlerReportStateOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiLwPlanerReportOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiReportHaendlerOTO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.BCcPlanerAusnahmegenehmigungEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeEO;

/**
 * <p>
 * Title: {@link BCiPlanerToHelper}
 * </p>
 * <p>
 * Description: Planer TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 03.12.2019 15:56:46
 */
public interface BCiPlanerToHelper {

	/**
	 * Fill event OTO
	 *
	 * @param aName name
	 * @param aDateFrom date from
	 * @param aDateTill date till
	 * @param aColor Collor
	 * @return BciEventOTO
	 */
	BCiEventOTO fillEvent(String aName, Date aDateFrom, Date aDateTill, String aColor);

	/**
	 * Fill event oto object with data
	 *
	 * @param aName name
	 * @param aDateFrom starting event datum
	 * @param aDateTill end event datum
	 * @param aColor event color
	 * @return filled event OTO
	 */
	BCiEventOTO fillEvent(String aName, Date aDateFrom, Date aDateTill, BCnPlanerEventColor aColor);

	/**
	 * Fill ausnahmegenehmigung event
	 * @param aId id
	 * @param aName name
	 * @param aDateFrom date from
	 * @param aDateTill date till
	 * @param aColor color
	 * @return BCiPlanerAusnahmegenehmigungEventOTO
	 */
	BCiPlanerAusnahmegenehmigungEventOTO fillAusnahmegenehmigungEvent(
			Long aId,
			String aName,
			Date aDateFrom,
			Date aDateTill,
			BCnPlanerEventColor aColor);

	/**
	 * Fill planer stichtag messung List
	 *
	 * @param aPlanerStichtagPeriodList planer stichtag period list
	 * @return List of {@link BCiPlanerStichtagmessungOTO}
	 */
	List<BCiPlanerStichtagmessungOTO> fillPlanerStichtagMessungList(List<BCcPlanerStichtagPeriodeEO> aPlanerStichtagPeriodList);

	/**
	 * Fill ausnahmegenehmigung
	 *
	 * @param aAusnahmegenehmigungEO Ausnahmegenehmigung EO
	 * @return BCiPlanerAusnahmegenehmigungOTO
	 */
	BCiPlanerAusnahmegenehmigungOTO fillAusnahmegenehmigung(BCcPlanerAusnahmegenehmigungEO aAusnahmegenehmigungEO);

//	/**
//	 * Fill portlet basic information
//	 *
//	 * @param aPortletBasicInfoOTO object to fill
//	 * @param aCalculationDate calculation date
//	 * @param aSupportedJahre supported jahre list
//	 * @param aSearchHaendlerPermissionLevel haendler search permission level
//	 * @return Filled object
//	 */
//	BCiPortletBasicInfoOTO fillPortletBasicInfo(
//			BCigdPortletBasicInfoOTO aPortletBasicInfoOTO,
//			Date aCalculationDate,
//			List<Integer> aSupportedJahre,
//			BCnPermissionLevel aSearchHaendlerPermissionLevel
//	);

	/**
	 * Generate time line array for date
	 *
	 * @param aText text for time line
	 * @param aDatum datum for timeline
	 * @return List of timelines
	 */
	List<BCiTimeLineOTO> getTimeLines(String aText, Date aDatum);

	/**
	 * Gets empty resources
	 *
	 * @param aText text for tooltip
	 * @return empty resource
	 */
	BCiPlanerResourceOTO getEmptyResources(String aText);

	/**
	 * Fill Report Haendler OTO
	 *
	 * @param aBCcgdReportHaendlerOTO OTO to fill
	 * @param aHaendlerEO haendler EO
	 * @param aRegion region
	 * @param aJvz jvz
	 * @param aJvzEinstufung jvz einstufung
	 * @param aLagerwagenPerStichtag lagerwagen per stichtag
	 * @param aAnzahlMonatErfuellt anzahl monat erfuellt
	 * @param aAnzahlMonatNichtErfuellt anzahl monat nicht erfuellt
	 * @param aLwAktuelle lw aktuell
	 * @param aAnzahlFehlenderFahrzeugeGesampt anzahl fehlender fahrzeuge for section Gesamt
	 * @param aZusaetzlichZuErsetzenForAllmodellSet zusaetzlich zu ersetzen for section Gesamt
	 * @param aAktuellGewerteteLw aktuell gewerte LW
	 * @param aAktuelleGrau aktuelle GRAU
	 * @param aAktuelleRot aktuelle ROT
	 * @param aMindstbestand Mindstbestand
	 * @param aLwRichtlinieErfuellt Lw Richtlinie Erfuellt
	 * @param aIsPartOfHaendlerGruppe flag which describe if haendler is part of haendler gruppe
	 * @param aAusnahmegenehmigungenInsgesamt Ausnahmegenehmigungen ins gesamt
	 * @return filled OTO
	 */
	BCiReportHaendlerOTO fillReportHaendlerOTO(
			BCcgdReportHaendlerOTO aBCcgdReportHaendlerOTO,
			BCcHaendlerEO aHaendlerEO,
			boolean aIsPartOfHaendlerGruppe,
			String aRegion,
			Integer aJvz,
			Integer aJvzEinstufung,
			List<BCiHaendlerReportStateOTO> aLagerwagenPerStichtag,
			int aAnzahlMonatErfuellt,
			int aAnzahlMonatNichtErfuellt,
			List<BCiHaendlerReportStateOTO> aLwAktuelle,
			int aAnzahlFehlenderFahrzeugeGesampt,
			int aZusaetzlichZuErsetzenForAllmodellSet,
			int aAktuellGewerteteLw,
			int aAktuelleGrau,
			int aAktuelleRot,
			Integer aMindstbestand,
			Boolean aLwRichtlinieErfuellt,
			int aAusnahmegenehmigungenInsgesamt);

	/**
	 * FIll {@link BCiHaendlerReportStateOTO}
	 *
	 * @param aBCcgdHaendlerReportState OTO to fill
	 * @param aErgebnisQuelle ergebnis quelle
	 * @param aStichtagPeriodeErgebnisDataEmpty hold information if data is available
	 * @param aAnzahlFehlenderFahrzeuge anzahlFehlenderFarhzeuge
	 * @param aAnzahlZusaetzlichZuErsetzen anzahl zusaetzlich zu ersetzen
	 * @param aAusnahmegenehmigungUsed flag if Ausnahmegenehmigung was used for the given Stichtag period
	 * @return Filled {@link BCiHaendlerReportStateOTO}
	 */
	BCiHaendlerReportStateOTO fillHaendlerReportState(
			BCcgdHaendlerReportStateOTO aBCcgdHaendlerReportState,
			BCnStichtagPeriodeErgebnisQuelle aErgebnisQuelle,
			Boolean aStichtagPeriodeErgebnisDataEmpty,
			int aAnzahlFehlenderFahrzeuge,
			int aAnzahlZusaetzlichZuErsetzen,
			boolean aAusnahmegenehmigungUsed);

	/**
	 * Fill LW planer Report OTO
	 *
	 * @param aLwPlanerReportOTO {@link BCiLwPlanerReportOTO} to fill
	 * @param aJahr jahr for which is report calculated
	 * @param aCalculationDate date for which is calculation executed
	 * @param aReportHaendlerOTOList report haendler oto list
	 * @param aErstellt erstellt
	 * @param aDatenstand datestand
	 * @return Filled {@link BCiLwPlanerReportOTO}
	 */
	BCiLwPlanerReportOTO fillLwPlanerReportOTO(
			BCcgdLwPlanerReportOTO aLwPlanerReportOTO,
			Integer aJahr,
			Date aCalculationDate,
			List<BCiReportHaendlerOTO> aReportHaendlerOTOList,
			Date aErstellt,
			Date aDatenstand);

	/**
	 * Fill {@link BCiAktuelleReportStichtagDataOTO}
	 *
	 * @param aLagerwagenPerStichtag lagerwagen per stichtag
	 * @param aAnzahlMonatErfuellt monat erfuellt
	 * @param aAnzahlMonatNichtErfuellt monat nicht erfuellt
	 * @param aMindestbestand mindestbestand
	 * @return filled {@link BCiAktuelleReportStichtagDataOTO}
	 */
	BCiAktuelleReportStichtagDataOTO fillAktuelleReportStichtagDataOTO(
			List<BCiHaendlerReportStateOTO> aLagerwagenPerStichtag,
			int aAnzahlMonatErfuellt,
			int aAnzahlMonatNichtErfuellt,
			int aMindestbestand);
}
