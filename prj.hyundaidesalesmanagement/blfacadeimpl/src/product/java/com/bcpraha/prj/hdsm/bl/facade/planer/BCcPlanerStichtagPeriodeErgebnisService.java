package com.bcpraha.prj.hdsm.bl.facade.planer;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.prj.hdsm.bl.common.haendler.BCnJvzType;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnBestellungWertungTyp;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnStichtagPeriodeErgebnisQuelle;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCiPlanerCache;
import com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung.BCcDatenverarbeitungFacade;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerAktuelleAnzahlOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerMinAnzahlOTO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerAusnahmegenehmigungOTO;
import com.bcpraha.prj.hdsm.dal.dao.haendler.BCiHaendlerDAO;
import com.bcpraha.prj.hdsm.dal.dao.haendler.BCiHaendlerJvzDAO;
import com.bcpraha.prj.hdsm.dal.dao.planer.BCiCommonPlanerDAO;
import com.bcpraha.prj.hdsm.dal.dao.planer.BCiPlanerStichtagDAO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerArtEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerInHaendlerGruppeEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerJvzEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerJvzEinstufungEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeErgebnisAusnahmegenehmigungEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeErgebnisBestellungEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeErgebnisEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeErgebnisModellSetEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeHaendlerStandEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeMessungEO;

/**
 * <p>
 * Title: {@link BCcPlanerStichtagPeriodeErgebnisService}
 * </p>
 * <p>
 * Description: Planer stichtag periode ergebnis core
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 4/5/2019 10:37 AM
 */
