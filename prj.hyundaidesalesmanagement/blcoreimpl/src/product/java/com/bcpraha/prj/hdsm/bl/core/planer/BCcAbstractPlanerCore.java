package com.bcpraha.prj.hdsm.bl.core.planer;

import static com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils.getMaxDatum;
import static com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils.getMidNight;
import static com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils.getMinDatum;
import static com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils.getStartingTimeOfTheDay;
import static com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils.incrementDatumBySeconds;
import static com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils.incrementDatumByTagen;
import static com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils.istDatumInInterval;
import static com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils.localDateAsDate;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdKeyValueOTO;
import com.bcpraha.common.common.scheduler.BCcgdGroupDataOTO;
import com.bcpraha.common.common.scheduler.BCiEventOTO;
import com.bcpraha.common.common.scheduler.BCiResourceOTO;
import com.bcpraha.common.common.scheduler.BCigdGroupDataOTO;
import com.bcpraha.common.spring.common.AutowiredLogger;
import com.bcpraha.common.util.common.BCcKeyValuePair;
import com.bcpraha.common.util.common.BCsDateUtils;
import com.bcpraha.prj.hdsm.bl.common.BCcDatePeriod;
import com.bcpraha.prj.hdsm.bl.common.BCiDatePeriod;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.bl.common.haendler.BCnJvzType;
import com.bcpraha.prj.hdsm.bl.common.haendler.BCsHaendlerConsts;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnBestellungWertungTyp;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnPlanerEventColor;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnPlanerEventTyp;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnPlanerItemTyp;
import com.bcpraha.prj.hdsm.bl.common.planer.lwplaner.BCnLwPlanerModellSetTyp;
import com.bcpraha.prj.hdsm.bl.common.system.BCnAusnahmegenehmigungType;
import com.bcpraha.prj.hdsm.bl.common.util.BCsDatePeriodUtils;
import com.bcpraha.prj.hdsm.bl.common.util.BCsHMDDateUtils;
import com.bcpraha.prj.hdsm.bl.core.haendler.BCiHaendlerCore;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCcPlanerCache;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCiPlanerCache;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCiPlanerModellSetCache;
import com.bcpraha.prj.hdsm.bl.core.planer.lwplaner.BCcLwPlanerTOHelper;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPlanerEventForNotConsolidatedGesamtOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPlanerEventForNotConsolidatedRichtlinieOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPlanerEventOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPlanerGesamtEvaluationDeltaTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPlanerItemAusnahmegenehmigungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPlanerItemBestellungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPlanerMinAnzahlOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPlanerRichtlinieEvaluationDeltaTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerAktuelleAnzahlOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerBestellungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerErgebnisDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerEventForNotConsolidatedGesamtOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerEventForNotConsolidatedRichtlinieOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerEventOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerGesamtEvaluationDeltaTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerItemAusnahmegenehmigungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerItemBestellungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerItemOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerMinAnzahlOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerModellBestellungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerPortletModellSetDetailOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerRichtlinieEvaluationDeltaTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlusMinAnzahlHhOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPortletDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCigdPlanerEventForNotConsolidatedGesamtOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCigdPlanerEventForNotConsolidatedRichtlinieOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCigdPlanerEventOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCigdPlanerGesamtEvaluationDeltaTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCigdPlanerItemAusnahmegenehmigungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCigdPlanerItemBestellungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCigdPlanerMinAnzahlOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCigdPlanerRichtlinieEvaluationDeltaTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCcgdPlanerAusnahmegenehmigungResourceOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCcgdPlanerSubTabDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCcgdPlanerUebersichtResourceOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerAusnahmegenehmigungEventOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerAusnahmegenehmigungOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerAusnahmegenehmigungResourceOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerModelGrpResourceOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerSubTabDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerAusnahmegenehmigungResourceOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerSubTabDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCigdPlanerUebersichtResourceOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCcgdHaendlerReportStateOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiAktuelleReportModellSetDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiAktuelleReportStichtagDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.report.BCiHaendlerReportStateOTO;
import com.bcpraha.prj.hdsm.dal.dao.BCiDaoManager;
import com.bcpraha.prj.hdsm.dal.dao.datenverarbeitung.BCiDatenverarbeitungDAO;
import com.bcpraha.prj.hdsm.dal.dao.planer.BCiCommonPlanerDAO;
import com.bcpraha.prj.hdsm.dal.dao.planer.BCiPlanerStichtagDAO;
import com.bcpraha.prj.hdsm.dal.dao.planer.lwplaner.lwplaner2020.BCiLwPlaner2020DAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerEO;
import com.bcpraha.prj.hdsm.dal.eo.datenverarbeitung.BCcDatenverarbeitungEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerVertragEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.BCcAbstractPlanerBestellungEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.BCcPlanerAktuellesErgebnisEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.BCcPlanerAusnahmegenehmigungEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.lwplaner.BCcModellSetLwEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetGruppeEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetMinAnzahlEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetTestPeriodeEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeErgebnisEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeErgebnisModellSetEO;

/**
 * <p>
 * Title: {@link BCcAbstractPlanerCore}
 * </p>
 * <p>
 * Description: Core class for Planers facade. Define common corre  methods for LW/VFW planer
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 3/15/2019 11:09 AM
 */
@Service
public abstract class BCcAbstractPlanerCore implements BCiAbstractPlanerCore {

	protected static final String EMPTY_STRING = "";

	protected enum BCnTypeOfSpecialLines {RICHT_LINE, AKTUELLE_GESAMT}

	@Autowired
	protected BCiDaoManager daoManager;

	@Autowired
	protected BCcLwPlanerTOHelper toHelper;  // /* LPTASK Stefan Felber 12.03 08:17:51 anything with name LW is incorrect in this class */

	@Autowired
	protected BCiHaendlerCore haendlerCore;

	@Autowired
	protected BCiDatenverarbeitungDAO datenverarbeitungDAO;

	@Autowired
	protected BCiPlanerStichtagDAO planerStichtagDAO;

	@Autowired
	protected BCiCommonPlanerDAO planerDAO;

	@AutowiredLogger
	private final Logger log = null;

	protected abstract BCnModellSetGruppe getModellSetGruppeTyp();

	// Výpočet informace o jednom ModellSetu - všechny Eventy, county, ALE ještě se to výše zpracuje a přidá se další informace
	@Override
	public BCiPlanerSubTabDataOTO getPlanerDataForModellSet(
			Date aCalculationForDate,
			Integer aJahr,
			BCnModellSetGruppe aModellSetGruppe,
			BCcHaendlerEO aHaendlerEO,
			BCcModellSetEO aModellSetEO,
			List<BCcModellSetEO> aSubModellList,
			List<BCiPlanerBestellungOTO> aBestellungEOList,
			BCiPlanerMinAnzahlOTO aModellSetMinAnzahl,
			Map<Long, BCiPlanerAktuelleAnzahlOTO> aAktuelleErgebnisPerModellSet,
			Map<Long, List<BCiPlanerAusnahmegenehmigungOTO>> aModellSetAusnahmegenehmigungMap) {

		// Set year period
		Date startOfYear = BCsCommonUtils.getStartOfYear(aJahr);
		Date endOfYear = BCsCommonUtils.getEndOfYear(aJahr);
		BCiDatePeriod yearPeriod = new BCcDatePeriod(startOfYear, endOfYear);

		// Set haendler vertrag period
		BCiDatePeriod haendlerVertragPeriod = haendlerCore.getHaendlerVertragPeriod(
				aHaendlerEO,
				BCsHaendlerConsts.NEUWAGEN_HAENDLER_VERTRAG_ART_ID);
		BCiDatePeriod modellSetVertragPeriod = null;
		if (aModellSetEO.getHaendlerVertragArtId() != null) {
			modellSetVertragPeriod = haendlerCore.getHaendlerVertragPeriod(aHaendlerEO, aModellSetEO.getHaendlerVertragArtId());
		}

		BCiPlanerAktuelleAnzahlOTO aktuelleAnzahlOTO = aAktuelleErgebnisPerModellSet.get(aModellSetEO.getId());

		BCigdPlanerSubTabDataOTO subTabData = toHelper.fillSubTabDataHeaderInfo(
				new BCcgdPlanerSubTabDataOTO(),
				aCalculationForDate,
				aModellSetEO);

		// Add basic info to sub tad data
		subTabData.setTimeLines(toHelper.getTimeLines(EMPTY_STRING, aCalculationForDate));
		subTabData.setName(aModellSetEO.getName());
		subTabData.setIdModellSet(aModellSetEO.getId());

		subTabData.setMinAnzahl(aModellSetMinAnzahl.getMinAnzahl());

		subTabData.setAktuelleAnzahl(aktuelleAnzahlOTO.getAktuelleAnzahl());

		if (aModellSetMinAnzahl.getMinAnzahlUnterschiedlicherModelle() > 0 && haendlerCore.hasValidVertrag(
				modellSetVertragPeriod,
				aJahr,
				aCalculationForDate)) {
			// Modell set has defined unterschiedlicher modelle && Haendler has valid vertrag at least one day in year
			subTabData.setMinAnzahlUnterschiedlicherModelle(aModellSetMinAnzahl.getMinAnzahlUnterschiedlicherModelle());
			subTabData.setAktuelleAnzahlUnterschiedlicherModelle(aktuelleAnzahlOTO.getAktuelleAnzahlUnterschiedlicherModelle());
		}
		else {
			// Dont send data to PL, we dont want to display unterschiedlicher modelle if modell set is not limited by Vertrag
			subTabData.setMinAnzahlUnterschiedlicherModelle(null);
			subTabData.setAktuelleAnzahlUnterschiedlicherModelle(null);
		}

		List<BCiResourceOTO> resourceOTOS = new ArrayList<>(); // resource jedna radka v diagramu

		///////////////////////////////////////////////////////////////////
		// Process Bestellungen simulated via Ausnahmegenehmigungen
		// Also count in sub-modell set Ausnahmegenehmigungen
		///////////////////////////////////////////////////////////////////

		Set<BCiPlanerAusnahmegenehmigungOTO> ausnahmegenehmigungen = new HashSet<>();

		// Modell set AG
		List<BCiPlanerAusnahmegenehmigungOTO> modellSetAusnahmegenehmigungList = aModellSetAusnahmegenehmigungMap.get(aModellSetEO.getId());
		if (modellSetAusnahmegenehmigungList != null) {
			ausnahmegenehmigungen.addAll(modellSetAusnahmegenehmigungList);
		}
		// Sub modell set AG
		if (aSubModellList != null) {
			aSubModellList.forEach(aSubModellSet -> {
				List<BCiPlanerAusnahmegenehmigungOTO> subModellSetAusnahmegenehmigungList = aModellSetAusnahmegenehmigungMap.get(aSubModellSet.getId());
				if (subModellSetAusnahmegenehmigungList != null) {
					ausnahmegenehmigungen.addAll(subModellSetAusnahmegenehmigungList);
				}
			});
		}

		// Fill Ausnahmegenehmigung resources
		ausnahmegenehmigungen.forEach(ausnahmegenehmigung -> {
			Integer fahrzeugen = ausnahmegenehmigung.getModellSetAnzahlFzg();
			for (int i = 0; fahrzeugen != null && i < fahrzeugen; i++) {
				resourceOTOS.add(processAusnahmegenehmigung(ausnahmegenehmigung, aHaendlerEO));
			}
		});

		///////////////////////////////////////////////////////////////////
		// Calculate all data for modell gruppe EO list
		// Except of gesamt row
		///////////////////////////////////////////////////////////////////

		if ((BCnModellSetGruppe.LW.equals(aModellSetGruppe) && aModellSetEO.getModelSetAlsHaupt() != null && !aBestellungEOList.isEmpty())
				|| getModellSetGruppeTyp().equals(aModellSetGruppe)) {

			// Calculate all data for modell gruppe EO list

			List<BCiPlanerBestellungOTO> bCcBestellungEOList = new ArrayList<>();
			bCcBestellungEOList.addAll(aBestellungEOList.stream().filter(bs -> aModellSetEO.getId().equals(
					bs.getIdModellSet())).collect(
					Collectors.toList()));

			aSubModellList.forEach(subModellSetList ->
					bCcBestellungEOList.addAll(aBestellungEOList.stream().filter(bs -> subModellSetList.getId().equals(
							bs.getIdModellSet())).collect(
							Collectors.toList()))
			);

			bCcBestellungEOList.stream().filter(BCsCommonUtils.distinctByKey(BCiPlanerBestellungOTO::getBestellungNummer)).forEach(
					aBCcBestellungEO -> {
						BCiPlanerModelGrpResourceOTO resource = processBestellung(
								aModellSetGruppe,
								aCalculationForDate,
								yearPeriod,
								haendlerVertragPeriod,
								aModellSetEO,
								aBCcBestellungEO);
						if (!resource.getEvents().isEmpty()) {
							resourceOTOS.add(resource);
						}
					}
			);
		}

		// Fill with empty resources if no data avail
		if (resourceOTOS.isEmpty()) {
			resourceOTOS.add(toHelper.getEmptyResources(EMPTY_STRING));
		}

		resourceOTOS.sort(Comparator.comparing(aResourceOTO -> aResourceOTO.getEvents().get(0).getStartDate()));

		BCigdGroupDataOTO bciResourceGrp = getGroupDataForResources(
				aJahr,
				aCalculationForDate,
				resourceOTOS,
				aModellSetMinAnzahl,
				aktuelleAnzahlOTO,
				aModellSetEO,
				haendlerVertragPeriod,
				modellSetVertragPeriod);
		subTabData.setGroups(Arrays.asList(bciResourceGrp));

		// Set level
		if (getModellSetGruppeTyp().equals(aModellSetGruppe) && aModellSetEO.getIdModellSetAlsHaupt() != null) {
			subTabData.setLevel(1);
		}
		else {
			subTabData.setLevel(0);
		}

		return subTabData;
	}

	@Override
	public List<BCiEventOTO> getDataForGesamt(
			Integer aJahr,
			Date aCalculationDatum,
			List<BCiPlanerSubTabDataOTO> aSubTabDataList,
			int aMinAnzahl) {
		List<BCiResourceOTO> resourceOTOS = new ArrayList<>();
		aSubTabDataList.forEach(subTabData -> {
			if (!subTabData.getGroups().isEmpty() && !subTabData.getGroups().get(0).getResources().isEmpty()
					&& !subTabData.getGroups().get(0).getResources().get(0).getEvents().isEmpty()) {
				BCiResourceOTO resource = subTabData.getGroups().get(0).getResources().get(0);
				resourceOTOS.add(resource);
			}
		});
		resourceOTOS.sort(Comparator.comparing(aResourceOTO -> aResourceOTO.getEvents().get(0).getStartDate()));

		Date startOfYear = BCsCommonUtils.getStartOfYear(aJahr);
		return processResourcesForSpecialLines(
				aCalculationDatum,
				resourceOTOS,
				aMinAnzahl,
				null,
				startOfYear,
				BCnTypeOfSpecialLines.AKTUELLE_GESAMT,
				null,
				null,
				null);
	}

	@Override
	public BCiPlanerAusnahmegenehmigungResourceOTO processAusnahmegenehmigung(
			BCiPlanerAusnahmegenehmigungOTO aAusnahmegenehmigung,
			BCcHaendlerEO aHaendlerEO) {

		BCigdPlanerAusnahmegenehmigungResourceOTO ausnahmegenehmigungResourceOTO = new BCcgdPlanerAusnahmegenehmigungResourceOTO();
		ausnahmegenehmigungResourceOTO.setBenutzerName(aAusnahmegenehmigung.getErstelltDurch());
		ausnahmegenehmigungResourceOTO.setName(aAusnahmegenehmigung.getBegruendung());
		ausnahmegenehmigungResourceOTO.setIdAusnahmegenehmigung(aAusnahmegenehmigung.getIdAusnahmegenehmigung());
		ausnahmegenehmigungResourceOTO.setDate(aAusnahmegenehmigung.getErstelltAm());

		BCiPlanerAusnahmegenehmigungEventOTO eventOTO = toHelper.fillAusnahmegenehmigungEvent(
				ausnahmegenehmigungResourceOTO.getIdAusnahmegenehmigung(),
				aAusnahmegenehmigung.getBegruendung(),
				aAusnahmegenehmigung.getModellSetVon(),
				aAusnahmegenehmigung.getModellSetBis(),
				BCnPlanerEventColor.ORANGE);
		ausnahmegenehmigungResourceOTO.setEvents(Arrays.asList(eventOTO));

		return ausnahmegenehmigungResourceOTO;
	}

	@Override
	public Map<Long, BCiPlanerMinAnzahlOTO> getAnzahlForModellGruppe(
			BCcHaendlerEO aHaendlerEO,
			int aJahr,
			Date aCalculationDate,
			String aNutzungType,
			int aJvz,
			List<BCiPlusMinAnzahlHhOTO> aPlusMinAnzahlHhOTOList) {

		List<BCcModellSetMinAnzahlEO> modellSetMinAnzahlEOList = planerDAO.getModellSetMinAnzahlEOList(aJahr, aNutzungType, aJvz);
		Map<Long, BCiPlanerMinAnzahlOTO> minAnzahlInModellSetMap = new HashMap<>();
		for (BCcModellSetMinAnzahlEO modellSetMinAnzahlEO : modellSetMinAnzahlEOList) {
			BCcModellSetEO modellSet = modellSetMinAnzahlEO.getModellSet();

			BCiDatePeriod modellSetVertragPeriod = haendlerCore.getHaendlerVertragPeriod(aHaendlerEO, modellSet.getHaendlerVertragArtId());

			BCiPlusMinAnzahlHhOTO minAnzahlHHCount = null;
			if (!CollectionUtils.isEmpty(aPlusMinAnzahlHhOTOList))
			{
				minAnzahlHHCount = aPlusMinAnzahlHhOTOList.stream().filter(w->w.getIdModelSet().equals(modellSet.getId())).findAny().orElse(null);
			}

			int minAnzahl = calculateModellSetMinAnzahl(aJahr, aCalculationDate, modellSet, modellSetMinAnzahlEO, modellSetVertragPeriod, minAnzahlHHCount);

			BCigdPlanerMinAnzahlOTO minAnzahlOTO = new BCcgdPlanerMinAnzahlOTO();
			minAnzahlOTO.setMinAnzahl(minAnzahl);

			int minAnzahlUnterschiedlicherModelle = 0;
			if (minAnzahl > 0 && modellSetMinAnzahlEO.getMinAnzahlUnterschiedlicherModelle() != null) {
				minAnzahlUnterschiedlicherModelle = modellSetMinAnzahlEO.getMinAnzahlUnterschiedlicherModelle();
			}
			minAnzahlOTO.setMinAnzahlUnterschiedlicherModelle(minAnzahlUnterschiedlicherModelle);
			minAnzahlInModellSetMap.put(modellSet.getId(), minAnzahlOTO);
		}
		return minAnzahlInModellSetMap;
	}

