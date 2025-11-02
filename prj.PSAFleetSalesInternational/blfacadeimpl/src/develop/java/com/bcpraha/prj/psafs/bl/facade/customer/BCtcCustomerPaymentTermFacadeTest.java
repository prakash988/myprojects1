package com.bcpraha.prj.psafs.bl.facade.customer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCcgdGridConfigurationOTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerPaymentTermApprovalGridViewType;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.customer.paymentterm.BCiCustomerPaymentTermApprovalTestParameter;
import com.bcpraha.prj.psafs.bl.facade.customer.paymentterm.BCiCustomerPaymentTermFacadeTestParameter;
import com.bcpraha.prj.psafs.bl.facade.customer.paymentterm.BCiCustomerPaymentTermTestParameter;
import com.bcpraha.prj.psafs.bl.facade.customer.paymentterm.BCsCustomerPaymentTermFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCcgdChangedCustomerPaymentTermITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCcgdNewCustomerPaymentTermITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiChangedCustomerPaymentTermITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiCustomerPaymentTermDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCiNewCustomerPaymentTermITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCigdChangedCustomerPaymentTermITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm.BCigdNewCustomerPaymentTermITO;

/**
 * <p>
 * Title: {@link BCtcCustomerPaymentTermFacadeTest}
 * </p>
 * <p>
 * Description: Customer payment term facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.03.2023 11:39
 */
public class BCtcCustomerPaymentTermFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiCustomerPaymentTermFacade customerPaymentTermFacade;

	private final BCiCustomerPaymentTermFacadeTestParameter customerPaymentTermFacadeTestParameter;

	/**
	 * Constructs {@link BCtcCustomerPaymentTermFacadeTest}
	 *
	 * @param aCustomerPaymentTermFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsCustomerPaymentTermFacadeTestParameterProvider.class)
	public BCtcCustomerPaymentTermFacadeTest(BCiCustomerPaymentTermFacadeTestParameter aCustomerPaymentTermFacadeTestParameter) {
		super();
		this.customerPaymentTermFacadeTestParameter = aCustomerPaymentTermFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiCustomerPaymentTermFacade#getCustomerPaymentTermBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetCustomerPaymentTermBrowseView() {

		BCiCustomerPaymentTermTestParameter customerPaymentTermTestParameter = customerPaymentTermFacadeTestParameter.getCustomerPaymentTermTestParameter();

		testBrowseViewMethod(
				(e) -> customerPaymentTermFacade.getCustomerPaymentTermBrowseView(customerPaymentTermTestParameter.getCustomerId(), e),
				customerPaymentTermTestParameter.getCustomerPaymentTermFilterCondition(),
				BCcgFacadeTOMetadata.CUSTOMER_PAYMENTTERM_CUSTOMER_PAYMENT_TERM_ITEM_OTO.PAYMENT_TERM_LEAD_TYPE_NAME,
				customerPaymentTermTestParameter.getExpectedCustomerPaymentTermCount(),
				customerPaymentTermTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests
	 * {@link BCiCustomerPaymentTermFacade#getCustomerPaymentTermBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetCustomerPaymentTermBrowseExportAsyncProcess() {

		BCiCustomerPaymentTermTestParameter customerPaymentTermTestParameter = customerPaymentTermFacadeTestParameter.getCustomerPaymentTermTestParameter();
		testBrowseExportAsyncMethod(
				(e) -> customerPaymentTermFacade.getCustomerPaymentTermBrowseExportAsyncProcess(
						customerPaymentTermTestParameter.getCustomerId(),
						e),
				customerPaymentTermTestParameter.getCustomerPaymentTermFilterCondition(),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_FLAT_ITEM_OTO.class,
				customerPaymentTermTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCustomerPaymentTermFacade#getCustomerPaymentTermDetail(BCcDataId)}
	 */
	@Test
	public void testGetCustomerPaymentTermDetail() {

		BCiCustomerPaymentTermTestParameter customerPaymentTermTestParameter = customerPaymentTermFacadeTestParameter.getCustomerPaymentTermTestParameter();
		testViewDetailMethod(
				customerPaymentTermTestParameter.getCustomerPaymentTermId(),
				customerPaymentTermFacade::getCustomerPaymentTermDetail,
				customerPaymentTermTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCustomerPaymentTermFacade#createCustomerPaymentTerm(BCiNewCustomerPaymentTermITO)}
	 */
	@Test
	public void testCreateCustomerPaymentTerm() {

		BCiCustomerPaymentTermTestParameter customerPaymentTermTestParameter = customerPaymentTermFacadeTestParameter.getCustomerPaymentTermTestParameter();
		BCiMethodCallResult<BCiCustomerPaymentTermDetailOTO> customerPaymentTermDetailMethodCallResult = BCsAssert.assertMethodCall(
				() -> customerPaymentTermFacade.getCustomerPaymentTermDetailForNew(customerPaymentTermTestParameter.getCustomerId()),
				customerPaymentTermTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (customerPaymentTermDetailMethodCallResult.isTestSkipped()) {
			return;
		}
		BCiCustomerPaymentTermDetailOTO customerPaymentTermDetailOTO = customerPaymentTermDetailMethodCallResult.getResult();

		BCigdNewCustomerPaymentTermITO newCustomerPaymentTermITO = new BCcgdNewCustomerPaymentTermITO();
		newCustomerPaymentTermITO.setCustomerId(customerPaymentTermTestParameter.getCustomerId());
		newCustomerPaymentTermITO.setPaymentTermLeadTimeId(customerPaymentTermTestParameter.getPaymentTermLeadTimeId());
		newCustomerPaymentTermITO.setPaymentTermLeadTimeTypeId(customerPaymentTermTestParameter.getPaymentTermLeadTypeTimeId());
		newCustomerPaymentTermITO.setValidSince(customerPaymentTermDetailOTO.getMinimalValidSince());
		newCustomerPaymentTermITO.setValidUntil(customerPaymentTermDetailOTO.getValidUntil());

		BCsAssert.assertMethodCall(
				() -> customerPaymentTermFacade.createCustomerPaymentTerm(newCustomerPaymentTermITO),
				customerPaymentTermTestParameter.getExpectedExceptions().getExpectedCreationException());
	}

	/**
	 * Tests {@link BCiCustomerPaymentTermFacade#modifyCustomerPaymentTerm(BCiChangedCustomerPaymentTermITO)}
	 */
	@Test
	public void testModifyCustomerPaymentTerm() {

		BCiCustomerPaymentTermTestParameter customerPaymentTermTestParameter = customerPaymentTermFacadeTestParameter.getCustomerPaymentTermTestParameter();
		if (customerPaymentTermTestParameter.getCustomerPaymentTermId() == null) {
			return;
		}

		BCiMethodCallResult<BCiCustomerPaymentTermDetailOTO> customerPaymentTermDetailMethodCallResult = BCsAssert.assertMethodCall(
				() -> customerPaymentTermFacade.getCustomerPaymentTermDetail(customerPaymentTermTestParameter.getCustomerPaymentTermId()),
				customerPaymentTermTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (customerPaymentTermDetailMethodCallResult.isTestSkipped()) {
			return;
		}
		BCiCustomerPaymentTermDetailOTO customerPaymentTermDetailOTO = customerPaymentTermDetailMethodCallResult.getResult();

		BCigdChangedCustomerPaymentTermITO changedCustomerPaymentTermITO = new BCcgdChangedCustomerPaymentTermITO();
		changedCustomerPaymentTermITO.setCustomerPaymentTermId(customerPaymentTermDetailOTO.getCustomerPaymentTermId());
		changedCustomerPaymentTermITO.setChangeTimestamp(customerPaymentTermDetailOTO.getChangeTimestamp());
		changedCustomerPaymentTermITO.setPaymentTermLeadTimeId(customerPaymentTermTestParameter.getPaymentTermLeadTimeId());
		changedCustomerPaymentTermITO.setPaymentTermLeadTimeTypeId(customerPaymentTermTestParameter.getPaymentTermLeadTypeTimeId());
		changedCustomerPaymentTermITO.setValidSince(customerPaymentTermDetailOTO.getValidSince());
		changedCustomerPaymentTermITO.setValidUntil(customerPaymentTermDetailOTO.getValidUntil());

		BCsAssert.assertMethodCall(
				() -> customerPaymentTermFacade.modifyCustomerPaymentTerm(changedCustomerPaymentTermITO),
				customerPaymentTermTestParameter.getExpectedExceptions().getExpectedModificationException());
	}

	/**
	 * Tests {@link BCiCustomerPaymentTermFacade#releaseCustomerPaymentTerm(BCcDataId, Long)}
	 */
	@Test
	public void testReleaseCustomerPaymentTerm() {

		BCiCustomerPaymentTermTestParameter customerPaymentTermTestParameter = customerPaymentTermFacadeTestParameter.getCustomerPaymentTermTestParameter();

		if (customerPaymentTermTestParameter.getCustomerPaymentTermId() == null) {
			return;
		}

		BCiMethodCallResult<BCiCustomerPaymentTermDetailOTO> customerPaymentTermDetailMethodCallResult = BCsAssert.assertMethodCall(
				() -> customerPaymentTermFacade.getCustomerPaymentTermDetail(customerPaymentTermTestParameter.getCustomerPaymentTermId()),
				customerPaymentTermTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (customerPaymentTermDetailMethodCallResult.isTestSkipped()) {
			return;
		}
		BCiCustomerPaymentTermDetailOTO customerPaymentTermDetailOTO = customerPaymentTermDetailMethodCallResult.getResult();

		BCsAssert.assertMethodCall(
				() -> customerPaymentTermFacade.releaseCustomerPaymentTerm(
						customerPaymentTermDetailOTO.getCustomerPaymentTermId(),
						customerPaymentTermDetailOTO.getChangeTimestamp()),
				customerPaymentTermTestParameter.getExpectedExceptions().getExpectedCustomerSubsidiaryReleasingException());
	}

	/**
	 * Tests {@link BCiCustomerPaymentTermFacade#cancelCustomerPaymentTerm(BCcDataId, Long)}
	 */
	@Test
	public void testCancelCustomerPaymentTerm() {

		BCiCustomerPaymentTermTestParameter customerPaymentTermTestParameter = customerPaymentTermFacadeTestParameter.getCustomerPaymentTermTestParameter();

		if (customerPaymentTermTestParameter.getCustomerPaymentTermId() == null) {
			return;
		}

		BCiMethodCallResult<BCiCustomerPaymentTermDetailOTO> customerPaymentTermDetailMethodCallResult = BCsAssert.assertMethodCall(
				() -> customerPaymentTermFacade.getCustomerPaymentTermDetail(customerPaymentTermTestParameter.getCustomerPaymentTermId()),
				customerPaymentTermTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (customerPaymentTermDetailMethodCallResult.isTestSkipped()) {
			return;
		}
		BCiCustomerPaymentTermDetailOTO customerPaymentTermDetailOTO = customerPaymentTermDetailMethodCallResult.getResult();

		BCsAssert.assertMethodCall(
				() -> customerPaymentTermFacade.cancelCustomerPaymentTerm(
						customerPaymentTermDetailOTO.getCustomerPaymentTermId(),
						customerPaymentTermDetailOTO.getChangeTimestamp()),
				customerPaymentTermTestParameter.getExpectedExceptions().getExpectedCustomerSubsidiaryCancellationException());
	}

	/**
	 * Tests {@link BCiCustomerPaymentTermFacade#terminateCustomerPaymentTerm(BCcDataId, Long, Date)}
	 */
	@Test
	public void testTerminateCustomerPaymentTerm() {

		BCiCustomerPaymentTermTestParameter customerPaymentTermTestParameter = customerPaymentTermFacadeTestParameter.getCustomerPaymentTermTestParameter();

		if (customerPaymentTermTestParameter.getCustomerPaymentTermId() == null) {
			return;
		}

		BCiMethodCallResult<BCiCustomerPaymentTermDetailOTO> customerPaymentTermDetailMethodCallResult = BCsAssert.assertMethodCall(
				() -> customerPaymentTermFacade.getCustomerPaymentTermDetail(customerPaymentTermTestParameter.getCustomerPaymentTermId()),
				customerPaymentTermTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (customerPaymentTermDetailMethodCallResult.isTestSkipped()) {
			return;
		}
		BCiCustomerPaymentTermDetailOTO customerPaymentTermDetailOTO = customerPaymentTermDetailMethodCallResult.getResult();

		BCsAssert.assertMethodCall(
				() -> customerPaymentTermFacade.terminateCustomerPaymentTerm(
						customerPaymentTermDetailOTO.getCustomerPaymentTermId(),
						customerPaymentTermDetailOTO.getChangeTimestamp(),
						BCsDateTimeUtils.createCurrentDate()),
				customerPaymentTermTestParameter.getExpectedExceptions().getExpectedCustomerSubsidiaryTerminationException());
	}

	/**
	 * Tests {@link BCiCustomerPaymentTermFacade#getAvailablePaymentTermLeadTimeList(BCcDataId)}
	 */
	@Test
	public void testGetAvailablePaymentTermLeadTimeList() {
		BCiCustomerPaymentTermTestParameter customerPaymentTermTestParameter = customerPaymentTermFacadeTestParameter.getCustomerPaymentTermTestParameter();
		customerPaymentTermFacade.getAvailablePaymentTermLeadTimeList(customerPaymentTermTestParameter.getCustomerId());
	}

	/**
	 * Tests {@link BCiCustomerPaymentTermFacade#getAvailablePaymentTermLeadTimeTypeList(BCcDataId)}
	 */
	@Test
	public void testGetAvailablePaymentTermLeadTimeTypeList() {
		BCiCustomerPaymentTermTestParameter customerPaymentTermTestParameter = customerPaymentTermFacadeTestParameter.getCustomerPaymentTermTestParameter();
		customerPaymentTermFacade.getAvailablePaymentTermLeadTimeTypeList(customerPaymentTermTestParameter.getCustomerId());
	}

	/**
	 * Tests {@link BCiCustomerPaymentTermFacade#getCustomerPaymentTermApprovalBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetCustomerPaymentTermApprovalBrowseView() {

		BCiCustomerPaymentTermApprovalTestParameter customerPaymentTermApprovalTestParameter = customerPaymentTermFacadeTestParameter.getCustomerPaymentTermApprovalTestParameter();

		testBrowseViewMethod(
				(e) -> customerPaymentTermFacade.getCustomerPaymentTermApprovalBrowseView(
						customerPaymentTermApprovalTestParameter.getCustomerPaymentTermApprovalId(),
						e),
				null,
				customerPaymentTermApprovalTestParameter.getCustomerPaymentTermApprovalFilterCondition(),
				BCcgFacadeTOMetadata.CUSTOMER_PAYMENTTERM_CUSTOMER_PAYMENT_TERM_APPROVAL_ITEM_OTO.CUSTOMER_LEGAL_NAME,
				customerPaymentTermApprovalTestParameter.getExpectedCustomerPaymentTermApprovalCount(),
				customerPaymentTermApprovalTestParameter.getExpectedExceptions().getExpectedCustomerPaymentTermApprovalListViewException());
	}

	/**
	 * Tests {@link BCiCustomerPaymentTermFacade#modifyCustomerPaymentTermApprovalGridConfiguration(BCcDataId, BCnCustomerPaymentTermApprovalGridViewType, BCiGridConfigurationOTO)}
	 */
	@Test
	public void testModifyCustomerPaymentTermApprovalGridConfiguration() {

		BCiCustomerPaymentTermApprovalTestParameter customerPaymentTermApprovalTestParameter = customerPaymentTermFacadeTestParameter.getCustomerPaymentTermApprovalTestParameter();

		BCcgdGridConfigurationOTO gridConfigurationOTO = new BCcgdGridConfigurationOTO();
		gridConfigurationOTO.setIdGridConfig(1L);
		gridConfigurationOTO.setName("test");
		gridConfigurationOTO.setFields(new ArrayList<>());
		gridConfigurationOTO.setSort(Collections.emptyList());
		gridConfigurationOTO.setRecordCount(20);
		gridConfigurationOTO.setSimpleCriteria(BCsFilterUtils.createAnd());
		gridConfigurationOTO.setAdvancedCriteria(BCsFilterUtils.createAnd());

		BCsAssert.assertMethodCall(
				() -> customerPaymentTermFacade.modifyCustomerPaymentTermApprovalGridConfiguration(
						customerPaymentTermApprovalTestParameter.getCustomerPaymentTermApprovalId(),
						BCnCustomerPaymentTermApprovalGridViewType.DEFAULT,
						gridConfigurationOTO),
				customerPaymentTermApprovalTestParameter.getExpectedExceptions().getExpectedCustomerPaymentTermApprovalListViewException());

	}

	/**
	 * Tests
	 * {@link BCiCustomerPaymentTermFacade#getCustomerPaymentTermApprovalBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testCustomerPaymentTermApprovalBrowseExportAsyncProcess() {

		BCiCustomerPaymentTermApprovalTestParameter customerPaymentTermApprovalTestParameter = customerPaymentTermFacadeTestParameter.getCustomerPaymentTermApprovalTestParameter();
		testBrowseExportAsyncMethod(
				(e) -> customerPaymentTermFacade.getCustomerPaymentTermApprovalBrowseExportAsyncProcess(
						customerPaymentTermApprovalTestParameter.getCustomerPaymentTermApprovalId(),
						e),
				customerPaymentTermApprovalTestParameter.getCustomerPaymentTermApprovalFilterCondition(),
				List.of(BCcgTOMetadata.CUSTOMER_CUSTOMER_PAYMENT_TERM_APPROVAL_FLAT_ITEM_OTO.CUSTOMER_LEGAL_NAME),
				customerPaymentTermApprovalTestParameter.getExpectedExceptions().getExpectedCustomerPaymentTermApprovalListExportException());
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return customerPaymentTermFacadeTestParameter;
	}
}
