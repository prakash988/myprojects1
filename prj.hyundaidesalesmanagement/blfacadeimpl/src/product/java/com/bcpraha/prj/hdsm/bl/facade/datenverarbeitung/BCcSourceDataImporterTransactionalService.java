package com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.aspectj.weaver.BCException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.util.common.BCcKeyValuePair;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.bl.common.datenverarbeitung.BCnDatenverarbeitungMeldungTyp;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerVertragToImportTO;
import com.bcpraha.prj.hdsm.dal.dao.bestellung.BCiBestellungDAO;
import com.bcpraha.prj.hdsm.dal.dao.haendler.BCiHaendlerDAO;
import com.bcpraha.prj.hdsm.dal.dao.haendler.BCiHaendlerJvzDAO;
import com.bcpraha.prj.hdsm.dal.dao.haendler.BCiHaendlerVertragDAO;
import com.bcpraha.prj.hdsm.dal.dao.planer.BCiCommonPlanerDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcDistriktEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerArtEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerInHaendlerGruppeEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerVertragEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcVExtImpHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcVExtImpHaendlerVertragEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerJvzEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerMvzEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcVExtImpHaendlerMvzEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.BCcBestellungEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.BCcVExtImpBestellungEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellMatrixEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcVExtImpModellMatrixEO;

/**
 * <p>
 * \ * Title: {@link BCcSourceDataImporterTransactionalService}
 * </p>
 * <p>
 * Description: Implementation of transaction service {@link BCiSourceDataImporterTransactionalService}. We needed
 * to have a non transactional facade and a transactional service in the background. But there
 * already exist a hierarchy of the DatenverarbeitungFacades. Incl. some abstract methods. That is why this
 * transaction service extends {@link BCcDatenverarbeitungFacade}.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 10.04 00:38:27
 */