	@Override
	public Map<Long, BCiPlanerMinAnzahlOTO> getMinAnzahlForModellSetsAccToStufen(
			int aJahr,
			String aNutzungType,
			int aJvzEinstufungOrJvz,
			List<BCiPlusMinAnzahlHhOTO> aPlusMinAnzahlHhOTOList) {

		List<BCcModellSetMinAnzahlEO> modellSetMinAnzahlEOList = planerDAO.getModellSetMinAnzahlEOList(
				aJahr,
				aNutzungType,
				aJvzEinstufungOrJvz);
		Map<Long, BCiPlanerMinAnzahlOTO> result = new HashMap<>();
		for (BCcModellSetMinAnzahlEO modellSetMinAnzahlEO : modellSetMinAnzahlEOList) {
			BCcModellSetEO modellSet = modellSetMinAnzahlEO.getModellSet();
			BCigdPlanerMinAnzahlOTO minAnzahlOTO = new BCcgdPlanerMinAnzahlOTO();

			BCiPlusMinAnzahlHhOTO minAnzahlHHCount = null;
			if (!CollectionUtils.isEmpty(aPlusMinAnzahlHhOTOList))
			{
				minAnzahlHHCount = aPlusMinAnzahlHhOTOList.stream().filter(w->w.getIdModelSet().equals(modellSet.getId())).findAny().orElse(null);
			}

			minAnzahlOTO.setMinAnzahl(getMinAnzahl(modellSetMinAnzahlEO.getMinAnzahl(),minAnzahlHHCount));

			int minAnzahlUnterschiedlicherModelle = 0;
			if (minAnzahlOTO.getMinAnzahl() > 0 && modellSetMinAnzahlEO.getMinAnzahlUnterschiedlicherModelle() != null) {
				minAnzahlUnterschiedlicherModelle = modellSetMinAnzahlEO.getMinAnzahlUnterschiedlicherModelle();
			}
			minAnzahlOTO.setMinAnzahlUnterschiedlicherModelle(minAnzahlUnterschiedlicherModelle);
			result.put(modellSet.getId(), minAnzahlOTO);
		}
		return result;
	}

	/**
	 * Get planer input data without modell set. Can be use in LW/VFW facade. Modell set object is <b>null</b>
	 *
	 * @param aRequestJahr jahr
	 * @param aRequestIdHaendler id of haendler from request
	 * @return input data for planer/portlet calculation
	 */
	@Override
	public BCiPlanerCache getPlanerInputDataWithoutModellSet(
			Integer aRequestJahr,
			Date aCalculationDate,
			Long aRequestIdHaendler,
			BCnModellSetGruppe aModellSetGruppe,
			List<BCiPlusMinAnzahlHhOTO> aPlusMinAnzahlHhOTOList) {

		Long hauptHaendlerID = haendlerCore.getHauptIdHaendler(aRequestJahr, aRequestIdHaendler);
		List<Long> idHaendlerList = haendlerCore.getHaendlerListOfHaendlerInTheSameHaendlerGrp(aRequestJahr, aRequestIdHaendler);

		BCcHaendlerEO haendlerEO = daoManager.getHaendlerDAO().getHaendler(hauptHaendlerID);

		BCnJvzType jvzType = BCnModellSetGruppe.getJVZType(aModellSetGruppe);
		Integer jvz = haendlerCore.getHaendlerJvzEinstufungOrJvz(hauptHaendlerID, aRequestJahr, jvzType);

		Map<Long, BCiPlanerMinAnzahlOTO> modellSetsMinAnzahlMap = new HashMap<>();
		if (jvz != null) {
			// Get min anzahl for modell sets
			modellSetsMinAnzahlMap = getAnzahlForModellGruppe(haendlerEO, aRequestJahr, aCalculationDate, aModellSetGruppe.getItemCode(), jvz, aPlusMinAnzahlHhOTOList);
		}

		BCcModellSetGruppeEO planerModellSetGruppe = planerDAO.getModellSetGruppeEO(aModellSetGruppe, aRequestJahr);

		// Get Stichtagmessung result list
		List<BCcPlanerStichtagPeriodeErgebnisEO> stichtagPeriodeErgebnis = planerDAO.getStichtagPeriodeErgebnisEOListOfHaendlerModellSetGruppe(
				hauptHaendlerID,
				planerModellSetGruppe);

		return new BCcPlanerCache(aRequestJahr, haendlerEO, idHaendlerList, modellSetsMinAnzahlMap, jvz, stichtagPeriodeErgebnis);
	}

	public boolean hasHaendlerToFulfillModellSetOnCalculationDate(
			BCcHaendlerEO aHaendlerEO,
			BCcModellSetEO aModellSet,
			Date aCalculationDate) {

		BCiDatePeriod neuwagenVertragPeriod = this.haendlerCore.getHaendlerVertragPeriod(
				aHaendlerEO,
				BCsHaendlerConsts.NEUWAGEN_HAENDLER_VERTRAG_ART_ID);
		boolean result = BCsHMDDateUtils.isDateInDateIntervalSafe(
				aCalculationDate,
				neuwagenVertragPeriod.getBegin(),
				neuwagenVertragPeriod.getEnd());

		if (result && (aModellSet.getHaendlerVertragArtId() != null)) {
			// ModellSet has to be tested only at the dealers with contract given by VertragArtId
			BCiDatePeriod specVertragPeriod = this.haendlerCore.getHaendlerVertragPeriod(aHaendlerEO, aModellSet.getHaendlerVertragArtId());
			result = result && (specVertragPeriod != null) && BCsHMDDateUtils.isDateInDateIntervalSafe(
					aCalculationDate,
					specVertragPeriod.getBegin(),
					specVertragPeriod.getEnd());
		}

		result = result && BCsHMDDateUtils.isDateInDateIntervalSafe(aCalculationDate, aModellSet.getDatumVon(), aModellSet.getDatumBis());

		return result;
	}

	@Override
	public Map<String, Integer> getModelSetList(BCiPlanerCache aInputData) {
		Map<String, Integer> minAnzahl = new HashMap<>();
		Map<Long, BCiPlanerMinAnzahlOTO> listOfMinAnzahl = aInputData.getObsoleteModellSetsMinAnzahlMap();
		List<BCcModellSetEO> modellSetList = aInputData.getObsoleteModellSetsList();
		modellSetList.forEach(modellSet -> minAnzahl.put(modellSet.getName(), listOfMinAnzahl.get(modellSet.getId()).getMinAnzahl()));
		return minAnzahl;
	}

	@Override
	public Date getLastDatenverarbeitungForImportDwhDatenPrgCode() {
		BCcDatenverarbeitungEO lastDatenverarbeitung = datenverarbeitungDAO.getLastDatenverarbeitungForImportDwhDatenPrgCode();
		return lastDatenverarbeitung.getDatumEnde();
	}

	@Override
	public BCiAktuelleReportModellSetDataOTO calculateAktuelleReportDataForModellSet(
			BCiPlanerCache aInputData,
			BCiPlanerErgebnisDataOTO aDataWithoutMinAnzahl,
			BCnModellSetGruppe aModellSetGruppe) {

		/* HPTASK ladislav.nagy 02.05.2020 13:26  Commented the following calling of calculatePortletDataWithMinAnzahl.
		 *   Generating of the report data was solved via getting Portlet data and then using them. This was not good way how to do it. */

		BCiPortletDataOTO recalculatedData = null;
//		BCiPortletDataOTO recalculatedData = calculatePortletDataWithMinAnzahl(
//				aDataWithoutMinAnzahl,
//				aInputData,
//				aModellSetGruppe);
		List<BCiPlanerBestellungOTO> bestellungen = aInputData.getObsoleteBestellungenList();
		List<BCiHaendlerReportStateOTO> lagerwagenAktuelleList = new ArrayList<>();

		int zusaetzlichZuErsetzenForAllModellSet = 0;

		Map<String, Integer> modellSetMinAnzahl = getModelSetList(aInputData);

		List<BCiPlanerPortletModellSetDetailOTO> portletData = recalculatedData.getResources();
		Collections.reverse(portletData);

		List<BCcModellSetEO> listOfModellSet = null;
		try {
			listOfModellSet = aInputData.getObsoleteModellSetsList();
		}
		catch (Exception aE) {
			aE.printStackTrace();
		}
		for (BCcModellSetEO modellSetEO : listOfModellSet) {

			// Return null if modell set is not supported today
			BCiPlanerPortletModellSetDetailOTO lagerWagenAktuelle = portletData
					.stream()
					.filter(lagwerWagenAktuelle -> lagwerWagenAktuelle.getModellSetName().equalsIgnoreCase(modellSetEO.getName())).findAny()
					.orElse(null);

			if (lagerWagenAktuelle == null) {
				// IT means modell set not supported now. Does it means that modell set is not in [datumVon, datumBis]
				lagerwagenAktuelleList.add(toHelper.fillHaendlerReportState(
						new BCcgdHaendlerReportStateOTO(), null, null, 0, 0, false));
			}
			else {
				String modellSetName = lagerWagenAktuelle.getModellSetName();
				int differenceBetweenIstAnzahlAndMinAnzahl = lagerWagenAktuelle.getCount();

				// Anzahl fehlender fahrzeuge
				int anzahlFehlenderFahrzeuge = (differenceBetweenIstAnzahlAndMinAnzahl >= 0) ? 0 : Math.abs(differenceBetweenIstAnzahlAndMinAnzahl);

				boolean isGesamt = false;
				if (modellSetEO instanceof BCcModellSetLwEO) {
					BCcModellSetLwEO lwModellSet = (BCcModellSetLwEO) modellSetEO;
					if (BCnLwPlanerModellSetTyp.GESAMT.getItemCode().equalsIgnoreCase(lwModellSet.getTyp())) {
						isGesamt = true;
					}
				}

				// Evaluate zusaetzlich Zu Ersetzen
				boolean finalIsGesamt = isGesamt;
				int greenCount = (int) bestellungen.stream().filter(bestellung ->
						((modellSetEO.getId().equals(bestellung.getIdModellSet()) && !finalIsGesamt) || finalIsGesamt)
								&& aDataWithoutMinAnzahl.getBestellungWertungMap().get(bestellung.getIdBestellung()) != null
								&& aDataWithoutMinAnzahl.getBestellungWertungMap().get(bestellung.getIdBestellung())
								== BCnBestellungWertungTyp.GUELTIG).count();

				int modellSetMinAnzahlValue = modellSetMinAnzahl.get(modellSetName);

				Map<Long, List<BCiPlanerAusnahmegenehmigungOTO>> modellSetAusnahmegenehmigung = aInputData.getObsoleteModellSetAusnahmegenehmigungMap();
				List<BCiPlanerAusnahmegenehmigungOTO> msAusnahmegenehmigungList = modellSetAusnahmegenehmigung.get(modellSetEO.getId());
				int ausnahmegenehmigung = msAusnahmegenehmigungList != null
						? msAusnahmegenehmigungList.stream().collect(Collectors.summingInt(BCiPlanerAusnahmegenehmigungOTO::getModellSetAnzahlFzg))
						: 0;
				int anzahlZusaetzlichZuErsetzen = 0;
				// Check if we need some grey to fulfill min anzahl
				if (differenceBetweenIstAnzahlAndMinAnzahl >= 0 && modellSetMinAnzahlValue > greenCount + ausnahmegenehmigung) {
					// If the dealer/dealer group fulfills the rules only with a help of Grau cars then
					anzahlZusaetzlichZuErsetzen = modellSetMinAnzahlValue - (greenCount + ausnahmegenehmigung);
				}
				else if (differenceBetweenIstAnzahlAndMinAnzahl < 0) {

					// if the dealer/dealer group does not fulfill the rules
					if (isGesamt) {
						anzahlZusaetzlichZuErsetzen = (int) bestellungen.stream().filter(bestellung ->
								aDataWithoutMinAnzahl.getBestellungWertungMap().get(bestellung.getIdBestellung()) != null
										&& aDataWithoutMinAnzahl.getBestellungWertungMap().get(bestellung.getIdBestellung())
										== BCnBestellungWertungTyp.IN_KARENZZEIT).count();
					}
					else {
						anzahlZusaetzlichZuErsetzen = (int) bestellungen.stream().filter(bestellung ->
								modellSetEO.getId().equals(bestellung.getIdModellSet())
										&& aDataWithoutMinAnzahl.getBestellungWertungMap().get(bestellung.getIdBestellung()) != null
										&& aDataWithoutMinAnzahl.getBestellungWertungMap().get(bestellung.getIdBestellung())
										== BCnBestellungWertungTyp.IN_KARENZZEIT).count();
					}

				}

				// Add in key value list
				lagerwagenAktuelleList.add(toHelper.fillHaendlerReportState(
						new BCcgdHaendlerReportStateOTO(), null,
						null,
						anzahlFehlenderFahrzeuge, anzahlZusaetzlichZuErsetzen, false));
			}
		}
		return toHelper.fillAktuelleReportDataOTO(zusaetzlichZuErsetzenForAllModellSet, lagerwagenAktuelleList);
	}

	@Override
	public BCiAktuelleReportStichtagDataOTO calculateAktuelleReportDataForStichtags(
			BCiPlanerCache aInputData,
			Long aIdHaendler,
			BCcModellSetGruppeEO aPlanerModellSetGruppe) {

		// Get Stichtagmessung result list
		List<BCcPlanerStichtagPeriodeErgebnisEO> stichtagPeriodeErgebnisList = planerDAO.getStichtagPeriodeErgebnisEOListOfHaendlerModellSetGruppe(
				aIdHaendler,
				aPlanerModellSetGruppe);

		AtomicInteger anzahlMonatErfuellt = new AtomicInteger();
		AtomicInteger anzahlMonatNichtErfuellt = new AtomicInteger();
		List<BCiHaendlerReportStateOTO> lagerwagenPerStichtag = new ArrayList<>();
		List<BCcModellSetEO> listOfModellSet = aInputData.getObsoleteModellSetsList();

		Map<Long, BCiPlanerAusnahmegenehmigungOTO> stichtagAusnahmegenehmigungMap = aInputData.geStichtagAusnahmegenehmigungMap();

		// ----------------------------------------------
		// Calculation for one Stichtag Periode Ergebnis
		// ----------------------------------------------

		stichtagPeriodeErgebnisList.forEach(stichtagPeriodeErgebnis -> {

			int anzahlFehlenderFahrzeuge = 0;
			int anzahlZusaetzlichZuErsetzen = 0;
			boolean isAusnahmegenehmigungUsed =
					(stichtagAusnahmegenehmigungMap.get(stichtagPeriodeErgebnis.getPlanerStichtagPeriodeMessung().getPlanerStichtagPeriode().getId())
							!= null);

			List<BCcPlanerStichtagPeriodeErgebnisModellSetEO> planerStichtagPeriodeErgebnisModellSetList = planerStichtagDAO
					.getListOfPlanerStichtagPeriodeErgebnisModellSetEO(stichtagPeriodeErgebnis.getId());

			boolean stichtagPeriodeErgebnisDataEmpty = planerStichtagPeriodeErgebnisModellSetList.isEmpty();

			if (stichtagPeriodeErgebnisDataEmpty) {
				// Quelle == Imported
				anzahlFehlenderFahrzeuge = !stichtagPeriodeErgebnis.isSindBasisBedingungenErfuellt() ? 1 : 0;

			}
			else {  // Quelle == Calculated by System

				List<Long> modellSetIdList = new ArrayList<>();
				Map<Long, BCcKeyValuePair<Integer, Integer>> modellSetMindAnzahlWithCurrentState = new HashMap<>();

				// -----------------------------------------------
				//  Zusaetzlich zu ersetzen (Karenzzeit Laeuft)
				// -----------------------------------------------

				for (BCcPlanerStichtagPeriodeErgebnisModellSetEO planerStichtagPeriodeErgebnisModellSet : planerStichtagPeriodeErgebnisModellSetList) {

					// Collect modell set IDs for later processing
					modellSetIdList.add(planerStichtagPeriodeErgebnisModellSet.getIdModellSet());
					modellSetMindAnzahlWithCurrentState.put(
							planerStichtagPeriodeErgebnisModellSet.getIdModellSet(),
							new BCcKeyValuePair<Integer, Integer>(
									planerStichtagPeriodeErgebnisModellSet.getMinAnzahl(),
									planerStichtagPeriodeErgebnisModellSet.getIstAnzahl()));

					int mindAnzahl = planerStichtagPeriodeErgebnisModellSet.getMinAnzahl();
					int istAnzahlGueltig = planerStichtagPeriodeErgebnisModellSet.getIstAnzahlGueltig();
					int istAnzahlInKarenzzeit = planerStichtagPeriodeErgebnisModellSet.getIstAnzahlInKarenzzeit();
					int istAnzahlAG = planerStichtagPeriodeErgebnisModellSet.getIstAnzahlAusnahmegenehmigung();

					// Calculation Formula
					anzahlZusaetzlichZuErsetzen += Math.min(
							Math.max(mindAnzahl - istAnzahlGueltig - istAnzahlAG, 0),
							istAnzahlInKarenzzeit);

				}

				// -----------------------------------------------
				// Anzahl fehlender Fahrzeuge
				// -----------------------------------------------

				List<BCcModellSetEO> modellSetList = planerDAO.getModellSetEOList(modellSetIdList);
				Map<Long, BCiKeyValueOTO<BCcModellSetEO, List<BCcModellSetEO>>> modellSetTree = buildModellSetTree(modellSetList);

				anzahlFehlenderFahrzeuge = calculateAnzahlFehlenderFahrzeuge(
						aInputData.getHauptHaendlerEO(),
						aInputData.getObsoleteCalculationForDateWithTime(),
						modellSetTree,
						modellSetMindAnzahlWithCurrentState);
			}

			// Anzahl Monate erfuellt
			if (anzahlFehlenderFahrzeuge == 0) {
				anzahlMonatErfuellt.getAndIncrement();
			}
			else {
				anzahlMonatNichtErfuellt.getAndIncrement();
			}
			lagerwagenPerStichtag.add(toHelper.fillHaendlerReportState(
					new BCcgdHaendlerReportStateOTO(),
					stichtagPeriodeErgebnis.getErgebnisQuelle(),
					stichtagPeriodeErgebnisDataEmpty,
					anzahlFehlenderFahrzeuge,
					anzahlZusaetzlichZuErsetzen,
					isAusnahmegenehmigungUsed));

		});

		// Calculate  mindestbestand = number of cars that are at a minimum required to fulfil "Lagerwagen-Richtlinie"
		AtomicInteger mindestbestand = new AtomicInteger();
		List<BCcModellSetEO> modellSetList = aInputData.getObsoleteModellSetsList();
		Map<Long, BCiPlanerMinAnzahlOTO> minAnzahlMap = aInputData.getObsoleteModellSetsMinAnzahlMap();
		modellSetList.forEach(modellSet -> {
			if (modellSet.getModelSetAlsHaupt() == null) {
				mindestbestand.getAndAdd(minAnzahlMap.get(modellSet.getId()).getMinAnzahl());
			}
		});

		return toHelper.fillAktuelleReportStichtagDataOTO(
				lagerwagenPerStichtag,
				anzahlMonatErfuellt.get(),
				anzahlMonatNichtErfuellt.get(),
				mindestbestand.get());
	}

