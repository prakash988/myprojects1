package com.bcpraha.prj.hdsm.bl.facade.planer.ergebnis;

import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCiPlanerStichtagPeriodeErgebnisService;
import com.bcpraha.prj.hdsm.bl.facade.planer.lwplaner.BCiLwPlanerStichtagPeriodeErgebnisService;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.BCiVfwPlanerStichtagPeriodeErgebnisService;
import com.bcpraha.prj.hdsm.dal.dao.BCiDaoManager;
import com.bcpraha.prj.hdsm.dal.dao.haendler.BCiHaendlerDAO;
import com.bcpraha.prj.hdsm.dal.dao.haendler.BCiHaendlerJvzDAO;
import com.bcpraha.prj.hdsm.dal.dao.planer.BCiCommonPlanerDAO;
import com.bcpraha.prj.hdsm.dal.dao.planer.BCiPlanerStichtagDAO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerArtEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerInHaendlerGruppeEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerJvzEO;
import com.bcpraha.prj.hdsm.dal.eo.jvz.BCcHaendlerJvzEinstufungEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetGruppeEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeErgebnisEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeErgebnisModellSetEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeHaendlerStandEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeMessungEO;

/**
 * <p>
 * Title: {@link BCtcPlanerStichtagPeriodeErgebnisTest}
 * </p>
 * <p>
 * Description: Planer Stichtag Periode Ergebnis Test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 4/5/2019 2:54 PM
 */
