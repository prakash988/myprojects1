package com.bcpraha.prj.psafs.bl.facade.session;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiPortletInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiUserLoginDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiUserSessionInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCnPortletType;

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
 * @version $Rev$
 * @date 5.2.2013 22:08:04
 */
public class BCtcSessionFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiSessionFacade sessionFacade;

	private final BCiSessionTestParameter sessionTestParameter;

	/**
	 * Constructs {@link BCtcSessionFacadeTest}
	 *
	 * @param aSessionTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsSessionFacadeTestParameterProvider.class)
	public BCtcSessionFacadeTest(BCiSessionTestParameter aSessionTestParameter) {
		super();
		sessionTestParameter = aSessionTestParameter;
	}

	/**
	 * Tests {@link BCiSessionFacade#getUserSessionInfo()}
	 */
	@Test
	public void testGetUserLoginData() {
		BCiUserLoginDataOTO loginData = sessionFacade.getUserLoginData(null, null);
		Assert.assertNotNull(loginData);
	}

	/**
	 * Tests {@link BCiSessionFacade#getUserSessionInfo()}
	 */
	@Test
	public void testGetUserSessionInfo() {

		BCiUserSessionInfoOTO userSessionInfoTO = sessionFacade.getUserSessionInfo();
		Assert.assertNotNull(userSessionInfoTO);

		Assert.assertEquals(userSessionInfoTO.getDisplayName(), sessionTestParameter.getExpectedDisplayName());

		List<BCnPortletType> portletList = new ArrayList<>();
		BCiPortletInfoOTO[][] portletLayout = userSessionInfoTO.getPortletLayout();
		Assert.assertNotNull(portletLayout);
		for (BCiPortletInfoOTO[] portlets : portletLayout) {
			for (BCiPortletInfoOTO portletInfoOTO : portlets) {
				Assert.assertNotNull(portletInfoOTO);

				BCnPortletType portletType = portletInfoOTO.getPortletType();
				Assert.assertNotNull(portletType);
				portletList.add(portletType);
			}
		}

		Assert.assertEquals(portletList, sessionTestParameter.expectedPortletList());
		if (sessionTestParameter.isExpectedSystemMessage()) {
			Assert.assertNotNull(userSessionInfoTO.getSystemMessage());
		}
		else {
			Assert.assertNull(userSessionInfoTO.getSystemMessage());
		}
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return sessionTestParameter;
	}

}
