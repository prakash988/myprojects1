package com.bcpraha.prj.hdsm.bl.facade.session;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.test.BCiMethodCall;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCsTestBenutzerHelper;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.hdsm.common.to.session.BCnPortletType;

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
 * @author Stefan Felber
 * @version $Rev: 4434 $
 * @date 8.5.2019 22:08:04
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

		List<BCnPortletType> managementPortletTypes = Collections.emptyList();

		// [0]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestBenutzerHelper.SYSTEM_ADMINISTRATOR,
				"Marcus Brown",
				managementPortletTypes,
				false,
				"104DA5B910",
				null));

		// [1]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestBenutzerHelper.SYSTEM_ADMINISTRATOR,
				"",
				null,
				false,
				"INVALID_SSO_TICKET",
				BCxLocalizableException.class));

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

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return sessionTestParameter;
	}

	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	// TESTS
	////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

	/**
	 * Test if local SSO service is activated.
	 */
	@Test
	public void testLocalSsoServiceActivation() {
		boolean isHyundaiSso = sessionFacade.isHyundaiSso();
		Assert.assertFalse(isHyundaiSso);
	}

	/**
	 * Get list of SSO tickets stored in local SSO service.
	 */
	@Test
	public void testLocalSsoServiceUserTickets() {
		List<BCiKeyValueOTO> ssoTickets = sessionFacade.getSsoTickets();
		Assert.assertEquals(ssoTickets.size(), 5);
	}

	/**
	 * Get URL login page used in case of activated local SSO service.
	 */
	@Test
	public void testLocalSsoServiceURLLoginPage() {
		String urlLoginPage = sessionFacade.getUrlLoginPage();
		Assert.assertEquals(urlLoginPage, "/login.view");
	}

	/**
	 * Test for {@link BCiSessionFacade#isBenutzerLogged()}
	 *
	 * Test check if user is logged. After that, it will execute {@link BCiSessionFacade#logout()} and test again if method correctly return
	 * {@code false}.
	 */
	@Test
	public void testIsBenutzerLogged() {
		boolean benutzerLogged = sessionFacade.isBenutzerLogged();
		Assert.assertTrue(benutzerLogged);

		sessionFacade.logout();
		benutzerLogged = sessionFacade.isBenutzerLogged();
		Assert.assertFalse(benutzerLogged);
	}

	@Test
	public void testAuthenticateBenutzerWithLoginPassword() throws Exception {

		BCsAssert.assertMethodCall((BCiMethodCall<Void>) () -> {
			sessionFacade.authenticateBenutzer("invalidLogin", "invalidPasswd");
			return null;
		}, BCxLocalizableException.class);

		BCsAssert.assertMethodCall((BCiMethodCall<Void>) () -> {
			sessionFacade.authenticateBenutzer(sessionTestParameter.getBenutzer().getLoginName(), "invalidPasswd");
			return null;
		}, BCxLocalizableException.class);

		BCsAssert.assertMethodCall((BCiMethodCall<Void>) () -> {
			sessionFacade.authenticateBenutzer(
					sessionTestParameter.getBenutzer().getLoginName(),
					sessionTestParameter.getBenutzer().getPassword());
			return null;
		});
	}

	@Test
	public void testAuthenticateBenutzerWithSsoTicket() throws Exception {
		BCsAssert.assertMethodCall((BCiMethodCall<Void>) () -> {
			sessionFacade.authenticateBenutzer(sessionTestParameter.getSsoTicket());
			return null;
		}, sessionTestParameter.getExpectedException());
	}

	/**
	 * Tests {@link BCiSessionFacade#getBenutzerSessionInfo()}
	 */
//    @Test
//    public void testGetUserSessionInfo() {
//
//        BCiBenutzerSessionInfoOTO userSessionInfoTO = sessionFacade.getBenutzerSessionInfo();
//        Assert.assertNotNull(userSessionInfoTO);
//
//        Assert.assertEquals(userSessionInfoTO.getDisplayName(), sessionTestParameter.getExpectedDisplayName());
//
//        List<BCnPortletType> portletList = new ArrayList<>();
//        BCiPortletInfoOTO[][] portletLayout = userSessionInfoTO.getPortletLayout();
//        Assert.assertNotNull(portletLayout);
//        for (BCiPortletInfoOTO[] portlets : portletLayout) {
//            for (BCiPortletInfoOTO portletInfoOTO : portlets) {
//                Assert.assertNotNull(portletInfoOTO);
//
//                BCnPortletType portletType = portletInfoOTO.getPortletType();
//                Assert.assertNotNull(portletType);
//                portletList.add(portletType);
//            }
//        }
//
//        Assert.assertEquals(portletList, sessionTestParameter.expectedPortletList());
//        if (sessionTestParameter.isExpectedSystemMessage()) {
//            Assert.assertNotNull(userSessionInfoTO.getSystemMessage());
//        } else {
//            Assert.assertNull(userSessionInfoTO.getSystemMessage());
//        }
//    }

}
