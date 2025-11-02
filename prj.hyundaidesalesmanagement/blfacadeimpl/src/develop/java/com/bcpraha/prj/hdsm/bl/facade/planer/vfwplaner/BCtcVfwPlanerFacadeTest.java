package com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.core.system.BCiDocumentCore;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCiAbstractPlanerFacade;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCiPlanerFacadeTestParameter;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCsPlanerFacadeTestParameterProvider;
import com.bcpraha.prj.hdsm.bl.facade.planer.lwplaner.lwplaner2019.BCiLwPlaner2019Facade;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.vfwplaner2019.BCiVfwPlaner2019Facade;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.vfwplaner2020.BCiVfwPlaner2020Facade;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPlanerRequestITO;
import com.bcpraha.prj.hdsm.common.to.planer.BCigdPlanerRequestITO;
import com.bcpraha.prj.hdsm.dal.eo.document.BCcDokumentEO;
import com.bcpraha.prj.hdsm.dal.system.BCiDokumentDAO;

/**
 * <p>
 * Title: {@link BCtcVfwPlanerFacadeTest}
 * </p>
 * <p>
 * Description: VFW-Facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/26/2019 2:16 PM
 */
public class BCtcVfwPlanerFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiVfwPlaner2019Facade vfwPlanerFacade2019;

	@Autowired
	private BCiVfwPlaner2020Facade vfwPlanerFacade2020;

	@Autowired
	private BCiDokumentDAO documentDAO;

	@Autowired
	private BCiDocumentCore documentCore;

	private BCiPlanerFacadeTestParameter planerFacadeTestParameter;

	private BCiAbstractPlanerFacade getPlanerFacade() {
		return vfwPlanerFacade2019;
	}

	/**
	 * Constructs {@link BCtcVfwPlanerFacadeTest}
	 *
	 * @param aPlanerFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsPlanerFacadeTestParameterProvider.class)
	public BCtcVfwPlanerFacadeTest(BCiPlanerFacadeTestParameter aPlanerFacadeTestParameter) {
		super();
		planerFacadeTestParameter = aPlanerFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiLwPlaner2019Facade#getPlanerBrowseView(BCiDataFilterITO)}
	 *
	 * @throws Exception Exception
	 */
//	@Test
//	public void testGetLwPlanerBrowseView() throws Exception {
//		BCsAssert.assertMethodCall((BCiMethodCall<Void>) () -> {
//			final BCiDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();
//
//			assertDataBrowseViewMethodCall(() -> {
//				BCiVfwPlanerBrowseViewOTO haendlerBrowseViewOTO = vfwPlanerFacade.getPlanerBrowseView(dataFilterITO);
//				Assert.assertNotNull(haendlerBrowseViewOTO);
//
//				return haendlerBrowseViewOTO;
//			}, planerFacadeTestParameter.getPlanerBenutzerTestParameter().getExpectedBenutzerCount());
//
//			return null;
//
//		});
//	}

	/**
	 * Test get full scheduler data
	 */
	@Test
	public void testGetPlanerData() {
		BCigdPlanerRequestITO request = new BCcgdPlanerRequestITO();
		request.setIdHaendler(planerFacadeTestParameter.getPlanerBenutzerTestParameter().getIdHaendler());
		request.setJahr(planerFacadeTestParameter.getPlanerDetailTestParameter().getRequestJahre());
		BCiOutputDataObject data = vfwPlanerFacade2019.getPlanerData(request);
		Assert.assertNotNull(data);
		data = vfwPlanerFacade2020.getPlanerData(request);
		Assert.assertNotNull(data);
	}

	/**
	 * Test get supported years
	 */
	@Test
	public void testGetSupportedYears() {
		List<Integer> supportedYears = getPlanerFacade().getSupportedJahre();
		Assert.assertTrue(supportedYears.size() > 0);
	}

	/**
	 * Test get full scheduler data
	 */
//	@Test
//	public void testGetPlanerData() {
//		BCigdPlanerRequestITO request = new BCcgdPlanerRequestITO();
//		request.setIdHaendler(planerFacadeTestParameter.getPlanerBenutzerTestParameter().getIdHaendler());
//		request.setJahr(planerFacadeTestParameter.getPlanerDetailTestParameter().getRequestJahre());
//		BCiDataObject data = vfwPlanerFacade.getPlanerData(request);
//		Assert.assertNotNull(data);
//	}


	/*	 LPTASK Stefan Felber 13.11 08:51:09  This test is not doing test on facade but on core. Refactore facade method in the way, we can test facade. */
//	@Autowired
//	private BCcVfwPlanerCore planerCore;
//	@Test
//	public void testCalculateVfwPlanerReportData() {
//		BCiVfwPlanerReportOTO planerReportOTO = planerCore.calculateVfwReportData(
//				planerFacadeTestParameter.getPlanerDetailTestParameter().getRequestJahre(),
//				new Date());
//
//		planerReportOTO.getReportHaendlerList().forEach(haendlerReport -> {
//
//			int ausnahmegenehmigungenInsgesamt = haendlerReport.getAusnahmegenehmigungenInsgesamt();
//			Assert.assertEquals(ausnahmegenehmigungenInsgesamt, 4);

	// TODO exlude sub-modell set
//			int anzahlFehlenderFahrzeugeInGesamt = haendlerReport.getAnzahlFehlenderFahrzeugeInGesamt();
//			int calculatedAnzahlFehlenderFahrzeugeInGesamt = 0;
//			for (BCiHaendlerReportStateOTO lagerwagenAktuelle : haendlerReport.getLagerwagenAktuelle()) {
//				calculatedAnzahlFehlenderFahrzeugeInGesamt += lagerwagenAktuelle.getAnzahlFehlenderFahrzeuge();
//			}
//			Assert.assertEquals(anzahlFehlenderFahrzeugeInGesamt, calculatedAnzahlFehlenderFahrzeugeInGesamt);
//		});
//	}
	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return planerFacadeTestParameter;
	}

	@Test(enabled = false)
	public void testCreateVfwPlanerReportSync() {
		Long documentId = vfwPlanerFacade2020.createVfwPlanerReportSync(2020);
		BCcDokumentEO documentEO = documentCore.getDocument(documentId);
		Assert.assertNotNull(documentEO);
	}
}