	@Override
	public BCiDatePeriod computeKarenzzeitPeriod(
			BCnModellSetGruppe aModellSetGruppe,
			BCiPlanerBestellungOTO aBestellung,
			Date aDesiredStartOfKarenzzeitPeriod,
			BCiDatePeriod aYearPeriod) {

		if (aModellSetGruppe == null || aBestellung == null || aYearPeriod == null || aYearPeriod.getBegin() == null
				|| aYearPeriod.getEnd() == null
				|| aDesiredStartOfKarenzzeitPeriod == null) {
			return null;
		}

		BCiDatePeriod period = null;
		int karenzzeitInTagen = aBestellung.getKarenzzeitInTagen();

		// Pre-condition removed by request HMDSMS-338 (Show grey bars also in the future)
		// Test pre-conditions
		//Date yearBegin = incrementDatumByTagen(aYearPeriod.getBegin(), -karenzzeitInTagen);
		//Date yearEnd = incrementDatumByTagen(aYearPeriod.getEnd(), -karenzzeitInTagen);
		//boolean preConditionsFullFilled =	istDatumInInterval(yearBegin, yearEnd, aDesiredStartOfKarenzzeitPeriod);

		// Create Karenzzeit period
		//if (preConditionsFullFilled)	{
		Date periodStart = incrementDatumByTagen(aDesiredStartOfKarenzzeitPeriod, 1);
		Date periodEnd = incrementDatumByTagen(aDesiredStartOfKarenzzeitPeriod, karenzzeitInTagen);
		period = new BCcDatePeriod(getStartingTimeOfTheDay(periodStart), getMidNight(periodEnd));
		//}

		return period;
	}

	@Override
	public List<BCiPlanerAusnahmegenehmigungOTO> getPlanerAusnahmegenehmigungList(
			Long aIdHaendler, Integer aJahr, BCnModellSetGruppe aModellSetGruppe, BCnAusnahmegenehmigungType aAusnahmegenehmigungType) {

		List<BCcPlanerAusnahmegenehmigungEO> ausnahmegenehmigungList = daoManager.getPlanerDAO().getAusnahmegenehmigungEOList(
				aIdHaendler,
				aJahr,
				aModellSetGruppe,
				aAusnahmegenehmigungType);

		List<BCiPlanerAusnahmegenehmigungOTO> result = new ArrayList<>();
		ausnahmegenehmigungList.forEach(ausnahmegenehmigung -> result.add(toHelper.fillAusnahmegenehmigung(ausnahmegenehmigung)));

		return result;
	}

	@Override
	public Map<Long, BCiKeyValueOTO<BCcModellSetEO, List<BCcModellSetEO>>> buildModellSetTree(List<? extends BCcModellSetEO> aModellSetList) {
		Map<Long, BCiKeyValueOTO<BCcModellSetEO, List<BCcModellSetEO>>> modellSetTree = new HashMap<>();

		for (BCcModellSetEO modellSet : aModellSetList) {
			if (modellSet.getModelSetAlsHaupt() == null) { // is master
				List<BCcModellSetEO> subModellSetList = aModellSetList.stream()
						.filter(ms -> modellSet.getId().equals(ms.getIdModellSetAlsHaupt()))
						.collect(Collectors.toList());

				BCigdKeyValueOTO<BCcModellSetEO, List<BCcModellSetEO>> subModellSet = new BCcgdKeyValueOTO<>();
				subModellSet.setId(modellSet);
				subModellSet.setText(subModellSetList);
				modellSetTree.put(modellSet.getId(), subModellSet);
			}
		}

		return modellSetTree;
	}

	@Override
	public int calculateAnzahlFehlenderFahrzeuge(
			BCcHaendlerEO aHaendlerEO,
			Date aCalculationDate,
			Map<Long, BCiKeyValueOTO<BCcModellSetEO, List<BCcModellSetEO>>> aModellSetTree,
			Map<Long, BCcKeyValuePair<Integer, Integer>> aModellSetMindAnzahlWithCurrentState) {

		int anzahlFehlenderFahrzeuge = 0;

		// Iterate only master modell set
		for (Map.Entry<Long, BCiKeyValueOTO<BCcModellSetEO, List<BCcModellSetEO>>> masterModellSet : aModellSetTree.entrySet()) {

			BCcKeyValuePair<Integer, Integer> masterModellSetMindAnzahlWithCurrentState = aModellSetMindAnzahlWithCurrentState.get(
					masterModellSet.getKey());
			// count of missing Bestellungen for master modell set without sub model sets count
			int masterModellSetCount = Math.max(
					0,
					masterModellSetMindAnzahlWithCurrentState.getKey() - masterModellSetMindAnzahlWithCurrentState.getValue());

			// count of missing Bestellungen for sub model sets of given master modell set
			int subModellSetCount = 0;
			for (BCcModellSetEO subModellSet : masterModellSet.getValue().getText()) {

				// Check if we should evaluate the modell set
				if (hasHaendlerToFulfillModellSetOnCalculationDate(aHaendlerEO, subModellSet, aCalculationDate)) {
					BCcKeyValuePair<Integer, Integer> subModellSetMindAnzahlWithCurrentState = aModellSetMindAnzahlWithCurrentState.get(subModellSet.getId());
					subModellSetCount += Math.max(
							0,
							subModellSetMindAnzahlWithCurrentState.getKey() - subModellSetMindAnzahlWithCurrentState.getValue());
				}

			}

			anzahlFehlenderFahrzeuge += Math.max(masterModellSetCount, subModellSetCount);
		}

		return anzahlFehlenderFahrzeuge;
	}

	private int calculateModellSetMinAnzahl(
			int aJahr,
			Date aCalculationDate,
			BCcModellSetEO aModellSetEO,
			BCcModellSetMinAnzahlEO aModellSetMinAnzahlEO,
			BCiDatePeriod aModellSetVertragPeriod,
			BCiPlusMinAnzahlHhOTO aMinAnzahlHHCount) {

		// If modell set requires to have specific VERTRAG_ART_ID and Haendler does not have it then mind. anzahl is set to 0
		if (aModellSetEO.getHaendlerVertragArtId() != null) {

			if (aModellSetVertragPeriod == null) { // Haendler does not have Vertrag for that modell set
				return 0;
			}

			// Falls der Händler einen Vertrag hat, der mindestens ein Tag in dem ausgewerteten Jahr gültig ist, zeigen wir die minimale Anzahl
			// Ansonsten zeigen wir Mind. Anzahl = 0.
			if (aModellSetVertragPeriod.isPeriodAtLeastOneDayInYear(aJahr)) {
				// HMDSMS-438 Planers - test ModellSet till DATUM_BIS when it is set (bug)
				// remove resolveModellSetMinAnzahlIncludingDatumVonBis()
				return getMinAnzahl(aModellSetMinAnzahlEO.getMinAnzahl(),aMinAnzahlHHCount); // return resolveModellSetMinAnzahlIncludingDatumVonBis(aModellSetEO.getDatumVon(), aModellSetEO.getDatumBis(), aCalculationDate, aModellSetMinAnzahlEO.getMinAnzahl());
			}
			else {
				return 0;
			}
		}

		// HMDSMS-438 Planers - test ModellSet till DATUM_BIS when it is set (bug)
		// remove resolveModellSetMinAnzahlIncludingDatumVonBis()
		return getMinAnzahl(aModellSetMinAnzahlEO.getMinAnzahl(),aMinAnzahlHHCount); // resolveModellSetMinAnzahlIncludingDatumVonBis(aModellSetEO.getDatumVon(), aModellSetEO.getDatumBis(), aCalculationDate, aModellSetMinAnzahlEO.getMinAnzahl());
	}

	private int getMinAnzahl(Integer aMinAnzahl, BCiPlusMinAnzahlHhOTO aMinAnzahlHHCount) {
		var value = aMinAnzahl;
		if (aMinAnzahlHHCount!=null)
		{
			value += aMinAnzahlHHCount.getCount();
		}
		return value;
	}

	/**
	 * Helper method to check if calculation date is in interval of modell set validity.
	 *
	 * @param datumVon date from
	 * @param datumBis date to
	 * @param aCalculationDate calculation date
	 * @param currentValue value to return in case when calculation date is in interval of modell set validity
	 * @return 0 or currentValue
	 */
	// tato metoda jiz se nepouziva
	private int resolveModellSetMinAnzahlIncludingDatumVonBis(Date datumVon, Date datumBis, Date aCalculationDate, int currentValue) {
		BCiDatePeriod period = new BCcDatePeriod(datumVon, datumBis);
		if (period.isInOpenPeriod(aCalculationDate)) {
			return currentValue;
		}
		return 0;
	}

	// =======================================================================================================================================
	// Aktuelle ergebnis calculation
	// Code block bellow this lines need refactoring
	// =======================================================================================================================================

	/* HPTASK ladislav.nagy 09.04.2020 10:25  Obecna metoda, ktera vezme vysledek z processBestellung (napr. LW2019) a v nem najde stav k danemu datumu.
	 *   Metoda se vola z jobu pocitajiciho AKt. pocty pro Browse. */
	protected BCnPlanerEventColor calculateDataForBestellung(
			BCiPlanerBestellungOTO aBestellung,
			BCnModellSetGruppe aModellSetGruppe,
			BCiDatePeriod aHaendleVertragPeriod,
			Date aToday,
			BCiDatePeriod aYearPeriod) {

		Date lastBarEndDatum = null;

		Date zulassungErfassungDatum = null;
		Date fakturaDatum = null;

		Date startDatumDarkGreen;
		Date endDatumDarkGreen;

		////////////////////////////////
		// DARK GREEN
		////////////////////////////////

		if (aModellSetGruppe == getModellSetGruppeTyp()) {

			startDatumDarkGreen = aBestellung.getZulassungErfassungDatum();

			endDatumDarkGreen = getMinDatum(
					incrementDatumByTagen(aBestellung.getEndkundeZulassungErfassungDatum(), -1),
					incrementDatumByTagen(aBestellung.getZulassungErfassungDatum(), aBestellung.getVfwMaxHaltedauerInTagen() - 1),
					aHaendleVertragPeriod.getEnd()
			);

		}
		else {

			startDatumDarkGreen = getMaxDatum(
					aBestellung.getBestellungDatum(),
					aHaendleVertragPeriod.getBegin());

			if (aBestellung.getZulassungErfassungDatum() != null && aBestellung.getFakturaDatum() != null &&
					aBestellung.getZulassungVerkaufsTypCode().equals(BCiLwPlaner2020DAO.ZULASSUNG_VERKAUFS_TYP_CODE_FOR_VALID_CAR) &&
					aBestellung.getZulassungErfassungDatum().compareTo(localDateAsDate(LocalDate.parse("2020-06-30"))) <= 0 &&
					aBestellung.getZulassungErfassungDatum().compareTo(incrementDatumByTagen(
							aBestellung.getFakturaDatum(),
							aBestellung.getModellSetMaxAlterInTagen() - 1)) <= 0) {
				zulassungErfassungDatum =
						aBestellung.getZulassungErfassungDatum() != null ?
								incrementDatumByTagen(aBestellung.getZulassungErfassungDatum(), -1 + 90) :
								null;

				fakturaDatum = null;
			}
			else {
				zulassungErfassungDatum =
						aBestellung.getZulassungErfassungDatum() != null ? incrementDatumByTagen(aBestellung.getZulassungErfassungDatum(), -1) : null;
				fakturaDatum = aBestellung.getFakturaDatum() != null ? incrementDatumByTagen(
						aBestellung.getFakturaDatum(),
						aBestellung.getModellSetMaxAlterInTagen() - 1) : null;
			}

			endDatumDarkGreen = getMinDatum(
					zulassungErfassungDatum,
					fakturaDatum,
					aHaendleVertragPeriod.getEnd(),
					aToday,
					aBestellung.getEndkundeZulassungErfassungDatum() != null ? incrementDatumByTagen(
							aBestellung.getEndkundeZulassungErfassungDatum(),
							-1) : null,
					aBestellung.getFakturaStornoDatum() != null ? incrementDatumByTagen(aBestellung.getFakturaStornoDatum(), -1) : null,
					aBestellung.getKfzRuecknahmeDatum() != null ? incrementDatumByTagen(aBestellung.getKfzRuecknahmeDatum(), -1) : null,
					aBestellung.getKundenvertragDatum() != null
							? incrementDatumByTagen(aBestellung.getKundenvertragDatum(), -1)
							: null); // only for 2020
		}

		if (startDatumDarkGreen != null && endDatumDarkGreen != null && endDatumDarkGreen.getTime() > startDatumDarkGreen.getTime()) {
			if (BCsCommonUtils.istDatumInInterval(startDatumDarkGreen, getMidNight(endDatumDarkGreen), aToday)) {
				return BCnPlanerEventColor.DARK_GREEN;
			}
			lastBarEndDatum = getMidNight(endDatumDarkGreen);
		}

		////////////////////////////////
		// LIGHT GREEN
		////////////////////////////////

		Date endDatumLightGreen = null;
		Date startDatumLightGreen = null;

		if (aModellSetGruppe == getModellSetGruppeTyp()) {

			if (endDatumDarkGreen != null && endDatumDarkGreen.compareTo(aToday) == 0) {

				startDatumLightGreen = incrementDatumByTagen(aToday, 1);

				endDatumLightGreen = getMinDatum(
						incrementDatumByTagen(aBestellung.getEndkundeZulassungErfassungDatum(), -1),
						incrementDatumByTagen(aBestellung.getZulassungErfassungDatum(), aBestellung.getVfwMaxHaltedauerInTagen() - 1),
						aHaendleVertragPeriod.getEnd()
				);
			}

		}
		else {

			// Test pre-condition
			if (endDatumDarkGreen != null && endDatumDarkGreen.compareTo(aToday) == 0  // Dark green bar ends "Today"
					&& aBestellung.getFakturaStornoDatum() == null                            // Faktura-Stornodatum is null
					&& aBestellung.getKfzRuecknahmeDatum() == null                            // Rücknahmedatum is null
					&& aBestellung.getKundenvertragDatum() == null)                          // Kundenvertrag datum is null   [only for 2020]
			{
				startDatumLightGreen = incrementDatumByTagen(aToday, 1);

				endDatumLightGreen = getMinDatum(
						zulassungErfassungDatum,
						fakturaDatum,
						incrementDatumByTagen(aToday, aBestellung.getModellSetMaxAlterInTagen() - 1),
						aHaendleVertragPeriod.getEnd()
				);

			}
		}

		if (endDatumLightGreen != null && startDatumLightGreen != null) {
			lastBarEndDatum = getMidNight(endDatumLightGreen);
		}

		////////////////////////////////
		// GREY
		////////////////////////////////

		BCiDatePeriod karenzzeitPeriod = computeKarenzzeitPeriod(aModellSetGruppe, aBestellung, lastBarEndDatum, aYearPeriod);
		if (karenzzeitPeriod != null && istDatumInInterval(karenzzeitPeriod.getBegin(), karenzzeitPeriod.getEnd(), aToday)) {
			return BCnPlanerEventColor.GREY;
		}

		/* HPTASK Stefan Felber 16.05 17:07:48  RED??? this is probaly only workaround to return some value, but in the end is not used
		    after refactoring this method will be probably changed or removed.
		 */
		return BCnPlanerEventColor.DARK_RED;
	}

