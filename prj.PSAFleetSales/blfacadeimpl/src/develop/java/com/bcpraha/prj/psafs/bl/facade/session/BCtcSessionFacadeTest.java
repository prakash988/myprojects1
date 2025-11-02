package com.bcpraha.prj.psafs.bl.facade.session;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiPortletInfoOTO;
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
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		List<BCnPortletType> managementPortletTypes = Arrays.asList(
				BCnPortletType.NEWS,
				BCnPortletType.CUSTOMERS,
				BCnPortletType.CUSTOMER_PERFORMANCE,
				BCnPortletType.CAR_BONUS_APPLICATIONS,
				BCnPortletType.CUSTOMER_CONTRACTS);

		// SUPERVISOR

		// [0]
		parameterBag.add(new BCcSessionTestParameter(BCsTestUserHelper.SUPERVISOR_PEUGEOT, "Marcus Brown", managementPortletTypes, true));

		// [1]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestUserHelper.SUPERVISOR_CITROEN,
				"Marcus Brown",
				managementPortletTypes,
				true));

		// KAM

		// [2]
		parameterBag.add(new BCcSessionTestParameter(BCsTestUserHelper.KING_PEUGEOT, "Ted King", managementPortletTypes, true));

		// [3]
		parameterBag.add(new BCcSessionTestParameter(BCsTestUserHelper.KING_CITROEN, "Ted King", managementPortletTypes, true));

		// MANAGEMENT

		// [4]
		parameterBag.add(new BCcSessionTestParameter(BCsTestUserHelper.TEKEDERELI_PEUGEOT, "Saban Tekedereli", managementPortletTypes, true));

		// [5]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestUserHelper.TEKEDERELI_CITROEN,
				"Saban Tekedereli",
				managementPortletTypes,
				true));

		// BACK OFFICE

		// [6]
		parameterBag.add(new BCcSessionTestParameter(BCsTestUserHelper.ASSMANN_PEUGEOT, "Daniela Assmann", managementPortletTypes, true));

		// [7]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestUserHelper.ASSMANN_CITROEN,
				"Daniela Assmann",
				managementPortletTypes,
				true));

		// HEAD OF KAM

		// [8]
		parameterBag.add(new BCcSessionTestParameter(BCsTestUserHelper.MANNS_PEUGEOT, "Mario Manns", managementPortletTypes, true));

		// [9]
		parameterBag.add(new BCcSessionTestParameter(BCsTestUserHelper.MANNS_CITROEN, "Mario Manns", managementPortletTypes, true));

		//HEAD of B2B

		// [10]
		parameterBag.add(new BCcSessionTestParameter(BCsTestUserHelper.RIEBER_PEUGEOT, "Joachim Rieber", managementPortletTypes, true));

		// [11]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestUserHelper.RIEBER_CITROEN,
				"Joachim Rieber",
				Arrays.asList(
						BCnPortletType.NEWS,
						BCnPortletType.CUSTOMERS,
						BCnPortletType.CUSTOMER_PERFORMANCE,
						BCnPortletType.CAR_BONUS_APPLICATIONS,
						BCnPortletType.CUSTOMER_CONTRACTS),
				true));

		// B2B

		// [12]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestUserHelper.ZIMMER_PEUGEOT,
				"Karl Zimmer",
				Arrays.asList(
						BCnPortletType.NEWS,
						BCnPortletType.CUSTOMERS,
						BCnPortletType.CAR_BONUS_APPLICATIONS,
						BCnPortletType.CUSTOMER_CONTRACTS),
				true));

		// [13]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestUserHelper.ZIMMER_CITROEN,
				"Karl Zimmer",
				Arrays.asList(
						BCnPortletType.NEWS,
						BCnPortletType.CUSTOMERS,
						BCnPortletType.CAR_BONUS_APPLICATIONS,
						BCnPortletType.CUSTOMER_CONTRACTS),
				true));

		// DEALER

		// [14]
		parameterBag.add(new BCcSessionTestParameter(
				BCsTestUserHelper.WOLF_PEUGEOT,
				"Gerd Wolf",
				BCsCommonConsts.IS_DEALER_ACCESS_SUPPORTED ? Arrays.asList(
						BCnPortletType.NEWS,
						BCnPortletType.CUSTOMERS,
						BCnPortletType.CAR_BONUS_APPLICATIONS,
						BCnPortletType.CUSTOMER_CONTRACTS) : Collections.singletonList(BCnPortletType.NEWS),
				true));

		// [15]
		parameterBag.add(new BCcSessionTestParameter(BCsTestUserHelper.KOPAL_CITROEN, "Ute Kopal",
				BCsCommonConsts.IS_DEALER_ACCESS_SUPPORTED ? Arrays.asList(
						BCnPortletType.NEWS,
						BCnPortletType.CUSTOMERS,
						BCnPortletType.CAR_BONUS_APPLICATIONS,
						BCnPortletType.CUSTOMER_CONTRACTS) : Collections.singletonList(BCnPortletType.NEWS),
				true));

		// CUSTOMER

		// [16]
		parameterBag.add(new BCcSessionTestParameter(BCsTestUserHelper.BERGMANN_PEUGEOT, "Martin Bergmann", Arrays.asList(
				BCnPortletType.CUSTOMER_CURRENT_CONTRACT,
				BCnPortletType.CUSTOMER_USERS,
				BCnPortletType.CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATES,
				BCnPortletType.SYSTEM_CONTACT_PERSONS,
				BCnPortletType.NEWS), true));

		// [17]
		parameterBag.add(new BCcSessionTestParameter(BCsTestUserHelper.WERNER_PEUGEOT, "Jochen Werner", Arrays.asList(
				BCnPortletType.CUSTOMER_CURRENT_CONTRACT,
				BCnPortletType.SYSTEM_CONTACT_PERSONS,
				BCnPortletType.CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATES,
				BCnPortletType.NEWS), true));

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
