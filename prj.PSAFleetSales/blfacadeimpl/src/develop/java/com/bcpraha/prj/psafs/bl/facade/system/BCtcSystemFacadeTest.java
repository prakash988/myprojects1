package com.bcpraha.prj.psafs.bl.facade.system;

import java.util.Iterator;
import java.util.List;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCnFinancingProviderContext;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiFinancingTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSalesAreaOTO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCtcSystemFacadeTest}
 * </p>
 * <p>
 * Description: System facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: $
 * @date 5.2.2013 22:08:04
 */
public class BCtcSystemFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiSystemFacade systemFacade;

	private final BCiSystemTestParameter systemTestParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		String oldPassword = "1";
		String newPassword = "2";

		BCcDataId peugeotSystemMessageId = BCsFacadeTestUtils.createSystemMessageId(1L);
		BCcDataId citroenSystemMessageId = BCsFacadeTestUtils.createSystemMessageId(1001L);

		BCiSystemExpectedExceptions accessDeniedExceptions = new BCcSystemExpectedExceptions(
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class);
		// SUPERVISOR

		// [0]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
				"Brow",
				1,
				oldPassword,
				newPassword,
				peugeotSystemMessageId,
				4,
				24,
				new BCcSystemExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null)));

		// [1]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.SUPERVISOR_CITROEN,
				"Brow",
				1,
				oldPassword,
				newPassword,
				citroenSystemMessageId,
				0,
				24,
				new BCcSystemExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						null)));

		// KAM

		// [2]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.KING_PEUGEOT,
				"Ki",
				1,
				oldPassword,
				newPassword,
				peugeotSystemMessageId,
				0,
				24,
				accessDeniedExceptions));

		// [3]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.KING_CITROEN,
				"Ki",
				1,
				oldPassword,
				newPassword,
				citroenSystemMessageId,
				0,
				24,
				accessDeniedExceptions));

		// MANAGEMENT

		// [4]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.TEKEDERELI_PEUGEOT,
				"Tek",
				1,
				oldPassword,
				newPassword,
				peugeotSystemMessageId,
				0,
				24,
				accessDeniedExceptions));

		// [5]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.TEKEDERELI_CITROEN,
				"Tek",
				1,
				oldPassword,
				newPassword,
				citroenSystemMessageId,
				0,
				24,
				accessDeniedExceptions));

		// BACK OFFICE

		// [6]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.ASSMANN_PEUGEOT,
				"Ass",
				1,
				oldPassword,
				newPassword,
				peugeotSystemMessageId,
				4,
				24,
				new BCcSystemExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class)));

		// [7]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.ASSMANN_CITROEN,
				"Ass",
				1,
				oldPassword,
				newPassword,
				citroenSystemMessageId,
				0,
				24,
				new BCcSystemExpectedExceptions(
						AccessDeniedException.class,
						AccessDeniedException.class,
						null,
						null,
						AccessDeniedException.class)));

		// HEAD OF KAM

		// [8]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.MANNS_PEUGEOT,
				"Man",
				1,
				oldPassword,
				newPassword,
				peugeotSystemMessageId,
				0,
				24,
				accessDeniedExceptions));

		// [9]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.MANNS_CITROEN,
				"Man",
				1,
				oldPassword,
				newPassword,
				citroenSystemMessageId,
				0,
				24,
				accessDeniedExceptions));

		// HEAD of B2B

		// [10]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.RIEBER_PEUGEOT,
				"Rieb",
				1,
				oldPassword,
				newPassword,
				peugeotSystemMessageId,
				0,
				24,
				accessDeniedExceptions));

		// [11]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.RIEBER_CITROEN,
				"Rieb",
				1,
				oldPassword,
				newPassword,
				citroenSystemMessageId,
				0,
				24,
				accessDeniedExceptions));

		// B2B

		// [12]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.ZIMMER_PEUGEOT,
				"Zim",
				1,
				oldPassword,
				newPassword,
				peugeotSystemMessageId,
				0,
				24,
				accessDeniedExceptions));

		// [13]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.ZIMMER_CITROEN,
				"Zim",
				1,
				oldPassword,
				newPassword,
				citroenSystemMessageId,
				0,
				24,
				accessDeniedExceptions));

		// DEALER

		// [14]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.WOLF_PEUGEOT,
				"Wol",
				1,
				oldPassword,
				newPassword,
				citroenSystemMessageId,
				0,
				24,
				accessDeniedExceptions));

		// [15]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.KOPAL_CITROEN,
				"Ko",
				1,
				oldPassword,
				newPassword,
				citroenSystemMessageId,
				0,
				24,
				accessDeniedExceptions));

		// [16]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.SCHIEWALD_CITROEN,
				"Sch",
				1,
				oldPassword,
				newPassword,
				citroenSystemMessageId,
				0,
				24,
				accessDeniedExceptions));

		// Customer

		// [17]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.BERGMANN_PEUGEOT,
				"Ber",
				1,
				oldPassword,
				newPassword,
				peugeotSystemMessageId,
				0,
				24,
				new BCcSystemExpectedExceptions(
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)));

		// [18]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.WERNER_PEUGEOT,
				"Wer",
				1,
				oldPassword,
				newPassword,
				peugeotSystemMessageId,
				0,
				24,
				new BCcSystemExpectedExceptions(
						AccessDeniedException.class,
						null,
						AccessDeniedException.class,
						AccessDeniedException.class,
						AccessDeniedException.class)));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcSystemFacadeTest}
	 *
	 * @param aTaskTestParameter Test patameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcSystemFacadeTest(BCiSystemTestParameter aTaskTestParameter) {
		super();
		systemTestParameter = aTaskTestParameter;
	}

	/**
	 * Tests {@link BCiSystemFacade#findUsers(String)}
	 */
	@Test
	public void testFindUsers() {
		List<BCiKeyValueOTO<BCcDataId, String>> userList = systemFacade.findUsers(systemTestParameter.getSearchPattern());
		Assert.assertNotNull(userList);

		Assert.assertEquals(userList.size(), systemTestParameter.getExpectedUserCount().intValue());
	}

	/**
	 * Tests {@link BCiSystemFacade#findResponsibleUserForSalesArea(BCcDataId)}
	 */
	@Test
	public void testFindResponsibleUserForSalesArea() {

		List<BCiSalesAreaOTO> salesAreaList = systemFacade.getSalesAreaList(true, true, null);
		for (BCiSalesAreaOTO salesAreaOTO : salesAreaList) {
			systemFacade.findResponsibleUserForSalesArea(salesAreaOTO.getId());
		}
	}

	/**
	 * Tests {@link BCiSystemFacade#findKamSalesArea(String, boolean)}
	 */
	@Test
	public void testFindKamSalesArea() {

		BCiSalesAreaOTO salesAreaOTO = systemFacade.findKamSalesArea("51234", true);
		Assert.assertNotNull(salesAreaOTO);

		salesAreaOTO = systemFacade.findKamSalesArea("98234", true);
		Assert.assertNotNull(salesAreaOTO);

		salesAreaOTO = systemFacade.findKamSalesArea("99234", true);
		Assert.assertNotNull(salesAreaOTO);
	}

	/**
	 * Tests {@link BCiSystemFacade#getSalesArea(BCcDataId, boolean, boolean)}
	 */
	@Test
	public void testGetSalesArea() {

		List<BCiSalesAreaOTO> salesAreaList = systemFacade.getSalesAreaList(false, false, null);
		for (BCiSalesAreaOTO salesAreaOTO : salesAreaList) {
			BCiSalesAreaOTO reloadedSalesAreaOTO = systemFacade.getSalesArea(salesAreaOTO.getId(), true, true);
			Assert.assertNotNull(reloadedSalesAreaOTO);
		}
	}

	/**
	 * Tests {@link BCiSystemFacade#getSalesAreaList(boolean, boolean, Boolean)} ()}
	 */
	@Test
	public void testGetSalesAreaList() {

		List<BCiSalesAreaOTO> salesAreaList = systemFacade.getSalesAreaList(true, false, null);
		Assert.assertNotNull(salesAreaList);
		salesAreaList = systemFacade.getSalesAreaList(false, true, null);
		Assert.assertNotNull(salesAreaList);
	}

	/**
	 * Tests {@link BCiSystemFacade#getRegionList()}
	 */
	@Test
	public void testGetRegionList() {

		List<BCiKeyValueOTO<BCcDataId, String>> regionList = systemFacade.getRegionList();
		Assert.assertNotNull(regionList);
	}

	/**
	 * Tests {@link BCiSystemFacade#getSalutationList()}
	 */
	@Test
	public void testGetSalutationList() {

		List<BCiKeyValueOTO<BCcDataId, String>> salutationList = systemFacade.getSalutationList();
		Assert.assertNotNull(salutationList);
	}

	/**
	 * Tests {@link BCiSystemFacade#getJobList(boolean)}
	 */
	@Test
	public void testGetJobList() {

		List<BCiKeyValueOTO<BCcDataId, String>> jobList = systemFacade.getJobList(false);
		Assert.assertNotNull(jobList);

		jobList = systemFacade.getJobList(true);
		Assert.assertNotNull(jobList);
	}

	/**
	 * Tests {@link BCiSystemFacade#getFinancingTypeList()}
	 */
	@Test
	public void testGetFinancingTypeList() {
		List<BCiFinancingTypeOTO> financingTypeList = systemFacade.getFinancingTypeList();
		Assert.assertNotNull(financingTypeList);
	}

	/**
	 * Tests {@link BCiSystemFacade#getFinancingProviderList(BCcDataId)}
	 */
	@Test
	public void testGetFinancingProviderList() {
		List<BCiFinancingTypeOTO> financingTypeList = systemFacade.getFinancingTypeList();
		for (BCiFinancingTypeOTO financingTypeOTO : financingTypeList) {
			List<BCiKeyValueOTO<BCcDataId, String>> financingProviderList = systemFacade.getFinancingProviderList(financingTypeOTO.getId());
			Assert.assertNotNull(financingProviderList);
		}

	}

	/**
	 * Tests {@link BCiSystemFacade#getFinancingProviderList(BCnFinancingProviderContext)}
	 */
	@Test
	public void testGetFinancingProviderList2() {
		List<BCiKeyValueOTO<BCcDataId, String>> financingProviderList = systemFacade.getFinancingProviderList(BCnFinancingProviderContext.CAR_BONUS_APPLICATION);
		Assert.assertNotNull(financingProviderList);
	}

	/**
	 * Tests {@link BCiSystemFacade#changeUserPassword(String, String)}
	 */
	public void testChangePassword() {

		final String oldPassword = systemTestParameter.getOldPassword();
		final String newPassword = systemTestParameter.getNewPassword();

		systemFacade.changeUserPassword(oldPassword, newPassword);
	}

	/**
	 * Tests {@link BCiSystemFacade#giveConsentToPersonalDataProcessing()}
	 *
	 */
	@Test
	public void testGiveConsentToPersonalDataProcessing() {
		BCsAssert.assertMethodCall(
				() -> systemFacade.giveConsentToPersonalDataProcessing(),
				systemTestParameter.getExpectedExceptions().getExpectedGiveConsentToPersonalDataException());
	}

	/**
	 * Tests {@link BCiSystemFacade#withdrawConsentToPersonalDataProcessing()}
	 *
	 */
	@Test
	public void testWithdrawConsentToPersonalDataProcessing() {

		final String expectedBlockedValue = "***";
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCiSessionUser sessionUser = getSessionUser();

		BCiMethodCallResult<Void> methodCallResult = BCsAssert.assertMethodCall(
				() -> systemFacade.withdrawConsentToPersonalDataProcessing(),
				systemTestParameter.getExpectedExceptions().getExpectedWithdrawConsentToPersonalDataException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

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
	 * Tests {@link BCiSystemFacade#getExternalBankProductBrowseView(BCiDataFilterITO)}
	 *
	 */
	@Test
	public void testGetExternalBankProductBrowseView() {

		final BCigdDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();

		BCsAssert.assertMethodCall(
				() -> assertDataBrowseViewMethodCall(
						() -> systemFacade.getExternalBankProductBrowseView(dataFilterITO),
						systemTestParameter.getExpectedExternalBankProductCount()),
				systemTestParameter.getExpectedExceptions().getExpectedExternalBankProductBrowseViewException());
	}

	/**
	 * Tests
	 * {@link BCiSystemFacade#getExternalBankProductBrowseExport(BCiExportDataFilterITO)}
	 *
	 */
	@Test
	public void testGetExternalBankProductBrowseExport() {

		BCsAssert.assertMethodCall(
				() -> {

					final BCiExportDataFilterITO<Object> filter = BCsFilterUtils.createDefaultExportDataFilter(
							new String[] { BCcgTOMetadata.SYSTEM_EXTERNAL_BANK_PRODUCT_ITEM_OTO.EXTERNAL_BANK_PRODUCT_ID },
							null);

					assertDataGenerationMethodCall(() -> systemFacade.getExternalBankProductBrowseExport(filter));
				},
				systemTestParameter.getExpectedExceptions().getExpectedExternalBankProductBrowseExportException());
	}

	/**
	 * Tests {@link BCiSystemFacade#confirmSystemMessage(BCcDataId)}
	 */
	public void testConfirmSystemMessage() {

		if (systemTestParameter.getSystemMessageId() == null) {
			return;
		}

		systemFacade.confirmSystemMessage(systemTestParameter.getSystemMessageId());
	}

	/**
	 * Tests {@link BCiSystemFacade#cleanDatabase(int)}
	 *
	 */
	@Test
	public void testCleanDatabase() {

		BCsAssert.assertMethodCall(
				() -> systemFacade.cleanDatabase(systemTestParameter.getTemporaryDataMaxAge()),
				systemTestParameter.getExpectedExceptions().getExpectedCleanDatabaseException());

	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return systemTestParameter;
	}

}