	protected BCcCounterHelper calculateErgebnisForOneModelSet(
			Date aCalculationDate,
			BCcModellSetEO aModellSetEO,
			BCnModellSetGruppe aModellSetGruppe,
			List<BCiPlanerBestellungOTO> aBestellungList,
			Map<Long, BCiPlanerMinAnzahlOTO> aModellSetsMinAnzahlMap,
			Long aIdHaendler,
			BCiDatePeriod aHaendlerVertragPeriod) {

		Calendar calendar = Calendar.getInstance();
		calendar.setTime(aCalculationDate);
		Date startOfYear = BCsCommonUtils.getStartOfYear(calendar.get(Calendar.YEAR));
		Date endOfYear = BCsCommonUtils.getEndOfYear(calendar.get(Calendar.YEAR));
		BCiDatePeriod datePeriod = new BCcDatePeriod(startOfYear, endOfYear);

		// get bestellung for modell set
		List<BCiPlanerBestellungOTO> bCcBestellungEOList = aBestellungList.stream().filter(bs -> aModellSetEO.getId().equals(
				bs.getIdModellSet())).collect(
				Collectors.toList());

		// Counters which calculate bars for today
		AtomicInteger greenCount = new AtomicInteger(0);
		AtomicInteger greyCount = new AtomicInteger(0);
		AtomicInteger orangeCount = new AtomicInteger(0);

		// Colors for EO object for values GRAU and ROT
		AtomicInteger anzahlGrey = new AtomicInteger(0);
		AtomicInteger anzahlRot = new AtomicInteger(0);

		if (aModellSetsMinAnzahlMap == null) {
			throw new IllegalStateException("JVZ not defined for Haendler - modell set min. anzahl is undefined");
		}
		Integer minAnzahl = aModellSetsMinAnzahlMap.get(aModellSetEO.getId()).getMinAnzahl();

		bCcBestellungEOList.forEach(aBestellungEO -> {
			switch (calculateDataForBestellung(aBestellungEO, aModellSetGruppe, aHaendlerVertragPeriod, aCalculationDate, datePeriod)) {
			case DARK_GREEN:
				greenCount.incrementAndGet();
				break;
			case GREY:
				greyCount.incrementAndGet();
				break;
			default:
			}
		});

		BCiCommonPlanerDAO planerDAO = daoManager.getPlanerDAO();
		List<BCcPlanerAusnahmegenehmigungEO> ausnahmegenehmigungEOList = planerDAO.getAusnahmegenehmigungEOList(
				aIdHaendler,
				aModellSetEO.getId());

		ausnahmegenehmigungEOList.forEach(as -> {

			Date von = BCsCommonUtils.getStartingTimeOfTheDay(as.getModellSetDatumVon());
			Date bis = BCsCommonUtils.getMidNight(as.getModellSetDatumBis());

			if (von != null && bis != null
					&& von.getTime() <= aCalculationDate.getTime() && aCalculationDate.getTime() <= bis.getTime()) {
				orangeCount.addAndGet(as.getModellSetAnzahlFahrzeuge());
			}
		});

		// if grey is present in modell set
		if (greenCount.get() + orangeCount.get() < minAnzahl && greenCount.get() + orangeCount.get() + greyCount.get() >= minAnzahl) {
			anzahlGrey.incrementAndGet();
		}

		// if min anzahl is higher than number of cars
		if (greenCount.get() + orangeCount.get() + greyCount.get() < minAnzahl) {
			if (!((aModellSetEO.getDatumVon() != null && aModellSetEO.getDatumVon().getTime() > aCalculationDate.getTime())
					|| (aModellSetEO.getDatumBis() != null && aModellSetEO.getDatumBis().getTime() < aCalculationDate.getTime()))) {
				anzahlRot.incrementAndGet();
			}
		}
		return new BCcCounterHelper(greenCount.get(), greyCount.get(), orangeCount.get(), anzahlGrey.get(), anzahlRot.get());
	}

	/**
	 * Calculate anzahl values from current modell set values
	 *
	 * @param aMinAnzahl min anzahl for modell set
	 * @param aModellSetGreenBar number of green bar
	 * @param aModellSetOrangeBar number of orange bar
	 * @param aModellSetGreyBar number of grey bar
	 * @param aAnzahlGrey anzahl grey
	 * @param aAnzahlRot anzahl rot
	 */
	protected void calculateAnzahl(
			Date aCalculationDate,
			BCcModellSetEO aModellSetEO,
			Integer aMinAnzahl,
			AtomicInteger aModellSetGreenBar,
			AtomicInteger aModellSetOrangeBar,
			AtomicInteger aModellSetGreyBar,
			AtomicInteger aAnzahlGrey,
			AtomicInteger aAnzahlRot) {

		if (aMinAnzahl != null) {
			if (aModellSetGreenBar.get() + aModellSetOrangeBar.get() < aMinAnzahl
					&& aModellSetGreenBar.get() + aModellSetOrangeBar.get() + aModellSetGreyBar.get() >= aMinAnzahl) {
				aAnzahlGrey.incrementAndGet();
			}
			else if (aModellSetGreenBar.get() + aModellSetOrangeBar.get() + aModellSetGreyBar.get() < aMinAnzahl) {
				if (!((aModellSetEO.getDatumVon() != null && aModellSetEO.getDatumVon().getTime() > aCalculationDate.getTime())
						|| (aModellSetEO.getDatumBis() != null && aModellSetEO.getDatumBis().getTime() < aCalculationDate.getTime()))) {
					aAnzahlRot.incrementAndGet();
				}
			}
		}
	}

	protected BCcPlanerAktuellesErgebnisEO fillPlanerAktuelleErgebnisEO(
			Date aCalculationDate,
			BCcPlanerAktuellesErgebnisEO aAktuelleErgebnisEO,
			BCnModellSetGruppe aModellSetGruppe,
			BCcHaendlerEO aHaendlerEO,
			int aGreen,
			int aOrange,
			int aGrey,
			int aAnzahlGrau,
			int aAnzahlRot) {
		aAktuelleErgebnisEO.setAnzahlGewertet(aGreen + aOrange + aGrey);
		aAktuelleErgebnisEO.setAnzahlGewertetOhneKarenz(aGreen + aOrange);
		aAktuelleErgebnisEO.setAnzahlGrau(aAnzahlGrau);
		aAktuelleErgebnisEO.setAnzahlRot(aAnzahlRot);
		aAktuelleErgebnisEO.setDatum(aCalculationDate);
		aAktuelleErgebnisEO.setNutzungTyp(aModellSetGruppe.getItemCode());
		aAktuelleErgebnisEO.setHaendlerEO(aHaendlerEO);
		aAktuelleErgebnisEO.setIdHaendler(aHaendlerEO.getIdHaendler()); /* LPTASK Stefan Felber 08.10 10:33:48  only setHaendlerEO() and there set ID */
		return aAktuelleErgebnisEO;
	}

	// =======================================================================================================================================
	// =======================================================================================================================================
	// =======================================================================================================================================
	//
	// Low-level routines for processing bestellung, to calculate colors, to process special lines in planers, ...
	//
	// =======================================================================================================================================
	// =======================================================================================================================================
	// =======================================================================================================================================

	/**
	 * Process resources for special lines like, Aktuelle Messung gesamt or Richtlinie.
	 *
	 * @param aCalculationDatum calculation date
	 * @param aResourceOTOList list of resources
	 * @param aMinAnzahl min anzahl
	 * @param aMinAnzahlUnterschiedlicherModelle min anzahl unterschiedlicher modelle
	 * @param aStartingDatum date from which resource processing continue
	 * @param aType type of special line
	 * @param aDatumVon date from
	 * @param aDatumBis date to
	 * @param aModellSetVertragPeriod Vertrag period of modell set if modell set is limited by Vertrag
	 * @return List of events
	 */
	private List<BCiEventOTO> processResourcesForSpecialLines(
			Date aCalculationDatum,
			List<BCiResourceOTO> aResourceOTOList,
			int aMinAnzahl,
			Integer aMinAnzahlUnterschiedlicherModelle,
			Date aStartingDatum,
			BCnTypeOfSpecialLines aType, // pro Richlinie or pro Gesamt
			Date aDatumVon,
			Date aDatumBis,
			BCiDatePeriod aModellSetVertragPeriod) {

		List<BCiEventOTO> eventsListToReturn = new ArrayList<>();
		Date currentPosition = aStartingDatum;
		Date nextToCheckDatum;
		Date startResourceDate = aStartingDatum;
		BCnPlanerEventColor colorToRemember = null;
		boolean shouldEvaluate = true;

		Calendar calendar = Calendar.getInstance();
		calendar.setTime(aCalculationDatum);
		Date startOfYear = BCsCommonUtils.getStartOfYearTimestamp(calendar.get(Calendar.YEAR));

		Date validationDateVon = aDatumVon;  // od kdy chci kreslit
		Date validationDateBis = aDatumBis;  // do kdy chci kreslit

		// Chybí zde použití HaendlerNW Vertrag

		if (aModellSetVertragPeriod != null) {
			if (aDatumVon == null) {
				validationDateVon = aModellSetVertragPeriod.getBegin();
			}
			else if (aModellSetVertragPeriod.getBegin() == null) {
				validationDateVon = aDatumVon;
			}
			else if (aDatumVon.getTime() <= aModellSetVertragPeriod.getBegin().getTime()) {
				validationDateVon = aModellSetVertragPeriod.getBegin();
			}
			else {
				validationDateVon = aDatumVon;
			}
			if (aDatumBis == null) {
				validationDateBis = aModellSetVertragPeriod.getEnd();
			}
			else if (aModellSetVertragPeriod.getEnd() == null) {
				validationDateBis = aDatumBis;
			}
			else if (aDatumBis.getTime() <= aModellSetVertragPeriod.getEnd().getTime()) {
				validationDateBis = aDatumBis;
			}
			else {
				validationDateBis = aModellSetVertragPeriod.getEnd();
			}
		}

		if (!aResourceOTOList.isEmpty() && !aResourceOTOList.get(0).getEvents().isEmpty()) {

			while (shouldEvaluate) {

				BCiEventOTO event = aResourceOTOList.get(0).getEvents().get(0);

				if (startResourceDate == null) {
					startResourceDate = event.getStartDate();
				}

				if (currentPosition == null) {
					currentPosition = event.getStartDate();
				}

				if (colorToRemember == null) {
					BCcDataHelper data;
					if (BCnTypeOfSpecialLines.RICHT_LINE.equals(aType)) {
						data = processCurrentPositionColor(
								aCalculationDatum,
								aResourceOTOList,
								aMinAnzahl,
								aMinAnzahlUnterschiedlicherModelle,
								currentPosition,
								aModellSetVertragPeriod);
					}
					else {
						data = processCurrentPositionForAktuelleMessungGesamt(aCalculationDatum, aResourceOTOList, currentPosition);
					}
					nextToCheckDatum = data.getTheNextDatumToCheck();
					colorToRemember = data.getEventColor();
				}
				else {
					BCcDataHelper data;
					if (BCnTypeOfSpecialLines.RICHT_LINE.equals(aType)) {
						data = processCurrentPositionColor(
								aCalculationDatum,
								aResourceOTOList,
								aMinAnzahl,
								aMinAnzahlUnterschiedlicherModelle,
								currentPosition,
								aModellSetVertragPeriod);
					}
					else {
						data = processCurrentPositionForAktuelleMessungGesamt(aCalculationDatum, aResourceOTOList, currentPosition);
					}
					nextToCheckDatum = data.getTheNextDatumToCheck();
					BCnPlanerEventColor newColor = data.getEventColor();

					// use old color if new == null
					if (newColor == null) {
						newColor = colorToRemember;
					}

					// Compare colors
					if (!newColor.equals(colorToRemember)) {
						if (currentPosition.getTime() - startResourceDate.getTime() > 2000) {
							// HMDSMS-422 This trick with eventsListToReturn.isEmpty() is here to draw start of the year correctly ( = getStartingTimeOfTheDay)
							// However modell set can be set with datumVon later in the year and we dont draw RED bars before datumVon, eventsListToReturn can be empty and it cause
							// incorectly calculated startResourceDate.
							// For backward compatibility is added condition startResourceDate.equals(startOfYear) to guarantee that only for bars drawing from 1.1. we check empty list.
							startResourceDate = (eventsListToReturn.isEmpty() && startResourceDate.equals(startOfYear))
									? getStartingTimeOfTheDay(startResourceDate)
									: incrementDatumBySeconds(getMidNight(startResourceDate), 1);
							if (BCnPlanerEventColor.DARK_RED.equals(colorToRemember) && currentPosition.getTime() > aCalculationDatum.getTime()) {
								BCiEventOTO eventToFill = getRedEvent(
										aCalculationDatum,
										validationDateVon,
										validationDateBis,
										startResourceDate,
										aCalculationDatum,
										colorToRemember);
								if (eventToFill != null) {
									eventsListToReturn.add(eventToFill);
								}
							}
							else {
								BCiEventOTO eventToFill = fillEvent(
										aCalculationDatum,
										validationDateVon,
										validationDateBis,
										startResourceDate,
										currentPosition,
										colorToRemember);
								if (eventToFill != null) {
									eventsListToReturn.add(eventToFill);
								}
							}
						}
						colorToRemember = newColor;
						startResourceDate = currentPosition;
					}
				}

				// Posud pomocna data, nyni se budou pocitat barevne events (nekde se tu i merguji (zelene,...) dohromady)

				// Continue only if we have new datum
				if (nextToCheckDatum != null) {
					currentPosition = nextToCheckDatum;
				}
				else {
					shouldEvaluate = false;
					// HMDSMS-422 This trick with eventsListToReturn.isEmpty() is here to draw start of the year correctly ( = getStartingTimeOfTheDay)
					// However modell set can be set with datumVon later in the year and we dont draw RED bars before datumVon, eventsListToReturn can be empty and it cause
					// incorectly calculated startResourceDate.
					// For backward compatibility is added condition startResourceDate.equals(startOfYear) to guarantee that only for bars drawing from 1.1. we check empty list.
					startResourceDate = (eventsListToReturn.isEmpty() && startResourceDate.equals(startOfYear))
							? getStartingTimeOfTheDay(startResourceDate)
							: incrementDatumBySeconds(getMidNight(startResourceDate), 1);
					if (currentPosition.getTime() < aCalculationDatum.getTime()) {
						if (BCnPlanerEventColor.DARK_RED.equals(colorToRemember)) {
							BCiEventOTO eventToFill = getRedEvent(
									aCalculationDatum,
									validationDateVon,
									validationDateBis,
									startResourceDate,
									aCalculationDatum,
									colorToRemember);
							if (eventToFill != null) {
								eventsListToReturn.add(eventToFill);
							}
						}
						else {
							if (currentPosition.getTime() - startResourceDate.getTime() > 2000) {
								BCiEventOTO eventToFill = fillEvent(
										aCalculationDatum,
										validationDateVon,
										validationDateBis,
										startResourceDate,
										currentPosition,
										colorToRemember);
								if (eventToFill != null) {
									eventsListToReturn.add(eventToFill);
								}
							}

						}
					}
					else if (currentPosition.getTime() - startResourceDate.getTime() > 2000) {
						if (BCnPlanerEventColor.DARK_RED.equals(colorToRemember) && currentPosition.getTime() > aCalculationDatum.getTime()) {
							BCiEventOTO eventToFill = getRedEvent(
									aCalculationDatum,
									validationDateVon,
									validationDateBis,
									startResourceDate,
									aCalculationDatum,
									colorToRemember);
							if (eventToFill != null) {
								eventsListToReturn.add(eventToFill);
							}
						}
						else {
							BCiEventOTO eventToFill = fillEvent(
									aCalculationDatum,
									validationDateVon,
									validationDateBis,
									startResourceDate,
									currentPosition,
									colorToRemember);
							if (eventToFill != null) {
								eventsListToReturn.add(eventToFill);
							}
						}
					}

				}
			}

		}

//		Zde resit Summary-Info, kdy mam testovat + gumovani, jen pro Richtlinie
//		něco jako eventsListToReturn  = vygumuj(eventsListToReturn) ... zatim jen guovani cervene, casem vse

		return eventsListToReturn;
	}

	/**
	 * Fill current event
	 *
	 * @param aCalculationDatum calculation date
	 * @param aDatumVon Modell set datum von
	 * @param aDatumBis Modell set datum bis
	 * @param aStartDateOfEvent start event datum
	 * @param aEndDateOfEvent end event datum
	 * @param aColor a color
	 * @return Event OTO
	 */
	private BCiEventOTO fillEvent(
			Date aCalculationDatum,
			Date aDatumVon,
			Date aDatumBis,
			Date aStartDateOfEvent,
			Date aEndDateOfEvent,
			BCnPlanerEventColor aColor) {
		if (BCnPlanerEventColor.DARK_RED.equals(aColor)) {
			return getRedEvent(aCalculationDatum, aDatumVon, aDatumBis, aStartDateOfEvent, aEndDateOfEvent, aColor);
		}
		else if (aStartDateOfEvent.getTime() < aEndDateOfEvent.getTime()) {
			return toHelper.fillEvent(
					EMPTY_STRING,
					aStartDateOfEvent,
					getMidNight(aEndDateOfEvent),
					aColor.getColorText());
		}
		return null;
	}

	/**
	 * Calculate if red event can be in chart.
	 *
	 * @param aCalculationDatum calculation date
	 * @param aDatumVon Modell set datum von
	 * @param aDatumBis Modell set datum bis
	 * @param aStartDateOfEvent start event datum
	 * @param aEndDateOfEvent end event datum
	 * @param aColor a color
	 * @return Event OTO
	 */
	private BCiEventOTO getRedEvent(
			Date aCalculationDatum,
			Date aDatumVon,
			Date aDatumBis,
			Date aStartDateOfEvent,
			Date aEndDateOfEvent,
			BCnPlanerEventColor aColor) {

		Date startDatum = null;
		Date endDatum = null;

		if (aDatumVon == null && aDatumBis == null) {
			return toHelper.fillEvent(
					EMPTY_STRING,
					aStartDateOfEvent,
					getMidNight(aEndDateOfEvent),
					aColor.getColorText());
		}
		else {
			if (((aDatumVon != null && aDatumVon.getTime() <= aStartDateOfEvent.getTime()) || aDatumVon == null)
					&& ((aDatumBis != null && aDatumBis.getTime() >= aStartDateOfEvent.getTime()) || aDatumBis == null)) {
				startDatum = aStartDateOfEvent;
			}

			if (startDatum == null && (aDatumVon != null && aDatumVon.getTime() <= aCalculationDatum.getTime()
					&& aEndDateOfEvent.getTime() > aDatumVon.getTime() && aStartDateOfEvent.getTime() < aDatumVon.getTime())) {
				startDatum = aDatumVon;
			}

			if (((aDatumVon != null && aDatumVon.getTime() <= aEndDateOfEvent.getTime()) || aDatumVon == null)
					&& ((aDatumBis != null && aDatumBis.getTime() >= aEndDateOfEvent.getTime()) || aDatumBis == null)) {
				endDatum = aEndDateOfEvent;
			}

			if (endDatum == null && aDatumBis != null) {
				if (aDatumBis.getTime() < aEndDateOfEvent.getTime() && aDatumBis.getTime() <= aCalculationDatum.getTime()) {
					endDatum = aDatumBis;
				}
				else {
					endDatum = aCalculationDatum;
				}
			}

		}

		if (startDatum != null && endDatum != null) {
			return toHelper.fillEvent(
					EMPTY_STRING,
					startDatum,
					getMidNight(endDatum),
					aColor.getColorText());
		}

		return null;
	}