@Service
public class BCcSourceDataImporterTransactionalService extends BCcDatenverarbeitungFacade
		implements BCiSourceDataImporterTransactionalService {

	private static final String MELDUNG_MESSAGE_FORMAT = "%s: %s";

	@Autowired
	private BCiBestellungDAO bestellungDAO;

	@Autowired
	private BCiHaendlerDAO haendlerDAO;

	@Autowired
	private BCiCommonPlanerDAO planerDAO;

	@Autowired
	private BCiHaendlerJvzDAO jvzDAO;

	@Autowired
	private BCiHaendlerVertragDAO haendlerVertragDAO;

	@Override
	@Transactional
	public List<String> getBestellungNummerListToImport(Integer aMaxResult) {
		return bestellungDAO.getBestellungNummerListToImport(aMaxResult);
	}

	@Transactional
	@Override
	public void importBestellung(
			BCigdDatenverarbeitungProgressInfoOTO aProgressInfo,
			String aBestellungNummer) {

		BCcVExtImpBestellungEO bestellungToImportEO = bestellungDAO.getBestellungToImport(aBestellungNummer);

		if (bestellungToImportEO != null) {

			try {
				BCcBestellungEO bestellungEO = bestellungDAO.getBestellung(aBestellungNummer);

				if (bestellungEO != null) {
					// update bestellung
					BCcBestellungEO bestellungToUpdate = fillBestellungEO(bestellungEO, bestellungToImportEO);
					bestellungDAO.updateBestellung(bestellungToUpdate);
				}
				else {
					// insert bestellung
					BCcBestellungEO bestellungToUpdate = fillBestellungEO(new BCcBestellungEO(), bestellungToImportEO);
					bestellungDAO.insertBestellung(bestellungToUpdate);
				}

				// Flush data now to get all possible exceptions (like NOT NULL DB constraint)
				bestellungDAO.flush();

			}
			catch (Exception e) {
				if (StringUtils.isEmpty(e.getMessage())) {
					this.addDatenverarbeitungMeldungAndActualizeCounters(
							aProgressInfo,
							BCnDatenverarbeitungMeldungTyp.ERROR,
							buildMeldung(aBestellungNummer, "%s", "Could not import Bestellung"));
				}
				else {
					this.addDatenverarbeitungMeldungAndActualizeCounters(
							aProgressInfo,
							BCnDatenverarbeitungMeldungTyp.ERROR,
							e.getMessage());
				}
				throw e;
			}
		}
		else {
			throw new BCException("Import data for Bestellung are missing");
		}
	}

	@Override
	@Transactional
	public void importModellMatrix(BCigdDatenverarbeitungProgressInfoOTO aProgressInfo, BCcVExtImpModellMatrixEO aModellMatrixImpEO) {

		try {
			BCcModellMatrixEO modellMatrixEO = planerDAO.getModellMatrixEO(aModellMatrixImpEO.getFscCode());

			if (modellMatrixEO == null) {
				// insert modell matrix
				modellMatrixEO = new BCcModellMatrixEO();
				modellMatrixEO.setFscCode(aModellMatrixImpEO.getFscCode());
				modellMatrixEO.setModellGruppeName(aModellMatrixImpEO.getModelGruppeName());
				modellMatrixEO.setModellName(aModellMatrixImpEO.getModelName());
				modellMatrixEO.setDwhDateChg(aModellMatrixImpEO.getDateChg());
				planerDAO.insertModellMatrix(modellMatrixEO);
			}
			else {
				// update modell matrix
				modellMatrixEO.setFscCode(aModellMatrixImpEO.getFscCode());
				modellMatrixEO.setModellGruppeName(aModellMatrixImpEO.getModelGruppeName());
				modellMatrixEO.setModellName(aModellMatrixImpEO.getModelName());
				modellMatrixEO.setDwhDateChg(aModellMatrixImpEO.getDateChg());
				planerDAO.updateModellMatrix(modellMatrixEO);
			}

		}
		catch (Exception e) {
			this.addDatenverarbeitungMeldungAndActualizeCounters(
					aProgressInfo,
					BCnDatenverarbeitungMeldungTyp.ERROR,
					buildMeldung(aModellMatrixImpEO.getFscCode(), "%s", "Could not import modell matrix"));
			throw e;
		}
	}

	@Override
	@Transactional
	public List<BCcVExtImpModellMatrixEO> getModellMatrixToImport() {
		return planerDAO.getModellMatrixToImp();
	}

	@Override
	public List<Integer> getHaendlerNummerListToImport() {
		return haendlerDAO.getHaendlerNummerListToImport(null);
	}

	@Transactional
	@Override
	public void importHaendler(BCigdDatenverarbeitungProgressInfoOTO aProgressInfo, String aHaendlerNummer, int aJahr) {

		BCcVExtImpHaendlerEO haendlerToImportEO;
		try {
			haendlerToImportEO = haendlerDAO.getHaendlerToImport(Integer.parseInt(aHaendlerNummer));
		}
		catch (NumberFormatException e) {
			throw new BCException("Haendler nummer [" + aHaendlerNummer + "] has wrong format. ");
		}

		if (haendlerToImportEO != null) {
			try {
				BCcHaendlerEO haendlerEO = haendlerDAO.findHaendlerByNummer(aHaendlerNummer);

				if (haendlerEO != null) {
					// update haendler EO
					BCcHaendlerEO haendlerToUpdate = fillHaendlerEO(haendlerEO, haendlerToImportEO);
					haendlerDAO.updateHaendler(haendlerToUpdate);
				}
				else {
					// Insert haendler EO
					BCcHaendlerEO haendlerToInsert = fillHaendlerEO(new BCcHaendlerEO(), haendlerToImportEO);
					haendlerEO = haendlerDAO.insertHaendler(haendlerToInsert);
				}

				// Update haendler in haendler gruppe
				processHaendlerInHaendlerGruppe(haendlerEO, haendlerToImportEO, aJahr);

				// Flush data now to get all possible exceptions (like NOT NULL DB constraint)
				haendlerDAO.flush();
			}
			catch (Exception e) {

				if (StringUtils.isEmpty(e.getMessage())) {
					this.addDatenverarbeitungMeldungAndActualizeCounters(
							aProgressInfo,
							BCnDatenverarbeitungMeldungTyp.ERROR,
							buildMeldung(aHaendlerNummer, "%s", "Could not import Haendler"));
				}
				else {
					this.addDatenverarbeitungMeldungAndActualizeCounters(
							aProgressInfo,
							BCnDatenverarbeitungMeldungTyp.ERROR,
							e.getMessage());
				}

				throw e;
			}
		}
		else {
			throw new BCException("Import data for Haendler are missing");
		}
	}

	@Override
	@Transactional
	public List<BCcVExtImpHaendlerMvzEO> getHaendlerMvzKeyListToImport() {
		return jvzDAO.getHaendlerMvzKeyListToImport();
	}

	@Override
	public List<String> getHaendlerList() {
		return haendlerDAO.getHaendlerNummerList(null);
	}

	@Override
	@Transactional
	public void importHaendlerMvz(
			BCigdDatenverarbeitungProgressInfoOTO aProgressInfo,
			String aHaendlerNummer,
			List<BCcVExtImpHaendlerMvzEO> aBCcVExtImpHaendlerMvzEOS) {

		BCcHaendlerEO haendlerEO = haendlerDAO.findHaendlerByNummer(aHaendlerNummer);

		if (haendlerEO != null) {
			Map<Integer, List<BCcVExtImpHaendlerMvzEO>> mvzMap = createJahrHaendlerMvzMap(aBCcVExtImpHaendlerMvzEOS);
			for (Map.Entry<Integer, List<BCcVExtImpHaendlerMvzEO>> keyValue : mvzMap.entrySet()) {
				int jahr = keyValue.getKey();
				AtomicBoolean importAtLeastOneMVZrecord = new AtomicBoolean(false);
				try {
					List<BCcVExtImpHaendlerMvzEO> haendlerMvzToImportList = keyValue.getValue();
					haendlerMvzToImportList.forEach(haendlerMvzToImport -> {

						BCcHaendlerMvzEO haendlerMvzEO = jvzDAO.getHaendlerMvz(
								haendlerEO.getIdHaendler(),
								jahr,
								haendlerMvzToImport.getExtImpHaendlerMvzPK().getMonat());

						if (haendlerMvzEO != null) {
							// update haendler mvz
							haendlerMvzEO.setMvz(haendlerMvzToImport.getMvz());
							haendlerMvzEO.setDwhDateChg(haendlerMvzToImport.getDateChg());
							jvzDAO.updateHaendlerMvz(haendlerMvzEO);
						}
						else {
							// insert haendler mvz
							haendlerMvzEO = new BCcHaendlerMvzEO();
							haendlerMvzEO.setIdHaendler(haendlerEO.getIdHaendler());
							haendlerMvzEO.setJahr(jahr);
							haendlerMvzEO.setMonat(haendlerMvzToImport.getExtImpHaendlerMvzPK().getMonat());
							haendlerMvzEO.setMvz(haendlerMvzToImport.getMvz());
							haendlerMvzEO.setDwhDateChg(haendlerMvzToImport.getDateChg());
							jvzDAO.insertHaendlerMvz(haendlerMvzEO);
						}
						importAtLeastOneMVZrecord.set(true);
					});

					/* LPTASK Stefan Felber 15.04 09:27:50 How to behave when MVZ is missing for Haendler, should we delete existing JVZ?  */
					/* HPTASK ladislav.nagy 23.04.2021 14:42  Deactivated calculation of JVZ according to MVZ.
					     We have to implement an import according to a new table imp.JVZ_SOLL. */
					if (false && importAtLeastOneMVZrecord.get()) {

						// Calculate JVZ from MVZ records
						AtomicInteger jvz = new AtomicInteger();
						List<BCcHaendlerMvzEO> haendlerMvzList = jvzDAO.getHaendlerMvzList(haendlerEO.getIdHaendler(), jahr);
						haendlerMvzList.forEach(mvz -> jvz.addAndGet(mvz.getMvz()));

						// Update JVZ record
						BCcHaendlerJvzEO haendlerJvzEO = jvzDAO.getJvz(haendlerEO.getIdHaendler(), jahr);
						if (haendlerJvzEO != null) {
							haendlerJvzEO.setJvz(jvz.get());
							jvzDAO.updateHaendlerJvz(haendlerJvzEO);
						}
						else {
							haendlerJvzEO = new BCcHaendlerJvzEO();
							haendlerJvzEO.setJvz(jvz.get());
							haendlerJvzEO.setJahr(jahr);
							haendlerJvzEO.setIdHaendler(haendlerEO.getIdHaendler());
							jvzDAO.insertHaendlerJvz(haendlerJvzEO);
						}

						// Flush data now to get all possible exceptions (like NOT NULL DB constraint)
						haendlerDAO.flush();
					}
				}
				catch (Exception e) {
					this.addDatenverarbeitungMeldungAndActualizeCounters(
							aProgressInfo,
							BCnDatenverarbeitungMeldungTyp.ERROR,
							buildMeldung(haendlerEO.getNummer(), "%s", "Could not process MVZ/JVZ import for Haendler"));
					throw e;
				}
			}
		}
		else {
			this.addDatenverarbeitungMeldungAndActualizeCounters(
					aProgressInfo,
					BCnDatenverarbeitungMeldungTyp.IGNORED,
					buildMeldung(aHaendlerNummer, "%s", "Haendler has no MVZ records in source table"));
		}
	}

	/**
	 * Crete MVZ [JAHRE, LIST<MVZ> map]
	 *
	 * @param aBCcVExtImpHaendlerMvzEOS list of mvz for specific haendler
	 * @return map where key is jahr and value is list of mvz
	 */
	private Map<Integer, List<BCcVExtImpHaendlerMvzEO>> createJahrHaendlerMvzMap(List<BCcVExtImpHaendlerMvzEO> aBCcVExtImpHaendlerMvzEOS) {
		Map<Integer, List<BCcVExtImpHaendlerMvzEO>> mapToReturn = new HashMap<>();
		// Get all haendler nummer from mvz
		List<Integer> haendlerMvzJahre = aBCcVExtImpHaendlerMvzEOS.stream().filter(BCsCommonUtils.distinctByKey(haendlerMvzEO -> haendlerMvzEO.getExtImpHaendlerMvzPK().getJahr())).map(
				hmvzi -> hmvzi.getExtImpHaendlerMvzPK().getJahr()).collect(Collectors.toList());

		// Fill all haendler with haendler mvz EO to import
		haendlerMvzJahre.forEach(jahr ->
				mapToReturn.put(
						jahr,
						aBCcVExtImpHaendlerMvzEOS.stream().filter(aHaendlerMvzEO -> jahr.equals(aHaendlerMvzEO.getExtImpHaendlerMvzPK().getJahr())).collect(
								Collectors.toList())));
		return mapToReturn;
	}

	@Override
	public List<Integer> getHaendlerMvzJahreToImport() {
		return jvzDAO.getHaendlerMvzToImportJahre();
	}

	/**
	 * Fill {@link BCcBestellungEO} from {@link BCcVExtImpBestellungEO}
	 *
	 * @param aBestellungEO object to fill
	 * @param aVExtImpBestellungEO object to read
	 * @return filled {@link BCcBestellungEO}
	 * @throws IllegalStateException in case of illegal state
	 */
	private BCcBestellungEO fillBestellungEO(
			BCcBestellungEO aBestellungEO,
			BCcVExtImpBestellungEO aVExtImpBestellungEO) {

		if (aVExtImpBestellungEO.getBestellungDatum() == null) {
			throw new IllegalStateException(buildMeldung(aVExtImpBestellungEO.getBestellungNummer(), "%s", "Bestellung datum is missing"));
		}

		// Gets haendler ID by haendler nummer
		BCcHaendlerEO haendlerAlsBestellungEO = haendlerDAO.findHaendlerByNummer(String.valueOf(aVExtImpBestellungEO.getHaendlerNummerAlsBestellung()));
		if (aVExtImpBestellungEO.getHaendlerNummerAlsBestellung() != null && haendlerAlsBestellungEO == null) {

			throw new IllegalStateException(buildMeldung(
					aVExtImpBestellungEO.getBestellungNummer(),
					MELDUNG_MESSAGE_FORMAT,
					aVExtImpBestellungEO.getHaendlerNummerAlsBestellung(),
					"Bestellung HaendlerAlsBestellung has invalid reference to Haendler"));
		}
		Long idHaendlerAlsBestellung = haendlerAlsBestellungEO != null ? haendlerAlsBestellungEO.getIdHaendler() : null;

		BCcHaendlerEO haendlerAlsFakturaEO = haendlerDAO.findHaendlerByNummer(String.valueOf(aVExtImpBestellungEO.getHaendlerNummerAlsFaktura()));
		if (aVExtImpBestellungEO.getHaendlerNummerAlsFaktura() != null && haendlerAlsFakturaEO == null) {
			throw new IllegalStateException(buildMeldung(
					aVExtImpBestellungEO.getBestellungNummer(),
					MELDUNG_MESSAGE_FORMAT,
					aVExtImpBestellungEO.getHaendlerNummerAlsFaktura(),
					"Bestellung HaendlerAlsFaktura has invalid reference to Haendler"));
		}
		Long idHaendlerAlsFaktura = haendlerAlsFakturaEO != null ? haendlerAlsFakturaEO.getIdHaendler() : null;

		BCcHaendlerEO haendlerAlsZulassungEO = haendlerDAO.findHaendlerByNummer(String.valueOf(aVExtImpBestellungEO.getHaendlerNummerAlsZulassung()));
		if (aVExtImpBestellungEO.getHaendlerNummerAlsZulassung() != null && haendlerAlsZulassungEO == null) {
			throw new IllegalStateException(buildMeldung(
					aVExtImpBestellungEO.getBestellungNummer(),
					MELDUNG_MESSAGE_FORMAT,
					aVExtImpBestellungEO.getHaendlerNummerAlsZulassung(),
					"Bestellung HaendlerAlsZulassung has invalid reference to Haendler"));
		}
		Long idHaendlerAlsZulassung = haendlerAlsZulassungEO != null ? haendlerAlsZulassungEO.getIdHaendler() : null;

		// HMD requested a special logic for AktHaendler in 08/2020.
		// Fill in Akt-HDL the first filled AND existing HDL in HMD DB from: AktuellerHaendler, Zulassung-HDL, Faktura-HDL and Bestellung-HDL.
		BCcHaendlerEO haendlerAlsAktuellEO = null;
		if (aVExtImpBestellungEO.getHaendlerNummerAlsAktuell() != null) {
			haendlerAlsAktuellEO = haendlerDAO.findHaendlerByNummer(String.valueOf(aVExtImpBestellungEO.getHaendlerNummerAlsAktuell()));
			if (haendlerAlsAktuellEO == null) {
				haendlerAlsAktuellEO = haendlerAlsZulassungEO;
			}
			if (haendlerAlsAktuellEO == null) {
				haendlerAlsAktuellEO = haendlerAlsFakturaEO;
			}
			if (haendlerAlsAktuellEO == null) {
				haendlerAlsAktuellEO = haendlerAlsBestellungEO;
			}
			if (haendlerAlsAktuellEO == null) {
				throw new IllegalStateException(buildMeldung(
						aVExtImpBestellungEO.getBestellungNummer(),
						MELDUNG_MESSAGE_FORMAT,
						aVExtImpBestellungEO.getHaendlerNummerAlsAktuell(),
						"Bestellung HaendlerAlsAktuell has invalid reference to Haendler"));
			}
		}
		Long idHaendlerAlsAktuell = haendlerAlsAktuellEO != null ? haendlerAlsAktuellEO.getIdHaendler() : null;

		if (idHaendlerAlsBestellung == null && idHaendlerAlsFaktura == null && idHaendlerAlsZulassung == null && idHaendlerAlsAktuell == null) {
			// Illegal sate
			throw new IllegalStateException(buildMeldung(
					aVExtImpBestellungEO.getBestellungNummer(),
					"%s",
					"Bestellung is not assigned to Haendler."));
		}

		aBestellungEO.setBestellungDatum(aVExtImpBestellungEO.getBestellungDatum());
		aBestellungEO.setBestellungNummer(aVExtImpBestellungEO.getBestellungNummer());
		aBestellungEO.setIdHaendlerAlsBestellung(idHaendlerAlsBestellung);
		aBestellungEO.setIdHaendlerAlsFaktura(idHaendlerAlsFaktura);
		aBestellungEO.setIdHaendlerAlsZulassung(idHaendlerAlsZulassung);
		aBestellungEO.setIdHaendlerAlsAktuell(idHaendlerAlsAktuell);
		aBestellungEO.setFgn(aVExtImpBestellungEO.getFgn());
		aBestellungEO.setFscCode(aVExtImpBestellungEO.getFscCode());
		aBestellungEO.setModellBezeichnung(aVExtImpBestellungEO.getModellBezeichnung());
		aBestellungEO.setModellName(aVExtImpBestellungEO.getModellName());
		aBestellungEO.setProduktionDatum(aVExtImpBestellungEO.getProduktionDatum());
		aBestellungEO.setEndkundeZulassungVerkaufstypCode(aVExtImpBestellungEO.getEndkundeZulassungVerkaufstypCode());
		aBestellungEO.setZulassungVerkaufsTypCode(aVExtImpBestellungEO.getZulassungVerkaufstypCode());
		aBestellungEO.setDwhDateChg(aVExtImpBestellungEO.getDateChg());
		aBestellungEO.setDwhMaxFahrzeugHistorieDatum(aVExtImpBestellungEO.getDwhMaxFahrzeugHistorieDatum());
		aBestellungEO.setZulassungDatum(aVExtImpBestellungEO.getZulassungDatum());
		aBestellungEO.setZulassungErfassungDatum(aVExtImpBestellungEO.getZulassungErfassungDatum());
		aBestellungEO.setEndkundeZulassungDatum(aVExtImpBestellungEO.getEndkundeZulassungDatum());
		aBestellungEO.setEndkundeZulassungErfassungDatum(aVExtImpBestellungEO.getEndkundeZulassungErfassungDatum());
		aBestellungEO.setFakturaDatum(aVExtImpBestellungEO.getFakturaDatum());
		aBestellungEO.setFakturaStornoDatum(aVExtImpBestellungEO.getFakturaStornoDatum());
		aBestellungEO.setBestellungStornoDatum(aVExtImpBestellungEO.getBestellungStornoDatum());
		aBestellungEO.setKfzRuecknahmeDatum(aVExtImpBestellungEO.getKfzRuecknahmeDatum());
		aBestellungEO.setStorniert(aVExtImpBestellungEO.isStorniert());
		aBestellungEO.setModellGruppeName(aVExtImpBestellungEO.getModellGruppeName());
		aBestellungEO.setModellCode(aVExtImpBestellungEO.getModellCode());
		aBestellungEO.setModellJahr(aVExtImpBestellungEO.getModellJahr());
		aBestellungEO.setAusstattungVariante(aVExtImpBestellungEO.getAusstattungVariante());
		aBestellungEO.setFarbeNameAussen(aVExtImpBestellungEO.getFarbeNameAussen());
		aBestellungEO.setFarbeNameInnen(aVExtImpBestellungEO.getFarbeNameInnen());
		aBestellungEO.setKraftstoffart(aVExtImpBestellungEO.getKraftstoffart());
		aBestellungEO.setMotorisierung(aVExtImpBestellungEO.getMotorisierung());
		aBestellungEO.setGetriebe(aVExtImpBestellungEO.getGetriebe());
		aBestellungEO.setAusstattung(aVExtImpBestellungEO.getAusstattung());
		aBestellungEO.setAuftragsart(aVExtImpBestellungEO.getAuftragsart());
		aBestellungEO.setStatus(aVExtImpBestellungEO.getStatus());
		aBestellungEO.setStatusDatumVon(aVExtImpBestellungEO.getStatusDatumVon());
		aBestellungEO.setAllokationDatum(aVExtImpBestellungEO.getAllokationDatum());
		aBestellungEO.setAnkunftImporteurDatum(aVExtImpBestellungEO.getAnkunftImporteurDatum());
		aBestellungEO.setAnkunftHaendlerDatum(aVExtImpBestellungEO.getAnkunftHaendlerDatum());
		aBestellungEO.setUpe(aVExtImpBestellungEO.getUpe());
		aBestellungEO.setHep(aVExtImpBestellungEO.getHep());
		aBestellungEO.setKundenvertragDatum(aVExtImpBestellungEO.getKundenvertragDatum());
		aBestellungEO.setKundenvertragErfassungDatum(aVExtImpBestellungEO.getKundenvertragErfassungDatum());
		aBestellungEO.setZulassungVerkaufstypName(aVExtImpBestellungEO.getZulassungVerkaufstypName());
		aBestellungEO.setKfzKennzeichen(aVExtImpBestellungEO.getKfzKennzeichen());
		aBestellungEO.setEndkundeName(aVExtImpBestellungEO.getEndkundeName());
		aBestellungEO.setGrosskundeNummer(aVExtImpBestellungEO.getGrosskundeNummer());
		aBestellungEO.setEndkundeZulassungVerkaufstypName(aVExtImpBestellungEO.getEndkundeZulassungVerkaufstypName());
		aBestellungEO.setWunschLieferDatum(aVExtImpBestellungEO.getWunschLieferDatum());
		aBestellungEO.setKundenvertragArt(aVExtImpBestellungEO.getKundenvertragArt());
		aBestellungEO.setVerkaeuferId(aVExtImpBestellungEO.getVerkaeuferId());
		aBestellungEO.setVerkaeuferName(aVExtImpBestellungEO.getVerkaeuferName());

		aBestellungEO.setPlannedRegDateVin(aVExtImpBestellungEO.getPlannedRegDateVin());
		aBestellungEO.setPlannedRegTypeVin(aVExtImpBestellungEO.getPlannedRegTypeVin());
		aBestellungEO.setPlannedRegAsapFlagVin(aVExtImpBestellungEO.getPlannedRegAsapFlagVin());
		aBestellungEO.setPlannedRegDateOrder(aVExtImpBestellungEO.getPlannedRegDateOrder());
		aBestellungEO.setPlannedRegTypeOrder(aVExtImpBestellungEO.getPlannedRegTypeOrder());
		aBestellungEO.setPlannedRegAsapFlagOrder(aVExtImpBestellungEO.getPlannedRegAsapFlagOrder());
		aBestellungEO.setRequestedDeliveryDate(aVExtImpBestellungEO.getRequestedDeliveryDate());
		aBestellungEO.setVehicleLocationDescription(aVExtImpBestellungEO.getVehicleLocationDescription());
		aBestellungEO.setPrimaryStatus(aVExtImpBestellungEO.getPrimaryStatus());
		aBestellungEO.setPrimaryStatusDescription(aVExtImpBestellungEO.getPrimaryStatusDescription());
		aBestellungEO.setSecondaryStatus(aVExtImpBestellungEO.getSecondaryStatus());
		aBestellungEO.setSecondaryStatusDescription(aVExtImpBestellungEO.getSecondaryStatusDescription());
		aBestellungEO.setEtaDate(aVExtImpBestellungEO.getEtaDate());
		aBestellungEO.setProductionStatus(aVExtImpBestellungEO.getProductionStatus());
		aBestellungEO.setExtColorCode(aVExtImpBestellungEO.getExtColorCode());
		aBestellungEO.setIntColorCode(aVExtImpBestellungEO.getIntColorCode());

		String rechnungNummer = null;
		if (aVExtImpBestellungEO.getRechnungNummer() != null) {
			rechnungNummer = String.valueOf(aVExtImpBestellungEO.getRechnungNummer());
		}
		aBestellungEO.setRechnungNummer(rechnungNummer);

		return aBestellungEO;
	}

	private BCcHaendlerEO fillHaendlerEO(BCcHaendlerEO aHaendlerEO, BCcVExtImpHaendlerEO aHaendlerToImportEO) {

		/* LPTASK Richard Lipka 4/11/2019 3:37 PM ??? This will never be set ? */
		aHaendlerEO.setEmail(null);
		aHaendlerEO.setFax(null);
		aHaendlerEO.setMobile(null);
		aHaendlerEO.setPhone(null);
		aHaendlerEO.setStreet(null);
		aHaendlerEO.setStreetNumber(null);
		aHaendlerEO.setWww(null);
		aHaendlerEO.setZip(null);

		if (aHaendlerToImportEO.getHaendlerArtBezeichnung() != null && aHaendlerToImportEO.getHaendlerArtCode() != null) {

			/* HPTASK Stefan Felber 08.10 08:57:44  This has to be computed in different way*/
			Boolean istNeuwagen = false;
			if (aHaendlerToImportEO.getHaendlerArtBezeichnung().endsWith("V+S")
					|| aHaendlerToImportEO.getHaendlerArtBezeichnung().endsWith("V")) {
				istNeuwagen = true;
			}

			// Load haendler art EO
			BCcHaendlerArtEO haendlerArtEO = haendlerDAO.getHaendlerArt(
					aHaendlerToImportEO.getHaendlerArtBezeichnung(),
					aHaendlerToImportEO.getHaendlerArtCode());
			if (haendlerArtEO == null) {
				// Insert new haendler art
				BCcHaendlerArtEO haendlerArtEOToInsert = new BCcHaendlerArtEO();
				haendlerArtEOToInsert.setCode(aHaendlerToImportEO.getHaendlerArtCode());
				haendlerArtEOToInsert.setBezeichnung(aHaendlerToImportEO.getHaendlerArtBezeichnung());
				haendlerArtEOToInsert.setIstNeuwagen(istNeuwagen);
				haendlerArtEO = haendlerDAO.insertHaendlerArt(haendlerArtEOToInsert);
			}
			else {
				if (!istNeuwagen.equals(haendlerArtEO.getIstNeuwagen())) {
					haendlerArtEO.setIstNeuwagen(istNeuwagen);
					haendlerDAO.updateHaendlerArt(haendlerArtEO);
				}
			}
			aHaendlerEO.setAktiv(aHaendlerToImportEO.getIstAktiv());

			BCcDistriktEO distriktEO = haendlerDAO.getDistrikt(aHaendlerToImportEO.getDistrictCode());
			aHaendlerEO.setDistrikt(distriktEO);

			aHaendlerEO.setHaendlerArt(haendlerArtEO);
			aHaendlerEO.setName1(aHaendlerToImportEO.getName1());
			aHaendlerEO.setName2(aHaendlerToImportEO.getName2());
			aHaendlerEO.setName3(aHaendlerToImportEO.getName3());
			aHaendlerEO.setOrt(aHaendlerToImportEO.getOrt());
			aHaendlerEO.setNummer(String.valueOf(aHaendlerToImportEO.getNummer()));
			aHaendlerEO.setSapNummer(aHaendlerToImportEO.getSapNummer());
			aHaendlerEO.setSalesEroeffnungDatum(aHaendlerToImportEO.getSalesEroeffnungDatum());
			aHaendlerEO.setSalesKuendigungDatum(aHaendlerToImportEO.getSalesKuendigungDatum());
			aHaendlerEO.setDwhDateChg(aHaendlerToImportEO.getDateChg());

		}

		return aHaendlerEO;
	}

	private BCcHaendlerInHaendlerGruppeEO processHaendlerInHaendlerGruppe(
			BCcHaendlerEO aHaendlerEO,
			BCcVExtImpHaendlerEO aHaendlerToImportEO,
			int aJahr) {
		BCcHaendlerEO haendlerNummerAlsHauptLegal = haendlerDAO.findHaendlerByNummer(aHaendlerToImportEO.getHaendlerNummerAlsHauptLegal());
		BCcHaendlerEO haendlerNummerAlsHauptStatistik = haendlerDAO.findHaendlerByNummer(aHaendlerToImportEO.getHaendlerNummerAlsHauptStatistik());
		BCcHaendlerEO haendlerNummerAlsHauptPooling = haendlerDAO.findHaendlerByNummer(aHaendlerToImportEO.getHaendlerNummerAlsHauptPooling());

		// Pooling Händler can be empty
		if (haendlerNummerAlsHauptLegal == null || haendlerNummerAlsHauptStatistik == null) {
			throw new IllegalStateException(buildMeldung(
					String.valueOf(aHaendlerToImportEO.getNummer()),
					"%s",
					"Haendler import into group failed. Haendler nummer AlsHauptLegal and AlsHauptStatistik must be valid"));
		}

		// HAENDLER IN HAENDLER GRUPPE
		BCcHaendlerInHaendlerGruppeEO haendlerInHaendlerGruppeEO = haendlerDAO.getHaendlerInHaendlerGruppeEO(
				aHaendlerEO.getIdHaendler(),
				aJahr);

		boolean dataToBeInserted = (haendlerInHaendlerGruppeEO == null);

		if (dataToBeInserted) {
			haendlerInHaendlerGruppeEO = new BCcHaendlerInHaendlerGruppeEO();
		}

		haendlerInHaendlerGruppeEO.setHaendler(aHaendlerEO);
		haendlerInHaendlerGruppeEO.setJahr(aJahr);
		haendlerInHaendlerGruppeEO.setHaendlerHauptLegal(haendlerNummerAlsHauptLegal);
		haendlerInHaendlerGruppeEO.setHaendlerHauptStatistik(haendlerNummerAlsHauptStatistik);
		haendlerInHaendlerGruppeEO.setHaendlerHauptPooling(haendlerNummerAlsHauptPooling);

		if (dataToBeInserted) {
			haendlerDAO.insertHaendlerInHaendlerGruppeEO(haendlerInHaendlerGruppeEO);
		}
		else {
			haendlerDAO.updateHaendlerInHaendlerGruppeEO(haendlerInHaendlerGruppeEO);
		}

		/* HPTASK Richard Lipka 4/23/2019 3:50 PM  handle situation when we will delete haendler. Haendler in haendler gruppe should be deleted too */
		return haendlerInHaendlerGruppeEO;
	}

	/////////////////////////////////////////////////////////////////////////////
	// Haendler Vertrag import routines
	/////////////////////////////////////////////////////////////////////////////

	@Transactional
	@Override
	public HashSet<BCiHaendlerVertragToImportTO> getHaendlerVertragToImport() {
		return haendlerVertragDAO.getAllHaendlerVertragToImport();
	}

	@Transactional
	@Override
	public HashSet<BCiHaendlerVertragToImportTO> getAllHaendlerVertrag() {
		return new HashSet<>(haendlerVertragDAO.getAllHaendlerVertrag());
	}

	@Transactional
	@Override
	public void importHaendlerVertragList(
			BCigdDatenverarbeitungProgressInfoOTO aProgressInfo, List<BCcKeyValuePair<BCiHaendlerVertragToImportTO, Boolean>> aChangeList) {
		for (BCcKeyValuePair<BCiHaendlerVertragToImportTO, Boolean> changeRequest : aChangeList) {
			if (Boolean.TRUE.equals(changeRequest.getValue())) {
				deleteHaendlerVertrag(aProgressInfo, changeRequest.getKey());
			}
			else {
				importOrUpdateHaendlerVertrag(aProgressInfo, changeRequest.getKey());
			}
		}
	}

	@Transactional
	@Override
	public void importOrUpdateHaendlerVertrag(
			BCigdDatenverarbeitungProgressInfoOTO aProgressInfo,
			BCiHaendlerVertragToImportTO aHaendlerVertragToImportTO) {
		BCcVExtImpHaendlerVertragEO haendlerVertragToImportEO = haendlerVertragDAO.getHaendlerVertragToImport(
				aHaendlerVertragToImportTO.getSapNummer(),
				aHaendlerVertragToImportTO.getVertragArtId());

		BCcHaendlerEO haendlerEO = haendlerDAO.findHaendlerBySapNummer(aHaendlerVertragToImportTO.getSapNummer());
		if (haendlerEO == null) {
			throw new BCException("Data for haendler associated with vertrag are missing");
		}
		BCcHaendlerVertragEO haendlerVertragEO = haendlerVertragDAO.getHaendlerVertragByHaendlerIdAndVertragArtId(
				haendlerEO.getIdHaendler(),
				aHaendlerVertragToImportTO.getVertragArtId());
		if (haendlerVertragToImportEO == null) {
			throw new BCException("Import data for haendler vertrag are missing");
		}
		try {
			if (haendlerVertragEO == null) { // insert needed
				haendlerVertragEO = new BCcHaendlerVertragEO();
				haendlerVertragEO.setIdHaendler(haendlerEO.getIdHaendler());
				BCcHaendlerVertragEO haendlerVertragToInsert = fillHaendlerVertragEO(haendlerVertragEO, haendlerVertragToImportEO);
				haendlerVertragDAO.insertHaendlerVertrag(haendlerVertragToInsert);
			}
			else {
				BCcHaendlerVertragEO haendlerVertragToUpdate = fillHaendlerVertragEO(haendlerVertragEO, haendlerVertragToImportEO);
				haendlerVertragDAO.updateHaendlerVertrag(haendlerVertragToUpdate);
			}
			haendlerVertragDAO.flush();
		}
		catch (Exception e) {
			String vertragIdAsString = haendlerVertragToImportEO.getExtImpHaendlerVertragPK().getSapNummer() + ":"
					+ haendlerVertragToImportEO.getExtImpHaendlerVertragPK().getVertragArtId();
			this.addDatenverarbeitungMeldungAndActualizeCounters(
					aProgressInfo,
					BCnDatenverarbeitungMeldungTyp.ERROR,
					buildMeldung(vertragIdAsString, "%s", "Could not import Haendler Vertrag:"));
		}
	}

	@Transactional
	@Override
	public void deleteHaendlerVertrag(
			BCigdDatenverarbeitungProgressInfoOTO aProgressInfo,
			BCiHaendlerVertragToImportTO aHaendlerVertragToImportTO) {

		BCcHaendlerEO haendlerEO = haendlerDAO.findHaendlerBySapNummer(aHaendlerVertragToImportTO.getSapNummer());
		if (haendlerEO == null) {
			throw new BCException("Data for haendler associated with vertrag are missing");
		}
		haendlerVertragDAO.deleteHaendlerVertrag(haendlerEO.getIdHaendler(), aHaendlerVertragToImportTO.getVertragArtId());
	}

	/**
	 * Fill {@link BCcHaendlerVertragEO} from {@link BCcVExtImpHaendlerVertragEO}
	 *
	 * @param aHaendlerVertragEO object to fill
	 * @param aHaendlerVertragToImportEO object to read
	 * @return return filled {@link BCcHaendlerVertragEO}
	 */
	private BCcHaendlerVertragEO fillHaendlerVertragEO(
			BCcHaendlerVertragEO aHaendlerVertragEO,
			BCcVExtImpHaendlerVertragEO aHaendlerVertragToImportEO) {
		aHaendlerVertragEO.setVertragArtId(aHaendlerVertragToImportEO.getExtImpHaendlerVertragPK().getVertragArtId());
		aHaendlerVertragEO.setVertragArtBezeichnung(aHaendlerVertragToImportEO.getVertragArtBezeichnung());
		aHaendlerVertragEO.setAktiv(aHaendlerVertragToImportEO.getAktiv());
		aHaendlerVertragEO.setDatumBeginn(aHaendlerVertragToImportEO.getDatumBeginn());
		aHaendlerVertragEO.setDatumEnde(aHaendlerVertragToImportEO.getDatumEnde());
		aHaendlerVertragEO.setBemerkung(aHaendlerVertragToImportEO.getBemerkung());
		return aHaendlerVertragEO;
	}

}
