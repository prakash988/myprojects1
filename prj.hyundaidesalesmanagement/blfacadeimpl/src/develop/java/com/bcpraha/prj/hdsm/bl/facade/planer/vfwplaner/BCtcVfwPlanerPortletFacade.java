package com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner;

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
 * Title: {@link BCtcVfwPlanerPortletFacade}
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
 * @date 02.05.2020 13:31
 */
public class BCtcVfwPlanerPortletFacade extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiVfwPlanerPortletFacade vfwPlanerPortletFacade;

	private BCiPlanerFacadeTestParameter planerFacadeTestParameter;

	/**
	 * Constructs {@link BCtcVfwPlanerFacadeTest}
	 *
	 * @param aPlanerFacadeTestParameter Test parameter
	 */

	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsPlanerFacadeTestParameterProvider.class)
	public BCtcVfwPlanerPortletFacade(BCiPlanerFacadeTestParameter aPlanerFacadeTestParameter) {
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
		BCiPortletBasicInfoOTO portletBasicInfo = vfwPlanerPortletFacade.getPortletBasicInfo();
		Assert.assertNotNull(portletBasicInfo);
	}

	/**
	 * Test get portlet data
	 */
	@Test
	public void testGetPortletData() {
		BCigdPortletRequestITO portletRequestITO = new BCcgdPortletRequestITO();
		portletRequestITO.setIdHaendler(planerFacadeTestParameter.getPlanerBenutzerTestParameter().getIdHaendler());
		BCiDataObject portletDataOTO = vfwPlanerPortletFacade.getPortletData(portletRequestITO);
		Assert.assertNotNull(portletDataOTO);
	}

}