	/**
	 * Process current position color. Find in which color is current date and find next nearest date on right side which should be checked.
	 *
	 * @param aCalculationDatum calculation date
	 * @param aResourcesList list of resources
	 * @param aMinAnzahl min anzahl
	 * @param aMinAnzahlUnterschiedlicherModelle min anzahl unterschiedlicher modelle
	 * @param aCurrentPosition current position
	 * @param aModellSetVertragPeriod modell set Vertrag period if modell set is limited to Vertrag
	 * @return BCcDataHelper object which hold next date to check and color
	 */
	private BCcDataHelper processCurrentPositionColor(
			Date aCalculationDatum, List<BCiResourceOTO> aResourcesList, int aMinAnzahl, Integer aMinAnzahlUnterschiedlicherModelle,
			Date aCurrentPosition, BCiDatePeriod aModellSetVertragPeriod) {

		int darkGreenColor = 0;
		int lightGreen = 0;
		int orangeColor = 0;
		int greyColor = 0;
		Map<String, Set<String>> unterschiedlicherModelleSet = new HashMap<>();
		unterschiedlicherModelleSet.put(BCnPlanerEventColor.DARK_GREEN.getColorText(), new HashSet<>());
		unterschiedlicherModelleSet.put(BCnPlanerEventColor.LIGHT_GREEN.getColorText(), new HashSet<>());
		unterschiedlicherModelleSet.put(BCnPlanerEventColor.GREY.getColorText(), new HashSet<>());
		unterschiedlicherModelleSet.put(BCnPlanerEventColor.ORANGE.getColorText(), new HashSet<>());

		Date nextDateToCheck = null;

		Date currentPositionToCheck = incrementDatumBySeconds(aCurrentPosition, 5);
		if (currentPositionToCheck != null) {
			// Find the nearest next datum. Count color occurrence
			for (BCiResourceOTO resource : aResourcesList) {
				for (BCiEventOTO event : resource.getEvents()) {

					Date eventStartDate = incrementDatumBySeconds(event.getStartDate(), -1); // HMDSMS-422 (need to go 1second back)
					Date eventEndDate = event.getEndDate();

					nextDateToCheck = getNextDateToCheck(eventStartDate, eventEndDate, currentPositionToCheck, nextDateToCheck);

					// Identify color for current date and resource and increment counter
					if (eventStartDate.getTime() <= currentPositionToCheck.getTime() && currentPositionToCheck.getTime() <= eventEndDate.getTime()) {

						// count unterschiedlicher modelle per color
						unterschiedlicherModelleSet.get(event.getColor()).add(resource.getName());

						if (BCnPlanerEventColor.DARK_GREEN.getColorText().equals(event.getColor())) {
							darkGreenColor++;
						}
						else if (BCnPlanerEventColor.LIGHT_GREEN.getColorText().equals(event.getColor())) {
							lightGreen++;
						}
						else if (BCnPlanerEventColor.ORANGE.getColorText().equals(event.getColor())) {
							orangeColor++;
						}
						else if (BCnPlanerEventColor.GREY.getColorText().equals(event.getColor())) {
							greyColor++;
						}
					}
				}
			}
		}

		BCnPlanerEventColor color = null;
		boolean isModellSetConstraintByVertrag = aModellSetVertragPeriod != null;

		// Identify next color
		if (currentPositionToCheck != null && currentPositionToCheck.getTime() <= aCalculationDatum.getTime()) {
			if (darkGreenColor >= aMinAnzahl) {
				color = resolveColorForModellSetWithMinAnzahlUnterschiedlicherModelle(
						isModellSetConstraintByVertrag,
						BCnPlanerEventColor.DARK_GREEN,
						true,
						unterschiedlicherModelleSet,
						aMinAnzahlUnterschiedlicherModelle);
			}
			else if (darkGreenColor + greyColor < aMinAnzahl && darkGreenColor + greyColor + orangeColor >= aMinAnzahl) {
				color = resolveColorForModellSetWithMinAnzahlUnterschiedlicherModelle(
						isModellSetConstraintByVertrag,
						BCnPlanerEventColor.ORANGE,
						true,
						unterschiedlicherModelleSet,
						aMinAnzahlUnterschiedlicherModelle);
			}
			else if (darkGreenColor + greyColor >= aMinAnzahl) {
				color = resolveColorForModellSetWithMinAnzahlUnterschiedlicherModelle(
						isModellSetConstraintByVertrag,
						BCnPlanerEventColor.GREY,
						true,
						unterschiedlicherModelleSet,
						aMinAnzahlUnterschiedlicherModelle);
			}
			else {
				color = BCnPlanerEventColor.DARK_RED;
			}
		}
		else {
			if (darkGreenColor + lightGreen >= aMinAnzahl) {
				color = resolveColorForModellSetWithMinAnzahlUnterschiedlicherModelle(
						isModellSetConstraintByVertrag,
						BCnPlanerEventColor.LIGHT_GREEN,
						false,
						unterschiedlicherModelleSet,
						aMinAnzahlUnterschiedlicherModelle);
			}
			else if (darkGreenColor + lightGreen + greyColor < aMinAnzahl
					&& darkGreenColor + lightGreen + greyColor + orangeColor >= aMinAnzahl) {
				color = resolveColorForModellSetWithMinAnzahlUnterschiedlicherModelle(
						isModellSetConstraintByVertrag,
						BCnPlanerEventColor.ORANGE,
						false,
						unterschiedlicherModelleSet,
						aMinAnzahlUnterschiedlicherModelle);
			}
			else if (darkGreenColor + lightGreen + greyColor >= aMinAnzahl) {
				color = resolveColorForModellSetWithMinAnzahlUnterschiedlicherModelle(
						isModellSetConstraintByVertrag,
						BCnPlanerEventColor.GREY,
						false,
						unterschiedlicherModelleSet,
						aMinAnzahlUnterschiedlicherModelle);
			}
		}

		// In case of Ausnahmegenehmigung it should check if is not crossing aToday.
		if (aCurrentPosition != null && aCurrentPosition.getTime() < aCalculationDatum.getTime() && (
				nextDateToCheck == null || nextDateToCheck.getTime() > aCalculationDatum.getTime())) {
			nextDateToCheck = aCalculationDatum;
		}

		if (color == null) {
			nextDateToCheck = null;
		}

		return new BCcDataHelper(nextDateToCheck, color);
	}

	/**
	 * Method to resolve final color of top line bars in case of modell set which is constraint by Vertrag.
	 *
	 * @param isModellSetConstrainByVertrag flag if modell set is using unterschiedlicher modelle condition
	 * @param currentColor color computed for the bar in modell (this color can be return)
	 * @param forThePast in case of planer forecast is flag set to {@code false}, future and past time is defined by timeline
	 * @param unterschiedlicherModelleSet map with computed data for car models
	 * @param aMinAnzahlUnterschiedlicherModelle minimal count of different car models
	 * @return Color
	 */
	private BCnPlanerEventColor resolveColorForModellSetWithMinAnzahlUnterschiedlicherModelle(
			boolean isModellSetConstrainByVertrag,
			BCnPlanerEventColor currentColor,
			boolean forThePast,
			Map<String, Set<String>> unterschiedlicherModelleSet,
			Integer aMinAnzahlUnterschiedlicherModelle) {

		if (!isModellSetConstrainByVertrag) {
			return currentColor;
		}

		Set<String> workingSetToCalculateUnterschiedlicherModelle = new HashSet<>();
		int darkGreenColor = unterschiedlicherModelleSet.get(BCnPlanerEventColor.DARK_GREEN.getColorText()).size();

		BCnPlanerEventColor color = null;

		if (forThePast) {
			// set default color
			color = BCnPlanerEventColor.DARK_RED;

			// calculate some intermediate results
			workingSetToCalculateUnterschiedlicherModelle.addAll(unterschiedlicherModelleSet.get(BCnPlanerEventColor.DARK_GREEN.getColorText()));
			workingSetToCalculateUnterschiedlicherModelle.addAll(unterschiedlicherModelleSet.get(BCnPlanerEventColor.GREY.getColorText()));
			int darkGreenColor_plus_greyColor = workingSetToCalculateUnterschiedlicherModelle.size();
			workingSetToCalculateUnterschiedlicherModelle.addAll(unterschiedlicherModelleSet.get(BCnPlanerEventColor.ORANGE.getColorText()));
			int darkGreenColor_plus_greyColor_plus_orangeColor = workingSetToCalculateUnterschiedlicherModelle.size();

			if (darkGreenColor >= aMinAnzahlUnterschiedlicherModelle) {
				color = BCnPlanerEventColor.DARK_GREEN;
			}
			else if (darkGreenColor_plus_greyColor < aMinAnzahlUnterschiedlicherModelle
					&& darkGreenColor_plus_greyColor_plus_orangeColor >= aMinAnzahlUnterschiedlicherModelle) {
				color = BCnPlanerEventColor.ORANGE;
			}
			else if (darkGreenColor_plus_greyColor >= aMinAnzahlUnterschiedlicherModelle) {
				color = BCnPlanerEventColor.GREY;
			}
		}
		else {
			// calculate some intermediate results
			workingSetToCalculateUnterschiedlicherModelle.addAll(unterschiedlicherModelleSet.get(BCnPlanerEventColor.DARK_GREEN.getColorText()));
			workingSetToCalculateUnterschiedlicherModelle.addAll(unterschiedlicherModelleSet.get(BCnPlanerEventColor.LIGHT_GREEN.getColorText()));
			int darkGreenColor_plus_lightGreenColor = workingSetToCalculateUnterschiedlicherModelle.size();
			workingSetToCalculateUnterschiedlicherModelle.addAll(unterschiedlicherModelleSet.get(BCnPlanerEventColor.GREY.getColorText()));
			int darkGreenColor_plus_lightGreenColor_plus_greyColor = workingSetToCalculateUnterschiedlicherModelle.size();
			workingSetToCalculateUnterschiedlicherModelle.addAll(unterschiedlicherModelleSet.get(BCnPlanerEventColor.ORANGE.getColorText()));
			int darkGreenColor_plus_lightGreenColor_plus_greyColor_plus_orangeColor = workingSetToCalculateUnterschiedlicherModelle.size();

			if (darkGreenColor_plus_lightGreenColor >= aMinAnzahlUnterschiedlicherModelle) {
				color = BCnPlanerEventColor.LIGHT_GREEN;
			}
			else if (darkGreenColor_plus_lightGreenColor_plus_greyColor < aMinAnzahlUnterschiedlicherModelle
					&& darkGreenColor_plus_lightGreenColor_plus_greyColor_plus_orangeColor >= aMinAnzahlUnterschiedlicherModelle) {
				color = BCnPlanerEventColor.ORANGE;
			}
			else if (darkGreenColor_plus_lightGreenColor_plus_greyColor >= aMinAnzahlUnterschiedlicherModelle) {
				color = BCnPlanerEventColor.GREY;
			}
		}

		if (color == null) {
			if (currentColor.getColorText().equals(BCnPlanerEventColor.ORANGE)) {
				return currentColor;
			}
			else {
				return null;
			}
		}
		else {
			if (currentColor.getPriority() < color.getPriority()) {
				return currentColor;
			}
		}

		return color;
	}

	/**
	 * Process current position color for gesamt. Priority of color is defined in Enum {@link BCnPlanerEventColor}
	 *
	 * @param aCalculationDatum calculation date
	 * @param aResourcesList List of resources
	 * @param aCurrentPosition current position
	 * @return BCcDataHelper object which hold next date to check and color
	 */
	private BCcDataHelper processCurrentPositionForAktuelleMessungGesamt(
			Date aCalculationDatum,
			List<BCiResourceOTO> aResourcesList,
			Date aCurrentPosition) {

		Date nextDateToCheck = null;

		Date currentPositionToCheck = incrementDatumBySeconds(aCurrentPosition, 2);
		BCnPlanerEventColor theColor = null;
		BCnPlanerEventColor aktuelleColor;
		if (currentPositionToCheck != null && getMidNight(currentPositionToCheck).getTime() < getMidNight(aCalculationDatum).getTime()) {
			// Find the nearest next datum. Count color occurrence
			for (BCiResourceOTO resource : aResourcesList) {
				for (BCiEventOTO event : resource.getEvents()) {

					Date eventStartDate = incrementDatumBySeconds(event.getStartDate(), -1); // HMDSMS-422 (need to go 1second back)
					Date eventEndDate = event.getEndDate();

					nextDateToCheck = getNextDateToCheck(eventStartDate, eventEndDate, currentPositionToCheck, nextDateToCheck);

					// Identify color for current date and resource and increment counter
					if (eventStartDate.getTime() <= currentPositionToCheck.getTime() && currentPositionToCheck.getTime() <= eventEndDate.getTime()) {

						if (theColor == null) {
							theColor = BCnPlanerEventColor.getPlanerEventColor(event.getColor());
						}

						aktuelleColor = BCnPlanerEventColor.getPlanerEventColor(event.getColor());
						if (aktuelleColor != null && theColor != null && aktuelleColor.getPriority() < theColor.getPriority()) {
							theColor = aktuelleColor;
						}
					}
				}
			}
		}
		else {
			nextDateToCheck = null;
		}

		if (nextDateToCheck != null && nextDateToCheck.getTime() > aCalculationDatum.getTime()) {
			nextDateToCheck = aCalculationDatum;
		}
		return new BCcDataHelper(nextDateToCheck, theColor);
	}

	/**
	 * Helper method which should get next nearest date to check on the right side of the chart.
	 *
	 * @param aEventStartDate event start date
	 * @param aEventEndDate event end date
	 * @param aCurrentPositionToCheck current position which is checking
	 * @param aNextDateToCheck next date to check
	 * @return new Date to check
	 */
	private Date getNextDateToCheck(Date aEventStartDate, Date aEventEndDate, Date aCurrentPositionToCheck, Date aNextDateToCheck) {
		if (aNextDateToCheck == null) {
			if (aEventStartDate.getTime() > aCurrentPositionToCheck.getTime()) {
				aNextDateToCheck = aEventStartDate;
			}
			else if (aEventEndDate.getTime() > aCurrentPositionToCheck.getTime()) {
				aNextDateToCheck = aEventEndDate;
			}
		}
		else {

			if (aEventStartDate.getTime() > aCurrentPositionToCheck.getTime() && aNextDateToCheck.getTime() > aEventStartDate.getTime()) {
				aNextDateToCheck = aEventStartDate;
			}
			else if (aEventEndDate.getTime() > aCurrentPositionToCheck.getTime() && aNextDateToCheck.getTime() > aEventEndDate.getTime()) {
				aNextDateToCheck = aEventEndDate;
			}
		}
		return aNextDateToCheck;
	}

	/**
	 * Gets group tab data. All data with resources and Richtlinie resources.
	 * Calculation of Richtlinie is calling from this method.
	 *
	 * @param aJahr jahr
	 * @param aCalculationDatum calculation date
	 * @param aResourceOTOS resources
	 * @param aModellSetMinAnzahl min anzahl
	 * @param aAktuelleAnzahlOTO actual count of cars
	 * @param aModellSetEO modell set EO
	 * @param aHaendlerVertragPeriod haendler vertrag period
	 * @return group data OTO object
	 */
	protected BCigdGroupDataOTO getGroupDataForResources(
			Integer aJahr,
			Date aCalculationDatum,
			List<BCiResourceOTO> aResourceOTOS,
			BCiPlanerMinAnzahlOTO aModellSetMinAnzahl,
			BCiPlanerAktuelleAnzahlOTO aAktuelleAnzahlOTO,
			BCcModellSetEO aModellSetEO,
			BCiDatePeriod aHaendlerVertragPeriod,
			BCiDatePeriod aModellSetVertragPeriod) {

		BCigdGroupDataOTO bciResourceGrp = new BCcgdGroupDataOTO();

		int minAnzahl = aModellSetMinAnzahl.getMinAnzahl();
		int aktuelleAnzahl = aAktuelleAnzahlOTO.getAktuelleAnzahl();

		bciResourceGrp.setName(aModellSetEO.getName());
		// Sort resources by datum

		List<BCiResourceOTO> resourceOTOSFinal = new ArrayList<>();

		Date startOfYear = BCsCommonUtils.getStartOfYear(aJahr);
		Date endOfYear = BCsCommonUtils.getEndOfYear(aJahr);

		Date modellSetDatumVon = getStartingTimeOfTheDay(aModellSetEO.getDatumVon());
		Date modellSetDatumBis = getMidNight(aModellSetEO.getDatumBis());
		Date startDatumOfVertraege = getStartingTimeOfTheDay(
				getMaxDatum(
						aHaendlerVertragPeriod.getBegin(),
						aModellSetVertragPeriod != null ? aModellSetVertragPeriod.getBegin() : null));
		Date endDatumOfVertraege = getMidNight(
				getMinDatum(
						aHaendlerVertragPeriod.getEnd(),
						aModellSetVertragPeriod != null ? aModellSetVertragPeriod.getEnd() : null,
						endOfYear));

//		PRESUNOUT - ZACATEK
		if (!aResourceOTOS.isEmpty() && aResourceOTOS.get(0).getEvents().isEmpty()) { // Check if resources are available

			// Create data to return
			resourceOTOSFinal.add(getRichtlineResource(aModellSetEO, minAnzahl, aktuelleAnzahl));

			// if min anzahl > 1 then should generate red event till aToday
			if (minAnzahl > 0) {
				Date redStartDatum = getMaxDatum(startDatumOfVertraege, modellSetDatumVon, startOfYear);
				Date redEndDatum = getMinDatum(endDatumOfVertraege, modellSetDatumBis, getMidNight(aCalculationDatum));

				if (redStartDatum.compareTo(aCalculationDatum) <= 0) {
					resourceOTOSFinal.get(0).getEvents().add(toHelper.fillEvent(
							EMPTY_STRING,
							redStartDatum,
							redEndDatum,
							BCnPlanerEventColor.DARK_RED.getColorText()));
				}
			}
			else {
				Date startRichtLineDatum = startDatumOfVertraege.getTime() < startOfYear.getTime() ? startOfYear : startDatumOfVertraege;
				getRichtLineForZeroAnzahl(aCalculationDatum, resourceOTOSFinal, startRichtLineDatum, endDatumOfVertraege);
			}
		}
//		PRESUNOUT - KONEC
		else {

			// Calculate Richtlinie
			if (minAnzahl > 0) {

				// Spocti barvy Richtlinie podle barev
				BCigdPlanerUebersichtResourceOTO richtlineResourcesOTO = getRichtlinieData(
						aJahr,
						aCalculationDatum,
						startDatumOfVertraege,
						aResourceOTOS, // obsahuji jiz vybarvene Bestellungen v ModellSet
						minAnzahl,
						aModellSetMinAnzahl,
						aAktuelleAnzahlOTO,
						aModellSetEO,
						aModellSetVertragPeriod);
				resourceOTOSFinal.add(richtlineResourcesOTO);

			}
			else {
				resourceOTOSFinal.add(getRichtlineResource(aModellSetEO, minAnzahl, aktuelleAnzahl));
				Date startRichtLineDatum = startDatumOfVertraege.getTime() < startOfYear.getTime() ? startOfYear : startDatumOfVertraege;
				getRichtLineForZeroAnzahl(aCalculationDatum, resourceOTOSFinal, startRichtLineDatum, endDatumOfVertraege);
			}
			resourceOTOSFinal.addAll(aResourceOTOS);
		}

		bciResourceGrp.setResources(resourceOTOSFinal);
		return bciResourceGrp;
	}

