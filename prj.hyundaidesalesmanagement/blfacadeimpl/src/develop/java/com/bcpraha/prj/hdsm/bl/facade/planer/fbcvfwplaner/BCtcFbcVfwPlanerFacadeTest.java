package com.bcpraha.prj.hdsm.bl.facade.planer.fbcvfwplaner;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.core.system.BCiDocumentCore;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCiAbstractPlanerFacade;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCiPlanerFacadeTestParameter;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCsPlanerFacadeTestParameterProvider;
import com.bcpraha.prj.hdsm.bl.facade.planer.fbcvfwplaner.fbcvfwplaner2021.BCiFbcVfwPlaner2021Facade;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPlanerRequestITO;
import com.bcpraha.prj.hdsm.common.to.planer.BCigdPlanerRequestITO;
import com.bcpraha.prj.hdsm.dal.eo.document.BCcDokumentEO;

/**
 * <p>
 * Title: {@link BCtcFbcVfwPlanerFacadeTest}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 19.10.2021 12:41
 */
public class BCtcFbcVfwPlanerFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiFbcVfwPlaner2021Facade fbcVfwPlanerFacade2021;

	@Autowired
	private BCiDocumentCore documentCore;

	private BCiPlanerFacadeTestParameter planerFacadeTestParameter;

	private BCiAbstractPlanerFacade getPlanerFacade() {
		return fbcVfwPlanerFacade2021;
	}

	/**
	 * Constructs {@link com.bcpraha.prj.hdsm.bl.facade.planer.fbcvfwplaner.BCtcFbcVfwPlanerFacadeTest}
	 *
	 * @param aPlanerFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsPlanerFacadeTestParameterProvider.class)
	public BCtcFbcVfwPlanerFacadeTest(BCiPlanerFacadeTestParameter aPlanerFacadeTestParameter) {
		super();
		planerFacadeTestParameter = aPlanerFacadeTestParameter;
	}

	/**
	 * Test get full scheduler data
	 */
	@Test
	public void testGetPlanerData() {
		BCigdPlanerRequestITO request = new BCcgdPlanerRequestITO();
		request.setIdHaendler(planerFacadeTestParameter.getPlanerBenutzerTestParameter().getIdHaendler());
		/* LPTASK ladislav.nagy 19.10.2021 12:52  Solve testing of individual years, also in other planers. Now we have one data provider providing only the year 2020. */
		request.setJahr(2021 /*planerFacadeTestParameter.getPlanerDetailTestParameter().getRequestJahre()*/);
		BCiOutputDataObject data = fbcVfwPlanerFacade2021.getPlanerData(request);
		Assert.assertNotNull(data);
//		data = fbcVfwPlanerFacade2022.getPlanerData(request);
//		Assert.assertNotNull(data);
	}

	/**
	 * Test get supported years
	 */
	@Test
	public void testGetSupportedYears() {
		List<Integer> supportedYears = getPlanerFacade().getSupportedJahre();
		Assert.assertTrue(supportedYears.size() > 0);
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return planerFacadeTestParameter;
	}

	@Test(enabled = false)
	public void testCreateFbcVfwPlanerReportSync() {
		Long documentId = fbcVfwPlanerFacade2021.createFbcVfwPlanerReportSync(2021);
		BCcDokumentEO documentEO = documentCore.getDocument(documentId);
		Assert.assertNotNull(documentEO);
	}
}
