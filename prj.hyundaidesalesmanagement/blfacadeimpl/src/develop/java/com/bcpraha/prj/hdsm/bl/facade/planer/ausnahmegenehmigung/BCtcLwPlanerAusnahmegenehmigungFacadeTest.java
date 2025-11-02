package com.bcpraha.prj.hdsm.bl.facade.planer.ausnahmegenehmigung;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.annotations.Factory;

import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.hdsm.bl.facade.planer.lwplaner.lwplaner2019.BCiLwPlaner2019Facade;
import com.bcpraha.prj.hdsm.dal.dao.BCiDaoManager;

/**
 * <p>
 * Title: {@link BCtcLwPlanerAusnahmegenehmigungFacadeTest}
 * </p>
 * <p>
 * Description: LW Planer Ausnahmegenehmigung test case
 * </p>
 * <p>
 * Cop yright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Miroslav Valcicak
 * @version $Rev$
 * @date 21.02.2019 15:38
 */
public class BCtcLwPlanerAusnahmegenehmigungFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiLwPlaner2019Facade lwPlanerFacade;

	@Autowired
	private BCiDaoManager dao;

	private BCiLwPlanerFacadeAusnahmegenehmigungTestParameter lwAusnahmegenehmigungTestParameter;


	/**
	 * Constructs {@link BCtcLwPlanerAusnahmegenehmigungFacadeTest}
	 *
	 * @param aLwAusnahmegenehmigungTestParameter Test parameter
	 */

	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsLwPlanerFacadeAusnahmegenehmigungTestParameterProvider.class)
	public BCtcLwPlanerAusnahmegenehmigungFacadeTest(BCiLwPlanerFacadeAusnahmegenehmigungTestParameter aLwAusnahmegenehmigungTestParameter) {
		super();
		lwAusnahmegenehmigungTestParameter = aLwAusnahmegenehmigungTestParameter;
	}

