package com.bcpraha.prj.hdsm.bl.facade.bluelinkaktivierungsrate;

import static com.bcpraha.prj.hdsm.bl.common.bluelinkaktivierungsrate.BCnBluelinkAktivierungsratePortletFilteringEntity.HAENDLERNETZ_GESAMT;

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
import com.bcpraha.prj.hdsm.bl.common.bluelinkaktivierungsrate.BCnBluelinkAktivierungsrateColumnTyp;
import com.bcpraha.prj.hdsm.bl.common.bluelinkaktivierungsrate.BCnBluelinkAktivierungsratePortletFilteringEntity;
import com.bcpraha.prj.hdsm.bl.common.bluelinkaktivierungsrate.BCnShowDelivered;
import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCsTestBenutzerHelper;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.hdsm.bl.facade.retailforecast.BCcRetailForecastTextParameter;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCcgdBluelinkAktivierungsrateFahrzeugeFilterITO;
import com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate.BCiBluelinkAktivierungsrateBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.grid.BCcgdHdsmDataFilterITO;

/**
 * <p>
 * Title: {@link BCtcBluelinkAktivierungsrateFacadeTest}
 * </p>
 * <p>
 * Description: BluelinkAktivierungsrateFacade test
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
public class BCtcBluelinkAktivierungsrateFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	private final BCiCommonTestParameter bluelinkaktivierungsrateTextParameter;
	@Autowired
	private BCiBluelinkAktivierungsrateFacade bluelinkAktivierungsrateFacade;

	/**
	 * Constructs {@link BCtcBluelinkAktivierungsrateFacadeTest}
	 *
	 * @param aTaskTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcBluelinkAktivierungsrateFacadeTest(BCiCommonTestParameter aTaskTestParameter) {
		super();
		bluelinkaktivierungsrateTextParameter = aTaskTestParameter;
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
		return bluelinkaktivierungsrateTextParameter;
	}

	/**
	 * testGetPortletBasicInfo
	 */
	@Test
	public void testGetPortletBasicInfo() {

		var portletInfo = bluelinkAktivierungsrateFacade.getPortletBasicInfo();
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
		bluelinkAktivierungsrateFacade.getPortletData(
				null,
				null,
				null,
				null);
	}

	/**
	 * testPortletData with zero values
	 */
	@Test()
	public void testPortletDataZero() {

		Date statusDatum = new GregorianCalendar(2023, Calendar.JUNE, 22).getTime();
		var oto = bluelinkAktivierungsrateFacade.getPortletData(
				HAENDLERNETZ_GESAMT,
				statusDatum,
				BCnShowDelivered.SHOW_ALL,
				null);
		Assert.assertTrue(oto.isSmartDataObjectValid());
		Assert.assertNotNull(oto);

		oto = bluelinkAktivierungsrateFacade.getPortletData(
				BCnBluelinkAktivierungsratePortletFilteringEntity.DISTRIKT,
				statusDatum,
				BCnShowDelivered.SHOW_ALL,
				"10");
		Assert.assertTrue(oto.isSmartDataObjectValid());
		Assert.assertNotNull(oto);

		oto = bluelinkAktivierungsrateFacade.getPortletData(
				BCnBluelinkAktivierungsratePortletFilteringEntity.REGION,
				statusDatum,
				BCnShowDelivered.SHOW_ALL,
				"1");
		Assert.assertTrue(oto.isSmartDataObjectValid());
		Assert.assertNotNull(oto);

		oto = bluelinkAktivierungsrateFacade.getPortletData(
				BCnBluelinkAktivierungsratePortletFilteringEntity.HAENDLER,
				statusDatum,
				BCnShowDelivered.SHOW_ALL,
				"1");
		Assert.assertTrue(oto.isSmartDataObjectValid());
		Assert.assertNotNull(oto);

		// should be displaying 0 records and not throw an exception
		Date wrongStatusDatum = new GregorianCalendar(2023, Calendar.JUNE, 15).getTime();
		oto = bluelinkAktivierungsrateFacade.getPortletData(
				BCnBluelinkAktivierungsratePortletFilteringEntity.HAENDLER,
				wrongStatusDatum,
				BCnShowDelivered.SHOW_ALL,
				"1");
		Assert.assertTrue(oto.isSmartDataObjectValid());
		Assert.assertNotNull(oto);

		//zulassung
		Assert.assertEquals(oto.getTableData().get(0).getStufe1().getValue(), String.valueOf(0));
		Assert.assertEquals(oto.getTableData().get(0).getStufe2().getValue(), String.valueOf(0));

		//aktivierung
		Assert.assertEquals(oto.getTableData().get(1).getStufe1().getValue(), String.valueOf(0));
		Assert.assertEquals(oto.getTableData().get(1).getStufe2().getValue(), String.valueOf(0));

		//quote
		Assert.assertEquals(oto.getTableData().get(2).getStufe1().getValue(), String.valueOf(0f));
		Assert.assertEquals(oto.getTableData().get(2).getStufe2().getValue(), String.valueOf(0f));
		//soll
		Assert.assertEquals(
				oto.getTableData().get(3).getStufe1().getValue(),
				String.valueOf(bluelinkAktivierungsrateFacade.getSollStufe1Quote()));
		Assert.assertEquals(
				oto.getTableData().get(3).getStufe2().getValue(),
				String.valueOf(bluelinkAktivierungsrateFacade.getSollStufe2Quote()));

		//rows beyond table
		Assert.assertEquals(oto.getIstHdlzulKfzNichtAktiv().getValue(), String.valueOf(0));
		Assert.assertEquals(oto.getIstKunzulKfzNichtAktiv().getValue(), String.valueOf(0));
		Assert.assertEquals(oto.getIstKunzulAppNichtAktiv().getValue(), String.valueOf(0));
	}

	/**
	 * testPortletData
	 */
	@Test()
	public void testPortletData() {

		Date statusDatum = new GregorianCalendar(2023, Calendar.JUNE, 22).getTime();
		var oto = bluelinkAktivierungsrateFacade.getPortletData(
				HAENDLERNETZ_GESAMT,
				statusDatum,
				BCnShowDelivered.SHOW_ALL,
				"1");
		Assert.assertTrue(oto.isSmartDataObjectValid());
		Assert.assertNotNull(oto);

		//zulassung
		Assert.assertEquals(oto.getTableData().get(0).getStufe1().getValue(), String.valueOf(2251));
		Assert.assertEquals(oto.getTableData().get(0).getStufe2().getValue(), String.valueOf(1));

		//aktivierung
		Assert.assertEquals(oto.getTableData().get(1).getStufe1().getValue(), String.valueOf(923));
		Assert.assertEquals(oto.getTableData().get(1).getStufe2().getValue(), String.valueOf(0));

		//quote
		Assert.assertEquals(
				String.format("%.02f", Float.valueOf(oto.getTableData().get(2).getStufe1().getValue())),
				String.format("%.02f", 41f));
		Assert.assertEquals(
				String.format("%.02f", Float.valueOf(oto.getTableData().get(2).getStufe2().getValue())),
				String.format("%.02f", 0f));
		//soll
		Assert.assertEquals(
				oto.getTableData().get(3).getStufe1().getValue(),
				String.valueOf(bluelinkAktivierungsrateFacade.getSollStufe1Quote()));
		Assert.assertEquals(
				oto.getTableData().get(3).getStufe2().getValue(),
				String.valueOf(bluelinkAktivierungsrateFacade.getSollStufe2Quote()));

		//rows beyond table
		Assert.assertEquals(oto.getIstHdlzulKfzNichtAktiv().getValue(), String.valueOf(0));
		Assert.assertEquals(oto.getIstKunzulKfzNichtAktiv().getValue(), String.valueOf(0));
		Assert.assertEquals(oto.getIstKunzulAppNichtAktiv().getValue(), String.valueOf(1));
	}

	/**
	 * testGetDataForReport
	 */
	@Test
	public void testGetDataForReport() {
		Date statusDatum = new GregorianCalendar(2023, Calendar.JUNE, 22).getTime();
		var oto = bluelinkAktivierungsrateFacade.createReportAsync(statusDatum, BCnShowDelivered.SHOW_ALL);
		Assert.assertNotNull(oto);
	}

	/**
	 * testGetData
	 */
	@Test
	public void testGetData() {
		var oto = bluelinkAktivierungsrateFacade.getData(
				new GregorianCalendar(2023, Calendar.JUNE, 22).getTime(),
				BCnShowDelivered.SHOW_ALL);
		Assert.assertNotNull(oto);
	}

	/**
	 * Testing if the basic info returns the right count of possible values for status datum
	 */
	@Test
	public void testGetBasicInfo() {
		var info = bluelinkAktivierungsrateFacade.getBasicInfo();
		testInfo(info);

	}

	private void testInfo(BCiBluelinkAktivierungsrateBasicInfoOTO aInfo) {
		List<Date> possibleValues = aInfo.getPossibleValues();
		Assert.assertEquals(possibleValues.size(), 2);
		Assert.assertEquals(aInfo.getShowDeliveredDefault(), BCnShowDelivered.SHOW_ONLY_DELIVERED);
	}

	/**
	 * testGetFahrzeugeBrowseView
	 */
	@Test
	public void testGetFahrzeugeBrowseView() {
		BCcgdBluelinkAktivierungsrateFahrzeugeFilterITO filterObj = new BCcgdBluelinkAktivierungsrateFahrzeugeFilterITO();

		filterObj.setStatusDatum(java.sql.Date.valueOf(LocalDate.of(2023, 6, 22)));
		filterObj.setIdHaendler(11858L);
		filterObj.setIdRegion(1L);
		filterObj.setIdDistrikt(1L);
		filterObj.setShowOnlyDelivered(BCnShowDelivered.SHOW_ALL);
		filterObj.setColumnType(BCnBluelinkAktivierungsrateColumnTyp.STUFE1_ZULASSUNG);

		BCcgdHdsmDataFilterITO dataFilter = new BCcgdHdsmDataFilterITO();
		var oto = bluelinkAktivierungsrateFacade.getFahrzeugeBrowseView(dataFilter, filterObj);
		Assert.assertNotNull(oto);
		Assert.assertEquals(oto.getTotalCount(), Long.valueOf(4L));

		filterObj.setColumnType(BCnBluelinkAktivierungsrateColumnTyp.STUFE1_AKTIVIERUNG);
		oto = bluelinkAktivierungsrateFacade.getFahrzeugeBrowseView(dataFilter, filterObj);
		Assert.assertNotNull(oto);
		Assert.assertEquals(oto.getTotalCount(), Long.valueOf(2L));

		filterObj.setColumnType(BCnBluelinkAktivierungsrateColumnTyp.STUFE2_ZULASSUNG);
		oto = bluelinkAktivierungsrateFacade.getFahrzeugeBrowseView(dataFilter, filterObj);
		Assert.assertNotNull(oto);
		Assert.assertEquals(oto.getTotalCount(), Long.valueOf(1L));
	}

}
