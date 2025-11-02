package com.bcpraha.prj.hdsm.bl.facade.planer.fbcvfwplaner;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCiDataObject;
import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCiPlanerFacadeTestParameter;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCsPlanerFacadeTestParameterProvider;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPortletRequestITO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCigdPortletRequestITO;

/**
 * <p>
 * Title: {@link BCtcFbcVfwPlanerPortletFacade}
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
 * @date 19.10.2021 12:46
 */
public class BCtcFbcVfwPlanerPortletFacade extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiFbcVfwPlanerPortletFacade fbcVfwPlanerPortletFacade;

	private BCiPlanerFacadeTestParameter planerFacadeTestParameter;

	/**
	 * Constructs {@link BCtcFbcVfwPlanerFacadeTest}
	 *
	 * @param aPlanerFacadeTestParameter Test parameter
	 */

	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsPlanerFacadeTestParameterProvider.class)
	public BCtcFbcVfwPlanerPortletFacade(BCiPlanerFacadeTestParameter aPlanerFacadeTestParameter) {
		super();
		planerFacadeTestParameter = aPlanerFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return planerFacadeTestParameter;
	}

	/**
	 * Test get portlet basic info
	 */
	@Test
	public void testGetPortletBasicInfo() {
		BCiPortletBasicInfoOTO portletBasicInfo = fbcVfwPlanerPortletFacade.getPortletBasicInfo();
		Assert.assertNotNull(portletBasicInfo);
	}

	/**
	 * Test get portlet data
	 */
	@Test
	public void testGetPortletData() {
		BCigdPortletRequestITO portletRequestITO = new BCcgdPortletRequestITO();
		portletRequestITO.setIdHaendler(planerFacadeTestParameter.getPlanerBenutzerTestParameter().getIdHaendler());
		BCiDataObject portletDataOTO = fbcVfwPlanerPortletFacade.getPortletData(portletRequestITO);
		Assert.assertNotNull(portletDataOTO);
	}

}