//	/**
//	 * Test create ausnahmegenehmigung
//	 */
//	@Test
//	public void testCreateAusnahmegenehmigung() {
//		BCigdPlanerAusnahmegenehmigungITO ausnahmegenehmigungITO = new BCcgdPlanerAusnahmegenehmigungITO();
//		BCiAusnahmegenehmigungTestParameter parameters = lwAusnahmegenehmigungTestParameter.getAusnahmegenehmigungTestParameter();
//
//		ausnahmegenehmigungITO.setIdAusnahmegenehmigung(null);
//		ausnahmegenehmigungITO.setIdHaendler(parameters.getIdHaendler());
//
//		ausnahmegenehmigungITO.setType(parameters.getAusnahmegenehmigungType());
//		ausnahmegenehmigungITO.setIdModellSet(parameters.getIdModellSet());
//		ausnahmegenehmigungITO.setModellSetVon(parameters.getModellSetDatumVon());
//		ausnahmegenehmigungITO.setModellSetBis(parameters.getModellSetDatumBis());
//		ausnahmegenehmigungITO.setModellSetAnzahlFzg(parameters.getBasisBedingungenErfuelltPerModellSet());
//
//		ausnahmegenehmigungITO.setIdStichtagmessungVon(parameters.getIdStichtagmessungVon());
//		ausnahmegenehmigungITO.setIdStichtagmessungBis(parameters.getIdStichtagmessungBis());
//
//		ausnahmegenehmigungITO.setBegruendung(parameters.getBegruendung());
//
//		List<Long> createdAus = lwPlanerFacade.createPlanerAusnahmegenehmigung(ausnahmegenehmigungITO);
//
//		if (parameters.getAusnahmegenehmigungType().equals(BCnAusnahmegenehmigungType.MODELLSET)) {
//			Assert.assertEquals(createdAus.size(), 1);
//		} else {
//			Assert.assertFalse(createdAus.isEmpty());
//		}
//
//		BCcPlanerAusnahmegenehmigungEO ausnah = dao.getPlanerDAO().getAusnahmegenehmigung(createdAus.get(0), LockMode.NONE);
//		SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");
//
//		Assert.assertEquals(ausnah.getHaendler().getIdHaendler().longValue(), parameters.getIdHaendler().longValue());
//		Assert.assertEquals(ausnah.getBasisBedingungenErfuelltPerModellSet(), parameters.getBasisBedingungenErfuelltPerModellSet());
//		Assert.assertEquals(ausnah.getBegruendung(), parameters.getBegruendung());
//
//		if (parameters.getAusnahmegenehmigungType().equals(BCnAusnahmegenehmigungType.MODELLSET)) {
//			Assert.assertEquals(ausnah.getModellSet().getId().longValue(), parameters.getIdModellSet().longValue());
//			Assert.assertEquals(ausnah.getModellSetDatumVon().toString(), DATE_FORMAT.format(parameters.getModellSetDatumVon()));
//			Assert.assertEquals(ausnah.getModellSetDatumBis().toString(), DATE_FORMAT.format(parameters.getModellSetDatumBis()));
//		}
//
//	}
//
//	/**
//	 * Test view ausnahmegenehmigung
//	 */
//	@Test
//	public void testViewAusnahmegenehmigung() {
//		BCiAusnahmegenehmigungTestParameter params = lwAusnahmegenehmigungTestParameter.getAusnahmegenehmigungTestParameter();
//
//		if (params.getIdAusnahmegenehmigung() != null) {
//			BCiPlanerAusnahmegenehmigungOTO ausnahmegenehmigungResourceOTO = lwPlanerFacade.viewPlanerAusnahmegenehmigung(params.getIdAusnahmegenehmigung());
//
//			Assert.assertNotNull(ausnahmegenehmigungResourceOTO);
//			Assert.assertEquals(ausnahmegenehmigungResourceOTO.getIdAusnahmegenehmigung(), params.getIdAusnahmegenehmigung());
//			Assert.assertEquals(ausnahmegenehmigungResourceOTO.getIdModellSet(), params.getIdModellSet());
//			Assert.assertEquals(ausnahmegenehmigungResourceOTO.getModellSetVon(), params.getModellSetDatumVon());
//			Assert.assertEquals(ausnahmegenehmigungResourceOTO.getModellSetBis(), params.getModellSetDatumBis());
//			Assert.assertEquals(ausnahmegenehmigungResourceOTO.getModellSetAnzahlFzg(), params.getBasisBedingungenErfuelltPerModellSet());
//		} else {
//			Assert.assertNull(params.getIdStichtagmessungToInclude());
//		}
//	}
//
//	// TODO mvalcicak: write a proper test when it is fully implemented
//	// TODO mvalcicak: extract to separate test suite with proper user role (ID_ADM)
//	/**
//	 * Test modify ausnahmegenehmigung
//	 */
//	@Test
//	public void testModifyLwPlanerAusnahmegenehmigung() {
//		BCiAusnahmegenehmigungTestParameter params = lwAusnahmegenehmigungTestParameter.getAusnahmegenehmigungTestParameter();
//
//		if (params.getIdAusnahmegenehmigung() != null) {
//			BCigdPlanerAusnahmegenehmigungITO modifyAusnahITO = new BCcgdPlanerAusnahmegenehmigungITO();
//
//			modifyAusnahITO.setIdHaendler(params.getIdHaendler());
//			modifyAusnahITO.setIdAusnahmegenehmigung(params.getIdAusnahmegenehmigung());
//			modifyAusnahITO.setType(params.getAusnahmegenehmigungType());
//
//			modifyAusnahITO.setIdModellSet(params.getIdModellSet());
//			modifyAusnahITO.setModellSetVon(params.getModellSetDatumVon());
//			modifyAusnahITO.setModellSetBis(params.getModellSetDatumBis());
//			modifyAusnahITO.setModellSetAnzahlFzg(params.getBasisBedingungenErfuelltPerModellSet());
//
//			modifyAusnahITO.setIdStichtagmessungVon(params.getIdStichtagmessungVon());
//			modifyAusnahITO.setIdStichtagmessungBis(params.getIdStichtagmessungBis());
//
//			modifyAusnahITO.setBegruendung(params.getBegruendung());
//
//			List<Long> modifiedAus = lwPlanerFacade.modifyPlanerAusnahmegenehmigung(modifyAusnahITO);
//
//			if (params.getAusnahmegenehmigungType().equals(BCnAusnahmegenehmigungType.MODELLSET)) {
//				Assert.assertEquals(modifiedAus.size(), 1);
//			} else {
//				Assert.assertFalse(modifiedAus.isEmpty());
//
//				BCcPlanerStichtagPeriodeEO planerStichtagPeriodeBis = getDaoManager().getPlanerDAO().getLatestPlanerStichtagPeriodeForModellSetGruppe(
//						params.getIdStichtagmessungBis(),
//						LockMode.READ);
//
//				BCcModellSetGruppeEO modellSetGruppe = getDaoManager().getPlanerDAO().getPlanerModellSetGruppe(planerStichtagPeriodeBis, LockMode.READ);
//
//				List<BCcPlanerStichtagPeriodeEO> allowedPlanerStichtagPeriodeEO = getDaoManager().getPlanerDAO().getPlanerStichtagPeriodeList(
//						modellSetGruppe.getId(),
//						params.getIdStichtagmessungVon(),
//						params.getIdStichtagmessungBis()
//				);
//
//				Assert.assertEquals(modifiedAus.size(), allowedPlanerStichtagPeriodeEO.size());
//			}
//
//			BCcPlanerAusnahmegenehmigungEO ausnah = dao.getPlanerDAO().getAusnahmegenehmigung(modifiedAus.get(0), LockMode.NONE);
//			SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");
//
//			Assert.assertEquals(ausnah.getHaendler().getIdHaendler().longValue(), params.getIdHaendler().longValue());
//			Assert.assertEquals(ausnah.getBasisBedingungenErfuelltPerModellSet(), params.getBasisBedingungenErfuelltPerModellSet());
//			Assert.assertEquals(ausnah.getBegruendung(), params.getBegruendung());
//
//			if (params.getAusnahmegenehmigungType().equals(BCnAusnahmegenehmigungType.MODELLSET)) {
//				Assert.assertEquals(ausnah.getModellSet().getId().longValue(), params.getIdModellSet().longValue());
//				Assert.assertEquals(ausnah.getModellSetDatumVon().toString(), DATE_FORMAT.format(params.getModellSetDatumVon()));
//				Assert.assertEquals(ausnah.getModellSetDatumBis().toString(), DATE_FORMAT.format(params.getModellSetDatumBis()));
//			}
//
//		} else {
//			Assert.assertNull(params.getIdStichtagmessungToInclude());
//		}
//
//	}
//
//	/**
//	 * Test get allowed stichtag messung for ausnahmegenehmigung
//	 */
//	@Test
//	public void testGetAllowedStichtagmessungForAusnahmegenehmigung() {
//		BCiAusnahmegenehmigungTestParameter params = lwAusnahmegenehmigungTestParameter.getAusnahmegenehmigungTestParameter();
//
//		if (params.getIdAusnahmegenehmigung() != null) {
//			Calendar cal = Calendar.getInstance();
//			cal.setTime(params.getYear());
//
//			BCiPlanerAusnahmegenehmigungStichtagmessungOTO ausnahmegenehmigungStichtagmessungOTO = lwPlanerFacade.getAllowedStichtagmessungForAusnahmegenehmigung(
//					params.getIdAusnahmegenehmigung(),
//					cal.get(Calendar.YEAR),
//					params.getIdStichtagmessungToInclude());
//
//			Assert.assertNotNull(ausnahmegenehmigungStichtagmessungOTO);
//
//			Set<Long> stichtagmessungIds = new HashSet<>();
//			ausnahmegenehmigungStichtagmessungOTO.getStichtagmessung().forEach((e) -> stichtagmessungIds.add(e.getIdStichtagmessung()));
//
//			Assert.assertTrue(stichtagmessungIds.contains(params.getIdStichtagmessungToInclude()));
//
//		} else {
//			Assert.assertNull(params.getIdStichtagmessungToInclude());
//		}
//	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return this.lwAusnahmegenehmigungTestParameter;
	}
}
