package com.bcpraha.prj.hdsm.bl.core.planer.lwplaner;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.scheduler.BCcgdGroupDataOTO;
import com.bcpraha.common.common.scheduler.BCcgdResourceOTO;
import com.bcpraha.common.common.scheduler.BCcgdTimeLineOTO;
import com.bcpraha.common.common.scheduler.BCiEventOTO;
import com.bcpraha.common.common.scheduler.BCiGroupDataOTO;
import com.bcpraha.common.common.scheduler.BCiResourceOTO;
import com.bcpraha.common.common.scheduler.BCigdGroupDataOTO;
import com.bcpraha.common.common.scheduler.BCigdResourceOTO;
import com.bcpraha.common.common.scheduler.BCigdTimeLineOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnBestellungWertungTyp;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnPlanerEventColor;
import com.bcpraha.prj.hdsm.bl.core.planer.BCcPlanerToHelper;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPlanerAktuelleAnzahlOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPlanerErgebnisDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPlanerPortletModellSetDetailOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerAktuelleAnzahlOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerErgebnisDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerPortletModellSetDetailOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCigdPlanerAktuelleAnzahlOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCigdPlanerPortletModellSetDetailOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCcgdPlanerSubTabDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCcgdPlanerUebersichtGroupDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCcgdPlanerUebersichtResourceOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerAusnahmegenehmigungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerSubTabDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerSubTabDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerUebersichtGroupDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerUebersichtResourceOTO;
import com.bcpraha.prj.hdsm.common.to.planer.lwplaner.browse.BCiLwPlanerBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.planer.lwplaner.browse.BCigdLwPlanerBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCcgdAktuelleReportModellSetDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiAktuelleReportModellSetDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiHaendlerReportStateOTO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeErgebnisEO;

/**
 * <p>
 * Title: {@link BCcLwPlanerTOHelper}
 * </p>
 * <p>
 * Description: Dealer TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 4610 $
 * @date 4.2.2013 17:44:50
 */
@Service
public class BCcLwPlanerTOHelper extends BCcPlanerToHelper implements BCiLwPlanerTOHelper {


	@Override
	public BCigdLwPlanerBrowseViewOTO fillPlanerBrowseViewOTO(
			BCigdLwPlanerBrowseViewOTO aLwPlanerBrowseViewOTO,
			List<BCiLwPlanerBrowseViewItemOTO> aBrowseViewItemList,
			Long aTotalCount,
			BCnPermissionLevel aHaendlerListExportPermissionLevel,
			BCnPermissionLevel aPlanerManuallyRecalculationPermissionLevel) {

		fillBaseDataList(aLwPlanerBrowseViewOTO, aBrowseViewItemList, aTotalCount);
		aLwPlanerBrowseViewOTO.setPlanerListExportPermissionLevel(aHaendlerListExportPermissionLevel);
		aLwPlanerBrowseViewOTO.setLwPlanerManualReportPermissionLevel(aPlanerManuallyRecalculationPermissionLevel);
		return aLwPlanerBrowseViewOTO;
	}

