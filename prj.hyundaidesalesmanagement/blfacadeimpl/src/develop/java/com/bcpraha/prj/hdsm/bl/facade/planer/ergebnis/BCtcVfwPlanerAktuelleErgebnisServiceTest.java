package com.bcpraha.prj.hdsm.bl.facade.planer.ergebnis;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.common.util.BCsHMDDateUtils;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.BCiVfwPlanerAktuelleErgebnisService;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCcgdDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.dal.dao.BCiDaoManager;
import com.bcpraha.prj.hdsm.dal.eo.planer.BCcPlanerAktuellesErgebnisEO;

/**
 * <p>
 * Title: {@link BCtcVfwPlanerAktuelleErgebnisServiceTest}
 * </p>
 * <p>
 * Description: Testing Planer Aktuelle Ergebnis
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 3/29/2019 8:34 AM
 */
public class BCtcVfwPlanerAktuelleErgebnisServiceTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiVfwPlanerAktuelleErgebnisService vfwPlanerAktuelleErgebnisCore;

	private BCiPlanerAktuelleErgebnisTestParameter aktuelleErgebnisTestParameter;

	/**
	 * Constructs {@link BCtcVfwPlanerAktuelleErgebnisServiceTest}
	 *
	 * @param aAktuelleErgebnisTestParameter Test parameter
	 */

	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsAktuelleErgebnisTestProvider.class)
	public BCtcVfwPlanerAktuelleErgebnisServiceTest(BCiPlanerAktuelleErgebnisTestParameter aAktuelleErgebnisTestParameter) {
		super();
		aktuelleErgebnisTestParameter = aAktuelleErgebnisTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return aktuelleErgebnisTestParameter;
	}

	/**
	 * Test calculation of aktuelle ergebnis for one Haendler.
	 */
	@Test
	public void testCalculationOfAktuelleErgebnis() {

		Long idHaendler = aktuelleErgebnisTestParameter.getPlanerBenutzerTestParameter().getIdHaendler();
		BCcgdDatenverarbeitungProgressInfoOTO progressInfo = new BCcgdDatenverarbeitungProgressInfoOTO();

		daoManager.getPlanerDAO().deleteAllAktuelleErgebnis(BCnModellSetGruppe.VFW);

		//Date dateToBeTested = BCsCommonUtils.parseDate("18.07.2019 08:35", "dd.MM.yyyy HH:mm", BCsCommonConsts.DEFAULT_TIME_ZONE, BCsCommonConsts.DEFAULT_LOCALE);
		Date dateToBeTested = BCsHMDDateUtils.getCurrentDateWithoutTime();
		vfwPlanerAktuelleErgebnisCore.calculateAndInsertAktuelleErgebnis(dateToBeTested, idHaendler, progressInfo);

		BCcPlanerAktuellesErgebnisEO aktuellesErgebnis = daoManager.getPlanerDAO().getAktuellesErgebnisEO(idHaendler, BCnModellSetGruppe.VFW);
		Assert.assertNotNull(aktuellesErgebnis);

		/* HPTASK Richard Lipka 7/23/2019 1:28 PM Check this test*/
//		Assert.assertEquals(aktuellesErgebnis.getAnzahlRot().intValue(), 3); // was 2
//		Assert.assertEquals(aktuellesErgebnis.getAnzahlGrau().intValue(), 0);
//		Assert.assertEquals(aktuellesErgebnis.getAnzahlGewertet().intValue(), 38); //42
//		Assert.assertEquals(aktuellesErgebnis.getAnzahlGewertetOhneKarenz().intValue(), 37); //41
	}

//
//	@Test
//	public void testAktuelleErgebnisCount() {
//		Map<Long, BCcPlanerAktuellesErgebnisEO> aktuellesErgebnisMap = vfwPlanerAktuelleErgebnisCore.getAktuelleErgebnisMap();
//		Assert.assertTrue(aktuellesErgebnisMap.isEmpty());
//	}
//
//	@Test
//	public void testAktuelleErgebnisDAO() {
//		BCiPlanerDAO planerDAO = daoManager.getPlanerDAO();
//		BCcPlanerAktuellesErgebnisEO aktuelleErgebnisEO = aktuelleErgebnisTestParameter.getAktuelleErgebnisEO();
//
//		// insert aktuelle ergebnis
//		aktuelleErgebnisEO = planerDAO.insertAktuellesErgebnis(aktuelleErgebnisEO);
//
//		// Check if inserted
//		Assert.assertNotNull(aktuelleErgebnisEO.getId());
//
//		// Aktuelle ergebnis update
//		aktuelleErgebnisEO.setAnzahlRot(aktuelleErgebnisTestParameter.getAnzahlRotAfterUpdate());
//		planerDAO.updateAktuelleErgebnis(aktuelleErgebnisEO);
//
//		// Delete aktuelle ergebnis
//		planerDAO.deleteAktuellesErgebnis(aktuelleErgebnisEO);
//
//		Map<Long, BCcPlanerAktuellesErgebnisEO> aktuellesErgebnisMap = vfwPlanerAktuelleErgebnisCore.getAktuelleErgebnisMap();
//		Assert.assertTrue(aktuellesErgebnisMap.isEmpty());
//
//	}
//
//	@Test
//	public void testCalculationOfAktuelleErgebnis() {
//		BCiHaendlerDAO haendlerDao = daoManager.getHaendlerDAO();
//		BCcHaendlerEO haendlerEO = haendlerDao.getHaendler(
//				aktuelleErgebnisTestParameter.getPlanerTestParameter().getRequestHaendlerId(),
//				LockMode.READ);
//		vfwPlanerAktuelleErgebnisCore.init();
//
//		BCiPlanerDAO planerDAO = daoManager.getPlanerDAO();
//
//		Map<Long, BCcPlanerAktuellesErgebnisEO> aktuellesErgebnisMap = vfwPlanerAktuelleErgebnisCore.getAktuelleErgebnisMap();
//
//		// Go throw all haendlers and update or insert aktuelle ergebnis
//
//		BCiVfwPlanerDAO lwPlanerDAO = daoManager.getVfwPlanerDAO();
//
//		Calendar calendar = new GregorianCalendar();
//		calendar.setTime(aktuelleErgebnisTestParameter.getTestDatum());
//		int jahr = calendar.get(Calendar.YEAR);
//
//		BCiPlanerInputData<BCcModellSetLwEO> planerInputData = lwPlanerCore.getPlanerInputData(
//				aktuelleErgebnisTestParameter.getPlanerTestParameter().getRequestJahre(),
//				aktuelleErgebnisTestParameter.getPlanerTestParameter().getRequestHaendlerId(),
//				aktuelleErgebnisTestParameter.getTestDatum());
//
//		// Get modell set for requested jahr
//		List<BCcModellSetVfwEO> modellSets = lwPlanerDAO.getPlanerModellSetListForYear(calendar.get(Calendar.YEAR));
//
//		BCcPlanerAktuellesErgebnisEO aktuellesErgebnis = aktuellesErgebnisMap.remove(haendlerEO.getIdHaendler());
//
//		if (aktuellesErgebnis != null) {
//
//			aktuellesErgebnis = vfwPlanerAktuelleErgebnisCore.calculateAktuelleErgebnisForHaendler(
//					new BCcPlanerAktuellesErgebnisEO(),
//					haendlerEO,
//					BCnModellSetGruppe.LW,
//					planerInputData.getBestellungenList(),
//					modellSets,
//					planerInputData.getModellSetsMinAnzahlMap());
//
//			planerDAO.insertAktuellesErgebnis(aktuellesErgebnis);
//		}
//	}
}

