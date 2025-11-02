package com.bcpraha.prj.psafs.bl.facade.customer;

import java.util.Iterator;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdChangedCustomerUserITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdNewCustomerUserITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerUserBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerUserDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdChangedCustomerUserITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdNewCustomerUserITO;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCtcCustomerUserFacadeTest}
 * </p>
 * <p>
 * Description: Customer user facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 6. 12. 2015 13:17:16
 */
public class BCtcCustomerUserFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiCustomerUserFacade customerUserFacade;

	private final BCiCustomerUserTestParameter customerUserTestParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		BCiCustomerUserExpectedExceptions accessDeniedExpectedExceptions = new BCcCustomerUserExpectedExceptions(AccessDeniedException.class);

		BCcFilterBinaryCondition<String> criteria = BCsFilterUtils.createCondition(
				BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.CITY,
				BCnComparisonOperator.STARTS_WITH,
				"P");

		// SUPERVISOR

		// [0]
		parameterBag.add(new BCcCustomerUserTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
				BCsFacadeTestUtils.createCustomerId(4L),
				criteria,
				2,
				BCsFacadeTestUtils.createCustomerUserId(41L),
				500,
				new BCcCustomerUserExpectedExceptions(
						null,
						null,
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						null)));
		// [1]
		parameterBag.add(new BCcCustomerUserTestParameter(
				BCsTestUserHelper.SUPERVISOR_CITROEN,
				BCsFacadeTestUtils.createCustomerId(1001L),
				criteria,
				0,
				BCsFacadeTestUtils.createCustomerUserId(41L),
				40,
				new BCcCustomerUserExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)));

		// BACK OFFICE

		// [2]
		parameterBag.add(new BCcCustomerUserTestParameter(
				BCsTestUserHelper.ASSMANN_PEUGEOT,
				BCsFacadeTestUtils.createCustomerId(4L),
				criteria,
				2,
				BCsFacadeTestUtils.createCustomerUserId(41L),
				700,
				new BCcCustomerUserExpectedExceptions(
						null,
						null,
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class)));
		// [3]
		parameterBag.add(new BCcCustomerUserTestParameter(
				BCsTestUserHelper.ASSMANN_CITROEN,
				BCsFacadeTestUtils.createCustomerId(1001L),
				criteria,
				0,
				BCsFacadeTestUtils.createCustomerUserId(41L),
				2404,
				accessDeniedExpectedExceptions));

		// HEAD OF B2B

		// [4]
		parameterBag.add(new BCcCustomerUserTestParameter(
				BCsTestUserHelper.RIEBER_PEUGEOT,
				BCsFacadeTestUtils.createCustomerId(4L),
				criteria,
				0,
				BCsFacadeTestUtils.createCustomerUserId(41L),
				1000,
				accessDeniedExpectedExceptions));
		// [5]
		parameterBag.add(new BCcCustomerUserTestParameter(
				BCsTestUserHelper.RIEBER_CITROEN,
				BCsFacadeTestUtils.createCustomerId(1001L),
				criteria,
				0,
				BCsFacadeTestUtils.createCustomerUserId(41L),
				50,
				accessDeniedExpectedExceptions));

		// B2B

		// [6]
		parameterBag.add(new BCcCustomerUserTestParameter(
				BCsTestUserHelper.ZIMMER_PEUGEOT,
				BCsFacadeTestUtils.createCustomerId(4L),
				criteria,
				0,
				BCsFacadeTestUtils.createCustomerUserId(41L),
				50,
				accessDeniedExpectedExceptions));
		// [7]
		parameterBag.add(new BCcCustomerUserTestParameter(
				BCsTestUserHelper.ZIMMER_CITROEN,
				BCsFacadeTestUtils.createCustomerId(1001L),
				criteria,
				0,
				BCsFacadeTestUtils.createCustomerUserId(41L),
				50,
				accessDeniedExpectedExceptions));

		// KAM

		// [8]
		parameterBag.add(new BCcCustomerUserTestParameter(
				BCsTestUserHelper.PFEIFFER_PEUGEOT,
				BCsFacadeTestUtils.createCustomerId(4L),
				criteria,
				0,
				BCsFacadeTestUtils.createCustomerUserId(41L),
				50,
				accessDeniedExpectedExceptions));

		// [9]
		parameterBag.add(new BCcCustomerUserTestParameter(
				BCsTestUserHelper.KING_CITROEN,
				BCsFacadeTestUtils.createCustomerId(1001L),
				criteria,
				0,
				BCsFacadeTestUtils.createCustomerUserId(41L),
				50,
				accessDeniedExpectedExceptions));

		// / DEALER

		// [10]
		parameterBag.add(new BCcCustomerUserTestParameter(
				BCsTestUserHelper.SCHMIT_PEUGEOT,
				BCsFacadeTestUtils.createCustomerId(4L),
				criteria,
				0,
				BCsFacadeTestUtils.createCustomerUserId(41L),
				24,
				accessDeniedExpectedExceptions));

		// [11]
		parameterBag.add(new BCcCustomerUserTestParameter(
				BCsTestUserHelper.KOPAL_CITROEN,
				BCsFacadeTestUtils.createCustomerId(1001L),
				criteria,
				0,
				BCsFacadeTestUtils.createCustomerUserId(41L),
				24,
				accessDeniedExpectedExceptions));

		// CUSTOMER

		// [12]
		parameterBag.add(new BCcCustomerUserTestParameter(
				BCsTestUserHelper.BERGMANN_PEUGEOT,
				null,
				criteria,
				2,
				BCsFacadeTestUtils.createCustomerUserId(42L),
				24,
				new BCcCustomerUserExpectedExceptions(
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						AccessDeniedException.class)));

		// [13]
		parameterBag.add(new BCcCustomerUserTestParameter(
				BCsTestUserHelper.WERNER_PEUGEOT,
				null,
				criteria,
				0,
				BCsFacadeTestUtils.createCustomerUserId(42L),
				24,
				new BCcCustomerUserExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						AccessDeniedException.class)));

		// GLOBAL VIEW - SUPERVISOR

		// [14]
		parameterBag.add(new BCcCustomerUserTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
				null,
				criteria,
				2,
				null,
				50,
				new BCcCustomerUserExpectedExceptions(
						null,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class,
						null)));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcCustomerUserFacadeTest}
	 *
	 * @param aCustomerContractEmployeeCertificateTestParameter test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcCustomerUserFacadeTest(BCiCustomerUserTestParameter aCustomerContractEmployeeCertificateTestParameter) {
		super();
		customerUserTestParameter = aCustomerContractEmployeeCertificateTestParameter;
	}

	/**
	 * Tests {@link BCiCustomerUserFacade#getCustomerUserBrowseView(BCcDataId, BCiDataFilterITO)}
	 *
	 */
	@Test
	public void testGetCustomerUserBrowseView() {
		final BCcDataId customerId = customerUserTestParameter.getCustomerId();

		final BCiDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();

		BCsAssert.assertMethodCall(() -> assertDataBrowseViewMethodCall(() -> {
			BCiCustomerUserBrowseViewOTO browseViewOTO = customerUserFacade.getCustomerUserBrowseView(customerId, dataFilterITO);
			Assert.assertNotNull(browseViewOTO);

			return browseViewOTO;
		}, customerUserTestParameter.getExpectedCustomerUserCount()), customerUserTestParameter.getExpectedExceptions().getExpectedBrowseViewException());

	}

	/**
	 * Tests
	 * {@link BCiCustomerUserFacade#getCustomerUserBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 *
	 */
	@Test(enabled = false)
	public void testGetCustomerUserBrowseExportAsyncProcess() {

		final BCcDataId customerId = customerUserTestParameter.getCustomerId();

		BCsAssert.assertMethodCall(() -> {

			final BCiExportDataFilterITO<Object> filter = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
					BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.CITY, BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.CUSTOMER_USER_ID
			}, customerUserTestParameter.getCustomerUserFilterCondition());

			assertDataGenerationAsyncProcessMethodCall(() -> {
				String pId = customerUserFacade.getCustomerUserBrowseExportAsyncProcess(customerId, filter);
				return pId;
			}, ASYNC_PROCESS_TIMEOUT_MILLIS);

		}, customerUserTestParameter.getExpectedExceptions().getExpectedBrowseExportException());
	}

	/**
	 * Tests
	 * {@link BCiCustomerUserFacade#getCustomerUserBrowseExport(BCcDataId, BCiExportDataFilterITO)}
	 *
	 */
	@Test
	public void testGetCustomerUserBrowseExport() {

		final BCcDataId customerId = customerUserTestParameter.getCustomerId();

		BCsAssert.assertMethodCall(() -> {

			final BCiExportDataFilterITO<Object> filter = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
					BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.CITY, BCcgTOMetadata.CUSTOMER_CUSTOMER_USER_ITEM_OTO.CUSTOMER_USER_ID
			}, customerUserTestParameter.getCustomerUserFilterCondition());

			assertDataGenerationMethodCall(() -> customerUserFacade.getCustomerUserBrowseExport(customerId, filter));
		}, customerUserTestParameter.getExpectedExceptions().getExpectedBrowseExportException());
	}

	/**
	 * Tests {@link BCiCustomerUserFacade#getCustomerUserDetail(BCcDataId)}
	 *
	 */
	@Test
	public void testGetCustomerUserDetail() {

		final BCcDataId customerUserId = customerUserTestParameter.getCustomerUserId();
		if (customerUserId == null) {
			return;
		}

		BCiMethodCallResult<BCiCustomerUserDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerUserDetailOTO customerUserDetailOTO = customerUserFacade.getCustomerUserDetail(customerUserId);
					return customerUserDetailOTO;
				},
				customerUserTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerUserDetailOTO customerUserDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerUserDetailOTO);
	}

	/**
	 * Tests {@link BCiCustomerUserFacade#getCustomerUserDetailForNewCustomerUser(BCcDataId)}
	 *
	 */
	@Test
	public void testGetCustomerUserDetailForNewCustomerUser() {

		BCiMethodCallResult<BCiCustomerUserDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerUserDetailOTO customerUserDetailOTO = customerUserFacade.getCustomerUserDetailForNewCustomerUser(
							customerUserTestParameter.getCustomerId());
					return customerUserDetailOTO;
				},
				customerUserTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerUserDetailOTO customerUserDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(customerUserDetailOTO);
	}

	/**
	 * Tests
	 * {@link BCiCustomerUserFacade#createCustomerUser(com.bcpraha.prj.psafs.bl.facade.to.customer.BCiNewCustomerUserITO)}
	 *
	 */
	@Test
	public void testCreateCustomerUser() {

		final BCigdNewCustomerUserITO newCustomerUserITO = new BCcgdNewCustomerUserITO();
		newCustomerUserITO.setCustomerId(customerUserTestParameter.getCustomerId());
		newCustomerUserITO.setFirstName("John");
		newCustomerUserITO.setLastName("Deer");
		newCustomerUserITO.setSalutationId(BCsFacadeTestUtils.createSalutationId(1L));
		newCustomerUserITO.setJobName("Verkaufer");
		newCustomerUserITO.setStreet("Unten den Linden");
		newCustomerUserITO.setStreetNumber("124");
		newCustomerUserITO.setCity("Berlin");
		newCustomerUserITO.setEmail("email@email.de");
		newCustomerUserITO.setZip("11463");
		newCustomerUserITO.setBusinessPhone("111365879");
		newCustomerUserITO.setFax("111365885");
		newCustomerUserITO.setIsActive(true);

		BCiMethodCallResult<BCcDataId> methodCallResult = BCsAssert.assertMethodCall(() -> {
			BCcDataId customerUserId = customerUserFacade.createCustomerUser(newCustomerUserITO);
			return customerUserId;
		}, customerUserTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCcDataId customerUserId = methodCallResult.getResult();
		Assert.assertNotNull(customerUserId);

		BCiCustomerUserDetailOTO customerUserDetailOTO = customerUserFacade.getCustomerUserDetail(customerUserId);
		Assert.assertNotNull(customerUserDetailOTO);
	}

	/**
	 * Tests
	 * {@link BCiCustomerUserFacade#modifyCustomerUser(com.bcpraha.prj.psafs.bl.facade.to.customer.BCiChangedCustomerUserITO)}
	 *
	 */
	@Test
	public void testModifyCustomerUser() {

		final BCcDataId customerUserId = customerUserTestParameter.getCustomerUserId();
		if (customerUserId == null) {
			return;
		}

		BCiMethodCallResult<BCiCustomerUserDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiCustomerUserDetailOTO customerUserDetailOTO = customerUserFacade.getCustomerUserDetail(customerUserId);
					return customerUserDetailOTO;
				},
				customerUserTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCustomerUserDetailOTO customerUserDetailOTO = methodCallResult.getResult();

		final BCigdChangedCustomerUserITO changedCustomerUserITO = new BCcgdChangedCustomerUserITO();
		changedCustomerUserITO.setCustomerUserId(customerUserDetailOTO.getCustomerUserId());
		changedCustomerUserITO.setFirstName("John");
		changedCustomerUserITO.setLastName("Deer");
		changedCustomerUserITO.setSalutationId(BCsFacadeTestUtils.createSalutationId(1L));
		changedCustomerUserITO.setJobName("Verkaufer");
		changedCustomerUserITO.setStreet("Unten den Linden");
		changedCustomerUserITO.setStreetNumber("124");
		changedCustomerUserITO.setCity("Berlin");
		changedCustomerUserITO.setZip("11463");
		changedCustomerUserITO.setEmail("email@email.com");
		changedCustomerUserITO.setBusinessPhone("111365879");
		changedCustomerUserITO.setFax("111365885");
		changedCustomerUserITO.setIsActive(true);
		changedCustomerUserITO.setChangeTimestamp(customerUserDetailOTO.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyMethodCallResult = BCsAssert.assertMethodCall(() -> customerUserFacade.modifyCustomerUser(
				changedCustomerUserITO), customerUserTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyMethodCallResult.isTestSkipped()) {
			return;
		}

		customerUserDetailOTO = customerUserFacade.getCustomerUserDetail(customerUserTestParameter.getCustomerUserId());
		Assert.assertNotNull(customerUserDetailOTO);
	}

	/**
	 * Tests {@link BCiCustomerUserFacade#deleteCustomerUser(BCcDataId)}
	 *
	 */
	@Test
	public void testDeleteCustomerUser() {

		final BCcDataId customerUserId = customerUserTestParameter.getCustomerUserId();
		if (customerUserId == null) {
			return;
		}

		BCiMethodCallResult<Void> deleteCustomerUserResult = BCsAssert.assertMethodCall(() -> customerUserFacade.deleteCustomerUser(
				customerUserId), customerUserTestParameter.getExpectedExceptions().getExpectedDeletionException());

		if (deleteCustomerUserResult.isTestSkipped()) {
			return;
		}

		BCsAssert.assertMethodCall(() -> {
			BCiCustomerUserDetailOTO customerUserDetailOTO = customerUserFacade.getCustomerUserDetail(customerUserId);
			return customerUserDetailOTO;
		}, BCxDataNotFoundException.class);
	}

	/**
	 * Tests {@link BCiCustomerUserFacade#deleteCurrentCustomerUser()}
	 *
	 */
	@Test
	public void testDeleteCurrentCustomerUser() {

		final String expectedBlockedValue = "***";
		BCiSessionUser sessionUser = getSessionUser();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCiMethodCallResult<Void> deleteCurrentCustomerUserResult = BCsAssert.assertMethodCall(
				() -> customerUserFacade.deleteCurrentCustomerUser(),
				customerUserTestParameter.getExpectedExceptions().getExpectedCurrentUserDeletionException());

		if (deleteCurrentCustomerUserResult.isTestSkipped()) {
			return;
		}

		BCcCustomerUserEO customerUserEO = customerDAO.findCustomerUser(sessionUser.getCurrentCustomerId(), getSessionUser().getUserId());
		Assert.assertNull(customerUserEO);

		boolean isUserReferenced = systemDAO.resolveIsUserReferenced(sessionUser.getUserId(), false);
		if (isUserReferenced) {
			BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
			Assert.assertEquals(userEO.getFirstName(), expectedBlockedValue);
			Assert.assertEquals(userEO.getLastName(), expectedBlockedValue);
			Assert.assertNull(userEO.getEmail());
			Assert.assertNull(userEO.getPhone());
			Assert.assertNull(userEO.getContactDocumentationMaxDays());
			Assert.assertFalse(userEO.isActive());
			Assert.assertFalse(userEO.isVisible());
		}

	}

	/**
	 * Tests {@link BCiCustomerUserFacade#sendCustomerUserPassword(BCcDataId)}
	 *
	 */
	@Test
	public void testSendCustomerUserPassword() {

		final BCcDataId customerUserId = customerUserTestParameter.getCustomerUserId();
		if (customerUserId == null) {
			return;
		}

		BCsAssert.assertMethodCall(
				() -> customerUserFacade.sendCustomerUserPassword(customerUserId),
				customerUserTestParameter.getExpectedExceptions().getExpectedCustomerUserPasswordSendingException());
	}

	/**
	 * Tests {@link BCiCustomerUserFacade#deactivateCustomerUsers(int)}
	 *
	 */
	@Test
	public void testDeactivateCustomerUsers() {
		BCsAssert.assertMethodCall(
				() -> customerUserFacade.deactivateCustomerUsers(customerUserTestParameter.getPasswordMaxAge()),
				customerUserTestParameter.getExpectedExceptions().getExpectedCustomerUsersDeactivationException());
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return customerUserTestParameter;
	}

}
