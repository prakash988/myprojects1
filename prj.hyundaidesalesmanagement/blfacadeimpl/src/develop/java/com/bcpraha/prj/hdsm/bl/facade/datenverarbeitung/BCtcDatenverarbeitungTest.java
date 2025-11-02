package com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung;

import static java.lang.Math.min;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.util.common.BCcKeyValuePair;
import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCcgdDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerVertragToImportTO;
import com.bcpraha.prj.hdsm.dal.dao.bestellung.BCiBestellungDAO;
import com.bcpraha.prj.hdsm.dal.dao.haendler.BCiHaendlerDAO;
import com.bcpraha.prj.hdsm.dal.dao.haendler.BCiHaendlerJvzDAO;
import com.bcpraha.prj.hdsm.dal.dao.haendler.BCiHaendlerVertragDAO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerVertragEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcVExtImpHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcVExtImpHaendlerVertragEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerJvzEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerMvzEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcVExtImpHaendlerMvzEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.BCcBestellungEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.BCcVExtImpBestellungEO;

/**
 * <p>
 * Title: {@link BCtcDatenverarbeitungTest}
 * </p>
 * <p>
 * Description: Datenverarbeitung test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka, Stefan Felber
 * @date 4/11/2019 1:39 PM
 */
@Test (enabled = false)
public class BCtcDatenverarbeitungTest extends BCcAbstractCommonTransactionalFacadeTest {

	public static final String SAP_NUMMER_PREFIX = "0DEAD";
	public static final String BESTELLUNG_NUMMER_PREFIX = "0DEAD";
	@Autowired
	private BCiSourceDataImporterTransactionalService sourceDataImporterTransactionalService;

	@Autowired
	private BCiBestellungDAO bestellungDAO;

	@Autowired
	private BCiHaendlerDAO haendlerDAO;

	@Autowired
	private BCiHaendlerVertragDAO haendlerVertragDAO;

	@Autowired
	private BCiHaendlerJvzDAO haendlerJvzDAO;

	private BCiDatenverarbeitungTestParameter datenverarbeitungTestParameter;

