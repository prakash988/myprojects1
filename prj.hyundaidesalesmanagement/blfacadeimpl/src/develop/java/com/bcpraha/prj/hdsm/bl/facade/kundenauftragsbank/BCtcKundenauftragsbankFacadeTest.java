package com.bcpraha.prj.hdsm.bl.facade.kundenauftragsbank;

import java.time.LocalTime;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank.BCnKundenauftragsbankNodeTyp;
import com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank.BCnKundenauftragsbankPortletFilteringEntity;
import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCsTestBenutzerHelper;
import com.bcpraha.prj.hdsm.bl.core.kundenauftragsbank.BCiKundenauftragsbankCore;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.hdsm.bl.facade.retailforecast.BCcRetailForecastTextParameter;

/**
 * <p>
 * Title: {@link BCtcKundenauftragsbankFacadeTest}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 02.11.2022 15:26
 */
public class BCtcKundenauftragsbankFacadeTest extends BCcAbstractCommonTransactionalFacadeTest  {

	@Autowired
	private BCiKundenauftragsbankFacade kundenauftragsbankFacade;

	private final BCiCommonTestParameter kundenauftragsbankTextParameter;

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
	 * Constructs {@link BCtcKundenauftragsbankFacadeTest}
	 *
	 * @param aTaskTestParameter Test patameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcKundenauftragsbankFacadeTest(BCiCommonTestParameter aTaskTestParameter) {
		super();
		kundenauftragsbankTextParameter = aTaskTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return kundenauftragsbankTextParameter;
	}

	@Test
	public void testGetData()
	{
		Object aSourceVSynExtKfzEO = 1;
		String result = ((aSourceVSynExtKfzEO == null)
				? ""
				: String.format("%s%s%s ", "BA0086 / 2022 / ", "CHASS177EPP425332 / ", "272224")
				+ String.format("%s", null));

		var oto = kundenauftragsbankFacade.getData(new Date());
		Assert.assertTrue(oto != null);
	}

	@Test
	public void testPortletData()
	{
		var oto = kundenauftragsbankFacade.getPortletData(BCnKundenauftragsbankPortletFilteringEntity.HAENDLERNETZ_GESAMT, null);

		oto = kundenauftragsbankFacade.getPortletData(BCnKundenauftragsbankPortletFilteringEntity.DISTRIKT, "10");

		oto = kundenauftragsbankFacade.getPortletData(BCnKundenauftragsbankPortletFilteringEntity.REGION, "1");

		Assert.assertTrue(oto != null);
	}

	@Test
	public void testGetDataForExport()
	{
		var oto = kundenauftragsbankFacade.getDataForExport(new Date());
		Assert.assertTrue(oto != null);
	}

}
