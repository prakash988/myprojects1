package com.bcpraha.prj.hdsm.bl.facade.penetrationsRate;

import static com.bcpraha.prj.hdsm.bl.common.penetrationsRate.BCnPenetrationsRatePortletFilteringEntity.HAENDLERNETZ_GESAMT;

import java.time.LocalDate;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.List;

import javax.validation.ConstraintViolationException;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.penetrationsRate.BCnPenetrationsRateColumnTyp;
import com.bcpraha.prj.hdsm.bl.common.penetrationsRate.BCnPenetrationsRatePortletFilteringEntity;
import com.bcpraha.prj.hdsm.bl.common.system.BCsTestBenutzerHelper;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.hdsm.bl.facade.retailforecast.BCcRetailForecastTextParameter;
import com.bcpraha.prj.hdsm.common.to.grid.BCcgdHdsmDataFilterITO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCcgdPenetrationsRateFahrzeugeFilterITO;
import com.bcpraha.prj.hdsm.common.to.penetrationsRate.BCiPenetrationsRateBasicInfoOTO;

/**
 * <p>
 * Title: {@link BCtcPenetrationsRateFacadeTest}
 * </p>
 * <p>
 * Description: PenetrationsRateFacade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author radka.kolembusova
 * @date 29.06.2023
 */
public class BCtcPenetrationsRateFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	private final BCiCommonTestParameter penetrationsRateTextParameter;
	@Autowired
	private BCiPenetrationsRateFacade penetrationsRateFacade;

	/**
	 * Constructs {@link BCtcPenetrationsRateFacadeTest}
	 *
	 * @param aTaskTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcPenetrationsRateFacadeTest(BCiCommonTestParameter aTaskTestParameter) {
		super();
		penetrationsRateTextParameter = aTaskTestParameter;
	}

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

//	/**
//	 * Gets test data provider
//	 *
//	 * @return test data provider
//	 */
//	@DataProvider(name = "dataHDL")
//	public static Iterator<Object[]> dataHDL() {
//
//		BCiTestParameterBag parameterBag = new BCcTestParameterBag();
//
//		parameterBag.add(new BCcRetailForecastTextParameter(BCsTestBenutzerHelper.DEALER));
//
//		return parameterBag.getData();
//	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return penetrationsRateTextParameter;
	}

	/**
	 * testGetPortletBasicInfo
	 */
	@Test
	public void testGetPortletBasicInfo() {

		var portletInfo = penetrationsRateFacade.getPortletBasicInfo();
		Assert.assertTrue(portletInfo.isSmartDataObjectValid());
		Assert.assertNotNull(portletInfo);

		var basicInfo = portletInfo.getBasicInfo();
		testInfo(basicInfo);

		Assert.assertEquals(portletInfo.getDefaultValueForFirstComponent(), HAENDLERNETZ_GESAMT);
		Assert.assertNull(portletInfo.getDefaultValueForSecondComponent());
		Assert.assertEquals(portletInfo.getFirstComponentPermissionLevel(), BCnPermissionLevel.ENABLED);
		portletInfo.getSecondComponentPermissionLevels().forEach(item -> {
			if (item.getId() == HAENDLERNETZ_GESAMT)
				Assert.assertEquals(item.getText(), BCnPermissionLevel.HIDDEN);
			else
				Assert.assertEquals(item.getText(), BCnPermissionLevel.ENABLED);
		});

	}


	/**
	 * testPortletData with null values
	 */
	@Test(expectedExceptions = ConstraintViolationException.class)
	public void testPortletDataNull() {
		//null values
		penetrationsRateFacade.getPortletData(
				null,
				null,
				null);
	}

	/**
	 * testPortletData with zero values
	 */
	@Test()
	public void testPortletDataZero() {

		Date statusDatum = new GregorianCalendar(2023, Calendar.SEPTEMBER, 7).getTime();
		var oto = penetrationsRateFacade.getPortletData(
				HAENDLERNETZ_GESAMT,
				statusDatum,
				null);
		Assert.assertTrue(oto.isSmartDataObjectValid());
		Assert.assertNotNull(oto);

		oto = penetrationsRateFacade.getPortletData(
				BCnPenetrationsRatePortletFilteringEntity.DISTRIKT,
				statusDatum,
				"10");
		Assert.assertTrue(oto.isSmartDataObjectValid());
		Assert.assertNotNull(oto);

		oto = penetrationsRateFacade.getPortletData(
				BCnPenetrationsRatePortletFilteringEntity.REGION,
				statusDatum,
				"1");
		Assert.assertTrue(oto.isSmartDataObjectValid());
		Assert.assertNotNull(oto);

		oto = penetrationsRateFacade.getPortletData(
				BCnPenetrationsRatePortletFilteringEntity.HAENDLER,
				statusDatum,
				"1");
		Assert.assertTrue(oto.isSmartDataObjectValid());
		Assert.assertNotNull(oto);

		// should be displaying 0 records and not throw an exception
		Date wrongStatusDatum = new GregorianCalendar(2023, Calendar.JUNE, 15).getTime();
		oto = penetrationsRateFacade.getPortletData(
				BCnPenetrationsRatePortletFilteringEntity.HAENDLER,
				wrongStatusDatum,
				"1");
		Assert.assertTrue(oto.isSmartDataObjectValid());
		Assert.assertNotNull(oto);
	}

	/**
	 * testPortletData
	 */
	@Test()
	public void testPortletData() {

		Date statusDatum = new GregorianCalendar(2023, Calendar.JUNE, 22).getTime();
		var oto = penetrationsRateFacade.getPortletData(
				HAENDLERNETZ_GESAMT,
				statusDatum,
				"1");
		Assert.assertTrue(oto.isSmartDataObjectValid());
		Assert.assertNotNull(oto);
	}

	/**
	 * testGetDataForReport
	 */
	@Test
	public void testGetDataForReport() {
		Date statusDatum = new GregorianCalendar(2023, Calendar.SEPTEMBER, 7).getTime();
		var oto = penetrationsRateFacade.createReportAsync(statusDatum);
		Assert.assertNotNull(oto);
	}

	/**
	 * testGetData
	 */
	@Test
	public void testGetData() {
		var oto = penetrationsRateFacade.getData(
				new GregorianCalendar(2023, Calendar.SEPTEMBER, 7).getTime());
		Assert.assertNotNull(oto);
	}

	/**
	 * Testing if the basic info returns the right count of possible values for status datum
	 */
	@Test
	public void testGetBasicInfo() {
		var info = penetrationsRateFacade.getBasicInfo();
		testInfo(info);

	}

	private void testInfo(BCiPenetrationsRateBasicInfoOTO aInfo) {
		List<Date> possibleValues = aInfo.getPossibleValues();
		Assert.assertEquals(possibleValues.size(), 1);
	}

	/**
	 * testGetFahrzeugeBrowseView
	 */
	@Test
	public void testGetFahrzeugeBrowseView() {
		BCcgdPenetrationsRateFahrzeugeFilterITO filterObj = new BCcgdPenetrationsRateFahrzeugeFilterITO();

		filterObj.setStatusDatum(java.sql.Date.valueOf(LocalDate.of(2023, 9, 7)));
		filterObj.setIdHaendler(11035L);
		filterObj.setIdRegion(1L);
		filterObj.setIdDistrikt(1L);
		filterObj.setColumnType(BCnPenetrationsRateColumnTyp.GESAMT);

		BCcgdHdsmDataFilterITO dataFilter = new BCcgdHdsmDataFilterITO();
		var oto = penetrationsRateFacade.getFahrzeugeBrowseView(dataFilter, filterObj);
		Assert.assertNotNull(oto);
		Assert.assertEquals(oto.getTotalCount(), Long.valueOf(99L));

		filterObj.setColumnType(BCnPenetrationsRateColumnTyp.FINANCE);
		oto = penetrationsRateFacade.getFahrzeugeBrowseView(dataFilter, filterObj);
		Assert.assertNotNull(oto);
		Assert.assertEquals(oto.getTotalCount(), Long.valueOf(56L));

		filterObj.setColumnType(BCnPenetrationsRateColumnTyp.LEASING);
		oto = penetrationsRateFacade.getFahrzeugeBrowseView(dataFilter, filterObj);
		Assert.assertNotNull(oto);
		Assert.assertEquals(oto.getTotalCount(), Long.valueOf(43L));
	}

}
