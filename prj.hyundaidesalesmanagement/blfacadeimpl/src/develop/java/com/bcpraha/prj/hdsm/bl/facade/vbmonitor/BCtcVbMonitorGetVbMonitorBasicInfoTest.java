package com.bcpraha.prj.hdsm.bl.facade.vbmonitor;

import java.util.Arrays;
import java.util.Iterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.common.system.BCsTestBenutzerHelper;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.hdsm.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCcgdVbMonitorRequestITO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.vbmonitor.BCiVbMonitorRequestITO;

/**
 * <p>
 * Title: {@link BCtcVbMonitorGetVbMonitorBasicInfoTest}
 * </p>
 * <p>
 * Description: Test: - {@link BCcVbMonitorFacade#getVbMonitorBasicInfo(BCiVbMonitorRequestITO)}
 * 										- {@link BCcVbMonitorFacade#getSupportedJahre()}
 * 										- {@link BCcVbMonitorFacade#getVbMonitorJvzEinstufungHistorie(Long, Integer)}
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 8/21/2019 9:23 AM
 */
public class BCtcVbMonitorGetVbMonitorBasicInfoTest extends BCcAbstractCommonTransactionalFacadeTest {

	private final BCiVbMonitorGetVbMonitorBasicInfoTestParameter vbMonitorBasicInfoTestParameter;

	@Autowired
	private BCiVbMonitorFacade vbMonitorFacade;

	/**
	 * Constructor
	 *
	 * @param aVbMonitorBasicInfoTestParameter test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCtcVbMonitorGetVbMonitorBasicInfoTest.class)
	public BCtcVbMonitorGetVbMonitorBasicInfoTest(BCiVbMonitorGetVbMonitorBasicInfoTestParameter aVbMonitorBasicInfoTestParameter) {
		super();
		this.vbMonitorBasicInfoTestParameter = aVbMonitorBasicInfoTestParameter;
	}

	/**
	 * @return Test parameters
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCiTestParameterBag parameterBag = new BCcTestParameterBag();
		parameterBag.add(new BCcVbMonitorGetVbMonitorBasicInfoTestTestParameter(
				BCsTestBenutzerHelper.SYSTEM_ADMINISTRATOR,
				new BCcVbMonitorRequestTestParameter(
						BCsTestBenutzerHelper.SYSTEM_ADMINISTRATOR,
						new BCcVbMonitorBenutzerTestParameter(
								BCsFacadeTestUtils.createUserId(1L),
								11006L,
								Arrays.asList(BCnBenutzerRolle.SYS_ADM),
								780), 11006L, 2019)));
		return parameterBag.getData();
	}

	/**
	 * Test basic info
	 */
	@Test(enabled = false)
	public void testGetVbMonitorBasicInfo() {
		BCiVbMonitorGetVbMonitorBasicInfoTestParameter requestTestParameter = vbMonitorBasicInfoTestParameter;
		BCcgdVbMonitorRequestITO request = new BCcgdVbMonitorRequestITO();
		request.setIdHaendler(requestTestParameter.getVbMonitorRequestTestParameter().getIdHaendler());
		request.setJahr(requestTestParameter.getVbMonitorRequestTestParameter().getJahr());
		BCiVbMonitorBasicInfoOTO basicInfo =  vbMonitorFacade.getVbMonitorBasicInfo(request);
		Assert.assertNotNull(basicInfo.getHaendlerBasicInfo().getJvz());
	}

	/**
	 * Get VB Monitor JVZ einstufung Historie
	 */
	@Test(enabled = false)
	public void testGetVbMonitorJvzEinstufungHisotry() {
		Assert.assertTrue(vbMonitorFacade.getVbMonitorJvzEinstufungHistorie(11006L, 2019).size() > 0);
	}

	/**
	 * Test get supported jahre for vb monitor
	 */
	@Test(enabled = false)
	public void testGetVbMonitorSupportedJahre() {
		Assert.assertTrue(vbMonitorFacade.getSupportedJahre().size() > 0);
	}

	/**
	 * Gets description of the test parameter used for current test methods
	 *
	 * @return the test parameter description
	 */
	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return vbMonitorBasicInfoTestParameter;
	}
}