	@Override
	public BCiPlanerDataOTO fillLwFullSchedulerData2019(
			BCigdPlanerDataOTO aLwPlanerDataOTO,
			Date aCalculationDate,
			List<BCiPlanerSubTabDataOTO> aBCiPlanerSubTabDataOTOS,
			BCigdPlanerUebersichtResourceOTO aAktuelleMessungGesamt,
			List<BCcPlanerStichtagPeriodeErgebnisEO> aStichtagPeriodeErgebnis,
			Map<Long, BCiPlanerAusnahmegenehmigungOTO> aPlanerStichtagAusnahmegenehmigungMap,
			BCnPermissionLevel aAusnahmegenehmigungCreatePermissionLevel,
			BCnPermissionLevel aAusnahmegenehmigungModificationPermissionLevel,
			BCnPermissionLevel aAusnahmegenehmigungViewPermissionLevel
	) {

		List<BCiResourceOTO> list = new ArrayList<>();

		// Set Permissions for Ausnahmegenehmigung action
		aLwPlanerDataOTO.setAusnahmegenehmigungCreatePermissionLevel(aAusnahmegenehmigungCreatePermissionLevel);
		aLwPlanerDataOTO.setAusnahmegenehmigungModificationPermissionLevel(aAusnahmegenehmigungModificationPermissionLevel);
		aLwPlanerDataOTO.setAusnahmegenehmigungViewPermissionLevel(aAusnahmegenehmigungViewPermissionLevel);

		// Create Time line
		BCigdTimeLineOTO timeLineOTO = new BCcgdTimeLineOTO();
		timeLineOTO.setDate(aCalculationDate);
		timeLineOTO.setText("Time line"); /* HPTASK sfelber 08.04 00:51:05 Localization */

		// Prepare resources for Uebersicht
		aBCiPlanerSubTabDataOTOS.forEach(subtabData -> {

			BCigdPlanerUebersichtResourceOTO resourceOTO = new BCcgdPlanerUebersichtResourceOTO();
			resourceOTO.setLevel(subtabData.getLevel());
			resourceOTO.setName(subtabData.getName());
			List<BCiGroupDataOTO> groups = subtabData.getGroups();
			resourceOTO.setMindAnzahl(subtabData.getMinAnzahl());
			resourceOTO.setMinAnzahlUnterschiedlicherModelle(subtabData.getMinAnzahlUnterschiedlicherModelle());
			resourceOTO.setAktuelleAnzahl(subtabData.getAktuelleAnzahl());
			resourceOTO.setAktuelleAnzahlUnterschiedlicherModelle(subtabData.getAktuelleAnzahlUnterschiedlicherModelle());
			resourceOTO.setIdModellSet(subtabData.getIdModellSet());
			resourceOTO.setEvents(groups.get(0).getResources().get(0).getEvents());
			list.add(resourceOTO);

		});

		// Compute bars for Stichtagmessung line
		BCigdResourceOTO resourceOTOStichtagsmessung = new BCcgdResourceOTO();
		resourceOTOStichtagsmessung.setName(BCsLocalizator.getText(BCrgHDSMBundle.STICHTAGSMESSUNG__BONUSRELEVANT_));
		List<BCiEventOTO> eventsStichtagmessung = new ArrayList<>();

		aStichtagPeriodeErgebnis.forEach(ergebnis -> {

			if (ergebnis.isSindBasisBedingungenErfuellt()) {
				eventsStichtagmessung.add(fillStichtagmessungEvent(
						ergebnis.getPlanerStichtagPeriodeMessung().getPlanerStichtagPeriode().getStichtagDatum(),
						"",
						BCsCommonUtils.getStartingTimeOfTheDay(ergebnis.getPlanerStichtagPeriodeMessung().getPlanerStichtagPeriode().getDatumVon()),
						BCsCommonUtils.getMidNight(ergebnis.getPlanerStichtagPeriodeMessung().getPlanerStichtagPeriode().getDatumBis()),
						BCnPlanerEventColor.DARK_GREEN.getColorText()));
			}
			else {

				Long idStichtagPeriode = ergebnis.getPlanerStichtagPeriodeMessung().getPlanerStichtagPeriode().getId();
				BCiPlanerAusnahmegenehmigungOTO planerAusnahmegenehmigung = aPlanerStichtagAusnahmegenehmigungMap.get(idStichtagPeriode);

				if (planerAusnahmegenehmigung == null) {
					eventsStichtagmessung.add(fillStichtagmessungEvent(
							ergebnis.getPlanerStichtagPeriodeMessung().getPlanerStichtagPeriode().getStichtagDatum(),
							"",
							BCsCommonUtils.getStartingTimeOfTheDay(ergebnis.getPlanerStichtagPeriodeMessung().getPlanerStichtagPeriode().getDatumVon()),
									BCsCommonUtils.getMidNight(ergebnis.getPlanerStichtagPeriodeMessung().getPlanerStichtagPeriode().getDatumBis()),
							BCnPlanerEventColor.DARK_RED.getColorText()));
				}
				else {
					eventsStichtagmessung.add(fillStichtagmessungWithAusnahmegenehmigungEvent(
							ergebnis.getPlanerStichtagPeriodeMessung().getPlanerStichtagPeriode().getStichtagDatum(),
							planerAusnahmegenehmigung.getIdAusnahmegenehmigung(),
							"",
							BCsCommonUtils.getStartingTimeOfTheDay(ergebnis.getPlanerStichtagPeriodeMessung().getPlanerStichtagPeriode().getDatumVon()),
									BCsCommonUtils.getMidNight(ergebnis.getPlanerStichtagPeriodeMessung().getPlanerStichtagPeriode().getDatumBis()),
							BCnPlanerEventColor.ORANGE.getColorText()));
				}

			}

		});
		resourceOTOStichtagsmessung.setEvents(eventsStichtagmessung);

		BCigdPlanerUebersichtGroupDataOTO bCigdUebersichtGroupDataOTO = new BCcgdPlanerUebersichtGroupDataOTO();
		bCigdUebersichtGroupDataOTO.setName(BCsLocalizator.getText(BCrgHDSMBundle.UBERSICHT));
		bCigdUebersichtGroupDataOTO.setAktuelleMessungGesamt(aAktuelleMessungGesamt);
		bCigdUebersichtGroupDataOTO.setStichtagsmessung(resourceOTOStichtagsmessung);
		bCigdUebersichtGroupDataOTO.setResources(list);

		// Create Uebersicht tab
		BCigdPlanerSubTabDataOTO uebersichtSubTabDataOTO = new BCcgdPlanerSubTabDataOTO();
		uebersichtSubTabDataOTO.setTimeLines(Arrays.asList(timeLineOTO));
		uebersichtSubTabDataOTO.setIdModellSet(0L);
		uebersichtSubTabDataOTO.setLevel(0);
		uebersichtSubTabDataOTO.setName(BCsLocalizator.getText(BCrgHDSMBundle.UBERSICHT));
		uebersichtSubTabDataOTO.setMinAnzahl(aAktuelleMessungGesamt.getMindAnzahl()); // /* HPTASK Richard Lipka 3/22/2019 2:11 PM  */
		uebersichtSubTabDataOTO.setMinAnzahlUnterschiedlicherModelle(null);
		uebersichtSubTabDataOTO.setAktuelleAnzahl(aAktuelleMessungGesamt.getAktuelleAnzahl());
		uebersichtSubTabDataOTO.setAktuelleAnzahlUnterschiedlicherModelle(null);
		uebersichtSubTabDataOTO.setGroups(Arrays.asList(bCigdUebersichtGroupDataOTO));

		// Now remove first group from subtabs
		aBCiPlanerSubTabDataOTOS.forEach(subTabData -> subTabData.getGroups().get(0).getResources().remove(0));

		aLwPlanerDataOTO.setSubTabData(aBCiPlanerSubTabDataOTOS);
		aLwPlanerDataOTO.setUebersichtSubTabData(uebersichtSubTabDataOTO);
		return aLwPlanerDataOTO;
	}