	/**
	 * Get richtline resource
	 *
	 * @param aModellSetEO a modell set EO
	 * @param aMinAnzahl a min anzahl
	 * @param aAktuelleAnzahl a aktuelle anzahl
	 * @return richtline resource OTO
	 */
	private BCigdPlanerUebersichtResourceOTO getRichtlineResource(BCcModellSetEO aModellSetEO, Integer aMinAnzahl, Integer aAktuelleAnzahl) {
		List<BCiEventOTO> events = new ArrayList<>();
		BCigdPlanerUebersichtResourceOTO richtlinieOTO = new BCcgdPlanerUebersichtResourceOTO();
		richtlinieOTO.setLevel(0);
		richtlinieOTO.setName(null);
		richtlinieOTO.setMindAnzahl(aMinAnzahl);
		richtlinieOTO.setAktuelleAnzahl(aAktuelleAnzahl + aMinAnzahl); /* HPTASK sfelber 08.04 11:47:48 Calculation refactoring needed */
		richtlinieOTO.setIdModellSet(aModellSetEO.getId());
		richtlinieOTO.setEvents(events);
		return richtlinieOTO;
	}

	/**
	 * Method which is responsible for generating of richtline in case 0 min anzahl
	 *
	 * @param aCalculationDatum calculation date
	 * @param aResourceOTOSFinal resources to fill
	 * @param aStartDatum start datum
	 * @param aEndDatum end datum
	 * @return List of resources
	 */
	private List<BCiResourceOTO> getRichtLineForZeroAnzahl(
			Date aCalculationDatum,
			List<BCiResourceOTO> aResourceOTOSFinal,
			Date aStartDatum,
			Date aEndDatum) {

		// generate greens event for dates
		if (aStartDatum != null && aEndDatum != null) {
			if (aEndDatum.getTime() > aCalculationDatum.getTime()) {
				if (aStartDatum.getTime() < aCalculationDatum.getTime()) {

					aResourceOTOSFinal.get(0).getEvents().add(toHelper.fillEvent(
							EMPTY_STRING,
							aStartDatum,
							getMidNight(aCalculationDatum),
							BCnPlanerEventColor.DARK_GREEN.getColorText()));
					aResourceOTOSFinal.get(0).getEvents().add(toHelper.fillEvent(
							EMPTY_STRING,
							incrementDatumBySeconds(getMidNight(aCalculationDatum), 1),
							getMidNight(aEndDatum),
							BCnPlanerEventColor.LIGHT_GREEN.getColorText()));
				}
				else {
					aResourceOTOSFinal.get(0).getEvents().add(toHelper.fillEvent(
							EMPTY_STRING,
							aStartDatum,
							getMidNight(aEndDatum),
							BCnPlanerEventColor.LIGHT_GREEN.getColorText()));
				}
			}
			else {
				aResourceOTOSFinal.get(0).getEvents().add(toHelper.fillEvent(
						EMPTY_STRING,
						aStartDatum,
						aEndDatum,
						BCnPlanerEventColor.DARK_GREEN.getColorText()));
			}
		}
		return aResourceOTOSFinal;
	}

	/**
	 * Gets Richtlinie resource
	 *
	 * @param aJahr year
	 * @param aCalculationDatum calculation date
	 * @param aStartDatum start datum
	 * @param aResourceOTOS all resources
	 * @param aModellSetMinAnzahl min anzahl
	 * @param aAktuelleAnzahlOTO actual count of cars
	 * @param aModellSetEO modell set EO
	 * @param aModellSetVertragPeriod if modell set is limited by Vertrag, then it has a period
	 * @return Richtlinie resource
	 */
	private BCigdPlanerUebersichtResourceOTO getRichtlinieData(
			Integer aJahr,
			Date aCalculationDatum,
			Date aStartDatum,
			List<BCiResourceOTO> aResourceOTOS,
			int aMinAnzahl, /* HPTASK Stefan Felber 07.11 02:43:40  probably can be removed because it is already here aModellSetMinAnzahl ?*/
			BCiPlanerMinAnzahlOTO aModellSetMinAnzahl,
			BCiPlanerAktuelleAnzahlOTO aAktuelleAnzahlOTO,
			BCcModellSetEO aModellSetEO,
			BCiDatePeriod aModellSetVertragPeriod) {

		Date startOfYear = BCsCommonUtils.getStartOfYear(aJahr);
		Date startingDatum = getMaxDatum(aStartDatum, startOfYear);

		// nyni vygenerujeme barvy pro Richtlinie
		List<BCiEventOTO> richtlinie = processResourcesForSpecialLines(
				aCalculationDatum,
				aResourceOTOS,
				aMinAnzahl,
				aModellSetMinAnzahl.getMinAnzahlUnterschiedlicherModelle(),
				startingDatum,
				BCnTypeOfSpecialLines.RICHT_LINE,
				getStartingTimeOfTheDay(aModellSetEO.getDatumVon()),
				getMidNight(aModellSetEO.getDatumBis()),
				aModellSetVertragPeriod);

//
//		NEKDE ZDE UMISTIT GUMOVANI - mozna do processResourcesForSpecialLines
//			v processResourcesForSpecialLines odstranit pouzivani tech intervalu + nakonec by se pridalo gumovani

		BCigdPlanerUebersichtResourceOTO richtlinieOTO = new BCcgdPlanerUebersichtResourceOTO();
		richtlinieOTO.setLevel(0);
		richtlinieOTO.setName(null);
		richtlinieOTO.setMindAnzahl(aMinAnzahl);
		richtlinieOTO.setAktuelleAnzahl(aAktuelleAnzahlOTO.getAktuelleAnzahl()
				+ aModellSetMinAnzahl.getMinAnzahl()); /* HPTASK sfelber 08.04 11:47:48 Calculation refactoring needed */
		richtlinieOTO.setIdModellSet(aModellSetEO.getId());
		richtlinieOTO.setEvents(richtlinie);
		return richtlinieOTO;
	}

	// =======================================================================================================================================
	// Internal classes
	// =======================================================================================================================================

	public static class BCcCounterHelper {

		int greenCount;
		int greyCount;
		int orangeCount;
		int anzahlGrey;
		int anzahlRot;

		/**
		 * Constructor
		 *
		 * @param aGreenCount count of green color
		 * @param aGreyCount count of grey color
		 * @param aOrangeCount count of orange color
		 * @param aAnzahlGrey count of Richtlinie grey
		 * @param aAnzahlRot count of Richtlinie rot
		 */
		public BCcCounterHelper(int aGreenCount, int aGreyCount, int aOrangeCount, int aAnzahlGrey, int aAnzahlRot) {
			greenCount = aGreenCount;
			greyCount = aGreyCount;
			orangeCount = aOrangeCount;
			anzahlGrey = aAnzahlGrey;
			anzahlRot = aAnzahlRot;
		}

		/**
		 * @return the greenCount
		 */
		public int getGreenCount() {
			return greenCount;
		}

		/**
		 * @return the greyCount
		 */
		public int getGreyCount() {
			return greyCount;
		}

		/**
		 * @return the orangeCount
		 */
		public int getOrangeCount() {
			return orangeCount;
		}

		/**
		 * @return the aAnzahlGrey
		 */
		public int getAnzahlGrey() {
			return anzahlGrey;
		}

		/**
		 * @return the aAnzahlRot
		 */
		public int getAnzahlRot() {
			return anzahlRot;
		}
	}

	/**
	 * Helper class which hold information about Date and related color
	 */
	private static class BCcDataHelper {

		private Date theNextDatumToCheck;
		private BCnPlanerEventColor eventColor;

		/**
		 * Constructor
		 *
		 * @param aTheNextDatumToCheck date which is nearest to the current date
		 * @param aEventColor color
		 */
		public BCcDataHelper(Date aTheNextDatumToCheck, BCnPlanerEventColor aEventColor) {
			theNextDatumToCheck = aTheNextDatumToCheck;
			eventColor = aEventColor;
		}

		/**
		 * @return the theNextDatumToCheck
		 */
		public Date getTheNextDatumToCheck() {
			return theNextDatumToCheck;
		}

		/**
		 * @return the eventColor
		 */
		public BCnPlanerEventColor getEventColor() {
			return eventColor;
		}
	}

	/* hPTASK ladislav.nagy 09.04.2020 15:20  Create additional methods: TODO BCREFACTORING */

//	// Methods calculating data from the Cache. Normally the concrete planers inherit it and do not need to change it.
//	// But if an unexpected future change requirements will pop up the concerete planer can overwrite some of them.
//
//	/**
//	 * @return count of cars in the modell set that are valid on a certain date
//	 */
//	List<BCiPlanerItemOTO> getItemWithEventOnDateList(
//			BCiPlanerModellSetCache aPlanerModellSetCache,
//			Date aCalculationDate,
//			List<BCnPlanerEventColor> aIncludePlanerEventTypeList);
//
//	/**
//	 * @return count of different modell names of cars in the modell set that are valid on a certain date
//	 */
//	Integer countAnzahlOfUnterschiedlicherModelleOfValidBestellungen(BCiPlanerModellSetCache aPlanerModellSetCache, Date aDate);
//
//
//	boolean isModellSetFulfilledOnDate(BCiPlanerModellSetCache aPlanerModellSetCache, Date aDate);
//
//	List<BCiPlanerEventOTO> resolveModellSetRichtlinie(BCiPlanerModellSetCache aPlanerModellSetCache);
//
//	List<BCiPlanerEventOTO> resolveMessungGesamt(List<List<BCiPlanerEventOTO>> aModellSetRichtlinieResultList);
//
//	//	/**
////	 * This is only list of AG which were evaluated for today (= calculation date). Different modules needs  to know how many AG are
////	 * "active" (=isBestellungForToday). In general dealer can have for the selected year and given modell set 10 AG but only 3 are
////	 * active for day when calculation is executed.
////	 *
////	 * @return list of modell set Ausnahmegenehmigung which were evaluated for today (= calculation date).
////	 */
////	List<BCiPlanerAusnahmegenehmigungOTO> getModellSetAusnahmegenehmigungListForToday();

	// New methods created during refactroring

	/**
	 * Each concrete Planer (e.g. LW2020) implements its own reading of Bestellungen.
	 *
	 * @param aIdHauptHaendler
	 * @return
	 */
	protected abstract List<BCiPlanerItemBestellungOTO> getBestellungListForAllModellSets(int aJahr, Long aIdHauptHaendler);

	// In AbstractPlaner
	@Override
	public BCiPlanerModellSetCache findModellSetCacheWithIdModellSet(
			final Long aIdModellSet,
			final List<BCiPlanerModellSetCache> aModellSetCacheList) {
		for (BCiPlanerModellSetCache x : aModellSetCacheList) {
			if (x.getModellSetEO().getId().equals(aIdModellSet)) {
				return x;
			}
		}
		throw new IllegalStateException("ModellSetCache was not found in PlanerCache."); // It should never happen
	}

	// In AbstractPlaner
	protected BCiPlanerItemBestellungOTO createPlanerItemBestellungOtoAccAbstractPlanerBestellungEO(BCcAbstractPlanerBestellungEO aEO) {
		BCigdPlanerItemBestellungOTO result = new BCcgdPlanerItemBestellungOTO();
		result.setIdModellSet(aEO.getIdModellSet());
		result.setPlanerItemTyp(BCnPlanerItemTyp.BESTELLUNG);
		result.setPlanerEventList(new ArrayList<>(2));
		result.getPlanerEventList().add(createPlanerEventOTO(BCnPlanerEventTyp.GUELTIG, aEO.getDatumVon(), aEO.getDatumBis()));
		result.getPlanerEventList().add(createPlanerEventOTO(
				BCnPlanerEventTyp.KARENZZEIT,
				BCsDateUtils.addDays(aEO.getDatumBis(), 1),
				BCsDateUtils.addDays(
						aEO.getDatumBis(),
						aEO.getKarenzzeitInTagen())));
		result.setIdBestellung(aEO.getIdBestellung());
		result.setModellName(aEO.getModellName());
		result.setModellBezeichnung(aEO.getModellBezeichnung());
		result.setFgn(aEO.getFgn());
		result.setBestellungNummer(aEO.getBestellungNummer());
		result.setHaendlerNummer(aEO.getHaendlerNummer());
		result.setDatumVon(aEO.getDatumVon());
		result.setDatumBis(aEO.getDatumBis());
		result.setKarenzzeitInTagen(aEO.getKarenzzeitInTagen());
		return result;
	}

	// In Abstract Planer
	protected void spreadPlanerItemBestellungListToIndividualModellSetCaches(
			List<BCiPlanerItemBestellungOTO> aPlanerItemBestellungList,
			final List<BCiPlanerModellSetCache> aModellSetCacheList) {

		BCiPlanerModellSetCache msCache = null;
		BCiPlanerModellSetCache hauptMsCache = null;

		for (BCiPlanerItemBestellungOTO item : aPlanerItemBestellungList) {
			// The source items are sorted according to the ModellSets. That's why this optimization with remembered last ModellSetsCache.
			if ((msCache == null) || (!msCache.getModellSetEO().getId().equals(item.getIdModellSet()))) {
				msCache = findModellSetCacheWithIdModellSet(item.getIdModellSet(), aModellSetCacheList);
				if (msCache.getModellSetEO().getModelSetAlsHaupt() != null && msCache.getModellSetEO().getBestellungenBeimHauptNutzen()) {
					hauptMsCache = findModellSetCacheWithIdModellSet(msCache.getModellSetEO().getIdModellSetAlsHaupt(), aModellSetCacheList);
				} else {
					hauptMsCache = null;
				}
			}
			msCache.getPlanerItemList().add(item);

			if (hauptMsCache != null) {
				hauptMsCache.getPlanerItemList().add(item);
			}
		}
	}

	/* NPTASK ladislav.nagy 03.05.2020 16:16  If I move later GetInputData into this BCcAbstractPlanerCore, then change visibility of this method. We will see later. */
	// In AbstractPlaner
	protected void getBestellungListAndSpreadThemToIndividualModellSetCaches(
			int aJahr,
			final Long aIdHauptHaendler,
			final List<BCiPlanerModellSetCache> aModellSetCacheList) {
		List<BCiPlanerItemBestellungOTO> list = getBestellungListForAllModellSets(aJahr, aIdHauptHaendler);
		spreadPlanerItemBestellungListToIndividualModellSetCaches(list, aModellSetCacheList);
		// Now the Bestellungen are at the individual ModellSets (incl. copies at the Haupt-ModellSet as "Gesamt inkl. frei wählbar").
	}

	/* NPTASK ladislav.nagy 21.04.2020 23:41  Duplicated. The following two methods exist in BCcCommon TOHelper. Solve where to locate them. */
	protected String resolveDisplayName(BCcBenutzerEO aUserEO) {
		return resolveDisplayName(aUserEO, false);
	}

	protected String resolveDisplayName(BCcBenutzerEO aUserEO, boolean aIncludeLogin) {

		if (aUserEO == null) {
			return null;
		}

		String result = BCsCommonUtils.resolveDisplayName(aUserEO.getVorName(), aUserEO.getNachName());
		if (aIncludeLogin) {
			result += " (" + aUserEO.getLoginName() + ")";
		}
		return result;
	}

	// In AbstractPlaner
	protected BCiPlanerItemAusnahmegenehmigungOTO createPlanerItemAusnahmegenehmigungOtoAccPlanerAusnahmegenehmigungEO(
			BCcPlanerAusnahmegenehmigungEO aEO,
			Long aIdModellSet) {

		BCigdPlanerItemAusnahmegenehmigungOTO result = new BCcgdPlanerItemAusnahmegenehmigungOTO();
		result.setIdModellSet(aIdModellSet);
		result.setPlanerItemTyp(BCnPlanerItemTyp.AUSNAHMEGENEHMIGUNG);
		result.setPlanerEventList(new ArrayList<>(1));
		result.getPlanerEventList().add(createPlanerEventOTO(
				BCnPlanerEventTyp.AUSNAHMEGENEHMIGUNG,
				aEO.getModellSetDatumVon(),
				aEO.getModellSetDatumBis()));
		result.setIdPlanerAusnahmegenehmigung(aEO.getId());
		result.setBenutzerNameCreatedBy(resolveDisplayName(aEO.getCreateUser()));
		result.setDateCreatedOn(aEO.getCreateDate());
		result.setDatumVon(aEO.getModellSetDatumVon());
		result.setDatumBis(aEO.getModellSetDatumBis());

		return result;
	}

	// In AbstractPlaner
	protected void getAusnahmegenhmigungListAndSpreadThemToIndividualModellSetCaches(
			final Long aIdHauptHaendler,
			final List<BCiPlanerModellSetCache> aModellSetCacheList) {
		/* LPTASK ladislav.nagy 21.04.2020 23:14  Maybe it would be faster to get all AGs to all ModellSets in one step.
		    I reused existing method reading AGs for one ModellSet. */
		List<BCcPlanerAusnahmegenehmigungEO> ausnahmegenehmigungEOList = null;
		for (BCiPlanerModellSetCache msCache : aModellSetCacheList) {
			ausnahmegenehmigungEOList = daoManager.getPlanerDAO().getAusnahmegenehmigungEOList(
					aIdHauptHaendler,
					msCache.getModellSetEO().getId());
			BCiPlanerModellSetCache hauptMsCache = null;
			if (msCache.getModellSetEO().getModelSetAlsHaupt() != null && msCache.getModellSetEO().getAusnahmegenehmigungenBeimHauptNutzen()) {
				hauptMsCache = findModellSetCacheWithIdModellSet(msCache.getModellSetEO().getIdModellSetAlsHaupt(), aModellSetCacheList);
			}

			for (BCcPlanerAusnahmegenehmigungEO agEO : ausnahmegenehmigungEOList) {
				BCiPlanerItemAusnahmegenehmigungOTO agOTO = createPlanerItemAusnahmegenehmigungOtoAccPlanerAusnahmegenehmigungEO(
						agEO,
						msCache.getModellSetEO().getId());
				// Add a reference to the same object more times. It is not necessary to create new objects.
				for (int i = 1; i <= agEO.getModellSetAnzahlFahrzeuge(); i++) {
					msCache.getPlanerItemList().add(agOTO);
					if (hauptMsCache != null) {
						hauptMsCache.getPlanerItemList().add(agOTO);
					}
				}
			}
		}
	}

