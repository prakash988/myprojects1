package com.bcpraha.prj.hdsm.bl.facade.retailforecast;

import java.util.ArrayList;
import java.util.Iterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnForecastGeoTyp;
import com.bcpraha.prj.hdsm.bl.common.system.BCsTestBenutzerHelper;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCcgdPortletForecastGraphParamsITO;
import com.bcpraha.prj.hdsm.common.to.retailforecast.BCiPortletForecastGraphParamsITO;

/**
 * <p>
 * Title: {@link BCtcRetailForecastPortletFacadeTest}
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
 * @author vaclav.pustejovsky
 * @date 27.01.2021 8:29
 */
public class BCtcRetailForecastPortletFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiRetailForecastPortletFacade retailForecastPortletFacade;

	private final BCiCommonTestParameter retailForecastTextParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		parameterBag.add(new BCcRetailForecastTextParameter(BCsTestBenutzerHelper.SYSTEM_ADMINISTRATOR));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcRetailforecastFacadeTest}
	 *
	 * @param aTaskTestParameter Test patameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcRetailForecastPortletFacadeTest(BCiCommonTestParameter aTaskTestParameter) {
		super();
		retailForecastTextParameter = aTaskTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return retailForecastTextParameter;
	}

	@Test
	public void testAll()
	{
		var t = retailForecastPortletFacade.getAlleStichtageList();
		var t2 = retailForecastPortletFacade.getRegionList();
		var t3 = retailForecastPortletFacade.getBasicInfo();
		var t4 = retailForecastPortletFacade.getGeoTypeList();
		var t5 = retailForecastPortletFacade.getDistriktForStichtagList(4L);

		var input = new BCcgdPortletForecastGraphParamsITO();
		input.setIdRFStichtag(4L);
		input.setIdDistrikt(null);
		input.setIdRegion(null);
		input.setGeoTyp(BCnForecastGeoTyp.HAENDLERNETZ_GESAMT);

		var list = retailForecastPortletFacade.getGraphBarList(input);
		Assert.assertTrue(list != null);
	}
}
