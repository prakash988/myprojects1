	package com.bcpraha.prj.hdsm.bl.facade.system;

import java.util.Iterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCsTestBenutzerHelper;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.hdsm.common.to.system.BCcgdNachrichtITO;
import com.bcpraha.prj.hdsm.common.to.system.BCiNachrichtITO;
import com.bcpraha.prj.hdsm.common.to.system.BCiNachrichtOTO;

/**
 * <p>
 * Title: {@link BCtcNachrichtFacadeTest}
 * </p>
 * <p>
 * Description: BCtcNachrichtFacadeTest
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 7/1/2020 9:52 AM
 */
public class BCtcNachrichtFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiNachrichtFacade nachrichtFacade;

	private final BCiCommonTestParameter nachrichtTextParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		parameterBag.add(new BCcNachrichtTextParameter(BCsTestBenutzerHelper.SYSTEM_ADMINISTRATOR));

		return parameterBag.getData();
	}


	/**
	 * Constructs {@link BCtcSystemFacadeTest}
	 *
	 * @param aTaskTestParameter Test patameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcNachrichtFacadeTest(BCiCommonTestParameter aTaskTestParameter) {
		super();
		nachrichtTextParameter = aTaskTestParameter;
	}


	/**
	 * Test {@link BCiNachrichtFacade#getHomeNachricht()}
	 */
	@Test
	public void testGetHomeNachricht() {
		String message = nachrichtFacade.getHomeNachricht();
		Assert.assertTrue(message == null || !message.isEmpty());
	}

	/**
	 * Test {@link BCiNachrichtFacade#getNachricht()}
	 */
	@Test
	public void testGetNachricht() {
		BCiNachrichtOTO result = nachrichtFacade.getNachricht();

		Assert.assertNotNull(result);
	}

	/**
	 * Test {@link BCiNachrichtFacade#saveNachricht(BCiNachrichtITO)} ()}
	 */
	@Test
	public void testSaveNachricht() {
		BCiNachrichtOTO oto = nachrichtFacade.getNachricht();
		BCcgdNachrichtITO ito = new BCcgdNachrichtITO();
		ito.setIdNachricht(oto.getIdNachricht());
		ito.setIstHomeNachricht(oto.getIstHomeNachricht());
		ito.setNachrichtText("New test message!");
		nachrichtFacade.saveNachricht(ito);

		BCiNachrichtOTO oto2 = nachrichtFacade.getNachricht();
		Assert.assertTrue(oto2.getNachrichtText().equals(ito.getNachrichtText()));
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return nachrichtTextParameter;
	}
}