	// In AbstractPlaner
	private BCigdPlanerRichtlinieEvaluationDeltaTO createPlanerRichtlinieEvaluationDeltaTO(
			int aGueltigAnzahl,
			int aKarenzzeitAnzahlm,
			int aAusnahmegenehmigungAnzahl,
			int aTestStopNWVertragAnzahl,
			int aTestStopSpecVertragArtIdAnzahl,
			int aTestStopModellSetAnzahl) {
		BCigdPlanerRichtlinieEvaluationDeltaTO result = new BCcgdPlanerRichtlinieEvaluationDeltaTO();
		result.setGueltigAnzahl(aGueltigAnzahl);
		result.setKarenzzeitAnzahl(aKarenzzeitAnzahlm);
		result.setAusnahmegenehmigungAnzahl(aAusnahmegenehmigungAnzahl);
		result.setTestStopNWVertragAnzahl(aTestStopNWVertragAnzahl);
		result.setTestStopSpecVertragArtIdAnzahl(aTestStopSpecVertragArtIdAnzahl);
		result.setTestStopModellSetAnzahl(aTestStopModellSetAnzahl);
		result.setGueltigeModellNamesWithCountsMap(new HashMap<>());
		result.setKarenzzeitModellNamesWithCountsMap(new HashMap<>());
		return result;
	}

	// In AbstractPlaner
	private BCigdPlanerGesamtEvaluationDeltaTO createPlanerGesamtEvaluationDeltaTO(
			int aGueltigAnzahl,
			int aKarenzzeitAnzahlm,
			int aAusnahmegenehmigungAnzahl,
			int aTestStopAnzahl,
			int aUngueltigAnzahl) {
		BCigdPlanerGesamtEvaluationDeltaTO result = new BCcgdPlanerGesamtEvaluationDeltaTO();
		result.setGueltigAnzahl(aGueltigAnzahl);
		result.setKarenzzeitAnzahl(aKarenzzeitAnzahlm);
		result.setAusnahmegenehmigungAnzahl(aAusnahmegenehmigungAnzahl);
		result.setTestStopAnzahl(aTestStopAnzahl);
		result.setUngueltigAnzahl(aUngueltigAnzahl);
		return result;
	}

	// In AbstractPlaner
	private BCigdPlanerRichtlinieEvaluationDeltaTO createEmptyPlanerRichtlinieEvaluationDeltaTO() {
		return createPlanerRichtlinieEvaluationDeltaTO(0, 0, 0, 0, 0, 0);
	}

	// In AbstractPlaner
	private BCigdPlanerGesamtEvaluationDeltaTO createEmptyPlanerGesamtEvaluationDeltaTO() {
		return createPlanerGesamtEvaluationDeltaTO(0, 0, 0, 0, 0);
	}

	// In AbstractPlaner
	private BCigdPlanerRichtlinieEvaluationDeltaTO getRichtlinieDeltaValueSure(
			Map<Date, BCigdPlanerRichtlinieEvaluationDeltaTO> aDeltaMap,
			Date aDatum) {
		BCigdPlanerRichtlinieEvaluationDeltaTO result = aDeltaMap.get(aDatum);
		if (result == null) {
			result = createEmptyPlanerRichtlinieEvaluationDeltaTO();
			aDeltaMap.put(aDatum, result);
		}
		return result;
	}

	// In AbstractPlaner
	private void changeCounterInMap(Map<String, Integer> aModellNamesWithCountsMap, String aModellName, int aDeltaCounterValue) {
		Integer count = aModellNamesWithCountsMap.get(aModellName);
		if (count == null) {
			count = 0;
		}
		Integer newCount = count + aDeltaCounterValue;
		if (newCount.equals(0)) {
			aModellNamesWithCountsMap.remove(aModellName);
		}
		else {
			aModellNamesWithCountsMap.put(aModellName, newCount);
		}
	}

	// In AbstractPlaner
	private BCiPlanerRichtlinieEvaluationDeltaTO sumTwoRichtlinieEvaluationDelta(
			BCiPlanerRichtlinieEvaluationDeltaTO aDelta1,
			BCiPlanerRichtlinieEvaluationDeltaTO aDelta2) {
		BCigdPlanerRichtlinieEvaluationDeltaTO result = new BCcgdPlanerRichtlinieEvaluationDeltaTO();
		result.setGueltigAnzahl(aDelta1.getGueltigAnzahl() + aDelta2.getGueltigAnzahl());
		result.setKarenzzeitAnzahl(aDelta1.getKarenzzeitAnzahl() + aDelta2.getKarenzzeitAnzahl());
		result.setAusnahmegenehmigungAnzahl(aDelta1.getAusnahmegenehmigungAnzahl() + aDelta2.getAusnahmegenehmigungAnzahl());
		result.setTestStopNWVertragAnzahl(aDelta1.getTestStopNWVertragAnzahl() + aDelta2.getTestStopNWVertragAnzahl());
		result.setTestStopSpecVertragArtIdAnzahl(aDelta1.getTestStopSpecVertragArtIdAnzahl() + aDelta2.getTestStopSpecVertragArtIdAnzahl());
		result.setTestStopModellSetAnzahl(aDelta1.getTestStopModellSetAnzahl() + aDelta2.getTestStopModellSetAnzahl());
		result.setGueltigeModellNamesWithCountsMap(new HashMap<>(aDelta1.getGueltigeModellNamesWithCountsMap()));
		for (Map.Entry<String, Integer> modellNameWithCountEntry : aDelta2.getGueltigeModellNamesWithCountsMap().entrySet()) {
			changeCounterInMap(
					result.getGueltigeModellNamesWithCountsMap(),
					modellNameWithCountEntry.getKey(),
					modellNameWithCountEntry.getValue());
		}
		result.setKarenzzeitModellNamesWithCountsMap(new HashMap<>(aDelta1.getKarenzzeitModellNamesWithCountsMap()));
		for (Map.Entry<String, Integer> modellNameWithCountEntry : aDelta2.getKarenzzeitModellNamesWithCountsMap().entrySet()) {
			changeCounterInMap(
					result.getKarenzzeitModellNamesWithCountsMap(),
					modellNameWithCountEntry.getKey(),
					modellNameWithCountEntry.getValue());
		}
		return result;
	}

	// In AbstractPlaner
	private BCiPlanerEventOTO createPlanerEventOTO(BCnPlanerEventTyp aPlanerEventTyp, Date aDatumVon, Date aDatumBis) {
		BCigdPlanerEventOTO result = new BCcgdPlanerEventOTO();
		result.setPlanerEventTyp(aPlanerEventTyp);
		result.setDatumVon(aDatumVon);
		result.setDatumBis(aDatumBis);
		return result;
	}

	// In AbstractPlaner
	private BCiPlanerEventForNotConsolidatedRichtlinieOTO createPlanerEventForRichtlinieOTO(
			BCnPlanerEventTyp aPlanerEventTyp, Date aDatumVon, Date aDatumBis,
			BCiPlanerRichtlinieEvaluationDeltaTO aSummedPlanerRichtlinieEvaluationDeltaTO) {
		BCigdPlanerEventForNotConsolidatedRichtlinieOTO result = new BCcgdPlanerEventForNotConsolidatedRichtlinieOTO();
		result.setPlanerEventTyp(aPlanerEventTyp);
		result.setDatumVon(aDatumVon);
		result.setDatumBis(aDatumBis);
		result.setSummedEvaluationDeltas(aSummedPlanerRichtlinieEvaluationDeltaTO);
		return result;
	}

	/* LPTASK ladislav.nagy 19.05.2020 22:17  Originally it was a static method, but I added it later to the BCiAbstractPlanerCore, because I need that information in BCsAbstractPortletFacade.
	     Do I keep it here or move to a helper class? */
	// In AbstractPlaner
	@Override
	public int calculateCountOfUnterschiedlicheModelleFromSummedEvaluationDelta(
			BCiPlanerRichtlinieEvaluationDeltaTO aSummedDelta,
			boolean aUseAlsoKarenzzeit,
			boolean aUseAlsoAusnahmegenehmigungen) {

		int result;

		if (aUseAlsoKarenzzeit) {
			Set<String> unterschiedlicheModelleSet = new HashSet<String>();
			unterschiedlicheModelleSet.addAll(aSummedDelta.getGueltigeModellNamesWithCountsMap().keySet());
			unterschiedlicheModelleSet.addAll(aSummedDelta.getKarenzzeitModellNamesWithCountsMap().keySet());
			result = unterschiedlicheModelleSet.size();
		}
		else {
			result = aSummedDelta.getGueltigeModellNamesWithCountsMap().size();
		}

		if (aUseAlsoAusnahmegenehmigungen) {
			result += aSummedDelta.getAusnahmegenehmigungAnzahl();
		}

		return result;
	}

	/* LPTASK ladislav.nagy 19.05.2020 22:17  Originally it was a static method, but I added it later to the BCiAbstractPlanerCore, because I need that information in BCsAbstractPortletFacade.
	     Do I keep it here or move to a helper class? */
	// In AbstractPlaner
	@Override
	public int calculateCountOfOverfulfillingOrMissingBestellungenFromPlanerEventForNotConsolidatedRichtlinie(
			BCiPlanerModellSetCache aModellSetCache,
			BCiPlanerEventForNotConsolidatedRichtlinieOTO aPlanerEventForNotConsolidatedRichtlinie,
			boolean aUseAlsoKarenzzeit,
			boolean aUseAlsoAusnahmegenehmigungen) {

		if (aPlanerEventForNotConsolidatedRichtlinie.getPlanerEventTyp() == BCnPlanerEventTyp.TEST_STOP) {
			return 0;  /* HPTASK ladislav.nagy 29.06.2020 23:02  0 or change data type and return null */
		}
		else {
			return calculateCountOfOverfulfillingOrMissingBestellungenFromSummedEvaluationDelta(
					aModellSetCache,
					aPlanerEventForNotConsolidatedRichtlinie.getSummedEvaluationDeltas(),
					aUseAlsoKarenzzeit,
					aUseAlsoAusnahmegenehmigungen);
		}
	}

	protected int calculateCountOfOverfulfillingOrMissingBestellungenFromSummedEvaluationDelta(
			final BCiPlanerModellSetCache aModellSetCache,
			final BCiPlanerRichtlinieEvaluationDeltaTO aSummedDelta,
			final boolean aUseAlsoKarenzzeit,
			final boolean aUseAlsoAusnahmegenehmigungen) {

		int istAnzahl = aSummedDelta.getGueltigAnzahl();
		if (aUseAlsoKarenzzeit) {
			istAnzahl += aSummedDelta.getKarenzzeitAnzahl();
		}
		if (aUseAlsoAusnahmegenehmigungen) {
			istAnzahl += aSummedDelta.getAusnahmegenehmigungAnzahl();
		}
		int countOfOverfulfillingOrMissingBestellungenWithoutTestOFUnterschiedlicheModelle =
				istAnzahl - aModellSetCache.getMinAnzahlAccToStufen().getMinAnzahl();

		int countOfOverfulfillingOrMissingUnterschiedlicheModelle = 0;
		Integer minAnzahlUntterschiedlicheModelle = aModellSetCache.getMinAnzahlAccToStufen().getMinAnzahlUnterschiedlicherModelle();

		if (minAnzahlUntterschiedlicheModelle != null && (!minAnzahlUntterschiedlicheModelle.equals(0))) {
			int istAnzahlUnterschiedlicheModelle = calculateCountOfUnterschiedlicheModelleFromSummedEvaluationDelta(
					aSummedDelta,
					aUseAlsoKarenzzeit,
					aUseAlsoAusnahmegenehmigungen);
			countOfOverfulfillingOrMissingUnterschiedlicheModelle = istAnzahlUnterschiedlicheModelle - minAnzahlUntterschiedlicheModelle;
		}

		if (countOfOverfulfillingOrMissingUnterschiedlicheModelle < 0) {
			return Math.min(
					countOfOverfulfillingOrMissingBestellungenWithoutTestOFUnterschiedlicheModelle,
					countOfOverfulfillingOrMissingUnterschiedlicheModelle);
		}
		else {
			return countOfOverfulfillingOrMissingBestellungenWithoutTestOFUnterschiedlicheModelle;
		}
	}

	// In AbstractPlaner
	private BCnPlanerEventTyp calculateRichtliniePlanerEventTyp(
			BCiPlanerModellSetCache aModellSetCache,
			BCiPlanerRichtlinieEvaluationDeltaTO aSummedDelta) {

		if (calculateSumOfTestStopAnzahl(aSummedDelta) > 0) {
			return BCnPlanerEventTyp.TEST_STOP;

		}
		else if (
				calculateCountOfOverfulfillingOrMissingBestellungenFromSummedEvaluationDelta(
						aModellSetCache,
						aSummedDelta,
						true,
						true) < 0) {
			return BCnPlanerEventTyp.UNGUELTIG;

		}
		else if (
				calculateCountOfOverfulfillingOrMissingBestellungenFromSummedEvaluationDelta(
						aModellSetCache,
						aSummedDelta,
						true,
						false) < 0) {
			return BCnPlanerEventTyp.AUSNAHMEGENEHMIGUNG;

		}
		else if (
				calculateCountOfOverfulfillingOrMissingBestellungenFromSummedEvaluationDelta(
						aModellSetCache,
						aSummedDelta,
						false,
						false)
						< 0) {
			return BCnPlanerEventTyp.KARENZZEIT;
		}
		else {
			return BCnPlanerEventTyp.GUELTIG;
		}
	}

	// In AbstractPlaner

	/**
	 * @param aSortedDatePeriodList
	 * @param aJahr
	 * @param aDeltaMap
	 * @param aDeltaCountOfTestStopNWVertragAnzahl 0 or 1
	 * @param aDeltaCountOfTestStopSpecVertragArtIdAnzahl 0 or 1
	 * @param aDeltaCountOfTestStopModellSetAnzahl 0 or 1
	 */
	protected void addTestStopEventsForModellSetToDeltaMapForPositiveSortedPeriodListSafe(
			List<BCiDatePeriod> aSortedDatePeriodList,
			int aJahr,
			Map<Date, BCigdPlanerRichtlinieEvaluationDeltaTO> aDeltaMap,
			int aDeltaCountOfTestStopNWVertragAnzahl,
			int aDeltaCountOfTestStopSpecVertragArtIdAnzahl,
			int aDeltaCountOfTestStopModellSetAnzahl) {

		List<BCiDatePeriod> safeList = aSortedDatePeriodList;
		if (safeList == null) {
			safeList = new ArrayList<>(0);
		}

		List<BCiDatePeriod> inverseDatePeriodList = BCsDatePeriodUtils.getInversePeriodList(safeList, aJahr);

		BCigdPlanerRichtlinieEvaluationDeltaTO deltaValue;
		for (BCiDatePeriod p : inverseDatePeriodList) {

			deltaValue = getRichtlinieDeltaValueSure(aDeltaMap, p.getBegin());
			deltaValue.setTestStopNWVertragAnzahl(deltaValue.getTestStopNWVertragAnzahl() + aDeltaCountOfTestStopNWVertragAnzahl);
			deltaValue.setTestStopSpecVertragArtIdAnzahl(
					deltaValue.getTestStopSpecVertragArtIdAnzahl() + aDeltaCountOfTestStopSpecVertragArtIdAnzahl);
			deltaValue.setTestStopModellSetAnzahl(deltaValue.getTestStopModellSetAnzahl() + aDeltaCountOfTestStopModellSetAnzahl);

			deltaValue = getRichtlinieDeltaValueSure(aDeltaMap, BCsDateUtils.addDays(p.getEnd(), +1));
			deltaValue.setTestStopNWVertragAnzahl(deltaValue.getTestStopNWVertragAnzahl() - aDeltaCountOfTestStopNWVertragAnzahl);
			deltaValue.setTestStopSpecVertragArtIdAnzahl(
					deltaValue.getTestStopSpecVertragArtIdAnzahl() - aDeltaCountOfTestStopSpecVertragArtIdAnzahl);
			deltaValue.setTestStopModellSetAnzahl(deltaValue.getTestStopModellSetAnzahl() - aDeltaCountOfTestStopModellSetAnzahl);
		}
	}

	// In AbstractPlaner
	protected void addTestStopEventsForModellSetToDeltaMap(
			BCcPlanerCache aPlanerCache,
			BCiPlanerModellSetCache aModellSetCache,
			Map<Date, BCigdPlanerRichtlinieEvaluationDeltaTO> aDeltaMap) {

		// Add TestStopPeriods according to HDL NW contract
		addTestStopEventsForModellSetToDeltaMapForPositiveSortedPeriodListSafe(
				aPlanerCache.getHaendlerVertragPeriodMap().get(BCsHaendlerConsts.NEUWAGEN_HAENDLER_VERTRAG_ART_ID),
				aPlanerCache.getJahr(),
				aDeltaMap,
				1, 0, 0);

		// If ModellSet depends on a contract type, then add TestStopPeriods according to the corresponding contracts of the tested main dealer
		Long haendlerVertragArtId = aModellSetCache.getModellSetEO().getHaendlerVertragArtId();
		if (haendlerVertragArtId != null) {
			addTestStopEventsForModellSetToDeltaMapForPositiveSortedPeriodListSafe(
					aPlanerCache.getHaendlerVertragPeriodMap().get(haendlerVertragArtId),
					aPlanerCache.getJahr(),
					aDeltaMap,
					0, 1, 0);
		}

		// Add TestStopPeriods according to test restriction of individual ModellSet (more test time periods are possible)
		addTestStopEventsForModellSetToDeltaMapForPositiveSortedPeriodListSafe(
				aModellSetCache.getModellSetTestPeriods(),
				aPlanerCache.getJahr(),
				aDeltaMap,
				0, 0, 1);
	}

