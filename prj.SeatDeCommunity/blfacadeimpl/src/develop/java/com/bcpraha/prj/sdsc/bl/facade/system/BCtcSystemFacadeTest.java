package com.bcpraha.prj.sdsc.bl.facade.system;

import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdsc.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCtcSystemFacadeTest}
 * </p>
 * <p>
 * Description: System Facade Test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 2/21/2019 9:39 AM
 */
public class BCtcSystemFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiSystemFacade systemFacade;

	private final BCiSystemTestParameter systemTestParameter;

	/**
	 * Constructor
	 *
	 * @param aSystemTestParameter system test parameter.
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcSystemFacadeTest(
			BCiSystemTestParameter aSystemTestParameter) {

		systemTestParameter = aSystemTestParameter;
	}

	/**
	 * Data provider.
	 *
	 * @return list of data to test.
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		// [0]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_NC,
				BCsFacadeTestUtils.createSystemMessageId(16L),
				BCsFacadeTestUtils.createCompetitionId(54L),
				new BCcSystemExpectedExceptions(
						null,
						null,
						null,
						null,
						null)));

		// [1]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.SERVICE_PROVIDER_BLACK,
				BCsFacadeTestUtils.createSystemMessageId(16L),
				BCsFacadeTestUtils.createCompetitionId(54L),
				new BCcSystemExpectedExceptions(
						null,
						null,
						null,
						null,
						null)));

		// [2]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_DAMPF,
				BCsFacadeTestUtils.createSystemMessageId(7L),
				BCsFacadeTestUtils.createCompetitionId(54L),
				new BCcSystemExpectedExceptions(
						null,
						AccessDeniedException.class,
						null,
						null,
						null)));

		// [3]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_RACHO,
				BCsFacadeTestUtils.createSystemMessageId(7L),
				BCsFacadeTestUtils.createCompetitionId(54L),
				new BCcSystemExpectedExceptions(
						null,
						AccessDeniedException.class,
						null,
						null,
						null)));

		// [4]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_MEYER,
				BCsFacadeTestUtils.createSystemMessageId(7L),
				BCsFacadeTestUtils.createCompetitionId(54L),
				new BCcSystemExpectedExceptions(
						null,
						AccessDeniedException.class,
						null,
						null,
						null)));

		// [5]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_UWE,
				BCsFacadeTestUtils.createSystemMessageId(7L),
				BCsFacadeTestUtils.createCompetitionId(54L),
				new BCcSystemExpectedExceptions(
						null,
						AccessDeniedException.class,
						null,
						null,
						null)));

		// [6]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.PRIVATE_SALESMAN_LEHMEN,
				BCsFacadeTestUtils.createSystemMessageId(7L),
				BCsFacadeTestUtils.createCompetitionId(54L),
				new BCcSystemExpectedExceptions(
						null,
						AccessDeniedException.class,
						null,
						null,
						null)));

		// [7]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.UNREGISTERED_SALESMAN_TOMEK,
				BCsFacadeTestUtils.createSystemMessageId(7L),
				BCsFacadeTestUtils.createCompetitionId(54L),
				new BCcSystemExpectedExceptions(
						null,
						AccessDeniedException.class,
						null,
						null,
						null)));

		// [8]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_SALESMAN,
				BCsFacadeTestUtils.createSystemMessageId(7L),
				BCsFacadeTestUtils.createCompetitionId(54L),
				new BCcSystemExpectedExceptions(
						null,
						AccessDeniedException.class,
						null,
						null,
						null)));

		// [9]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.SERVICE_MANAGER_HASLER,
				BCsFacadeTestUtils.createSystemMessageId(7L),
				BCsFacadeTestUtils.createCompetitionId(54L),
				new BCcSystemExpectedExceptions(
						null,
						AccessDeniedException.class,
						null,
						null,
						null)));

		// [10]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.SERVICE_PROVIDER_BLACK_SALESMAN,
				BCsFacadeTestUtils.createSystemMessageId(7L),
				BCsFacadeTestUtils.createCompetitionId(54L),
				new BCcSystemExpectedExceptions(
						null,
						AccessDeniedException.class,
						null,
						null,
						null)));

		// [11]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.SERVICE_ADVISOR_LUWAK,
				BCsFacadeTestUtils.createSystemMessageId(7L),
				BCsFacadeTestUtils.createCompetitionId(54L),
				new BCcSystemExpectedExceptions(
						null,
						AccessDeniedException.class,
						null,
						null,
						null)));

		// [12]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.SPARE_PARTS_MANAGER_RIGL,
				BCsFacadeTestUtils.createSystemMessageId(7L),
				BCsFacadeTestUtils.createCompetitionId(54L),
				new BCcSystemExpectedExceptions(
						null,
						AccessDeniedException.class,
						null,
						null,
						null)));

		// [13]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN_AS,
				BCsFacadeTestUtils.createSystemMessageId(7L),
				BCsFacadeTestUtils.createCompetitionId(54L),
				new BCcSystemExpectedExceptions(
						null,
						AccessDeniedException.class,
						null,
						null,
						null)));

		// [14]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.AFTER_SALES_COMMUNITY_STAFF_JAMES,
				BCsFacadeTestUtils.createSystemMessageId(7L),
				BCsFacadeTestUtils.createCompetitionId(54L),
				new BCcSystemExpectedExceptions(
						null,
						AccessDeniedException.class,
						null,
						null,
						null)));

		// [15]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.SPARE_PARTS_HASTIE,
				BCsFacadeTestUtils.createSystemMessageId(7L),
				BCsFacadeTestUtils.createCompetitionId(54L),
				new BCcSystemExpectedExceptions(
						null,
						AccessDeniedException.class,
						null,
						null,
						null)));

		// [16]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.AFTER_SALES_MODERATOR_ENGEL,
				BCsFacadeTestUtils.createSystemMessageId(7L),
				BCsFacadeTestUtils.createCompetitionId(54L),
				new BCcSystemExpectedExceptions(
						null,
						AccessDeniedException.class,
						null,
						null,
						null)));

		// [17]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.DEALER_MANAGING_DIRECTOR_HERTZBERG,
				BCsFacadeTestUtils.createSystemMessageId(16L),
				BCsFacadeTestUtils.createCompetitionId(54L),
				new BCcSystemExpectedExceptions(
						null,
						AccessDeniedException.class,
						null,
						null,
						null)));

		return parameterBag.getData();
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return systemTestParameter;
	}

	/**
	 * Test {@link BCiSystemFacade#confirmSystemMessage(BCcDataId)}
	 *
	 * @throws Throwable expected exceptions
	 */
	@Test
	public void testConfirmSystemMessage() throws Throwable {

		BCsAssert.assertMethodCall(
				() -> {
					systemFacade.confirmSystemMessage(systemTestParameter.getSystemMessageId());
					return null;
				}, systemTestParameter.getExpectedException().getExpectedConfirmSystemMessageException());
	}

	/**
	 * Test {@link BCiSystemFacade#getSalesmanContextSelectionData(BCcDataId)}
	 *
	 * @throws Throwable expected exceptions.
	 */
	@Test
	public void testGetSalesmanContextSelectionData() throws Throwable {

		BCsAssert.assertMethodCall(
				() -> systemFacade.getSalesmanContextSelectionData(systemTestParameter.getCompetitionId()),
				systemTestParameter.getExpectedException().getExpectedSalesmanContextSelectionDataException()
		);
	}

	/**
	 * Test {@link BCiSystemFacade#getAvailableSalesmanList(String, boolean)}
	 *
	 * @throws Throwable expected exceptions.
	 */
	@Test
	public void testGetAvailableSalesmanList() throws Throwable {

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> methodCallResult = BCsAssert.assertMethodCall(
				() -> systemFacade.getAvailableSalesmanList("", true),
				systemTestParameter.getExpectedException().getExpectedGetAvailableSalesmanListException()
		);

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(methodCallResult.getResult());
	}

	/**
	 * Test {@link BCiSystemFacade#getAvailableRegionList(String)}
	 *
	 * @throws Throwable expected exceptions.
	 */
	@Test
	public void testGetAvailableRegionList() throws Throwable {

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					List<BCiKeyValueOTO<BCcDataId, String>> availableRegionList = systemFacade.getAvailableRegionList("");
					return availableRegionList;
				}, systemTestParameter.getExpectedException().getExpectedGetAvailableRegionListException()
		);

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(methodCallResult.getResult());

	}

	/**
	 * Test {@link BCiSystemFacade#getAvailableDistrictList(String)}
	 *
	 * @throws Throwable expected exceptions.
	 */
	@Test
	public void tetGetAvailableDistrictList() throws Throwable {

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					List<BCiKeyValueOTO<BCcDataId, String>> availableDistrictList = systemFacade.getAvailableDistrictList("");
					return availableDistrictList;
				}, systemTestParameter.getExpectedException().getExpectedGetAvailableDistrictListException()
		);

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(methodCallResult.getResult());
	}
}