	/**
	 * Constructs {@link BCiDatenverarbeitungTestParameter}
	 *
	 * @param aDatenverarbeitungTestParameter Test parameter
	 */

	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsDatenverarbeitungTestParameterProvider.class)
	public BCtcDatenverarbeitungTest(BCiDatenverarbeitungTestParameter aDatenverarbeitungTestParameter) {
		super();
		datenverarbeitungTestParameter = aDatenverarbeitungTestParameter;
	}

	/**
	 * Tests both inserts and updates
	 */
	/* HPTASK ladislav.nagy 05.10.2020 23:24  The test takes an extremely long time in the unit test DB now. Optimize the DB state. */
	public void importBestellungTest() {
		BCigdDatenverarbeitungProgressInfoOTO progressInfoOTO = new BCcgdDatenverarbeitungProgressInfoOTO();
		List<String> bestellungNummersToUpdate = datenverarbeitungTestParameter.getBestellungNummerList();
		Integer counter = 0;

		for (String bestellungNummerToUpdate : bestellungNummersToUpdate) { // kinda ugly but it works...
			BCcBestellungEO bestellungEO = this.bestellungDAO.getBestellung(bestellungNummerToUpdate);
			// soft delete by changing bestellung nummer
			if (bestellungEO != null) {
				bestellungEO.setBestellungNummer(BESTELLUNG_NUMMER_PREFIX + counter.toString());
				counter++;
				this.bestellungDAO.updateBestellung(bestellungEO);
				bestellungEO = this.bestellungDAO.getBestellung(bestellungNummerToUpdate);
			}
			Assert.assertNull(bestellungEO);
			// insertion part of the test
			BCcVExtImpBestellungEO bestellungToImportEO = this.bestellungDAO.getBestellungToImport(bestellungNummerToUpdate);
			sourceDataImporterTransactionalService.importBestellung(progressInfoOTO, bestellungNummerToUpdate);
			bestellungEO = this.bestellungDAO.getBestellung(bestellungNummerToUpdate);
			checkBestellungEOFromDBAgainstGivenImportEO(bestellungEO, bestellungToImportEO, bestellungNummerToUpdate);
			// modify and update bestellung
			Date now = Calendar.getInstance().getTime();
			bestellungEO.setBestellungDatum(now);
			bestellungEO.setFscCode(BESTELLUNG_NUMMER_PREFIX + bestellungEO.getFscCode().substring(5));
			bestellungEO.setModellName(bestellungEO.getModellName().substring(0, min(44, bestellungEO.getModellName().length())) + "Test");
			bestellungEO.setModellBezeichnung(
					bestellungEO.getModellBezeichnung().substring(0, min(194, bestellungEO.getModellBezeichnung().length())) + "Test");
			bestellungEO.setProduktionDatum(now);
			if (bestellungEO.getFgn() == null) {
				bestellungEO.setFgn("");
			}
			bestellungEO.setFgn(bestellungEO.getFgn().substring(0, min(10, bestellungEO.getFgn().length())) + "Test");
			bestellungEO.setFakturaDatum(now);
			bestellungEO.setBestellungStornoDatum(now);
			bestellungEO.setFakturaStornoDatum(now);
			bestellungEO.setKfzRuecknahmeDatum(now);
			bestellungEO.setZulassungVerkaufsTypCode("TT");
			bestellungEO.setZulassungDatum(now);
			bestellungEO.setZulassungErfassungDatum(now);
			bestellungEO.setEndkundeZulassungDatum(now);
			bestellungEO.setEndkundeZulassungErfassungDatum(now);
			bestellungEO.setEndkundeZulassungVerkaufstypCode("TT");
			bestellungEO.setStorniert(!bestellungEO.isStorniert());
			bestellungEO.setDwhDateChg(now);
			bestellungEO.setDwhMaxFahrzeugHistorieDatum(now);
			bestellungDAO.updateBestellung(bestellungEO);
			// sanity check before facade update to make sure data in DB differs
			BCcBestellungEO returnedBestellung = bestellungDAO.getBestellung(bestellungNummerToUpdate);
			Assert.assertEquals(returnedBestellung.getBestellungDatum(), bestellungEO.getBestellungDatum());
			Assert.assertEquals(returnedBestellung.getFscCode(), bestellungEO.getFscCode());
			Assert.assertEquals(returnedBestellung.getModellName(), bestellungEO.getModellName());
			Assert.assertEquals(returnedBestellung.getModellBezeichnung(), bestellungEO.getModellBezeichnung());
			Assert.assertEquals(returnedBestellung.getProduktionDatum(), bestellungEO.getProduktionDatum());
			Assert.assertEquals(returnedBestellung.getFgn(), bestellungEO.getFgn());
			Assert.assertEquals(returnedBestellung.getFakturaDatum(), bestellungEO.getFakturaDatum());
			Assert.assertEquals(returnedBestellung.getBestellungStornoDatum(), bestellungEO.getBestellungStornoDatum());
			Assert.assertEquals(returnedBestellung.getFakturaStornoDatum(), bestellungEO.getFakturaStornoDatum());
			Assert.assertEquals(returnedBestellung.getKfzRuecknahmeDatum(), bestellungEO.getKfzRuecknahmeDatum());
			Assert.assertEquals(returnedBestellung.getZulassungVerkaufsTypCode(), bestellungEO.getZulassungVerkaufsTypCode());
			Assert.assertEquals(returnedBestellung.getZulassungDatum(), bestellungEO.getZulassungDatum());
			Assert.assertEquals(returnedBestellung.getZulassungErfassungDatum(), bestellungEO.getZulassungErfassungDatum());
			Assert.assertEquals(returnedBestellung.getEndkundeZulassungVerkaufstypCode(), bestellungEO.getEndkundeZulassungVerkaufstypCode());
			Assert.assertEquals(returnedBestellung.getEndkundeZulassungDatum(), bestellungEO.getEndkundeZulassungDatum());
			Assert.assertEquals(returnedBestellung.getEndkundeZulassungErfassungDatum(), bestellungEO.getEndkundeZulassungErfassungDatum());
			Assert.assertEquals(returnedBestellung.isStorniert(), bestellungEO.isStorniert());
			Assert.assertEquals(returnedBestellung.getDwhDateChg(), bestellungEO.getDwhDateChg());
			Assert.assertEquals(returnedBestellung.getDwhMaxFahrzeugHistorieDatum(), bestellungEO.getDwhMaxFahrzeugHistorieDatum());

			Assert.assertEquals(returnedBestellung.getPlannedRegDateVin(), bestellungEO.getPlannedRegDateVin());
			Assert.assertEquals(returnedBestellung.getPlannedRegTypeVin(), bestellungEO.getPlannedRegTypeVin());
			Assert.assertEquals(returnedBestellung.getPlannedRegAsapFlagVin(), bestellungEO.getPlannedRegAsapFlagVin());
			Assert.assertEquals(returnedBestellung.getPlannedRegDateOrder(), bestellungEO.getPlannedRegDateOrder());
			Assert.assertEquals(returnedBestellung.getPlannedRegTypeOrder(), bestellungEO.getPlannedRegTypeOrder());
			Assert.assertEquals(returnedBestellung.getPlannedRegAsapFlagOrder(), bestellungEO.getPlannedRegAsapFlagOrder());
			Assert.assertEquals(returnedBestellung.getRequestedDeliveryDate(), bestellungEO.getRequestedDeliveryDate());
			Assert.assertEquals(returnedBestellung.getVehicleLocationDescription(), bestellungEO.getVehicleLocationDescription());
			Assert.assertEquals(returnedBestellung.getPrimaryStatus(), bestellungEO.getPrimaryStatus());
			Assert.assertEquals(returnedBestellung.getPrimaryStatusDescription(), bestellungEO.getPrimaryStatusDescription());
			Assert.assertEquals(returnedBestellung.getSecondaryStatus(), bestellungEO.getSecondaryStatus());
			Assert.assertEquals(returnedBestellung.getSecondaryStatusDescription(), bestellungEO.getSecondaryStatusDescription());
			Assert.assertEquals(returnedBestellung.getEtaDate(), bestellungEO.getEtaDate());
			Assert.assertEquals(returnedBestellung.getProductionStatus(), bestellungEO.getProductionStatus());
			Assert.assertEquals(returnedBestellung.getExtColorCode(), bestellungEO.getExtColorCode());
			Assert.assertEquals(returnedBestellung.getIntColorCode(), bestellungEO.getIntColorCode());


			// update
			bestellungToImportEO = this.bestellungDAO.getBestellungToImport(bestellungNummerToUpdate);
			sourceDataImporterTransactionalService.importBestellung(progressInfoOTO, bestellungNummerToUpdate);
			bestellungEO = this.bestellungDAO.getBestellung(bestellungNummerToUpdate);
			checkBestellungEOFromDBAgainstGivenImportEO(bestellungEO, bestellungToImportEO, bestellungNummerToUpdate);
		}
	}

	/**
	 * Test haendler vertrag list import
	 */
	@Test
	public void importHaendlerVertragListTest() {
		BCigdDatenverarbeitungProgressInfoOTO progressOTO = new BCcgdDatenverarbeitungProgressInfoOTO();
		boolean deleteChecked = false;
		HashSet<BCiHaendlerVertragToImportTO> vertrageToImportSetUnfiltered = sourceDataImporterTransactionalService.getHaendlerVertragToImport();
		HashSet<BCiHaendlerVertragToImportTO> vertrageToImportSet = new HashSet<>();
		for (BCiHaendlerVertragToImportTO vertragToImportTO : vertrageToImportSetUnfiltered) {
			if (vertragToImportTO.getSapNummer().equals(datenverarbeitungTestParameter.getHaendlerSapNummer())) {
				vertrageToImportSet.add(vertragToImportTO);
			}
		}
		HashSet<BCiHaendlerVertragToImportTO> vertrageFromDBSetUnfiltered = sourceDataImporterTransactionalService.getAllHaendlerVertrag();
		HashSet<BCiHaendlerVertragToImportTO> vertragTOFromDBSet = new HashSet<>();
		for (BCiHaendlerVertragToImportTO vertragToImportTO : vertrageFromDBSetUnfiltered) {
			if (vertragToImportTO.getSapNummer().equals(datenverarbeitungTestParameter.getHaendlerSapNummer())) {
				vertragTOFromDBSet.add(vertragToImportTO);
			}
		}

		// initial delete all, if necessary
		if (!vertrageFromDBSetUnfiltered.isEmpty()) {
			List<BCcKeyValuePair<BCiHaendlerVertragToImportTO, Boolean>> allDeleteList = new ArrayList<>();
			for (BCiHaendlerVertragToImportTO hvtito : vertrageFromDBSetUnfiltered) {
				allDeleteList.add(new BCcKeyValuePair<>(hvtito, true));
			}
			sourceDataImporterTransactionalService.importHaendlerVertragList(progressOTO, allDeleteList);
			HashSet<BCiHaendlerVertragToImportTO> currentVertrageUnfiltered = sourceDataImporterTransactionalService.getAllHaendlerVertrag();
			Assert.assertTrue(currentVertrageUnfiltered.isEmpty()); // delete checked if any elements were present
			deleteChecked = true;
		}

		// insert test
		List<BCcKeyValuePair<BCiHaendlerVertragToImportTO, Boolean>> insertList = new ArrayList<>();
		for (BCiHaendlerVertragToImportTO vertragToImportTO : vertrageToImportSet) {
			insertList.add(new BCcKeyValuePair<>(vertragToImportTO, false));
		}
		sourceDataImporterTransactionalService.importHaendlerVertragList(progressOTO, insertList);
		vertragTOFromDBSet = sourceDataImporterTransactionalService.getAllHaendlerVertrag();
		Assert.assertTrue(vertragTOFromDBSet.containsAll(vertrageToImportSet));
		checkImportedHaendlerVertraege(vertrageToImportSet);

		// update check - update via DAO to set up the right conditions first
		List<BCcHaendlerVertragEO> vertragEOsFromDB = new ArrayList<>();
		for (BCiHaendlerVertragToImportTO vertragToImportTO : vertrageToImportSet) {
			BCcHaendlerEO haendlerEO = haendlerDAO.findHaendlerBySapNummer(vertragToImportTO.getSapNummer());
			vertragEOsFromDB.add(haendlerVertragDAO.getHaendlerVertragByHaendlerIdAndVertragArtId(
					haendlerEO.getIdHaendler(),
					vertragToImportTO.getVertragArtId()));
		}
		Calendar calendar = Calendar.getInstance();
		for (BCcHaendlerVertragEO vertragEO : vertragEOsFromDB) {
			if (vertragEO.getVertragArtBezeichnung() == null) {
				vertragEO.setVertragArtBezeichnung("");
			}
			vertragEO.setVertragArtBezeichnung(
					vertragEO.getVertragArtBezeichnung().substring(0, min(94, vertragEO.getVertragArtBezeichnung().length())) + "Test");
			if (vertragEO.getAktiv() != null) {
				vertragEO.setAktiv(!vertragEO.getAktiv());
			}
			else {
				vertragEO.setAktiv(false);
			}
			Date now = calendar.getTime();
			Date fiveYearsFromNow = calendar.getTime();
			fiveYearsFromNow.setTime(now.getTime() + (long) 5 * 365 * 24 * 3600 * 1000);
			vertragEO.setDatumBeginn(now);
			vertragEO.setDatumEnde(fiveYearsFromNow);
			if (vertragEO.getBemerkung() == null) {
				vertragEO.setBemerkung("");
			}
			vertragEO.setBemerkung(vertragEO.getBemerkung().substring(0, min(994, vertragEO.getBemerkung().length())) + "Test");
			haendlerVertragDAO.updateHaendlerVertrag(vertragEO);
			BCcHaendlerVertragEO updatedVertragEO = haendlerVertragDAO.getHaendlerVertragByHaendlerIdAndVertragArtId(
					vertragEO.getIdHaendler(),
					vertragEO.getVertragArtId());
			Assert.assertNotNull(updatedVertragEO);
			// make sure conditions are right
			Assert.assertEquals(updatedVertragEO.getVertragArtId(), vertragEO.getVertragArtId());
			Assert.assertEquals(updatedVertragEO.getVertragArtBezeichnung(), vertragEO.getVertragArtBezeichnung());
			Assert.assertEquals(updatedVertragEO.getAktiv(), vertragEO.getAktiv());
			Assert.assertEquals(updatedVertragEO.getDatumBeginn(), vertragEO.getDatumBeginn());
			Assert.assertEquals(updatedVertragEO.getDatumEnde(), vertragEO.getDatumEnde());
			Assert.assertEquals(updatedVertragEO.getBemerkung(), vertragEO.getBemerkung());
		}

		// now import
		sourceDataImporterTransactionalService.importHaendlerVertragList(progressOTO, insertList);
		vertragTOFromDBSet = sourceDataImporterTransactionalService.getAllHaendlerVertrag();
		Assert.assertTrue(vertragTOFromDBSet.containsAll(vertrageToImportSet));
		checkImportedHaendlerVertraege(vertrageToImportSet);

		// delete check if not done first
		if (!deleteChecked) {
			vertrageFromDBSetUnfiltered = sourceDataImporterTransactionalService.getAllHaendlerVertrag();
			List<BCcKeyValuePair<BCiHaendlerVertragToImportTO, Boolean>> deleteList = new ArrayList<>();
			for (BCiHaendlerVertragToImportTO hvtito : vertrageFromDBSetUnfiltered) {
				deleteList.add(new BCcKeyValuePair<>(hvtito, true));
			}
			sourceDataImporterTransactionalService.importHaendlerVertragList(progressOTO, deleteList);
			vertrageFromDBSetUnfiltered = sourceDataImporterTransactionalService.getAllHaendlerVertrag();
			Assert.assertTrue(vertrageFromDBSetUnfiltered.isEmpty());
		}
	}

	/**
	 * Test import of haendler
	 */

	@Test
	public void testImportHaendler(){
		BCigdDatenverarbeitungProgressInfoOTO progressInfoOTO = new BCcgdDatenverarbeitungProgressInfoOTO();
		var haendlerList  = haendlerDAO.getHaendlerList().stream().takeWhile(h-> h.getDwhDateChg() == null).collect(Collectors.toList());

		List<BCcVExtImpHaendlerEO> importList = new ArrayList<>();
		for (var haendler : haendlerList) {
			importList.add(haendlerDAO.getHaendlerToImport(Integer.parseInt(haendler.getNummer())));
		}
		initializeHaendlerTest(importList);
		checkHaendlerList(progressInfoOTO, importList, true);
	}

	@Test
	public void importHaendlerTest() {
		BCigdDatenverarbeitungProgressInfoOTO progressInfoOTO = new BCcgdDatenverarbeitungProgressInfoOTO();
		List<BCcVExtImpHaendlerEO> importList = new ArrayList<>();
		for (Integer haendlerNummer : datenverarbeitungTestParameter.getHaendlerNummerList()) {
			importList.add(haendlerDAO.getHaendlerToImport(haendlerNummer));
		}
		initializeHaendlerTest(importList);
		checkHaendlerList(progressInfoOTO, importList, true); // inserts
		updateHaendlerListBetweenTests(importList); // updates in memory
		checkHaendlerList(progressInfoOTO, importList, false); // updates // in DB
		importList.clear(); // because the update method above changed the list
		for (Integer haendlerNummer : datenverarbeitungTestParameter.getHaendlerNummerList()) {
			importList.add(haendlerDAO.getHaendlerToImport(haendlerNummer));
		}
		checkHaendlerList(progressInfoOTO, importList, true);

	}


	/**
	 * Haendler mvz import test
	 */
	@Test
	public void importHaendlerMvzTest() {
		// no delete operation is defined on MVZ, so we just move MVZs we want to disregard for the purposes of this test
		BCigdDatenverarbeitungProgressInfoOTO progressInfoOTO = new BCcgdDatenverarbeitungProgressInfoOTO();
		List<BCcVExtImpHaendlerMvzEO> haendlerMvzKeyListToImport = sourceDataImporterTransactionalService.getHaendlerMvzKeyListToImport();
		Map<String, List<BCcVExtImpHaendlerMvzEO>> haendlerMvzMapByHaendler = new HashMap<>();
		for (BCcVExtImpHaendlerMvzEO mvzEO : haendlerMvzKeyListToImport) {
			List<BCcVExtImpHaendlerMvzEO> mvzListOfHaendler = haendlerMvzMapByHaendler.get(mvzEO.getExtImpHaendlerMvzPK().getHaendlerNummer());
			if (mvzListOfHaendler == null) {
				mvzListOfHaendler = new ArrayList<>();
			}
			mvzListOfHaendler.add(mvzEO);
			haendlerMvzMapByHaendler.put(mvzEO.getExtImpHaendlerMvzPK().getHaendlerNummer(), mvzListOfHaendler);
		}
		Integer currentYearPlusFive = Calendar.getInstance().get(Calendar.YEAR) + 5;
		for (Map.Entry<String, List<BCcVExtImpHaendlerMvzEO>> entry : haendlerMvzMapByHaendler.entrySet()) {
			// soft delete these entries in DB by moving them to current year + 5
			for (BCcVExtImpHaendlerMvzEO mvzEO : entry.getValue()) {
				BCcHaendlerEO haendlerEO = haendlerDAO.findHaendlerByNummer(mvzEO.getExtImpHaendlerMvzPK().getHaendlerNummer());
				BCcHaendlerMvzEO dbMvzEo = haendlerJvzDAO.getHaendlerMvz(haendlerEO.getIdHaendler(),
						mvzEO.getExtImpHaendlerMvzPK().getJahr(), mvzEO.getExtImpHaendlerMvzPK().getMonat());
				if (dbMvzEo != null) {
					dbMvzEo.setJahr(currentYearPlusFive);
					haendlerJvzDAO.updateHaendlerMvz(dbMvzEo);
					Assert.assertNull(haendlerJvzDAO.getHaendlerMvz(haendlerEO.getIdHaendler(),
							mvzEO.getExtImpHaendlerMvzPK().getJahr(), mvzEO.getExtImpHaendlerMvzPK().getMonat()));
				}
			}
		}
		importAndCheckMVZsInMapByHaendler(progressInfoOTO, haendlerMvzMapByHaendler);
		Map<BCcKeyValuePair<String, Integer>, Integer> jvzMapByHaendlerAndYear = makeJvzMapfromDBAndImpMvzEOByHaendlerMap(
				haendlerMvzMapByHaendler);
		Map<BCcKeyValuePair<String, Integer>, Integer> compositeJvzMap = makeCompositeJvzMapFromImpMvzEOByHaendlerMap(haendlerMvzMapByHaendler);
		Assert.assertEquals(compositeJvzMap.entrySet().size(), jvzMapByHaendlerAndYear.entrySet().size());
		// making sure MVZ sums and JVZs for a given year and haendler match as
		// MVZ updates are supposed to update JVZ too as per SourceDataImporterTransactionalService.importHaendlerMvz()
		for (Map.Entry<BCcKeyValuePair<String, Integer>, Integer> entry : jvzMapByHaendlerAndYear.entrySet()) {
			Integer compositeJvz = compositeJvzMap.get(entry.getKey());
			Assert.assertNotNull(compositeJvz);
			Assert.assertEquals(compositeJvz, entry.getValue()); // if this fails, JVZ update while importing MVZ went wrong
		}
		// change import entries up to check updates
		for (Map.Entry<String, List<BCcVExtImpHaendlerMvzEO>> entry : haendlerMvzMapByHaendler.entrySet()) {
			BCcHaendlerEO haendlerEO = haendlerDAO.findHaendlerByNummer(entry.getKey());
			Assert.assertNotNull(haendlerEO);
			for (BCcVExtImpHaendlerMvzEO mvzEO : entry.getValue()) {
				//mvzEO.setMvz(mvzEO.getMvz() + 10); // TOD Osfelber: create new mvzEO whit new values
			}
			sourceDataImporterTransactionalService.importHaendlerMvz(progressInfoOTO, entry.getKey(), entry.getValue());
			for (BCcVExtImpHaendlerMvzEO mvzEO : entry.getValue()) {
				BCcHaendlerMvzEO haendlerMvzEO = haendlerJvzDAO.getHaendlerMvz(haendlerEO.getIdHaendler(), mvzEO.getExtImpHaendlerMvzPK().getJahr(),
						mvzEO.getExtImpHaendlerMvzPK().getMonat());
				Assert.assertNotNull(haendlerMvzEO);
				Assert.assertEquals(haendlerMvzEO.getMvz(), mvzEO.getMvz());
			}
		}
		// recheck MVZ sums vs JVZ
		jvzMapByHaendlerAndYear = makeJvzMapfromDBAndImpMvzEOByHaendlerMap(
				haendlerMvzMapByHaendler);
		compositeJvzMap = makeCompositeJvzMapFromImpMvzEOByHaendlerMap(haendlerMvzMapByHaendler);
		Assert.assertEquals(compositeJvzMap.entrySet().size(), jvzMapByHaendlerAndYear.entrySet().size());
		for (Map.Entry<BCcKeyValuePair<String, Integer>, Integer> entry : jvzMapByHaendlerAndYear.entrySet()) {
			Integer compositeJvz = compositeJvzMap.get(entry.getKey());
			Assert.assertNotNull(compositeJvz);
			Assert.assertEquals(compositeJvz, entry.getValue()); // if this fails, JVZ update while importing MVZ went wrong
		}
	}

	/**
	 * Haendler jvz import test - DAO only as there is no service method to test
	 */
	@Test
	public void importHaendlerJvzTest() {
		BCcHaendlerJvzEO testJvzEO = new BCcHaendlerJvzEO();
		BCcHaendlerEO haendler = haendlerDAO.findHaendlerByNummer(String.valueOf(datenverarbeitungTestParameter.getHaendlerNummerList().get(0)));
		testJvzEO.setIdHaendler(haendler.getIdHaendler());
		testJvzEO.setJvz(650);
		testJvzEO.setJahr(Calendar.getInstance().get(Calendar.YEAR) + 5);

		BCcHaendlerJvzEO returnedJVZEO = haendlerJvzDAO.insertHaendlerJvz(testJvzEO);
		Assert.assertNotNull(returnedJVZEO);
		Assert.assertEquals(returnedJVZEO.getJvz(), testJvzEO.getJvz());
		Assert.assertEquals(returnedJVZEO.getJahr(), testJvzEO.getJahr());
		// update
		returnedJVZEO.setJvz(440);
		returnedJVZEO.setJahr(returnedJVZEO.getJahr() + 1);
		haendlerJvzDAO.updateHaendlerJvz(returnedJVZEO);
		BCcHaendlerJvzEO finalJVZEO = haendlerJvzDAO.getJvz(haendler.getIdHaendler(), testJvzEO.getJahr());
		Assert.assertNotNull(finalJVZEO);
		Assert.assertEquals(finalJVZEO.getJvz(), returnedJVZEO.getJvz());
		Assert.assertEquals(finalJVZEO.getJahr(), returnedJVZEO.getJahr());
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return datenverarbeitungTestParameter;
	}

	private void checkHaendlerList(
			BCigdDatenverarbeitungProgressInfoOTO aProgressInfoOTO,
			List<BCcVExtImpHaendlerEO> aHaendlerList,
			boolean aDoFromImportTable) {
		// done to avoid code duplication
		for (BCcVExtImpHaendlerEO impHaendlerEO : aHaendlerList) {
			if (aDoFromImportTable) {
				sourceDataImporterTransactionalService.importHaendler(aProgressInfoOTO, String.valueOf(impHaendlerEO.getNummer()),
						datenverarbeitungTestParameter.getJahr());
			}
			else {
				BCcHaendlerEO internalImportEO = haendlerDAO.findHaendlerByNummer(String.valueOf(impHaendlerEO.getNummer()));
				internalImportEO.setNummer(String.valueOf(impHaendlerEO.getNummer()));
				internalImportEO.setName1(impHaendlerEO.getName1());
				internalImportEO.setName2(impHaendlerEO.getName2());
				internalImportEO.setName3(impHaendlerEO.getName3());
				internalImportEO.getHaendlerArt().setCode(impHaendlerEO.getHaendlerArtCode());
				internalImportEO.getHaendlerArt().setBezeichnung(impHaendlerEO.getHaendlerArtBezeichnung());
				internalImportEO.setOrt(impHaendlerEO.getOrt());
				internalImportEO.setSapNummer(impHaendlerEO.getSapNummer());
				internalImportEO.setAktiv(impHaendlerEO.getIstAktiv());
				internalImportEO.setSalesEroeffnungDatum(impHaendlerEO.getSalesEroeffnungDatum());
				internalImportEO.setSalesKuendigungDatum(impHaendlerEO.getSalesKuendigungDatum());
				haendlerDAO.updateHaendler(internalImportEO);
			}
			BCcHaendlerEO importedEO = haendlerDAO.findHaendlerByNummer(String.valueOf(impHaendlerEO.getNummer()));
			Assert.assertNotNull(importedEO); // import failure
			Assert.assertEquals(importedEO.getNummer(), String.valueOf(impHaendlerEO.getNummer()));
			Assert.assertEquals(importedEO.getHaendlerArt().getCode(), impHaendlerEO.getHaendlerArtCode());
			Assert.assertEquals(importedEO.getHaendlerArt().getBezeichnung(), impHaendlerEO.getHaendlerArtBezeichnung());
			Assert.assertEquals(importedEO.getName1(), impHaendlerEO.getName1());
			Assert.assertEquals(importedEO.getName2(), impHaendlerEO.getName2());
			Assert.assertEquals(importedEO.getName3(), impHaendlerEO.getName3());
			Assert.assertEquals(importedEO.getOrt(), impHaendlerEO.getOrt());
			Assert.assertEquals(importedEO.getSapNummer(), impHaendlerEO.getSapNummer());
			Assert.assertEquals(importedEO.isAktiv(), impHaendlerEO.getIstAktiv());
			Assert.assertEquals(importedEO.getSalesEroeffnungDatum(), impHaendlerEO.getSalesEroeffnungDatum());
			Assert.assertEquals(importedEO.getSalesKuendigungDatum(), impHaendlerEO.getSalesKuendigungDatum());
		}
	}

	private void initializeHaendlerTest(List<BCcVExtImpHaendlerEO> aImportList) {
		int haendlerNummer = 0;
		for (BCcVExtImpHaendlerEO impHaendlerEO : aImportList) {
			// update to soft-delete existing entries to enable insertions
			BCcHaendlerEO haendlerByNummer = haendlerDAO.findHaendlerByNummer(String.valueOf(impHaendlerEO.getNummer()));
			Assert.assertNotNull(haendlerByNummer);
			haendlerByNummer.setNummer(String.valueOf(haendlerNummer));
			haendlerDAO.updateHaendler(haendlerByNummer);
			haendlerNummer++;
			haendlerByNummer = haendlerDAO.findHaendlerByNummer(String.valueOf(impHaendlerEO.getNummer()));
			Assert.assertNull(haendlerByNummer);
		}
	}

	private void updateHaendlerListBetweenTests(List<BCcVExtImpHaendlerEO> aImportList) {
		for (BCcVExtImpHaendlerEO impHaendlerEO : aImportList) {
			impHaendlerEO.setSapNummer(SAP_NUMMER_PREFIX + impHaendlerEO.getSapNummer().substring(5));
			impHaendlerEO.setDistrictCode("TT");
			impHaendlerEO.setOrt(impHaendlerEO.getOrt().substring(0, min(34, impHaendlerEO.getOrt().length())) + "Test");
			impHaendlerEO.setName1(impHaendlerEO.getName1().substring(0, min(29, impHaendlerEO.getName1().length())) + "Test");
			impHaendlerEO.setName2(impHaendlerEO.getName2().substring(0, min(29, impHaendlerEO.getName2().length())) + "Test");
			impHaendlerEO.setName3(impHaendlerEO.getName3().substring(0, min(29, impHaendlerEO.getName3().length())) + "Test");
			Date now = new Date(Calendar.getInstance().getTimeInMillis());
			impHaendlerEO.setSalesEroeffnungDatum(now);
			impHaendlerEO.setSalesKuendigungDatum(now);
			impHaendlerEO.setIstAktiv(!impHaendlerEO.getIstAktiv());
		}
	}

	private void importAndCheckMVZsInMapByHaendler(
			BCigdDatenverarbeitungProgressInfoOTO aProgressInfoOTO,
			Map<String, List<BCcVExtImpHaendlerMvzEO>> aHaendlerMvzMapByHaendler) {
		for (String haendlerNummer : aHaendlerMvzMapByHaendler.keySet()) {
			BCcHaendlerEO haendler = haendlerDAO.findHaendlerByNummer(haendlerNummer);
			Assert.assertNotNull(haendler); // otherwise we have a problem, better check that early
			List<BCcVExtImpHaendlerMvzEO> impHaendlerMvzEOS = aHaendlerMvzMapByHaendler.get(haendlerNummer);
			Map<BCcKeyValuePair<Integer, Integer>, BCcVExtImpHaendlerMvzEO> singleHaendlerMvzMapByMonth = new HashMap<>();
			for (BCcVExtImpHaendlerMvzEO impHaendlerMvzEO : impHaendlerMvzEOS) {
				BCcKeyValuePair<Integer, Integer> yearMonthPair = new BCcKeyValuePair<>(
						impHaendlerMvzEO.getExtImpHaendlerMvzPK().getJahr(),
						impHaendlerMvzEO.getExtImpHaendlerMvzPK().getMonat());
				singleHaendlerMvzMapByMonth.put(yearMonthPair, impHaendlerMvzEO);
			}
			sourceDataImporterTransactionalService.importHaendlerMvz(aProgressInfoOTO, haendlerNummer, impHaendlerMvzEOS);
			for (BCcKeyValuePair<Integer, Integer> yearMonthPair : singleHaendlerMvzMapByMonth.keySet()) {
				BCcHaendlerMvzEO haendlerMvz = haendlerJvzDAO.getHaendlerMvz(
						haendler.getIdHaendler(),
						yearMonthPair.getKey(),
						yearMonthPair.getValue());
				Assert.assertNotNull(haendlerMvz); // insert failing will make this fail
				BCcVExtImpHaendlerMvzEO importMvzEO = singleHaendlerMvzMapByMonth.get(yearMonthPair);
				Assert.assertEquals(haendlerMvz.getMvz(), importMvzEO.getMvz()); // make sure the right value was inserted
			}
		}
	}

	private Map<BCcKeyValuePair<String, Integer>, Integer> makeJvzMapfromDBAndImpMvzEOByHaendlerMap(Map<String, List<BCcVExtImpHaendlerMvzEO>> aHaendlerMvzMapByHaendler) {
		Map<BCcKeyValuePair<String, Integer>, Integer> jvzMapByHaendlerAndYear = new HashMap<>();
		for (Map.Entry<String, List<BCcVExtImpHaendlerMvzEO>> entry : aHaendlerMvzMapByHaendler.entrySet()) {
			for (BCcVExtImpHaendlerMvzEO mvzEO : entry.getValue()) {
				BCcKeyValuePair<String, Integer> haendlerYearPair = new BCcKeyValuePair<>(
						entry.getKey(),
						mvzEO.getExtImpHaendlerMvzPK().getJahr());
				Integer jvz = jvzMapByHaendlerAndYear.get(haendlerYearPair);
				if (jvz == null) {
					BCcHaendlerEO haendlerEO = haendlerDAO.findHaendlerByNummer(mvzEO.getExtImpHaendlerMvzPK().getHaendlerNummer());
					BCcHaendlerJvzEO jvz1 = haendlerJvzDAO.getJvz(haendlerEO.getIdHaendler(), mvzEO.getExtImpHaendlerMvzPK().getJahr());
					Assert.assertNotNull(jvz1);
					jvzMapByHaendlerAndYear.put(haendlerYearPair, jvz1.getJvz());
				}
			}
		}
		return jvzMapByHaendlerAndYear;
	}

	private Map<BCcKeyValuePair<String, Integer>, Integer> makeCompositeJvzMapFromImpMvzEOByHaendlerMap(Map<String, List<BCcVExtImpHaendlerMvzEO>> aHaendlerMvzMapByHaendler) {
		Map<BCcKeyValuePair<String, Integer>, Integer> compositeJvzMap = new HashMap<>();
		for (Map.Entry<String, List<BCcVExtImpHaendlerMvzEO>> entry : aHaendlerMvzMapByHaendler.entrySet()) {
			for (BCcVExtImpHaendlerMvzEO mvzEO : entry.getValue()) {
				BCcKeyValuePair<String, Integer> haendlerYearPair = new BCcKeyValuePair<>(
						entry.getKey(),
						mvzEO.getExtImpHaendlerMvzPK().getJahr());
				Integer jvz = compositeJvzMap.get(haendlerYearPair);
				if (jvz == null) {
					BCcHaendlerEO haendlerEO = haendlerDAO.findHaendlerByNummer(mvzEO.getExtImpHaendlerMvzPK().getHaendlerNummer());
					Integer compositeJvz = 0;
					for (int i = 1; i <= 12; i++) {
						BCcHaendlerMvzEO mvzEOToAdd = haendlerJvzDAO.getHaendlerMvz(haendlerEO.getIdHaendler(), haendlerYearPair.getValue(), i);
						Assert.assertNotNull(mvzEOToAdd);
						compositeJvz += mvzEOToAdd.getMvz();
					}
					compositeJvzMap.put(haendlerYearPair, compositeJvz);
				}
			}
		}
		return compositeJvzMap;
	}

	private void checkImportedHaendlerVertraege(Set<BCiHaendlerVertragToImportTO> aVertrageToImportSet) {
		for (BCiHaendlerVertragToImportTO vertragToImportTO : aVertrageToImportSet) {
			BCcVExtImpHaendlerVertragEO vertragImpEO = haendlerVertragDAO.getHaendlerVertragToImport(
					vertragToImportTO.getSapNummer(),
					vertragToImportTO.getVertragArtId());
			Assert.assertNotNull(vertragImpEO);
			BCcHaendlerEO haendlerEO = haendlerDAO.findHaendlerBySapNummer(vertragToImportTO.getSapNummer());
			Assert.assertNotNull(haendlerEO);
			BCcHaendlerVertragEO vertragEO = haendlerVertragDAO.getHaendlerVertragByHaendlerIdAndVertragArtId(
					haendlerEO.getIdHaendler(),
					vertragToImportTO.getVertragArtId());
			Assert.assertNotNull(vertragEO);
			Assert.assertEquals(vertragEO.getVertragArtId(), vertragImpEO.getExtImpHaendlerVertragPK().getVertragArtId());
			Assert.assertEquals(vertragEO.getVertragArtBezeichnung(), vertragImpEO.getVertragArtBezeichnung());
			Assert.assertEquals(vertragEO.getAktiv(), vertragImpEO.getAktiv());
			Assert.assertEquals(vertragEO.getDatumBeginn(), vertragImpEO.getDatumBeginn());
			Assert.assertEquals(vertragEO.getDatumEnde(), vertragImpEO.getDatumEnde());
			Assert.assertEquals(vertragEO.getBemerkung(), vertragImpEO.getBemerkung());
		}
	}

	private void checkBestellungEOFromDBAgainstGivenImportEO(
			BCcBestellungEO aBestellungEO,
			BCcVExtImpBestellungEO aBestellungToImportEO,
			String aBestellungNummerToUpdate) {
		Assert.assertNotNull(aBestellungEO);
		Assert.assertEquals(aBestellungEO.getBestellungNummer(), aBestellungToImportEO.getBestellungNummer());
		Assert.assertEquals(aBestellungEO.getBestellungNummer(), aBestellungNummerToUpdate);
		BCcHaendlerEO haendlerEOBestellung = haendlerDAO.findHaendlerByNummer(String.valueOf(aBestellungToImportEO.getHaendlerNummerAlsBestellung()));
		if (haendlerEOBestellung == null) {
			Assert.assertNull(aBestellungEO.getIdHaendlerAlsBestellung());
		}
		else {
			Long importHaendlerIdAlsBestellung = haendlerEOBestellung.getIdHaendler();
			Assert.assertEquals(aBestellungEO.getIdHaendlerAlsBestellung(), importHaendlerIdAlsBestellung);
		}
		BCcHaendlerEO haendlerEOFaktura = haendlerDAO.findHaendlerByNummer(String.valueOf(aBestellungToImportEO.getHaendlerNummerAlsFaktura()));
		if (haendlerEOFaktura == null) {
			Assert.assertNull(aBestellungEO.getIdHaendlerAlsFaktura());
		}
		else {
			Long importHaendlerIdAlsFaktura = haendlerEOFaktura.getIdHaendler();
			Assert.assertEquals(aBestellungEO.getIdHaendlerAlsFaktura(), importHaendlerIdAlsFaktura);
		}
		BCcHaendlerEO haendlerEOZulassung = haendlerDAO.findHaendlerByNummer(aBestellungToImportEO.getHaendlerNummerAlsZulassung());
		if (haendlerEOZulassung == null) {
			Assert.assertNull(aBestellungEO.getIdHaendlerAlsZulassung());
		}
		else {
			Long importHaendlerIdAlsZulassung = haendlerEOZulassung.getIdHaendler();
			Assert.assertEquals(aBestellungEO.getIdHaendlerAlsZulassung(), importHaendlerIdAlsZulassung);
		}
		Assert.assertEquals(aBestellungEO.getBestellungDatum(), aBestellungToImportEO.getBestellungDatum());
		Assert.assertEquals(aBestellungEO.getFscCode(), aBestellungToImportEO.getFscCode());
		Assert.assertEquals(aBestellungEO.getModellName(), aBestellungToImportEO.getModellName());
		Assert.assertEquals(aBestellungEO.getModellBezeichnung(), aBestellungToImportEO.getModellBezeichnung());
		Assert.assertEquals(aBestellungEO.getProduktionDatum(), aBestellungToImportEO.getProduktionDatum());
		Assert.assertEquals(aBestellungEO.getFgn(), aBestellungToImportEO.getFgn());
		Assert.assertEquals(aBestellungEO.getFakturaDatum(), aBestellungToImportEO.getFakturaDatum());
		Assert.assertEquals(aBestellungEO.getBestellungStornoDatum(), aBestellungToImportEO.getBestellungStornoDatum());
		Assert.assertEquals(aBestellungEO.getFakturaStornoDatum(), aBestellungToImportEO.getFakturaStornoDatum());
		Assert.assertEquals(aBestellungEO.getKfzRuecknahmeDatum(), aBestellungToImportEO.getKfzRuecknahmeDatum());
		Assert.assertEquals(aBestellungEO.getZulassungVerkaufsTypCode(), aBestellungToImportEO.getZulassungVerkaufstypCode());
		Assert.assertEquals(aBestellungEO.getZulassungDatum(), aBestellungToImportEO.getZulassungDatum());
		Assert.assertEquals(aBestellungEO.getZulassungErfassungDatum(), aBestellungToImportEO.getZulassungErfassungDatum());
		Assert.assertEquals(aBestellungEO.getEndkundeZulassungVerkaufstypCode(), aBestellungToImportEO.getEndkundeZulassungVerkaufstypCode());
		Assert.assertEquals(aBestellungEO.getEndkundeZulassungDatum(), aBestellungToImportEO.getEndkundeZulassungDatum());
		Assert.assertEquals(
				aBestellungEO.getEndkundeZulassungErfassungDatum(),
				aBestellungToImportEO.getEndkundeZulassungErfassungDatum());
		Assert.assertEquals(aBestellungEO.isStorniert(), aBestellungToImportEO.isStorniert());
		Assert.assertEquals(aBestellungEO.getDwhDateChg(), aBestellungToImportEO.getDateChg());
		Assert.assertEquals(aBestellungEO.getDwhMaxFahrzeugHistorieDatum(), aBestellungToImportEO.getDwhMaxFahrzeugHistorieDatum());

		Assert.assertEquals(aBestellungEO.getPlannedRegDateVin(), aBestellungToImportEO.getPlannedRegDateVin());
		Assert.assertEquals(aBestellungEO.getPlannedRegTypeVin(), aBestellungToImportEO.getPlannedRegTypeVin());
		Assert.assertEquals(aBestellungEO.getPlannedRegAsapFlagVin(), aBestellungToImportEO.getPlannedRegAsapFlagVin());
		Assert.assertEquals(aBestellungEO.getPlannedRegDateOrder(), aBestellungToImportEO.getPlannedRegDateOrder());
		Assert.assertEquals(aBestellungEO.getPlannedRegTypeOrder(), aBestellungToImportEO.getPlannedRegTypeOrder());
		Assert.assertEquals(aBestellungEO.getPlannedRegAsapFlagOrder(), aBestellungToImportEO.getPlannedRegAsapFlagOrder());
		Assert.assertEquals(aBestellungEO.getRequestedDeliveryDate(), aBestellungToImportEO.getRequestedDeliveryDate());
		Assert.assertEquals(aBestellungEO.getVehicleLocationDescription(), aBestellungToImportEO.getVehicleLocationDescription());
		Assert.assertEquals(aBestellungEO.getPrimaryStatus(), aBestellungToImportEO.getPrimaryStatus());
		Assert.assertEquals(aBestellungEO.getPrimaryStatusDescription(), aBestellungToImportEO.getPrimaryStatusDescription());
		Assert.assertEquals(aBestellungEO.getSecondaryStatus(), aBestellungToImportEO.getSecondaryStatus());
		Assert.assertEquals(aBestellungEO.getSecondaryStatusDescription(), aBestellungToImportEO.getSecondaryStatusDescription());
		Assert.assertEquals(aBestellungEO.getEtaDate(), aBestellungToImportEO.getEtaDate());
		Assert.assertEquals(aBestellungEO.getProductionStatus(), aBestellungToImportEO.getProductionStatus());
		Assert.assertEquals(aBestellungEO.getExtColorCode(), aBestellungToImportEO.getExtColorCode());
		Assert.assertEquals(aBestellungEO.getIntColorCode(), aBestellungToImportEO.getIntColorCode());

	}

}