	// In AbstractPlaner
	protected void calculateModellSetRichtlinienEvents(BCcPlanerCache aPlanerCache) {

		for (BCiPlanerModellSetCache ms : aPlanerCache.getModellSetCacheList()) {
			Map<Date, BCigdPlanerRichtlinieEvaluationDeltaTO> deltaMap = new TreeMap<>();
			for (BCiPlanerItemOTO item : ms.getPlanerItemList()) {
				if (item.getPlanerItemTyp() == BCnPlanerItemTyp.BESTELLUNG) {

					// Add begin of Bestellung
					BCigdPlanerRichtlinieEvaluationDeltaTO deltaValue = getRichtlinieDeltaValueSure(deltaMap, item.getDatumVon());
					deltaValue.setGueltigAnzahl(deltaValue.getGueltigAnzahl() + 1);
					changeCounterInMap(deltaValue.getGueltigeModellNamesWithCountsMap(), ((BCiPlanerItemBestellungOTO) item).getModellName(), +1);

					// Add end of Bestellung and at the same time also begin of Karenzzeit
					deltaValue = getRichtlinieDeltaValueSure(deltaMap, BCsDateUtils.addDays(item.getDatumBis(), 1));
					deltaValue.setGueltigAnzahl(deltaValue.getGueltigAnzahl() - 1);
					deltaValue.setKarenzzeitAnzahl(deltaValue.getKarenzzeitAnzahl() + 1);
					changeCounterInMap(deltaValue.getGueltigeModellNamesWithCountsMap(), ((BCiPlanerItemBestellungOTO) item).getModellName(), -1);
					changeCounterInMap(deltaValue.getKarenzzeitModellNamesWithCountsMap(), ((BCiPlanerItemBestellungOTO) item).getModellName(), +1);

					// Add end of Karenzzeit
					deltaValue = getRichtlinieDeltaValueSure(
							deltaMap,
							BCsDateUtils.addDays(item.getDatumBis(), ((BCiPlanerItemBestellungOTO) item).getKarenzzeitInTagen() + 1));
					deltaValue.setKarenzzeitAnzahl(deltaValue.getKarenzzeitAnzahl() - 1);
					changeCounterInMap(deltaValue.getKarenzzeitModellNamesWithCountsMap(), ((BCiPlanerItemBestellungOTO) item).getModellName(), -1);

				}
				else if (item.getPlanerItemTyp() == BCnPlanerItemTyp.AUSNAHMEGENEHMIGUNG) {

					// Add begin of Ausnahmegenehmigung
					BCigdPlanerRichtlinieEvaluationDeltaTO deltaValue = getRichtlinieDeltaValueSure(deltaMap, item.getDatumVon());
					deltaValue.setAusnahmegenehmigungAnzahl(deltaValue.getAusnahmegenehmigungAnzahl() + 1);

					// Add end of Ausnahmegenehmigung
					deltaValue = getRichtlinieDeltaValueSure(deltaMap, BCsDateUtils.addDays(item.getDatumBis(), 1));
					deltaValue.setAusnahmegenehmigungAnzahl(deltaValue.getAusnahmegenehmigungAnzahl() - 1);
				}
				else {
					throw new IllegalStateException("Unknown PlanerItemTyp");
				}
			}

			// Get first and last day of the year in the deltaMap to force a begin or end
			getRichtlinieDeltaValueSure(deltaMap, BCsHMDDateUtils.getFirstDateOfYear(aPlanerCache.getJahr()));
			getRichtlinieDeltaValueSure(deltaMap, BCsHMDDateUtils.getFirstDateOfYear(aPlanerCache.getJahr() + 1));

			/* HPTASK ladislav.nagy 25.04.2020 19:09  Add to deltaMap also STOP_TEST info */
			addTestStopEventsForModellSetToDeltaMap(aPlanerCache, ms, deltaMap);

			// Now the deltaMap is filled and we have to calculate Richtlinie according to it

			BCiPlanerRichtlinieEvaluationDeltaTO summedDelta = createEmptyPlanerRichtlinieEvaluationDeltaTO();

			Date previousDatumVon = null;
			BCnPlanerEventTyp richtliniePlanerEventTyp = null;

			for (Map.Entry<Date, BCigdPlanerRichtlinieEvaluationDeltaTO> deltaEntry : deltaMap.entrySet()) {

				// If Date > 1.1. of the next year then stop the calculation (optimization)
				if (deltaEntry.getKey().compareTo(BCsHMDDateUtils.getFirstDateOfYear(aPlanerCache.getJahr() + 1)) > 0) {
					break;
				}

				// Close the previous event period (there always exist an delta to 1.January => we can start closing when date > 1.January)
				// The Richlinie events of the same results are not concatenated here together, because they might have differed summed state
				// and the clients sometimes needs also these detail pieces of information. And we do not want to develop their calculation for the second time.
				if (deltaEntry.getKey().compareTo(BCsHMDDateUtils.getFirstDateOfYear(aPlanerCache.getJahr())) > 0) {
					richtliniePlanerEventTyp = calculateRichtliniePlanerEventTyp(ms, summedDelta);
					ms.getNotConsolidatedRichtlinieEventWithDetailsList().add(createPlanerEventForRichtlinieOTO(
							richtliniePlanerEventTyp,
							previousDatumVon,
							BCsDateUtils.addDays(deltaEntry.getKey(), -1),
							summedDelta));
				}

				summedDelta = sumTwoRichtlinieEvaluationDelta(summedDelta, deltaEntry.getValue());

				previousDatumVon = deltaEntry.getKey();
			}

			// Now the not consolidated ModellSet results exist and the system will consolidate them
			Date previousConsolidatedDatumVon = null;
			Date previousConsolidatedDatumBis = null;
			BCnPlanerEventTyp consolidatedRichtliniePlanerEventTyp = null;
			for (BCiPlanerEventForNotConsolidatedRichtlinieOTO e : ms.getNotConsolidatedRichtlinieEventWithDetailsList()) {
				// Close the previous consolidated event.
				// The not consolidated events always cover the whole year, sio it is not necessary to test whether a event starts one day after the previous one.
				if (e.getPlanerEventTyp() != consolidatedRichtliniePlanerEventTyp) {
					if (previousConsolidatedDatumVon != null) {
						ms.getConsolidatedRichtlinieEventList().add(createPlanerEventOTO(
								consolidatedRichtliniePlanerEventTyp,
								previousConsolidatedDatumVon,
								previousConsolidatedDatumBis));
					}
					// Start protocolling of a new event
					previousConsolidatedDatumVon = e.getDatumVon();
					consolidatedRichtliniePlanerEventTyp = e.getPlanerEventTyp();
				}
				previousConsolidatedDatumBis = e.getDatumBis();
			}
			// Add last event
			ms.getConsolidatedRichtlinieEventList().add(createPlanerEventOTO(
					consolidatedRichtliniePlanerEventTyp,
					previousConsolidatedDatumVon,
					previousConsolidatedDatumBis));
		}
	}

	// In AbstractPlaner
	private BCigdPlanerGesamtEvaluationDeltaTO getGesamtDeltaValueSure(
			Map<Date, BCigdPlanerGesamtEvaluationDeltaTO> aDeltaMap,
			Date aDatum) {
		BCigdPlanerGesamtEvaluationDeltaTO result = aDeltaMap.get(aDatum);
		if (result == null) {
			result = createEmptyPlanerGesamtEvaluationDeltaTO();
			aDeltaMap.put(aDatum, result);
		}
		return result;
	}

	// In AbstractPlaner
	private void addToGesamtEvaluationMap(
			Map<Date, BCigdPlanerGesamtEvaluationDeltaTO> aDeltaMap,
			BCnPlanerEventTyp aPlanerEventTyp,
			Date aDatum,
			int aAnzahl) {
		BCigdPlanerGesamtEvaluationDeltaTO deltaValue = getGesamtDeltaValueSure(aDeltaMap, aDatum);
		switch (aPlanerEventTyp) {
		case GUELTIG:
			deltaValue.setGueltigAnzahl(deltaValue.getGueltigAnzahl() + aAnzahl);
			break;
		case KARENZZEIT:
			deltaValue.setKarenzzeitAnzahl(deltaValue.getKarenzzeitAnzahl() + aAnzahl);
			break;
		case AUSNAHMEGENEHMIGUNG:
			deltaValue.setAusnahmegenehmigungAnzahl(deltaValue.getAusnahmegenehmigungAnzahl() + aAnzahl);
			break;
		case TEST_STOP:
			deltaValue.setTestStopAnzahl(deltaValue.getTestStopAnzahl() + aAnzahl);
			break;
		case UNGUELTIG:
			deltaValue.setUngueltigAnzahl(deltaValue.getUngueltigAnzahl() + aAnzahl);
			break;
		default:
			throw new IllegalStateException("Unsupported BCnPlanerEventTyp in addToGesamtEvaluationMap.");
		}
	}

	// In AbstractPlaner
	private BCnPlanerEventTyp calculateGesamtPlanerEventTyp(
			BCiPlanerGesamtEvaluationDeltaTO aSummedDelta) {

		if (aSummedDelta.getUngueltigAnzahl() > 0) {
			return BCnPlanerEventTyp.UNGUELTIG;
		}
		else if (aSummedDelta.getAusnahmegenehmigungAnzahl() > 0) {
			return BCnPlanerEventTyp.AUSNAHMEGENEHMIGUNG;
		}
		else if (aSummedDelta.getKarenzzeitAnzahl() > 0) {
			return BCnPlanerEventTyp.KARENZZEIT;
		}
		else if (aSummedDelta.getGueltigAnzahl() > 0) {
			return BCnPlanerEventTyp.GUELTIG;
		}
		else if (aSummedDelta.getTestStopAnzahl() > 0) {
			return BCnPlanerEventTyp.TEST_STOP;
		}
		else {
			throw new IllegalStateException("Unexpected RichtlinieResults at calculation of GesamtResult.");
		}
	}

	// In AbstractPlaner
	private BCiPlanerEventForNotConsolidatedGesamtOTO createPlanerEventForNotConsolidateGesamtOTO(
			BCnPlanerEventTyp aPlanerEventTyp, Date aDatumVon, Date aDatumBis,
			BCiPlanerGesamtEvaluationDeltaTO aSummedPlanerGesamtEvaluationDeltaTO) {
		BCigdPlanerEventForNotConsolidatedGesamtOTO result = new BCcgdPlanerEventForNotConsolidatedGesamtOTO();
		result.setPlanerEventTyp(aPlanerEventTyp);
		result.setDatumVon(aDatumVon);
		result.setDatumBis(aDatumBis);
		result.setSummedEvaluationDeltas(aSummedPlanerGesamtEvaluationDeltaTO);
		return result;
	}

	// In AbstractPlaner
	private BCiPlanerGesamtEvaluationDeltaTO sumTwoGesamtEvaluationDelta(
			BCiPlanerGesamtEvaluationDeltaTO aDelta1,
			BCiPlanerGesamtEvaluationDeltaTO aDelta2) {
		BCigdPlanerGesamtEvaluationDeltaTO result = new BCcgdPlanerGesamtEvaluationDeltaTO();

		result.setGueltigAnzahl(aDelta1.getGueltigAnzahl() + aDelta2.getGueltigAnzahl());
		result.setKarenzzeitAnzahl(aDelta1.getKarenzzeitAnzahl() + aDelta2.getKarenzzeitAnzahl());
		result.setAusnahmegenehmigungAnzahl(aDelta1.getAusnahmegenehmigungAnzahl() + aDelta2.getAusnahmegenehmigungAnzahl());
		result.setTestStopAnzahl(aDelta1.getTestStopAnzahl() + aDelta2.getTestStopAnzahl());
		result.setUngueltigAnzahl(aDelta1.getUngueltigAnzahl() + aDelta2.getUngueltigAnzahl());

		return result;
	}

	// In AbstractPlaner
	protected void calculateGesamtEvents(BCcPlanerCache aPlanerCache) {
		Map<Date, BCigdPlanerGesamtEvaluationDeltaTO> deltaMap = new TreeMap<>();
		for (BCiPlanerModellSetCache ms : aPlanerCache.getModellSetCacheList()) {
			for (BCiPlanerEventOTO item : ms.getConsolidatedRichtlinieEventList()) {
				// Add begin of richtlinie event
				addToGesamtEvaluationMap(deltaMap, item.getPlanerEventTyp(), item.getDatumVon(), +1);
				// Add end of richtlinie event
				addToGesamtEvaluationMap(deltaMap, item.getPlanerEventTyp(), BCsDateUtils.addDays(item.getDatumBis(), +1), -1);
			}
		}

		// Now the deltaMap is filled and the system will calculate the not consolidated Gesamt event list according to the deltaMap.

		BCiPlanerGesamtEvaluationDeltaTO summedDelta = createEmptyPlanerGesamtEvaluationDeltaTO();

		Date previousDatumVon = null;
		BCnPlanerEventTyp gesamtPlanerEventTyp = null;

		for (Map.Entry<Date, BCigdPlanerGesamtEvaluationDeltaTO> deltaEntry : deltaMap.entrySet()) {

			// Close the previous event period.
			// The Richlinie events always fully cover the whole year. (e.g. as TEST_STOP in the not tested period).
			// We keep the calculation details, because he clients sometimes need also these detail pieces of information.
			// And we do not want to develop their calculation for the second time.
			if (deltaEntry.getKey().compareTo(BCsHMDDateUtils.getFirstDateOfYear(aPlanerCache.getJahr())) > 0) {
				gesamtPlanerEventTyp = calculateGesamtPlanerEventTyp(summedDelta);
				aPlanerCache.getNotConsolidatedGesamtEventWithDetailsList().add(createPlanerEventForNotConsolidateGesamtOTO(
						gesamtPlanerEventTyp,
						previousDatumVon,
						BCsDateUtils.addDays(deltaEntry.getKey(), -1),
						summedDelta));
			}

			summedDelta = sumTwoGesamtEvaluationDelta(summedDelta, deltaEntry.getValue());

			previousDatumVon = deltaEntry.getKey();
		}

		// Now the not consolidated Gesamt result exist and the system will consolidate it.
		Date previousConsolidatedDatumVon = null;
		Date previousConsolidatedDatumBis = null;
		BCnPlanerEventTyp consolidatedRichtliniePlanerEventTyp = null;
		for (BCiPlanerEventForNotConsolidatedGesamtOTO e : aPlanerCache.getNotConsolidatedGesamtEventWithDetailsList()) {
			// Close the previous consolidated event.
			// The not consolidated events always cover the whole year, sio it is not necessary to test whether a event starts one day after the previous one.
			if (e.getPlanerEventTyp() != consolidatedRichtliniePlanerEventTyp) {
				if (previousConsolidatedDatumVon != null) {
					aPlanerCache.getConsolidatedGesamtEventList().add(createPlanerEventOTO(
							consolidatedRichtliniePlanerEventTyp,
							previousConsolidatedDatumVon,
							previousConsolidatedDatumBis));
				}
				// Start protocolling of a new event
				previousConsolidatedDatumVon = e.getDatumVon();
				consolidatedRichtliniePlanerEventTyp = e.getPlanerEventTyp();
			}
			previousConsolidatedDatumBis = e.getDatumBis();
		}
		// Add last event
		aPlanerCache.getConsolidatedGesamtEventList().add(createPlanerEventOTO(
				consolidatedRichtliniePlanerEventTyp,
				previousConsolidatedDatumVon,
				previousConsolidatedDatumBis));
	}

	// In Common place, more common than AbstractPlaner
	private Comparator<BCiDatePeriod> getDatePeriodComparator() {
		return (BCiDatePeriod dp1, BCiDatePeriod dp2) -> dp1.getBegin().compareTo(dp2.getBegin()) != 0
				? dp1.getBegin().compareTo(dp2.getBegin())
				: dp1.getEnd().compareTo(dp2.getEnd());
	}

	// In AbstractPlaner
	protected Map<Long, List<BCiDatePeriod>> buildHaendlerVertragPeriodsMapForCalculationYear(Integer aJahr, BCcHaendlerEO aHauptHaendlerEO) {
		Map<Long, List<BCiDatePeriod>> result = new HashMap<>();
		List<BCiDatePeriod> p = null;
		for (BCcHaendlerVertragEO v : aHauptHaendlerEO.getHaendlerVertragList()) {
			Date datumBeginn = v.getDatumBeginn();
			// ignore all contracts with empty datumBeginn (wished from the project beginn and confirmed once again by HMD on 29.6.2020)
			if (datumBeginn != null) {
				Date datumEnde = v.getDatumEnde() == null ? BCsHMDDateUtils.getLastDateOfYear(aJahr) : v.getDatumEnde();
				if (datumEnde.compareTo(datumBeginn) >= 0
						&& datumBeginn.compareTo(BCsHMDDateUtils.getLastDateOfYear(aJahr)) <= 0
						&& datumEnde.compareTo(BCsHMDDateUtils.getFirstDateOfYear(aJahr)) >= 0) {
					p = result.get(v.getVertragArtId());
					if (p == null) {
						p = new ArrayList<>(1);
						result.put(v.getVertragArtId(), p);
					}
					p.add(new BCcDatePeriod(datumBeginn, datumEnde));
				}
			}
		}

		// Go through the Map once again and sort the contracts
		Comparator<BCiDatePeriod> datePeriodComparator = getDatePeriodComparator();
		for (Map.Entry<Long, List<BCiDatePeriod>> entry : result.entrySet()) {
			if (entry.getValue().size() > 1) {
				Collections.sort(entry.getValue(), datePeriodComparator);
			}
		}
		return result;
	}

	// In AbstractPlaner
	protected List<BCiDatePeriod> buildModellSetTestPeriods(BCcModellSetEO aModellSetEO) {
		List<BCiDatePeriod> result = new ArrayList<>();
		for (BCcModellSetTestPeriodeEO e : aModellSetEO.getModellSetTestPeriodeList()) {
			Date datumBeginn = e.getDatumVon(); // it is not null field
			Date datumEnde = e.getDatumBis(); // it is not null field
			if (datumEnde.compareTo(datumBeginn) < 0) {
				throw new IllegalStateException("ModellSetTestIntervall is defined in a wrong way."); // it should never happen
			}
			result.add(new BCcDatePeriod(datumBeginn, datumEnde));
		}
		if (result.size() > 1) {
			Collections.sort(result, getDatePeriodComparator());
		}
		return result;
	}

	// In AbstractCore or in a more common place
	protected int calculateSumOfTestStopAnzahl(BCiPlanerRichtlinieEvaluationDeltaTO aPlanerRichtlinieEvaluationDeltaTO) {
		return aPlanerRichtlinieEvaluationDeltaTO.getTestStopNWVertragAnzahl()
				+ aPlanerRichtlinieEvaluationDeltaTO.getTestStopSpecVertragArtIdAnzahl()
				+ aPlanerRichtlinieEvaluationDeltaTO.getTestStopModellSetAnzahl();
	}

}
