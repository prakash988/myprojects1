package com.bcpraha.prj.hdsm.bl.facade.session;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.test.context.ContextConfiguration;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.lib.customers.hyundaide.sso.BCxHyundaideSsoServiceBusinessException;
import com.bcpraha.lib.customers.hyundaide.sso.BCxHyundaideSsoServiceConnectionException;
import com.bcpraha.lib.customers.hyundaide.sso.enums.BCnHyundaideSsoApplication;
import com.bcpraha.lib.customers.hyundaide.sso.enums.BCnHyundaideSsoUserRole;
import com.bcpraha.lib.customers.hyundaide.sso.user.BCiHyundaideSsoUserProfile;
import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.sso.BCiSsoBenutzerResolver;
import com.bcpraha.prj.hdsm.bl.common.system.BCsTestBenutzerHelper;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.hdsm.common.to.session.BCnPortletType;

/**
 * <p>
 * Title: {@link BCtcHyundaiSsoServiceTest}
 * </p>
 * <p>
 * Description: Test class for Hyundai SSO service.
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
@ContextConfiguration(locations = {
		"classpath*:application-facade-test-config-for-sso-service.xml"
})
public class BCtcHyundaiSsoServiceTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiSessionFacade sessionFacade;

	@Autowired
	@Qualifier("hyundaiSsoService")
	private BCiSsoBenutzerResolver ssoService;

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
		// SUPERVISOR

		// [0]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestBenutzerHelper.SYSTEM_ADMINISTRATOR,
				"Marcus Brown",
				managementPortletTypes,
				false,
				"devhash",
				null));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcHyundaiSsoServiceTest}
	 *
	 * @param aSessionTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcHyundaiSsoServiceTest(BCiSessionTestParameter aSessionTestParameter) {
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
	 * Test if Hyundai SSO service is used.
	 */
	@Test
	public void testHyundaiSsoServiceActivation() {
		boolean isHyundaiSso = sessionFacade.isHyundaiSso();
		Assert.assertTrue(isHyundaiSso);
	}

	/**
	 * Basic test of SOAP SSO service in Hyundai whether we can at least use the service.
	 * By using special testing SSO ticket "devhash" we should be able to resolve user profile. Test will check just some of the basic user
	 * profile data - values for test where taken from {@link com.bcpraha.lib.customers.hyundaide.sso.BCtcHyundaideSsoSoapServiceClientOnHyundaideWsTest}
	 *
	 * @throws BCxHyundaideSsoServiceBusinessException exception thrown from SSO library
	 * @throws BCxHyundaideSsoServiceConnectionException exception thrown from SSO library
	 */
	@Test
	public void testSsoBenutzerResolver() throws BCxHyundaideSsoServiceBusinessException, BCxHyundaideSsoServiceConnectionException {
		BCiHyundaideSsoUserProfile userProfile = ssoService.resolveUserProfile(
				BCnHyundaideSsoApplication.KDS_SMS,
				sessionTestParameter.getSsoTicket());
		Assert.assertNotNull(userProfile);

		Assert.assertEquals(userProfile.getDealerCode(), Integer.valueOf(1006));
		Assert.assertEquals(userProfile.getPortalUserId(), "00002");

		List<BCnHyundaideSsoUserRole> roleList = Arrays.asList(
				BCnHyundaideSsoUserRole.GESCHAEFTSFUEHRUNG,
				BCnHyundaideSsoUserRole.VERKAUF_MANAGER,
				BCnHyundaideSsoUserRole.VERKAUF_LEITER);
		List<BCnHyundaideSsoUserRole> userRoleList = Arrays.asList(userProfile.getUserRoles());
		for (BCnHyundaideSsoUserRole role : roleList) {
			Assert.assertTrue(userRoleList.contains(role));
		}

	}

	/**
	 * Test for the whole login process (SSO).
	 *
	 * There is a special test user supported by the SSO-WebService. The SSO-WebService is accessible from Baader network.
	 */
	@Test
	public void testSsoLoginWithHyundaiService() {

		Long idAuthenticatedBenutzer = sessionFacade.authenticateBenutzer(sessionTestParameter.getSsoTicket());
		Assert.assertNotNull(idAuthenticatedBenutzer);
	}

}
