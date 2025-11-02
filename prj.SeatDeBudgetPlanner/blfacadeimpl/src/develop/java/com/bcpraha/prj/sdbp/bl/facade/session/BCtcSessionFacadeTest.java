package com.bcpraha.prj.sdbp.bl.facade.session;

import java.util.Iterator;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCiUserSessionInfoOTO;

/**
 * <p>
 * Title: {@link BCtcSessionFacadeTest}
 * </p>
 * <p>
 * Description: Session facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1212 $
 * @date 5.2.2013 22:08:04
 */
public class BCtcSessionFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiSessionFacade sessionFacade;

	private final BCiSessionTestParameter sessionTestParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		parameterBag.add(new BCcSessionTestParameter(BCsTestUserHelper.ADMINISTRATOR_BROWN, "Markus Brown (Administrativer Vollzugriff)"));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcSessionFacadeTest}
	 *
	 * @param aSessionTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcSessionFacadeTest(BCiSessionTestParameter aSessionTestParameter) {
		super();
		sessionTestParameter = aSessionTestParameter;
	}

	/**
	 * Tests {@link BCiSessionFacade#getUserSessionInfo()}
	 */
	@Test
	public void testGetUserSessionInfo() {
		BCiUserSessionInfoOTO userSessionInfoTO = sessionFacade.getUserSessionInfo();
		Assert.assertNotNull(userSessionInfoTO);
		Assert.assertEquals(userSessionInfoTO.getDisplayName(), sessionTestParameter.getExpectedDisplayName());
	}

	/**
	 * Tests {@link BCiSessionFacade#getCurrentUserDisplayName()}
	 */
	@Test
	public void testGetCurrentUserDisplayName() {

		String userDisplayName = sessionFacade.getCurrentUserDisplayName();
		Assert.assertEquals(userDisplayName, sessionTestParameter.getExpectedDisplayName());
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return sessionTestParameter;
	}

}