	@Override
	public BCigdPlanerUebersichtResourceOTO fillAktuelleMessungGesamt(
			List<BCiEventOTO> aAktuelleMessungGesamtEvents,
			String aName,
			int aMinAnzahl,
			int aAktuelleAnzahl) {
		BCigdPlanerUebersichtResourceOTO aktuelleMessungGesamtResource = new BCcgdPlanerUebersichtResourceOTO();
		aktuelleMessungGesamtResource.setLevel(0);
		aktuelleMessungGesamtResource.setName(aName);
		aktuelleMessungGesamtResource.setMindAnzahl(aMinAnzahl);
		aktuelleMessungGesamtResource.setAktuelleAnzahl(aAktuelleAnzahl);
		aktuelleMessungGesamtResource.setEvents(aAktuelleMessungGesamtEvents);

		// Aktuelle messung gesamt is special line it does not contain information about unterschiedlicher modelle or modell set ID
		aktuelleMessungGesamtResource.setIdModellSet(null);
		aktuelleMessungGesamtResource.setMinAnzahlUnterschiedlicherModelle(null); //
		aktuelleMessungGesamtResource.setAktuelleAnzahlUnterschiedlicherModelle(null);

		return aktuelleMessungGesamtResource;
	}

	@Override
	public BCigdPlanerSubTabDataOTO fillSubTabDataHeaderInfo(
			BCigdPlanerSubTabDataOTO aSubTabDataOTO,
			Date aCalculationDate,
			BCcModellSetEO aModellSetEO) {
		BCigdTimeLineOTO timeLineOTO = new BCcgdTimeLineOTO();
		timeLineOTO.setDate(aCalculationDate);
		timeLineOTO.setText("Time line"); // /* HPTASK sfelber 08.04 00:55:25 Localization */
		aSubTabDataOTO.setTimeLines(Arrays.asList(timeLineOTO));
		BCigdGroupDataOTO bCigdGroupDataOTO = new BCcgdGroupDataOTO();
		bCigdGroupDataOTO.setName(aModellSetEO.getName());
		aSubTabDataOTO.setGroups(Arrays.asList(bCigdGroupDataOTO));
		aSubTabDataOTO.setName(aModellSetEO.getName());
		aSubTabDataOTO.setIdModellSet(aModellSetEO.getId());
		return aSubTabDataOTO;
	}

