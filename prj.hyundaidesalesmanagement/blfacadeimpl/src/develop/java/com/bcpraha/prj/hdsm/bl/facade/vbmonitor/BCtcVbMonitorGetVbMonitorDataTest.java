package com.bcpraha.prj.hdsm.bl.facade.vbmonitor;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonConsts;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;
import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.common.system.BCsTestBenutzerHelper;
import com.bcpraha.prj.hdsm.bl.core.vbmonitor.BCiVbMonitorCore;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.hdsm.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorPeriodOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorRequestITO;

/**
 * <p>
 * Title: {@link BCtcVbMonitorGetVbMonitorDataTest}
 * </p>
 * <p>
 * Description: Test {@link BCcVbMonitorFacade#getVbMonitorData(BCiVbMonitorRequestITO)} method
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/21/2019 8:25 AM
 */
public class BCtcVbMonitorGetVbMonitorDataTest extends BCcAbstractCommonTransactionalFacadeTest {

	private final BCiVbMonitorGetVbMonitorDataTestParameter vbMonitorGetVbMonitorDataTestParameter;

	@Autowired
	private BCiVbMonitorCore vbMonitorCore;

	/**
	 * Constructor
	 *
	 * @param aVbMonitorGetVbMonitorDataTestParameter test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCtcVbMonitorGetVbMonitorDataTest.class)
	public BCtcVbMonitorGetVbMonitorDataTest(BCiVbMonitorGetVbMonitorDataTestParameter aVbMonitorGetVbMonitorDataTestParameter) {
		super();
		this.vbMonitorGetVbMonitorDataTestParameter = aVbMonitorGetVbMonitorDataTestParameter;
	}

	/**
	 * @return Test parameters
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		Date dateToBeTested = BCsCommonUtils.parseDate(
				"18.02.2019",
				"dd.MM.yyyy",
				BCsCommonConsts.DEFAULT_TIME_ZONE,
				BCsCommonConsts.DEFAULT_LOCALE);

		parameterBag.add(new BCcVbMonitorGetVbMonitorDataTestParameter(
				BCsTestBenutzerHelper.SYSTEM_ADMINISTRATOR,
				new BCcVbMonitorRequestTestParameter(
						BCsTestBenutzerHelper.SYSTEM_ADMINISTRATOR,
						new BCcVbMonitorBenutzerTestParameter(
								BCsFacadeTestUtils.createUserId(1L),
								11008L,
								Arrays.asList(BCnBenutzerRolle.SYS_ADM),
								780), 11008L, 2019),
				false,
				dateToBeTested,
				5,
				1,
				5,
				new BigDecimal(0),
				110,
				120,
				0,
				0));

		Date dateToBeTested1 = BCsCommonUtils.parseDate(
				"18.05.2019",
				"dd.MM.yyyy",
				BCsCommonConsts.DEFAULT_TIME_ZONE,
				BCsCommonConsts.DEFAULT_LOCALE);

		parameterBag.add(new BCcVbMonitorGetVbMonitorDataTestParameter(BCsTestBenutzerHelper.SYSTEM_ADMINISTRATOR,
				new BCcVbMonitorRequestTestParameter(
						BCsTestBenutzerHelper.SYSTEM_ADMINISTRATOR,
						new BCcVbMonitorBenutzerTestParameter(
								BCsFacadeTestUtils.createUserId(1L),
								11037L,
								Arrays.asList(BCnBenutzerRolle.SYS_ADM),
								780), 11037L, 2019),
				true,
				dateToBeTested1,
				0, // was 3 (before 13.01.2020)
				1,
				5,
				new BigDecimal(0), //setScale(2, RoundingMode.HALF_UP), // was 1.70 (before 13.01.2020)
				130,
				130,
				2, // was 1
				0)); // was 1

		return parameterBag.getData();
	}

	/**
	 * Test Calculation of VbMonitor Data
	 */
	@Test
	public void testGetVbMonitorDataCalculation() {

		BCiVbMonitorRequestTestParameter requestTestParamete = vbMonitorGetVbMonitorDataTestParameter.getVbMonitorRequestTestParameter();

		BCiVbMonitorOTO vbMonitorData = vbMonitorCore.calculateStufe(
				vbMonitorGetVbMonitorDataTestParameter.getDateToBeTested(),
				requestTestParamete.getJahr(),
				requestTestParamete.getIdHaendler());
		BCiVbMonitorPeriodOTO vbMonitorPeriod = vbMonitorData.getVbMonitorPeriods().get(
				vbMonitorGetVbMonitorDataTestParameter.getCurrentPeriodIndex());

		Assert.assertEquals(
				vbMonitorData.getSicherheitsstufeStatus(),
				vbMonitorGetVbMonitorDataTestParameter.getExpectedSicherheitsstufeStatus());
		Assert.assertEquals(vbMonitorData.getRowIndexToSelect(), vbMonitorGetVbMonitorDataTestParameter.getExpectedRowIndex());
		Assert.assertEquals(vbMonitorData.getJvzVereinbart(), vbMonitorGetVbMonitorDataTestParameter.getJvzVereinbart());
		Assert.assertEquals(vbMonitorData.getJvzVorschlag(), vbMonitorGetVbMonitorDataTestParameter.getJvzVorschlag());
		Assert.assertEquals(vbMonitorData.getVbMonitorPeriods().size(), vbMonitorGetVbMonitorDataTestParameter.getVbMonitorPeriodsCount());
		Assert.assertEquals(vbMonitorPeriod.getColumnIndexToSelect(), vbMonitorGetVbMonitorDataTestParameter.getExpectedColumnIndex());
		Assert.assertEquals(vbMonitorPeriod.getBonussatz(), vbMonitorGetVbMonitorDataTestParameter.getExpectedBonus());
		Assert.assertEquals(vbMonitorPeriod.getSteigernAufList().size(), vbMonitorGetVbMonitorDataTestParameter.getExpectedSteigernAufCount());
	}

	/**
	 * Gets description of the test parameter used for current test methods
	 *
	 * @return the test parameter description
	 */
	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return vbMonitorGetVbMonitorDataTestParameter;
	}
}
