package com.bcpraha.prj.psafs.bl.facade.customer.selection;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiGroupedKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnSortType;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCcgdGridConfigSortITO;
import com.bcpraha.common.common.grid.BCiGridConfigSortITO;
import com.bcpraha.common.common.grid.BCigdGridConfigSortITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerInterestType;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerSelectionFacade;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCcgdChangedCustomerSelectionITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCcgdCustomerInterestModificationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCcgdCustomerSelectionFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCcgdNewCustomerSelectionITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiCustomerSelectionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiCustomerSelectionFilterStatisticOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCigdChangedCustomerSelectionITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCigdCustomerInterestModificationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCigdCustomerSelectionFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCigdNewCustomerSelectionITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCnCustomerSelectionType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCnDealerSelectionType;

/**
 * <p>
 * Title: {@link BCtcCustomerSelectionFacadeTest}
 * </p>
 * <p>
 * Description: Customer selection assistant facade test implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 15. 1. 2014 10:42:26
 */
public class BCtcCustomerSelectionFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiCustomerSelectionFacade customerSelectionFacade;

	private final BCiCustomerSelectionFacadeTestParameter customerSelectionFacadeTestParameter;

	/**
	 * Constructs {@link BCtcCustomerSelectionFacadeTest}
	 *
	 * @param aCustomerSelectionFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsCustomerSelectionFacadeTestParameterProvider.class)
	public BCtcCustomerSelectionFacadeTest(BCiCustomerSelectionFacadeTestParameter aCustomerSelectionFacadeTestParameter) {
		super();
		this.customerSelectionFacadeTestParameter = aCustomerSelectionFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiCustomerSelectionFacade#getCustomerSelectionBrowseView(BCiDataFilterITO)}
	 *
	 */
	@Test
	public void testGetCustomerSelectionBrowseView() {

		final BCiCustomerSelectionTestParameter customerSelectionTestParameter = customerSelectionFacadeTestParameter.getCustomerSelectionTestParameter();

		BCigdGridConfigSortITO customerSelectionNameSortITO = new BCcgdGridConfigSortITO();
		customerSelectionNameSortITO.setName(BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_ITEM_OTO.CUSTOMER_SELECTION_NAME);
		customerSelectionNameSortITO.setType(BCnSortType.ASC);

		final List<BCiGridConfigSortITO> sortList = new ArrayList<>();
		sortList.add(customerSelectionNameSortITO);

		BCsAssert.assertMethodCall(
				() -> {

					final BCiDataFilterITO<String> dataFilterITO = BCsFilterUtils.createFilter(
							customerSelectionTestParameter.getCustomerSelectionFilterCondition(),
							sortList);

					assertDataBrowseViewMethodCall(
							() -> customerSelectionFacade.getCustomerSelectionBrowseView(dataFilterITO),
							customerSelectionTestParameter.getExpectedCustomerSelectionCount());
				},
				customerSelectionTestParameter.getExpectedExceptions().getExpectedBrowseViewException());
	}

	/**
	 * Tests
	 * {@link BCiCustomerSelectionFacade#getCustomerSelectionBrowseExportAsyncProcess(BCiExportDataFilterITO)}
	 *
	 */
	@Test(enabled = false)
	public void testGetCustomerSelectionBrowseExportAsyncProcess() {

		BCiCustomerSelectionTestParameter customerSelectionTestParameter = customerSelectionFacadeTestParameter.getCustomerSelectionTestParameter();

		BCsAssert.assertMethodCall(() -> {

			final BCiExportDataFilterITO<Object> filter = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
					BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_ITEM_OTO.CUSTOMER_SELECTION_ID
			}, null);

			assertDataGenerationAsyncProcessMethodCall(() -> {
				String pId = customerSelectionFacade.getCustomerSelectionBrowseExportAsyncProcess(filter);
				return pId;
			}, ASYNC_PROCESS_TIMEOUT_MILLIS);

		}, customerSelectionTestParameter.getExpectedExceptions().getExpectedBrowseExportException());
	}

	/**
	 * Tests
	 * {@link BCiCustomerSelectionFacade#getCustomerSelectionBrowseExport(BCiExportDataFilterITO)}
	 *
	 */
	@Test
	public void testGetCustomerSelectionBrowseExport() {

		BCiCustomerSelectionTestParameter customerSelectionTestParameter = customerSelectionFacadeTestParameter.getCustomerSelectionTestParameter();

		BCsAssert.assertMethodCall(() -> {

			final BCiExportDataFilterITO<Object> filter = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
					BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_ITEM_OTO.CUSTOMER_SELECTION_ID
			}, null);

			assertDataGenerationMethodCall(() -> customerSelectionFacade.getCustomerSelectionBrowseExport(filter));
		}, customerSelectionTestParameter.getExpectedExceptions().getExpectedBrowseExportException());
	}

	/**
	 * Tests {@link BCiCustomerSelectionFacade#getCustomerSelectionDetail(BCcDataId)}
	 *
	 */
	@Test
	public void testGetCustomerSelectionDetail() {

		BCiCustomerSelectionTestParameter customerSelectionTestParameter = customerSelectionFacadeTestParameter.getCustomerSelectionTestParameter();

		final BCcDataId customerSelectionId = customerSelectionTestParameter.getCustomerSelectionId();
		if (customerSelectionId == null) {
			return;
		}

		BCiMethodCallResult<BCiCustomerSelectionDetailOTO> customerSelectionDetailResult = BCsAssert.assertMethodCall(
				() -> customerSelectionFacade.getCustomerSelectionDetail(customerSelectionId),
				customerSelectionTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (customerSelectionDetailResult.isTestSkipped()) {
			return;
		}

		BCiCustomerSelectionDetailOTO customerSelectionDetailOTO = customerSelectionDetailResult.getResult();
		Assert.assertNotNull(customerSelectionDetailOTO);

		Assert.assertEquals(customerSelectionDetailOTO.getCustomerCount(), customerSelectionTestParameter.getExpectedCustomerCount());
		Assert.assertEquals(
				customerSelectionDetailOTO.getCustomerPersonCount(),
				customerSelectionTestParameter.getExpectedCustomerPersonCount());
	}

	/**
	 * Tests
	 * {@link BCiCustomerSelectionFacade#createCustomerSelection(com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiNewCustomerSelectionITO)}
	 *
	 */
	@Test
	public void testCreateCustomerSelection() {

		BCiCustomerSelectionTestParameter customerSelectionTestParameter = customerSelectionFacadeTestParameter.getCustomerSelectionTestParameter();

		final BCigdNewCustomerSelectionITO newCustomerSelectionITO = new BCcgdNewCustomerSelectionITO();
		newCustomerSelectionITO.setCustomerSelectionName("Test selection #2");

		BCiMethodCallResult<BCcDataId> createCustomerSelectionResult = BCsAssert.assertMethodCall(() -> customerSelectionFacade.createCustomerSelection(
				newCustomerSelectionITO), customerSelectionTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (createCustomerSelectionResult.isTestSkipped()) {
			return;
		}

		BCcDataId newCustomerSelectionId = createCustomerSelectionResult.getResult();

		BCiCustomerSelectionDetailOTO customerSelectionDetailOTO = customerSelectionFacade.getCustomerSelectionDetail(newCustomerSelectionId);
		Assert.assertNotNull(customerSelectionDetailOTO);
		Assert.assertEquals(customerSelectionDetailOTO.getCustomerSelectionName(), newCustomerSelectionITO.getCustomerSelectionName());
	}

	/**
	 * Tests
	 * {@link BCiCustomerSelectionFacade#modifyCustomerSelection(com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiChangedCustomerSelectionITO)}
	 *
	 */
	@Test
	public void testModifyCustomerSelection() {

		BCiCustomerSelectionTestParameter customerSelectionTestParameter = customerSelectionFacadeTestParameter.getCustomerSelectionTestParameter();

		final BCcDataId customerSelectionId = customerSelectionTestParameter.getCustomerSelectionId();
		if (customerSelectionId == null) {
			return;
		}

		BCiMethodCallResult<BCiCustomerSelectionDetailOTO> customerSelectionDetailResult = BCsAssert.assertMethodCall(
				() -> customerSelectionFacade.getCustomerSelectionDetail(customerSelectionId),
				customerSelectionTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (customerSelectionDetailResult.isTestSkipped()) {
			return;
		}

		BCiCustomerSelectionDetailOTO customerSelectionDetailOTO = customerSelectionDetailResult.getResult();

		final BCigdChangedCustomerSelectionITO changedCustomerSelectionITO = new BCcgdChangedCustomerSelectionITO();
		changedCustomerSelectionITO.setCustomerSelectionId(customerSelectionId);
		changedCustomerSelectionITO.setCustomerSelectionName("Test selection #2");
		changedCustomerSelectionITO.setChangeTimestamp(customerSelectionDetailOTO.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyCustomerSelectionResult = BCsAssert.assertMethodCall(() -> customerSelectionFacade.modifyCustomerSelection(
				changedCustomerSelectionITO), customerSelectionTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyCustomerSelectionResult.isTestSkipped()) {
			return;
		}

		BCiCustomerSelectionDetailOTO modifiedCustomerSelectionDetailOTO = customerSelectionFacade.getCustomerSelectionDetail(
				customerSelectionId);
		Assert.assertNotNull(modifiedCustomerSelectionDetailOTO);
		Assert.assertEquals(
				modifiedCustomerSelectionDetailOTO.getCustomerSelectionName(),
				changedCustomerSelectionITO.getCustomerSelectionName());
	}

	/**
	 * Tests {@link BCiCustomerSelectionFacade#deleteCustomerSelection(BCcDataId)}
	 *
	 */
	@Test
	public void testDeleteCustomerSelection() {

		BCiCustomerSelectionTestParameter customerSelectionTestParameter = customerSelectionFacadeTestParameter.getCustomerSelectionTestParameter();

		final BCcDataId customerSelectionId = customerSelectionTestParameter.getCustomerSelectionId();
		if (customerSelectionId == null) {
			return;
		}

		BCiMethodCallResult<Void> deleteCustomerSelectionResult = BCsAssert.assertMethodCall(() -> customerSelectionFacade.deleteCustomerSelection(
				customerSelectionId), customerSelectionTestParameter.getExpectedExceptions().getExpectedDeletionException());

		if (deleteCustomerSelectionResult.isTestSkipped()) {
			return;
		}

		BCsAssert.assertMethodCall(() -> {
			BCiCustomerSelectionDetailOTO customerSelectionDetailOTO = customerSelectionFacade.getCustomerSelectionDetail(customerSelectionId);
			return customerSelectionDetailOTO;
		}, BCxDataNotFoundException.class);
	}

	/**
	 * Tests
	 * {@link BCiCustomerSelectionFacade#getCustomerSelectionMemberBrowseView(BCcDataId, BCiDataFilterITO)}
	 *
	 */
	@Test
	public void testGetCustomerSelectionMemberBrowseView() {

		final BCiCustomerSelectionTestParameter customerSelectionTestParameter = customerSelectionFacadeTestParameter.getCustomerSelectionTestParameter();
		final BCiCustomerSelectionMemberTestParameter customerSelectionMemberTestParameter = customerSelectionFacadeTestParameter.getCustomerSelectionMemberTestParameter();

		final BCcDataId customerSelectionId = customerSelectionTestParameter.getCustomerSelectionId();
		if (customerSelectionId == null) {
			return;
		}

		BCigdGridConfigSortITO customerNameSortITO = new BCcgdGridConfigSortITO();
		customerNameSortITO.setName(BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_MEMBER_ITEM_OTO.CUSTOMER_NAME);
		customerNameSortITO.setType(BCnSortType.ASC);

		final List<BCiGridConfigSortITO> sortList = new ArrayList<>();
		sortList.add(customerNameSortITO);

		BCsAssert.assertMethodCall(
				() -> {

					final BCiDataFilterITO<String> dataFilterITO = BCsFilterUtils.createFilter(
							customerSelectionMemberTestParameter.getCustomerSelectionMemberFilterCondition(),
							sortList);

					assertDataBrowseViewMethodCall(
							() ->
									customerSelectionFacade.getCustomerSelectionMemberBrowseView(
											customerSelectionId,
											dataFilterITO),
							customerSelectionMemberTestParameter.getExpectedCustomerSelectionMemberCount());

				},
				customerSelectionTestParameter.getExpectedExceptions().getExpectedBrowseViewException());
	}

	/**
	 * Tests
	 * {@link BCiCustomerSelectionFacade#getCustomerSelectionMemberBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 *
	 */
	@Test(enabled = false)
	public void testGetCustomerSelectionMemberBrowseExportAsyncProcess() {

		BCiCustomerSelectionTestParameter customerSelectionTestParameter = customerSelectionFacadeTestParameter.getCustomerSelectionTestParameter();
		BCiCustomerSelectionMemberTestParameter customerSelectionMemberTestParameter = customerSelectionFacadeTestParameter.getCustomerSelectionMemberTestParameter();

		final BCcDataId customerSelectionId = customerSelectionTestParameter.getCustomerSelectionId();
		if (customerSelectionId == null) {
			return;
		}

		BCsAssert.assertMethodCall(() -> {

			final BCiExportDataFilterITO<Object> filter = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
					BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_MEMBER_ITEM_OTO.CUSTOMER_SELECTION_MEMBER_ID
			}, null);

			assertDataGenerationAsyncProcessMethodCall(() -> {
				String pId = customerSelectionFacade.getCustomerSelectionMemberBrowseExportAsyncProcess(customerSelectionId, filter);
				return pId;
			}, ASYNC_PROCESS_TIMEOUT_MILLIS);

		}, customerSelectionMemberTestParameter.getExpectedExceptions().getExpectedBrowseExportException());
	}

	/**
	 * Tests
	 * {@link BCiCustomerSelectionFacade#getCustomerSelectionBrowseExport(BCiExportDataFilterITO)}
	 *
	 */
	@Test
	public void testGetCustomerSelectionMemberBrowseExport() {

		BCiCustomerSelectionTestParameter customerSelectionTestParameter = customerSelectionFacadeTestParameter.getCustomerSelectionTestParameter();
		BCiCustomerSelectionMemberTestParameter customerSelectionMemberTestParameter = customerSelectionFacadeTestParameter.getCustomerSelectionMemberTestParameter();

		final BCcDataId customerSelectionId = customerSelectionTestParameter.getCustomerSelectionId();
		if (customerSelectionId == null) {
			return;
		}

		BCsAssert.assertMethodCall(() -> {

			final BCiExportDataFilterITO<Object> filter = BCsFilterUtils.createDefaultExportDataFilter(new String[] {
					BCcgTOMetadata.CUSTOMER_CUSTOMER_SELECTION_MEMBER_ITEM_OTO.CUSTOMER_SELECTION_MEMBER_ID
			}, null);

			assertDataGenerationMethodCall(() -> customerSelectionFacade.getCustomerSelectionMemberBrowseExport(customerSelectionId, filter));

		}, customerSelectionMemberTestParameter.getExpectedExceptions().getExpectedBrowseExportException());
	}

	/**
	 * Tests {@link BCiCustomerSelectionFacade#findCustomerPersons(String)
	 */
	@Test
	public void testFindCustomerPersons() {

		List<BCiKeyValueOTO<BCcDataId, String>> customerPersonList = customerSelectionFacade.findCustomerPersons(null);
		Assert.assertNotNull(customerPersonList);
	}

	/**
	 * Tests {@link BCiCustomerSelectionFacade#addCustomerSelectionMember(BCcDataId, BCcDataId)}
	 *
	 */
	@Test
	public void testAddCustomerSelectionMember() {

		BCiCustomerSelectionTestParameter customerSelectionTestParameter = customerSelectionFacadeTestParameter.getCustomerSelectionTestParameter();
		BCiCustomerSelectionMemberTestParameter customerSelectionMemberTestParameter = customerSelectionFacadeTestParameter.getCustomerSelectionMemberTestParameter();

		final BCcDataId customerSelectionId = customerSelectionTestParameter.getCustomerSelectionId();
		if (customerSelectionId == null) {
			return;
		}

		BCiMethodCallResult<BCiCustomerSelectionDetailOTO> customerSelectionDetailResult = BCsAssert.assertMethodCall(
				() -> customerSelectionFacade.getCustomerSelectionDetail(customerSelectionId),
				customerSelectionTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (customerSelectionDetailResult.isTestSkipped()) {
			return;
		}

		BCiCustomerSelectionDetailOTO customerSelectionDetailOTO = customerSelectionDetailResult.getResult();

		List<BCiKeyValueOTO<BCcDataId, String>> customerPersonList = customerSelectionFacade.findCustomerPersons(
				customerSelectionMemberTestParameter.getCustomerPersonSearchPattern());
		Assert.assertFalse(customerPersonList.isEmpty());

		final BCcDataId customerPersonId = customerPersonList.get(0).getId();

		BCiMethodCallResult<Void> addCustomerSelectionMemberResult = BCsAssert.assertMethodCall(() -> customerSelectionFacade.addCustomerSelectionMember(
				customerSelectionId,
				customerPersonId), customerSelectionMemberTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (addCustomerSelectionMemberResult.isTestSkipped()) {
			return;
		}

		BCiCustomerSelectionDetailOTO updatedCustomerSelectionDetailOTO = customerSelectionFacade.getCustomerSelectionDetail(customerSelectionId);
		Assert.assertNotNull(updatedCustomerSelectionDetailOTO);

		Assert.assertEquals(
				updatedCustomerSelectionDetailOTO.getCustomerCount(),
				Integer.valueOf(customerSelectionDetailOTO.getCustomerCount() + 1));
		Assert.assertEquals(
				updatedCustomerSelectionDetailOTO.getCustomerPersonCount(),
				Integer.valueOf(customerSelectionDetailOTO.getCustomerPersonCount() + 1));
	}

	/**
	 * Tests
	 * {@link BCiCustomerSelectionFacade#addCustomerSelectionMembers(BCcDataId, com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiCustomerSelectionFilterITO)}
	 *
	 */
	@Test
	public void testAddCustomerSelectionMembers() {

		BCiCustomerSelectionTestParameter customerSelectionTestParameter = customerSelectionFacadeTestParameter.getCustomerSelectionTestParameter();
		BCiCustomerSelectionMemberTestParameter customerSelectionMemberTestParameter = customerSelectionFacadeTestParameter.getCustomerSelectionMemberTestParameter();

		final BCcDataId customerSelectionId = customerSelectionTestParameter.getCustomerSelectionId();
		if (customerSelectionId == null) {
			return;
		}

		BCiMethodCallResult<BCiCustomerSelectionDetailOTO> customerSelectionDetailResult = BCsAssert.assertMethodCall(
				() -> customerSelectionFacade.getCustomerSelectionDetail(customerSelectionId),
				customerSelectionTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (customerSelectionDetailResult.isTestSkipped()) {
			return;
		}

		BCiCustomerSelectionDetailOTO customerSelectionDetailOTO = customerSelectionDetailResult.getResult();

		final BCigdCustomerSelectionFilterITO customerSelectionFilterITO = new BCcgdCustomerSelectionFilterITO();
		customerSelectionFilterITO.setCustomerSelectionType(BCnCustomerSelectionType.CUSTOMER);
		customerSelectionFilterITO.setDealerSelectionType(BCnDealerSelectionType.ALL_DEALERS);
		customerSelectionFilterITO.setDealerList(null);
		customerSelectionFilterITO.setCustomerTypeList(null);
		customerSelectionFilterITO.setCustomerInterestList(null);
		customerSelectionFilterITO.setCustomerBranchList(null);
		customerSelectionFilterITO.setResponsibleSalesAreaUserList(null);
		customerSelectionFilterITO.setCustomerPersonResponsibleUserList(null);
		customerSelectionFilterITO.setIsPhoneNotAllowed(null);
		customerSelectionFilterITO.setIsMobileNotAllowed(null);
		customerSelectionFilterITO.setIsPostNotAllowed(null);
		customerSelectionFilterITO.setIsEmailNotAllowed(null);
		customerSelectionFilterITO.setZipList(null);

		BCiMethodCallResult<Void> addCustomerSelectionMembersResult = BCsAssert.assertMethodCall(() -> customerSelectionFacade.addCustomerSelectionMembers(
				customerSelectionId,
				customerSelectionFilterITO), customerSelectionMemberTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (addCustomerSelectionMembersResult.isTestSkipped()) {
			return;
		}

		BCiCustomerSelectionDetailOTO updatedCustomerSelectionDetailOTO = customerSelectionFacade.getCustomerSelectionDetail(customerSelectionId);
		Assert.assertNotNull(updatedCustomerSelectionDetailOTO);

		Assert.assertEquals(updatedCustomerSelectionDetailOTO.getCustomerPersonCount(), customerSelectionDetailOTO.getCustomerPersonCount());
	}

	/**
	 * Tests {@link BCiCustomerSelectionFacade#removeCustomerSelectionMember(BCcDataId)}
	 *
	 */
	@Test
	public void testRemoveCustomerSelectionMember() {

		BCiCustomerSelectionTestParameter customerSelectionTestParameter = customerSelectionFacadeTestParameter.getCustomerSelectionTestParameter();
		BCiCustomerSelectionMemberTestParameter customerSelectionMemberTestParameter = customerSelectionFacadeTestParameter.getCustomerSelectionMemberTestParameter();

		final BCcDataId customerSelectionId = customerSelectionTestParameter.getCustomerSelectionId();
		final BCcDataId customerSelectionMemberId = customerSelectionMemberTestParameter.getCustomerSelectionMemberId();
		if (customerSelectionId == null) {
			return;
		}

		BCiMethodCallResult<BCiCustomerSelectionDetailOTO> customerSelectionDetailResult = BCsAssert.assertMethodCall(
				() -> customerSelectionFacade.getCustomerSelectionDetail(customerSelectionId),
				customerSelectionTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (customerSelectionDetailResult.isTestSkipped()) {
			return;
		}

		BCiCustomerSelectionDetailOTO customerSelectionDetailOTO = customerSelectionDetailResult.getResult();

		BCiMethodCallResult<Void> removeCustomerSelectionMemberResult = BCsAssert.assertMethodCall(() -> customerSelectionFacade.removeCustomerSelectionMember(
				customerSelectionMemberId), customerSelectionMemberTestParameter.getExpectedExceptions().getExpectedDeletionException());

		if (removeCustomerSelectionMemberResult.isTestSkipped()) {
			return;
		}

		BCiCustomerSelectionDetailOTO updatedCustomerSelectionDetailOTO = customerSelectionFacade.getCustomerSelectionDetail(customerSelectionId);
		Assert.assertNotNull(updatedCustomerSelectionDetailOTO);

		Assert.assertEquals(
				updatedCustomerSelectionDetailOTO.getCustomerCount(),
				Integer.valueOf(customerSelectionDetailOTO.getCustomerCount() - 1));
	}

	/**
	 * Tests
	 * {@link BCiCustomerSelectionFacade#removeCustomerSelectionMembers(BCcDataId, com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiCustomerSelectionFilterITO)}
	 *
	 */
	@Test
	public void testRemoveCustomerSelectionMembers() {

		BCiCustomerSelectionTestParameter customerSelectionTestParameter = customerSelectionFacadeTestParameter.getCustomerSelectionTestParameter();
		BCiCustomerSelectionMemberTestParameter customerSelectionMemberTestParameter = customerSelectionFacadeTestParameter.getCustomerSelectionMemberTestParameter();

		final BCcDataId customerSelectionId = customerSelectionTestParameter.getCustomerSelectionId();
		if (customerSelectionId == null) {
			return;
		}

		BCiMethodCallResult<BCiCustomerSelectionDetailOTO> customerSelectionDetailResult = BCsAssert.assertMethodCall(
				() -> customerSelectionFacade.getCustomerSelectionDetail(customerSelectionId),
				customerSelectionTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (customerSelectionDetailResult.isTestSkipped()) {
			return;
		}

		BCiCustomerSelectionDetailOTO customerSelectionDetailOTO = customerSelectionDetailResult.getResult();

		final BCigdCustomerSelectionFilterITO customerSelectionFilterITO = new BCcgdCustomerSelectionFilterITO();
		customerSelectionFilterITO.setCustomerSelectionType(BCnCustomerSelectionType.CUSTOMER);
		customerSelectionFilterITO.setDealerSelectionType(BCnDealerSelectionType.ALL_DEALERS);
		customerSelectionFilterITO.setDealerList(null);
		customerSelectionFilterITO.setCustomerTypeList(null);
		customerSelectionFilterITO.setCustomerInterestList(null);
		customerSelectionFilterITO.setCustomerBranchList(null);
		customerSelectionFilterITO.setResponsibleSalesAreaUserList(null);
		customerSelectionFilterITO.setCustomerPersonResponsibleUserList(null);
		customerSelectionFilterITO.setIsPhoneNotAllowed(null);
		customerSelectionFilterITO.setIsMobileNotAllowed(null);
		customerSelectionFilterITO.setIsPostNotAllowed(null);
		customerSelectionFilterITO.setIsEmailNotAllowed(null);
		customerSelectionFilterITO.setZipList(null);

		BCiMethodCallResult<Void> removeCustomerSelectionMembersResult = BCsAssert.assertMethodCall(() -> customerSelectionFacade.removeCustomerSelectionMembers(
				customerSelectionId,
				customerSelectionFilterITO), customerSelectionMemberTestParameter.getExpectedExceptions().getExpectedDeletionException());

		if (removeCustomerSelectionMembersResult.isTestSkipped()) {
			return;
		}

		BCiCustomerSelectionDetailOTO updatedCustomerSelectionDetailOTO = customerSelectionFacade.getCustomerSelectionDetail(customerSelectionId);
		Assert.assertNotNull(updatedCustomerSelectionDetailOTO);

		Assert.assertEquals(updatedCustomerSelectionDetailOTO.getCustomerPersonCount(), customerSelectionDetailOTO.getCustomerPersonCount());
	}

	/**
	 * Tests {@link BCiCustomerSelectionFacade#removeAllCustomerSelectionMembers(BCcDataId)}
	 *
	 */
	@Test
	public void testRemoveAllCustomerSelectionMembers() {

		BCiCustomerSelectionTestParameter customerSelectionTestParameter = customerSelectionFacadeTestParameter.getCustomerSelectionTestParameter();
		BCiCustomerSelectionMemberTestParameter customerSelectionMemberTestParameter = customerSelectionFacadeTestParameter.getCustomerSelectionMemberTestParameter();

		final BCcDataId customerSelectionId = customerSelectionTestParameter.getCustomerSelectionId();
		if (customerSelectionId == null) {
			return;
		}

		BCiMethodCallResult<Void> removeAllCustomerSelectionMembersResult = BCsAssert.assertMethodCall(() -> customerSelectionFacade.removeAllCustomerSelectionMembers(
				customerSelectionId), customerSelectionMemberTestParameter.getExpectedExceptions().getExpectedDeletionException());

		if (removeAllCustomerSelectionMembersResult.isTestSkipped()) {
			return;
		}

		BCiCustomerSelectionDetailOTO updatedCustomerSelectionDetailOTO = customerSelectionFacade.getCustomerSelectionDetail(customerSelectionId);
		Assert.assertNotNull(updatedCustomerSelectionDetailOTO);

		Assert.assertEquals(updatedCustomerSelectionDetailOTO.getCustomerCount(), Integer.valueOf(0));
		Assert.assertEquals(updatedCustomerSelectionDetailOTO.getCustomerPersonCount(), Integer.valueOf(0));
	}

	/**
	 * Tests
	 * {@link BCiCustomerSelectionFacade#testAddingCustomerSelectionMembers(BCcDataId, com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiCustomerSelectionFilterITO)}
	 *
	 */
	@Test
	public void testTestAddingCustomerSelectionMembers() {

		BCiCustomerSelectionTestParameter customerSelectionTestParameter = customerSelectionFacadeTestParameter.getCustomerSelectionTestParameter();
		BCiCustomerSelectionMemberTestParameter customerSelectionMemberTestParameter = customerSelectionFacadeTestParameter.getCustomerSelectionMemberTestParameter();

		final BCcDataId customerSelectionId = customerSelectionTestParameter.getCustomerSelectionId();
		if (customerSelectionId == null) {
			return;
		}
		final BCigdCustomerSelectionFilterITO customerSelectionFilterITO = new BCcgdCustomerSelectionFilterITO();
		customerSelectionFilterITO.setCustomerSelectionType(BCnCustomerSelectionType.CUSTOMER);
		customerSelectionFilterITO.setDealerSelectionType(BCnDealerSelectionType.ALL_DEALERS);
		customerSelectionFilterITO.setDealerList(null);
		customerSelectionFilterITO.setCustomerTypeList(null);
		customerSelectionFilterITO.setCustomerInterestList(null);
		customerSelectionFilterITO.setCustomerBranchList(null);
		customerSelectionFilterITO.setResponsibleSalesAreaUserList(null);
		customerSelectionFilterITO.setCustomerPersonResponsibleUserList(null);
		customerSelectionFilterITO.setIsPhoneNotAllowed(null);
		customerSelectionFilterITO.setIsMobileNotAllowed(null);
		customerSelectionFilterITO.setIsPostNotAllowed(null);
		customerSelectionFilterITO.setIsEmailNotAllowed(null);
		customerSelectionFilterITO.setZipList(null);

		BCiMethodCallResult<BCiCustomerSelectionFilterStatisticOTO> testAddingCustomerSelectionMembersResult = BCsAssert.assertMethodCall(
				() -> customerSelectionFacade.testAddingCustomerSelectionMembers(customerSelectionId, customerSelectionFilterITO),
				customerSelectionMemberTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (testAddingCustomerSelectionMembersResult.isTestSkipped()) {
			return;
		}

		BCiCustomerSelectionFilterStatisticOTO customerSelectionFilterStatisticOTO = testAddingCustomerSelectionMembersResult.getResult();
		Assert.assertNotNull(customerSelectionFilterStatisticOTO);
	}

	/**
	 * Tests
	 * {@link BCiCustomerSelectionFacade#testRemovingCustomerSelectionMembers(BCcDataId, com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiCustomerSelectionFilterITO)}
	 *
	 */
	@Test
	public void testTestRemovingCustomerSelectionMembers() {

		BCiCustomerSelectionTestParameter customerSelectionTestParameter = customerSelectionFacadeTestParameter.getCustomerSelectionTestParameter();
		BCiCustomerSelectionMemberTestParameter customerSelectionMemberTestParameter = customerSelectionFacadeTestParameter.getCustomerSelectionMemberTestParameter();

		final BCcDataId customerSelectionId = customerSelectionTestParameter.getCustomerSelectionId();
		if (customerSelectionId == null) {
			return;
		}
		final BCigdCustomerSelectionFilterITO customerSelectionFilterITO = new BCcgdCustomerSelectionFilterITO();
		customerSelectionFilterITO.setCustomerSelectionType(BCnCustomerSelectionType.CUSTOMER);
		customerSelectionFilterITO.setDealerSelectionType(BCnDealerSelectionType.ALL_DEALERS);
		customerSelectionFilterITO.setDealerList(null);
		customerSelectionFilterITO.setCustomerTypeList(null);
		customerSelectionFilterITO.setCustomerInterestList(null);
		customerSelectionFilterITO.setCustomerBranchList(null);
		customerSelectionFilterITO.setResponsibleSalesAreaUserList(null);
		customerSelectionFilterITO.setCustomerPersonResponsibleUserList(null);
		customerSelectionFilterITO.setIsPhoneNotAllowed(null);
		customerSelectionFilterITO.setIsMobileNotAllowed(null);
		customerSelectionFilterITO.setIsPostNotAllowed(null);
		customerSelectionFilterITO.setIsEmailNotAllowed(null);
		customerSelectionFilterITO.setZipList(null);

		BCiMethodCallResult<BCiCustomerSelectionFilterStatisticOTO> testRemovingCustomerSelectionMembersResult = BCsAssert.assertMethodCall(
				() -> customerSelectionFacade.testRemovingCustomerSelectionMembers(customerSelectionId, customerSelectionFilterITO),
				customerSelectionMemberTestParameter.getExpectedExceptions().getExpectedDeletionException());

		if (testRemovingCustomerSelectionMembersResult.isTestSkipped()) {
			return;
		}

		BCiCustomerSelectionFilterStatisticOTO customerSelectionFilterStatisticOTO = testRemovingCustomerSelectionMembersResult.getResult();
		Assert.assertNotNull(customerSelectionFilterStatisticOTO);
	}

	/**
	 * Tests {@link BCiCustomerSelectionFacade#getAvailableCustomerBranchList()}
	 */
	@Test
	public void testGetAvailableCustomerBranchList() {

		List<BCiGroupedKeyValueOTO<BCcDataId, String>> customerBranchList = customerSelectionFacade.getAvailableCustomerBranchList();
		Assert.assertNotNull(customerBranchList);
		Assert.assertFalse(customerBranchList.isEmpty());
	}

	/**
	 * Tests
	 * {@link BCiCustomerSelectionFacade#getAvailableCustomerInterestList(com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerInterestType)}
	 */
	@Test
	public void testGetAvailableCustomerInterestList() {

		for (BCnCustomerInterestType customerInterestType : BCnCustomerInterestType.values()) {
			List<BCiGroupedKeyValueOTO<BCcDataId, String>> availableCustomerInterestList = customerSelectionFacade.getAvailableCustomerInterestList(
					customerInterestType);
			Assert.assertNotNull(availableCustomerInterestList);
			Assert.assertFalse(availableCustomerInterestList.isEmpty());
		}
	}

	/**
	 * Tests {@link BCiCustomerSelectionFacade#getAvailableResponsibleSalesAreaUserList()}
	 */
	@Test
	public void testGetAvailableResponsibleSalesAreaUserList() {

		List<BCiKeyValueOTO<BCcDataId, String>> userList = customerSelectionFacade.getAvailableResponsibleSalesAreaUserList();
		Assert.assertNotNull(userList);
		Assert.assertFalse(userList.isEmpty());
	}

	/**
	 * Tests
	 * {@link BCiCustomerSelectionFacade#getAvailableZipCodeList(String, String, String, String)}
	 */
	@Test()
	public void testGetAvailableZipCodeList() {

		List<String> zipCodeList = customerSelectionFacade.getAvailableZipCodeList(null, null, "1", null);
		Assert.assertNotNull(zipCodeList);

		zipCodeList = customerSelectionFacade.getAvailableZipCodeList(null, null, "1", "9");
		Assert.assertNotNull(zipCodeList);
		Assert.assertFalse(zipCodeList.isEmpty());
	}

	/**
	 * Tests {@link BCiCustomerSelectionFacade#findCustomerSelections(String)}
	 */
	@Test()
	public void testFindCustomerSelections() {
		List<BCiKeyValueOTO<BCcDataId, String>> customerSelectionList = customerSelectionFacade.findCustomerSelections(null);
		Assert.assertNotNull(customerSelectionList);
		Assert.assertFalse(customerSelectionList.isEmpty());
	}

	/**
	 * Tests
	 * {@link BCiCustomerSelectionFacade#modifyCustomerInterests(com.bcpraha.prj.psafs.bl.facade.to.customer.selection.BCiCustomerInterestModificationDataITO)}
	 *
	 */
	@Test()
	public void testModifyCustomerInterests() {

		BCiCustomerSelectionTestParameter customerSelectionTestParameter = customerSelectionFacadeTestParameter.getCustomerSelectionTestParameter();

		final BCcDataId customerSelectionId = customerSelectionTestParameter.getCustomerSelectionId();
		if (customerSelectionId == null) {
			return;
		}

		List<BCcDataId> customerInterestListForAdding = new ArrayList<>();
		List<BCcDataId> customerInterestListForRemoving = new ArrayList<>();

		List<BCiGroupedKeyValueOTO<BCcDataId, String>> availableCustomerInterestList = customerSelectionFacade.getAvailableCustomerInterestList(
				BCnCustomerInterestType.CUSTOMER);
		int i = 0;
		for (BCiGroupedKeyValueOTO<BCcDataId, String> customerInterestOTO : availableCustomerInterestList) {
			if (i % 2 == 0) {
				customerInterestListForAdding.add(customerInterestOTO.getId());
			}
			else {
				customerInterestListForRemoving.add(customerInterestOTO.getId());
			}
			i++;
		}

		availableCustomerInterestList = customerSelectionFacade.getAvailableCustomerInterestList(BCnCustomerInterestType.CUSTOMER_PERSON);
		for (BCiGroupedKeyValueOTO<BCcDataId, String> customerInterestOTO : availableCustomerInterestList) {
			if (i % 2 == 0) {
				customerInterestListForAdding.add(customerInterestOTO.getId());
			}
			else {
				customerInterestListForRemoving.add(customerInterestOTO.getId());
			}
			i++;
		}

		final BCigdCustomerInterestModificationDataITO customerInterestModificationDataITO = new BCcgdCustomerInterestModificationDataITO();
		customerInterestModificationDataITO.setCustomerSelectionId(customerSelectionId);
		customerInterestModificationDataITO.setCustomerInterestListForAdding(customerInterestListForAdding);
		customerInterestModificationDataITO.setCustomerInterestListForRemoving(customerInterestListForRemoving);

		BCsAssert.assertMethodCall(() -> customerSelectionFacade.modifyCustomerInterests(customerInterestModificationDataITO), customerSelectionTestParameter.getExpectedExceptions().getExpectedCustomerInterestsModificationException());

	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return this.customerSelectionFacadeTestParameter;
	}

}