	@Override
	public BCiPlanerErgebnisDataOTO fillPlanerErgebnisDataOTO(
			BCcgdPlanerErgebnisDataOTO aBccPlanerErgebnisDataOTO,
			Map<Long, BCiPlanerAktuelleAnzahlOTO> aAktuelleAnzahlPerModellSet,
			int aPositive,
			int aNegative,
			int aExceptionalResult,
			Map<Long, List<BCiPlanerAusnahmegenehmigungOTO>> aModellSetAusnahmegenehmigungMap,
			List<BCiPlanerAusnahmegenehmigungOTO> aModellSetAusnahmegenehmigungListForToday,
			Map<Long, BCiPlanerAusnahmegenehmigungOTO> aStichtagAusnahmegenehmigungMap,
			Map<Long, List<Long>> aModellSetBestellungMap,
			Map<Long, BCnBestellungWertungTyp> aBestellungWertungMap) {
		aBccPlanerErgebnisDataOTO.setPositiveResultsCount(aPositive);
		aBccPlanerErgebnisDataOTO.setNegativeResultsCount(aNegative);
		aBccPlanerErgebnisDataOTO.setExceptionResultsCount(aExceptionalResult);
		aBccPlanerErgebnisDataOTO.setAktuelleAnzahlPerModellSet(aAktuelleAnzahlPerModellSet);
		/* HPTASK ladislav.nagy 30.03.2020 15:40  Is it ok? */
		aBccPlanerErgebnisDataOTO.setInsteadOfResourcesMessage(null);


		List<BCiPlanerPortletModellSetDetailOTO> resources = new ArrayList<>();
		for (Map.Entry<Long, BCiPlanerAktuelleAnzahlOTO> keyValue : aAktuelleAnzahlPerModellSet.entrySet()) {
			BCigdPlanerPortletModellSetDetailOTO modellSetDetails = new BCcgdPlanerPortletModellSetDetailOTO();
			modellSetDetails.setModellSetId(keyValue.getValue().getIdModellSet());
			modellSetDetails.setModellSetName(keyValue.getValue().getModellSetName());
			modellSetDetails.setIdModellSetAlsHaupt(null);
			modellSetDetails.setCount(keyValue.getValue().getAktuelleAnzahl());
			modellSetDetails.setCarsToBeReplacedList(new ArrayList<>(0));
			modellSetDetails.setShortWarningMessageAboutCarsToBeReplaced(null);
			resources.add(modellSetDetails);
		}
		aBccPlanerErgebnisDataOTO.setResources(resources);

		aBccPlanerErgebnisDataOTO.setModellSetAusnahmegenehmigungMap(aModellSetAusnahmegenehmigungMap);
		aBccPlanerErgebnisDataOTO.setModellSetAusnahmegenehmigungListForToday(aModellSetAusnahmegenehmigungListForToday);
		aBccPlanerErgebnisDataOTO.setStichtagAusnahmegenehmigungMap(aStichtagAusnahmegenehmigungMap);
		aBccPlanerErgebnisDataOTO.setModellSetBestellungMap(aModellSetBestellungMap);
		aBccPlanerErgebnisDataOTO.setBestellungWertungMap(aBestellungWertungMap);
		return aBccPlanerErgebnisDataOTO;
	}

//	@Override
//	public BCiKeyValueOTO<String, Integer> fillKeyValueForPortlet(String aModellSet, int aValue) {
//		BCcgdKeyValueOTO<String, Integer> keyValueOTO = new BCcgdKeyValueOTO<>();
//		keyValueOTO.setId(aModellSet);
//		keyValueOTO.setText(aValue);
//		return keyValueOTO;
//	}

	@Override
	public BCiPlanerAktuelleAnzahlOTO fillAktuelleAnzahl(BCcModellSetEO aModellSetEO, int aAktuelleAnzahl, int aUnterschiedlicherModelle) {
		BCigdPlanerAktuelleAnzahlOTO aktuelleAnzahlOTO = new BCcgdPlanerAktuelleAnzahlOTO();
		aktuelleAnzahlOTO.setIdModellSet(aModellSetEO.getId());
		aktuelleAnzahlOTO.setModellSetName(aModellSetEO.getName());
		aktuelleAnzahlOTO.setAktuelleAnzahl(aAktuelleAnzahl);
		aktuelleAnzahlOTO.setAktuelleAnzahlUnterschiedlicherModelle(aUnterschiedlicherModelle);
		return aktuelleAnzahlOTO;
	}

	@Override
	public BCiAktuelleReportModellSetDataOTO fillAktuelleReportDataOTO(
			int aZusaetzlichZuErsetzenForAllModellSet,
			List<BCiHaendlerReportStateOTO> aReportStateOTOS) {
		BCcgdAktuelleReportModellSetDataOTO reportDataOTO = new BCcgdAktuelleReportModellSetDataOTO();
		reportDataOTO.setAktuelleList(aReportStateOTOS);
		reportDataOTO.setZusaetzlichZuErsetzenForAllModellSet(aZusaetzlichZuErsetzenForAllModellSet);
		return reportDataOTO;
	}
}