public abstract class BCcPlanerStichtagPeriodeErgebnisService extends BCcDatenverarbeitungFacade implements
		BCiPlanerStichtagPeriodeErgebnisService {

	@Autowired
	protected BCiCommonPlanerDAO planerDAO;

	/* NPTASK ladislav.nagy 08.10.2019 22:01 DISCUSS THE DEPENDENCY WITH LADA */
	@Autowired
	protected BCiHaendlerDAO haendlerDAO;

	@Autowired
	protected BCiHaendlerJvzDAO jvzDAO;

	@Autowired
	protected BCiPlanerStichtagDAO planerStichtagDAO;

	/**
	 * Calculate planer stichtag period ergebnis for input data
	 *
	 * @param aJahr aJahr
	 * @param aIdHaendler ID haendler
	 * @param aPlanerStichtagPeriodeMessung  planer stichtag period
	 * @param aDatum datum
	 * @param aIdModellSetGruppe id model set gruppe
	 * @param aErgebnisCore {@link BCiPlanerStichtagPeriodeErgebnisService}
	 */
	@Transactional
	public void calculatePlanerStichtagPeriodErgebnisForData(
			int aJahr,
			Long aIdHaendler,
			BCcPlanerStichtagPeriodeMessungEO aPlanerStichtagPeriodeMessung,
			Date aDatum,
			Long aIdModellSetGruppe,
			BCiPlanerStichtagPeriodeErgebnisService aErgebnisCore) {

		BCiStichtagPeriodErgebnisData result = aErgebnisCore.calculateStichtagPeriodErgebnisForHaendler(aJahr, aDatum, aIdHaendler);
		BCcPlanerStichtagPeriodeErgebnisEO planerStichtagPeriodeErgebnisEO = new BCcPlanerStichtagPeriodeErgebnisEO();
		planerStichtagPeriodeErgebnisEO.setSindBasisBedingungenErfuellt(result.sindBasisBedingungenErfuellt());
		planerStichtagPeriodeErgebnisEO.setPlanerStichtagPeriodeMessung(aPlanerStichtagPeriodeMessung);
		planerStichtagPeriodeErgebnisEO.setBasisBedingungenTestDatum(new Date());
		planerStichtagPeriodeErgebnisEO.setIdHaendler(aIdHaendler);
		planerStichtagPeriodeErgebnisEO.setErgebnisQuelle(BCnStichtagPeriodeErgebnisQuelle.CALCULATE_BY_SYSTEM);

		BCcPlanerStichtagPeriodeErgebnisEO planerStichtagPeriodeErgebnisInserted = planerDAO.insertPlanerStichtagPeriodeErgebnis(planerStichtagPeriodeErgebnisEO);
		protocolPlanerStichtagPeriodeErgebnisModellSet(planerStichtagPeriodeErgebnisInserted.getId(), result);
	}

	/**
	 * Stichtag messung protocol for one haendler
	 *
	 * @param aHaendlerEO haendler EO
	 * @param aPlanerStichtagPeriodeMessungEO stichtag periode messung EO
	 * @param aDatum stichtag datum
	 * @param aJahr jahr
	 * @param aModellSetGruppe modell set gruppe
	 */
	@Transactional
	public void createStichtagMessungProtocolForHaendler(BCcHaendlerEO aHaendlerEO, BCcPlanerStichtagPeriodeMessungEO aPlanerStichtagPeriodeMessungEO, Date aDatum, int aJahr, BCnModellSetGruppe aModellSetGruppe) {
		BCcPlanerStichtagPeriodeHaendlerStandEO stichtagPeriodeHaendlerStandEO = new BCcPlanerStichtagPeriodeHaendlerStandEO();
		stichtagPeriodeHaendlerStandEO.setDwhDateChg(aHaendlerEO.getDwhDateChg());
		stichtagPeriodeHaendlerStandEO.setIstAktiv(aHaendlerEO.isAktiv());
		stichtagPeriodeHaendlerStandEO.setIdHaendler(aHaendlerEO.getIdHaendler());
		BCcHaendlerInHaendlerGruppeEO haendlerInHaendlerGruppeEO = aHaendlerEO.getHaendlerGruppeForYear(aJahr);

		Long idHaendler;
		if (haendlerInHaendlerGruppeEO != null) {
			idHaendler = haendlerInHaendlerGruppeEO.getIdHaendlerAlsHauptStatistik();
			stichtagPeriodeHaendlerStandEO.setIdHaendlerAlsHauptStatistik(idHaendler);
		} else {
			idHaendler = aHaendlerEO.getIdHaendler();
		}

		BCcHaendlerJvzEO jvzEO = jvzDAO.getJvz(idHaendler, aJahr);
		stichtagPeriodeHaendlerStandEO.setJvz(jvzEO != null ? jvzEO.getJvz() : null);

		BCcHaendlerJvzEinstufungEO jvzEinstufungEO = jvzDAO.getJvzEinstufung(idHaendler, aJahr);

		BCnJvzType jvzType = null;
		if (BCnModellSetGruppe.LW == aModellSetGruppe) {
			jvzType = BCnJvzType.LW;
			stichtagPeriodeHaendlerStandEO.setJvzEinstufung(jvzEinstufungEO != null ? jvzEinstufungEO.getJvzEinstufungLw() : null);
		} else if (BCnModellSetGruppe.VFW == aModellSetGruppe) {
			jvzType = BCnJvzType.VFW;
			stichtagPeriodeHaendlerStandEO.setJvzEinstufung(jvzEinstufungEO != null ? jvzEinstufungEO.getJvzEinstufungVfw() : null);
		} else {
			throw BCsExceptionFactory.illegalArgumentException("Unsupported ModellSetGruppeTyp.", null);
		}

		BCcHaendlerArtEO haendlerArt = aHaendlerEO.getHaendlerArt();
		stichtagPeriodeHaendlerStandEO.setIdHaendlerArt(haendlerArt != null ? haendlerArt.getIdHaendlerArt() : null);

		stichtagPeriodeHaendlerStandEO.setSalesEroeffnungDatum(aHaendlerEO.getSalesEroeffnungDatum());
		stichtagPeriodeHaendlerStandEO.setSalesKuendigungDatum(aHaendlerEO.getSalesKuendigungDatum());
		stichtagPeriodeHaendlerStandEO.setPlanerStichtagPeriodeMessung(aPlanerStichtagPeriodeMessungEO);

		/* HPTASK Richard Lipka 10/8/2019 5:23 PM  discuss how to evaluate*/
		boolean wirdAusgewertet = false;
		if (haendlerDAO.isHaendlerNeuwagenVertragAktivAndJvzDefined(aHaendlerEO.getIdHaendler(), aDatum, jvzType)) {
			wirdAusgewertet = true;
		}

		stichtagPeriodeHaendlerStandEO.setWirdAusgewertet(wirdAusgewertet);
		planerStichtagDAO.insertHaendlerStandEO(stichtagPeriodeHaendlerStandEO);
	}

	@Transactional
	@Override
	public void setLetztePlanerStichtagPeriodMessung(BCcPlanerStichtagPeriodeMessungEO aPlanerStichtagPeriodeMessung, boolean aIstLetzteMessung) {
		planerDAO.setLetztePlanerStichtagPeriodMessung(aPlanerStichtagPeriodeMessung, aIstLetzteMessung);
	}


	/////////////////////////////////////////////////////////////////////////////////////////////////
	// Protected
	/////////////////////////////////////////////////////////////////////////////////////////////////

	/**
	 * Check if resources contain negative value
	 *
	 * @param aPlanerInputData {@link BCiPlanerCache}
	 * @return BCiStichtagPeriodErgebnisData data object
	 */
	protected BCiStichtagPeriodErgebnisData calculateStichtagPeriodeErgebnis(BCiPlanerCache aPlanerInputData) {

		List<BCcModellSetEO> aModellSetsList = aPlanerInputData.getObsoleteModellSetsList();
		Map<Long, BCiPlanerMinAnzahlOTO> aModellSetsMinAnzahlMap = aPlanerInputData.getObsoleteModellSetsMinAnzahlMap();
		Map<Long, Integer> modellSetIstAnzahl = new HashMap<>();
		Map<Long, BCiPlanerAktuelleAnzahlOTO> aktuelleCalculation = aPlanerInputData.getObsoleteAktuelleAnzahlPerModellSet();
		Map<Long, Boolean> sindBasisBedingungenErfuelltPerModellSet = new HashMap<>();

		boolean sindBasisBedingungenErfuellt = true;
		Date today = new Date();
		for (BCcModellSetEO modellSetEO : aModellSetsList) {
			Integer minAnzahl = null;
			if (aModellSetsMinAnzahlMap.get(modellSetEO.getId()) != null) {
				minAnzahl = aModellSetsMinAnzahlMap.get(modellSetEO.getId()).getMinAnzahl();
			}
			Integer aktuelleErgebnisForModellSet = null;
			if (aktuelleCalculation.get(modellSetEO.getId()) != null) {
				aktuelleErgebnisForModellSet = aktuelleCalculation.get(modellSetEO.getId()).getAktuelleAnzahl();
			}
			Date datumVon = modellSetEO.getDatumVon();
			Date datumBis = modellSetEO.getDatumBis();
			Integer istAnzahl = aktuelleErgebnisForModellSet != null ? aktuelleErgebnisForModellSet.intValue() : null;
			modellSetIstAnzahl.put(modellSetEO.getId(), istAnzahl);
			boolean sindBasisBedingungenErfuelltInModellSet = true;
			if (minAnzahl != null && aktuelleErgebnisForModellSet != null && istAnzahl - minAnzahl.intValue() < 0) {
				if (!((datumVon != null && datumVon.getTime() > today.getTime()) ||  (datumBis != null && datumBis.getTime() < today.getTime()))) {
					sindBasisBedingungenErfuelltInModellSet = false;
					sindBasisBedingungenErfuellt = false;
				}
			}
			sindBasisBedingungenErfuelltPerModellSet.put(modellSetEO.getId(), sindBasisBedingungenErfuelltInModellSet);
		}
		return new BCcStichtagPeriodErgebnisData(
				aPlanerInputData.getObsoleteModellSetBestellungMap(),
				aPlanerInputData.getObsoleteModellSetAusnahmegenehmigungMap(),
				aModellSetsMinAnzahlMap,
				modellSetIstAnzahl,
				sindBasisBedingungenErfuelltPerModellSet,
				sindBasisBedingungenErfuellt);
	}

	/////////////////////////////////////////////////////////////////////////////////////////////////
	// Internal Routines
	/////////////////////////////////////////////////////////////////////////////////////////////////

	/**
	 * Evaluate planer stichtag periode ergebnis modell set
	 *
	 * @param aIdPlanerStichtagPeriodeErgebnis id planer stichtag periode ergebnis
	 * @param aStichtagPeriodeErgebnis stichtag periode ergebnis
	 */
	private void protocolPlanerStichtagPeriodeErgebnisModellSet(
			Long aIdPlanerStichtagPeriodeErgebnis,
			BCiStichtagPeriodErgebnisData aStichtagPeriodeErgebnis) {

		Map<Long, Boolean> modellSetAnzahlFahrzeugeMap = aStichtagPeriodeErgebnis.getBasisBedingungenErfuelltPerModellSet();

		Map<Long, BCiPlanerMinAnzahlOTO> modellSetMinAnzahl = aStichtagPeriodeErgebnis.getModellSetMinAnzahl();
		for (Map.Entry<Long, BCiPlanerMinAnzahlOTO> modellSetMinAnzahlKeyValue : modellSetMinAnzahl.entrySet()) {
			Long modellSetId = modellSetMinAnzahlKeyValue.getKey();
			BCiPlanerMinAnzahlOTO modellSetMinAnzahlOTO = modellSetMinAnzahlKeyValue.getValue();

			Integer istAnzahl = aStichtagPeriodeErgebnis.getModellSetIstAnzahl().get(modellSetId);

			BCcPlanerStichtagPeriodeErgebnisModellSetEO modellSetEO = new BCcPlanerStichtagPeriodeErgebnisModellSetEO();
			modellSetEO.setIdModellSet(modellSetId);
			modellSetEO.setIdPlanerStichtagPeriodeErgebnis(aIdPlanerStichtagPeriodeErgebnis);
			modellSetEO.setIstBasisBedingungErfuellt(modellSetAnzahlFahrzeugeMap.get(modellSetId));
			modellSetEO.setIstAnzahl(istAnzahl);
			modellSetEO.setMinAnzahl(modellSetMinAnzahlOTO.getMinAnzahl());
			modellSetEO.setIstAnzahlInKarenzzeit(0); // TODO sfelber this need to get correct values
			modellSetEO.setIstAnzahlGueltig(0); // TODO sfelber this need to get correct values
			modellSetEO.setIstAnzahlAusnahmegenehmigung(0); // TODO sfelber this need to get correct values


			List<BCcPlanerStichtagPeriodeErgebnisBestellungEO> planerStichtagPeriodErgebnisBestellungEOList = modellSetEO.getPlanerStichtagPeriodErgebnisBestellungEOList();

			List<Long> idBestellungList = aStichtagPeriodeErgebnis.getModellSetBestellungMap().get(modellSetId);

			if (idBestellungList != null && !idBestellungList.isEmpty()) {
				idBestellungList.forEach(idBestellung -> {
					BCcPlanerStichtagPeriodeErgebnisBestellungEO bestellungEO = new BCcPlanerStichtagPeriodeErgebnisBestellungEO();
					bestellungEO.setIdBestellung(idBestellung);
					bestellungEO.setPlanerStichtagPeriodErgebnisModellSet(modellSetEO);
					bestellungEO.setWertungTyp(BCnBestellungWertungTyp.GUELTIG); // TODO just temporaly say G, need to be implemeted
					planerStichtagPeriodErgebnisBestellungEOList.add(bestellungEO);
				});
			}

			List<BCcPlanerStichtagPeriodeErgebnisAusnahmegenehmigungEO> planerStichtagPeriodeErgebnisAusnahmegenehmigungList = modellSetEO.getPlanerStichtagPeriodeErgebnisAusnahmegenehmigungList();
			List<BCiPlanerAusnahmegenehmigungOTO> ausnahmegenehmigungList = aStichtagPeriodeErgebnis.getModellSetAusnahmegenehmigungMap().get(modellSetId);

			if (ausnahmegenehmigungList != null && !ausnahmegenehmigungList.isEmpty()) {
				ausnahmegenehmigungList.forEach(ausnahmegenehmigung -> {
					BCcPlanerStichtagPeriodeErgebnisAusnahmegenehmigungEO ausnahmegenehmigungEO = new BCcPlanerStichtagPeriodeErgebnisAusnahmegenehmigungEO();
					ausnahmegenehmigungEO.setIdPlanerAusnahmegenehmigung(ausnahmegenehmigung.getIdAusnahmegenehmigung());
					ausnahmegenehmigungEO.setPlanerStichtagPeriodeErgebnisModellSet(modellSetEO);
					ausnahmegenehmigungEO.setModellSetAnzahlFahrzeuge(ausnahmegenehmigung.getModellSetAnzahlFzg());
					planerStichtagPeriodeErgebnisAusnahmegenehmigungList.add(ausnahmegenehmigungEO);
				});
			}

			modellSetEO.setPlanerStichtagPeriodErgebnisBestellungEOList(planerStichtagPeriodErgebnisBestellungEOList);
			modellSetEO.setPlanerStichtagPeriodeErgebnisAusnahmegenehmigungList(planerStichtagPeriodeErgebnisAusnahmegenehmigungList);
			planerStichtagDAO.insertModellSetEO(modellSetEO);

		}
	}

}