package com.bcpraha.prj.hdsm.bl.facade.planer.lwplaner;

import java.util.Calendar;
import java.util.List;

import javax.annotation.Resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.core.system.BCiDocumentCore;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCiAbstractPlanerFacade;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCiPlanerFacadeTestParameter;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCsPlanerFacadeTestParameterProvider;
import com.bcpraha.prj.hdsm.bl.facade.planer.lwplaner.job.BCcLwPlanerAktuelleErgebnisJob;
import com.bcpraha.prj.hdsm.bl.facade.planer.lwplaner.lwplaner2019.BCiLwPlaner2019Facade;
import com.bcpraha.prj.hdsm.bl.facade.planer.lwplaner.lwplaner2020.BCiLwPlaner2020Facade;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPlanerRequestITO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerManagementPermissionOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCigdPlanerRequestITO;
import com.bcpraha.prj.hdsm.common.to.planer.detail.BCiPlanerBasicInfoOTO;
import com.bcpraha.prj.hdsm.dal.eo.document.BCcDokumentEO;

/**
 * <p>
 * Title: {@link BCtcLwPlaner2020FacadeTest}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 25.05.2020 21:48
 */
/* NPTASK ladislav.nagy 25.05.2020 21:56  Make a complete revision of tests. How to test various years and LW/VFW? Prepare some abstractions? */
public class BCtcLwPlaner2020FacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiLwPlaner2020Facade lwPlanerFacade2020;


	@Autowired
	private BCiDocumentCore documentCore;

	private BCiPlanerFacadeTestParameter lwPlanerFacadeTestParameter;

	private BCiAbstractPlanerFacade getPlanerFacade() {
		return lwPlanerFacade2020;
	}


//	@Resource(name = "lwPlanerAktuellesErgebnisBerechnungJob")
//	BCcLwPlanerAktuelleErgebnisJob lwPlanerAktuelleErgebnisJob;
//
//	@Test
//	public void testExecuteJob() {
//		lwPlanerAktuelleErgebnisJob.execute();
//	}
//


	/**
	 * Constructs {@link BCtcLwPlanerFacadeTest}
	 *
	 * @param aLwPlanerFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsPlanerFacadeTestParameterProvider.class)
	public BCtcLwPlaner2020FacadeTest(BCiPlanerFacadeTestParameter aLwPlanerFacadeTestParameter) {
		super();
		lwPlanerFacadeTestParameter = aLwPlanerFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiLwPlaner2019Facade#getPlanerBrowseView(BCiDataFilterITO)}
	 *
	 * @throws Exception Exception
	 */
//	@Test
//	public void testGetLwPlanerBrowseView() throws Exception {
//		BCsAssert.assertMethodCall((BCiMethodCall<Void>) () -> {
//
//			final BCiDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();
//			assertDataBrowseViewMethodCall(() -> {
//				BCiLwPlanerBrowseViewOTO haendlerBrowseViewOTO = lwPlanerFacade.getPlanerBrowseView(dataFilterITO);
//				Assert.assertNotNull(haendlerBrowseViewOTO);
//
//				return haendlerBrowseViewOTO;
//			}, lwPlanerFacadeTestParameter.getPlanerBenutzerTestParameter().getExpectedBenutzerCount());
//
//			return null;
//
//		});
//	}


	/* LPTASK ladislav.nagy 02.06.2020 17:16  Analyse why the test does not work. */
	@Test(enabled = false)
	public void testCreateLwPlanerReportSync() {
		//lwPlanerFacadeTestParameter.getPlanerDetailTestParameter().getRequestJahre()
		Long documentId = lwPlanerFacade2020.createLwPlanerReportSync(2020);
		BCcDokumentEO documentEO = documentCore.getDocument(documentId);
		Assert.assertNotNull(documentEO);
	}

	/**
	 * Test get haendler art list
	 */
	@Test
	public void testGetHaendlerArtList() {
		List<BCiKeyValueOTO<Long, String>> artList = getPlanerFacade().getHaendlerArtList();
		Assert.assertNotNull(artList);
		Assert.assertFalse(artList.isEmpty());
	}

	/**
	 * Test get full scheduler data
	 */
	@Test
	public void testGetPlanerData() {
		BCigdPlanerRequestITO request = new BCcgdPlanerRequestITO();
		request.setIdHaendler(lwPlanerFacadeTestParameter.getPlanerBenutzerTestParameter().getIdHaendler());
		request.setJahr(lwPlanerFacadeTestParameter.getPlanerDetailTestParameter().getRequestJahre());
		BCiOutputDataObject data = getPlanerFacade().getPlanerData(request);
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
	 * Test get lw planer basic info
	 */
	@Test
	public void testGetLwPlanerBasicInfo() {
		BCigdPlanerRequestITO lwRequestITO = new BCcgdPlanerRequestITO();
		lwRequestITO.setIdHaendler(lwPlanerFacadeTestParameter.getPlanerBenutzerTestParameter().getIdHaendler());
		lwRequestITO.setJahr(lwPlanerFacadeTestParameter.getPlanerDetailTestParameter().getRequestJahre());
		BCiPlanerBasicInfoOTO data = getPlanerFacade().getPlanerBasicInfo(lwRequestITO);
		data.checkSmartDataObjectValidity();
	}

	/**
	 * Test get Lw planer view permission level
	 */
	@Test
	public void testGetLwPlanerViewsPermissionLevel() {
		BCiPlanerManagementPermissionOTO perOto = getPlanerFacade().getPlanerViewsPermissionLevel();
		Assert.assertEquals(perOto.getViewLwPlanerBrowsePermissionLevel(), BCnPermissionLevel.ENABLED);
		perOto = getPlanerFacade().getPlanerViewsPermissionLevel();
		Assert.assertEquals(perOto.getViewLwPlanerBrowsePermissionLevel(), BCnPermissionLevel.ENABLED);
	}

	@Test
	public void testGetDefaultJahr() {
		Integer defaultJahr = getPlanerFacade().getDefaultJahr();
		Calendar cal = Calendar.getInstance();
		int currentYear = cal.get(Calendar.YEAR);
		Assert.assertEquals(Integer.valueOf(currentYear), defaultJahr);
	}

	// TODO mvalcicak: weird exception is thrown
//	@Test
//	public void testGetHaendlerBrowseExportAsyncProcess() {
//		final BCiExportDataFilterITO<Object> haendlerCondition = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
//				BCcgTOMetadata.HAENDLER_HAENDLER_ITEM_OTO.HAENDLER_NAME
//		}, null);
//
//		String result = lwPlanerFacade.getPlanerBrowseExportAsyncProcess(haendlerCondition);
//		Assert.assertNotNull(result);
//	}

	/**
	 * Test get parameter
	 *
	 * @return BCiCommonTestParameter object
	 */
	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return this.lwPlanerFacadeTestParameter;
	}

}