public class BCtcPlanerStichtagPeriodeErgebnisTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiLwPlanerStichtagPeriodeErgebnisService lwPlanerStichtagPeriodeErgebnisCore;

	@Autowired
	private BCiVfwPlanerStichtagPeriodeErgebnisService vfwPlanerStichtagPeriodeErgebnisCore;

	private BCiPlanerStichtagErgebnisTestParameter stichtagErgebnisTestParameter;

	/**
	 * Constructs {@link BCtcPlanerStichtagPeriodeErgebnisTest}
	 *
	 * @param aStichtagErgebnisTestParameter Test parameter
	 */

	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsPlanerStichtagPeriodeErgebnisTestProvider.class)
	public BCtcPlanerStichtagPeriodeErgebnisTest(BCiPlanerStichtagErgebnisTestParameter aStichtagErgebnisTestParameter) {
		super();
		stichtagErgebnisTestParameter = aStichtagErgebnisTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return stichtagErgebnisTestParameter;
	}


	/////////////////////////////////////////////////////////////////////////////////////////////////
	// Tests
	/////////////////////////////////////////////////////////////////////////////////////////////////

	/**
	 * Protocol Haendler Stand test
	 */
	@Test
	public void testProtocolHaendlerStand() {
		BCiHaendlerDAO haendlerDAO = daoManager.getHaendlerDAO();
		BCiCommonPlanerDAO planerDAO = daoManager.getPlanerDAO();
		BCiHaendlerJvzDAO jvzDAO = daoManager.getJvzDAO();
		BCcHaendlerEO haendlerToInsert = haendlerDAO.getHaendler(stichtagErgebnisTestParameter.getIdHaendler());
		BCcPlanerStichtagPeriodeMessungEO planerStichtagPeriodeMessung = planerDAO.getPlanerStichtagPeriodeMessungEO(stichtagErgebnisTestParameter.getStichtagPeriodeMessungId());

		lwPlanerStichtagPeriodeErgebnisCore.createStichtagMessungProtocolForHaendler(
				haendlerToInsert,
				planerStichtagPeriodeMessung,
				stichtagErgebnisTestParameter.getStichtagDatum(),
				stichtagErgebnisTestParameter.getJahr(),
				stichtagErgebnisTestParameter.getModellSetGruppe());

		List<Long> haendlerStand = haendlerDAO.getHaendlerListFromHaendlerStandWithPositiveWirdAusgewertet(planerStichtagPeriodeMessung);

		// Check if inserted successfully
		Assert.assertEquals(haendlerStand.size(), 1);

		BCcPlanerStichtagPeriodeHaendlerStandEO insertedHaendler = haendlerDAO.getHaendlerStand(
				planerStichtagPeriodeMessung,
				haendlerStand.get(0));

		// Check if haendler ist not null
		Assert.assertNotNull(insertedHaendler);

		// Check if Haendler art is not null
		BCcHaendlerArtEO haendlerArt = haendlerToInsert.getHaendlerArt();
		Assert.assertNotNull(haendlerArt);

		// Check if Haendler in Haendler gruppe is not null
		BCcHaendlerInHaendlerGruppeEO haendlerInHaendlerGruppeEO = haendlerToInsert.getHaendlerGruppeForYear(stichtagErgebnisTestParameter.getJahr());
		Assert.assertNotNull(haendlerInHaendlerGruppeEO);

		Long idHaendler;
		if (haendlerInHaendlerGruppeEO != null) {
			idHaendler = haendlerInHaendlerGruppeEO.getIdHaendlerAlsHauptStatistik();
		}
		else {
			idHaendler = haendlerToInsert.getIdHaendler();
		}

		BCcHaendlerJvzEO jvzEO = jvzDAO.getJvz(idHaendler, stichtagErgebnisTestParameter.getJahr());
		Assert.assertNotNull(jvzEO);

		BCcHaendlerJvzEinstufungEO jvzEinstufungEO = jvzDAO.getJvzEinstufung(idHaendler, stichtagErgebnisTestParameter.getJahr());
		Assert.assertNull(jvzEinstufungEO);

		Assert.assertEquals(jvzEO.getJvz(), insertedHaendler.getJvz());
		Assert.assertEquals(haendlerToInsert.getIdHaendler(), insertedHaendler.getIdHaendler());
		Assert.assertEquals(haendlerToInsert.getSalesKuendigungDatum(), insertedHaendler.getSalesKuendigungDatum());
		Assert.assertEquals(haendlerToInsert.getSalesEroeffnungDatum(), insertedHaendler.getSalesEroeffnungDatum());
		Assert.assertEquals(haendlerToInsert.getDwhDateChg(), insertedHaendler.getDwhDateChg());
		Assert.assertEquals(haendlerArt.getIdHaendlerArt(), insertedHaendler.getIdHaendlerArt());
		Assert.assertEquals(haendlerInHaendlerGruppeEO.getIdHaendlerAlsHauptStatistik(), insertedHaendler.getIdHaendlerAlsHauptStatistik());

	}

	/**
	 * Test - Ist Sind Basis Bedingung Erfuellt test for Planer Stichtag Periode Modell Set and for Planer Stichtag Periode Ergebnis
	 */
	@Test
	public void testIstBasisBedingungErfuellt() {

		BCiHaendlerDAO haendlerDAO = daoManager.getHaendlerDAO();
		BCiCommonPlanerDAO planerDAO = daoManager.getPlanerDAO();
		BCiPlanerStichtagDAO planerStichtagDAO = daoManager.getPlanerStichtagDAO();

		// Get planer stichtag ergebnis core for specific modell set gruppe
		BCiPlanerStichtagPeriodeErgebnisService planerStichtagErgebnisCore = getPlanerStichtagPeriodeErgebnisCore(stichtagErgebnisTestParameter.getModellSetGruppe());

		BCcHaendlerEO haendlerToInsert = haendlerDAO.getHaendler(stichtagErgebnisTestParameter.getIdHaendler());

		BCcPlanerStichtagPeriodeMessungEO planerStichtagPeriodeMessung = planerDAO.getPlanerStichtagPeriodeMessungEO(stichtagErgebnisTestParameter.getStichtagPeriodeMessungId());

		planerStichtagErgebnisCore.createStichtagMessungProtocolForHaendler(
				haendlerToInsert,
				planerStichtagPeriodeMessung,
				stichtagErgebnisTestParameter.getStichtagDatum(),
				stichtagErgebnisTestParameter.getJahr(),
				stichtagErgebnisTestParameter.getModellSetGruppe());

		BCcModellSetGruppeEO modellSetGruppe = planerDAO.getModellSetGruppeEO(
				stichtagErgebnisTestParameter.getModellSetGruppe(),
				stichtagErgebnisTestParameter.getJahr());

		BCcPlanerStichtagPeriodeMessungEO stichtagPeriodeMessung = planerDAO.findPlanerStichtagPeriodeMessungByDatumAndModellSetGruppe(
				stichtagErgebnisTestParameter.getStichtagDatum(),
				modellSetGruppe);

		List<Long> haendlerStand = haendlerDAO.getHaendlerListFromHaendlerStandWithPositiveWirdAusgewertet(planerStichtagPeriodeMessung);
		Assert.assertEquals(haendlerStand.size(), 1);

		haendlerStand.forEach(haendler -> planerStichtagErgebnisCore.calculatePlanerStichtagPeriodErgebnisForData(
				stichtagErgebnisTestParameter.getJahr(),
				haendler,
				stichtagPeriodeMessung,
				stichtagErgebnisTestParameter.getStichtagDatum(),
				modellSetGruppe.getId(),
				lwPlanerStichtagPeriodeErgebnisCore));

		planerDAO.setLetztePlanerStichtagPeriodMessung(stichtagPeriodeMessung, true);
		planerDAO.flush();
		List<BCcPlanerStichtagPeriodeErgebnisEO> stichtagPeriodeErgebnisList = planerDAO.getStichtagPeriodeErgebnisEOListOfHaendlerModellSetGruppe(
				haendlerToInsert.getIdHaendler(),
				stichtagPeriodeMessung.getId(),
				modellSetGruppe);

		List<BCcPlanerStichtagPeriodeErgebnisModellSetEO> planerStichtagPeriodeErgebnisModellSetEOList = planerStichtagDAO.getListOfPlanerStichtagPeriodeErgebnisModellSetEO(
				stichtagPeriodeErgebnisList.get(stichtagPeriodeErgebnisList.size() - 1).getId());

		Assert.assertNotEquals(stichtagPeriodeErgebnisList.size(), 0);

		AtomicBoolean result = new AtomicBoolean(true);
		planerStichtagPeriodeErgebnisModellSetEOList
				.forEach(planerStichtagPeriodeErgebnisModellSet -> {
					if (result.get() && !planerStichtagPeriodeErgebnisModellSet.isIstBasisBedingungErfuellt()) {
						result.set(false);
					}
				});

		Assert.assertEquals(result.get(), stichtagErgebnisTestParameter.getSindBasisBedingungenErfuellt());

		stichtagPeriodeErgebnisList.forEach(planerStichtagErgebnis -> Assert.assertEquals(planerStichtagErgebnis.isSindBasisBedingungenErfuellt(), stichtagErgebnisTestParameter.getSindBasisBedingungenErfuellt()));

	}


	/////////////////////////////////////////////////////////////////////////////////////////////////
	// Internal routines
	/////////////////////////////////////////////////////////////////////////////////////////////////

	/**
	 * Get Planer Stichtag Periode Ergebnis Core for Modell Set Gruppe
	 *
	 * @param aModellSetGruppe {@link BCnModellSetGruppe}
	 * @return Planer Stichtag Periode Ergebnis Core
	 */
	private BCiPlanerStichtagPeriodeErgebnisService getPlanerStichtagPeriodeErgebnisCore(BCnModellSetGruppe aModellSetGruppe) {
		if (BCnModellSetGruppe.LW == aModellSetGruppe) {
			return lwPlanerStichtagPeriodeErgebnisCore;
		} else {
			return vfwPlanerStichtagPeriodeErgebnisCore;
		}
	}

}