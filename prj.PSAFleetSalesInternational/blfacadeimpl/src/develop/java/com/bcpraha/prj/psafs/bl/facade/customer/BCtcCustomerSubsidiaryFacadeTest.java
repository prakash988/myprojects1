package com.bcpraha.prj.psafs.bl.facade.customer;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.customer.subsidiary.BCiCustomerSubsidiaryFacadeTestParameter;
import com.bcpraha.prj.psafs.bl.facade.customer.subsidiary.BCiCustomerSubsidiaryTestParameter;
import com.bcpraha.prj.psafs.bl.facade.customer.subsidiary.BCsCustomerSubsidiaryFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCcgdChangedCustomerSubsidiaryITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCcgdNewCustomerSubsidiaryITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiChangedCustomerSubsidiaryITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiCustomerSubsidiaryImportResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCiNewCustomerSubsidiaryITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCigdChangedCustomerSubsidiaryITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.subsidiary.BCigdNewCustomerSubsidiaryITO;

/**
 * <p>
 * Title: {@link BCtcCustomerSubsidiaryFacadeTest}
 * </p>
 * <p>
 * Description: Customer subsidiary facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/8/2022 5:56 PM
 */
public class BCtcCustomerSubsidiaryFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiCustomerSubsidiaryFacade customerSubsidiaryFacade;

	private final BCiCustomerSubsidiaryFacadeTestParameter customerSubsidiaryFacadeTestParameter;

	/**
	 * Constructs {@link BCtcCustomerSubsidiaryFacadeTest}
	 *
	 * @param aCustomerSubsidiaryFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsCustomerSubsidiaryFacadeTestParameterProvider.class)
	public BCtcCustomerSubsidiaryFacadeTest(BCiCustomerSubsidiaryFacadeTestParameter aCustomerSubsidiaryFacadeTestParameter) {
		super();
		this.customerSubsidiaryFacadeTestParameter = aCustomerSubsidiaryFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiCustomerSubsidiaryFacade#getCustomerSubsidiaryBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetCustomerSubsidiaryBrowseView() {

		BCiCustomerSubsidiaryTestParameter customerSubsidiaryTestParameter = customerSubsidiaryFacadeTestParameter.getCustomerSubsidiaryTestParameter();

		testBrowseViewMethod(
				(e) -> customerSubsidiaryFacade.getCustomerSubsidiaryBrowseView(customerSubsidiaryTestParameter.getCustomerId(), e),
				customerSubsidiaryTestParameter.getCustomerSubsidiaryFilterCondition(),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.CUSTOMER_LEGAL_NAME,
				customerSubsidiaryTestParameter.getExpectedCustomerSubsidiaryCount(),
				customerSubsidiaryTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests
	 * {@link BCiCustomerSubsidiaryFacade#getCustomerSubsidiaryBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetCustomerSubsidiaryBrowseExportAsyncProcess() {

		BCiCustomerSubsidiaryTestParameter customerSubsidiaryTestParameter = customerSubsidiaryFacadeTestParameter.getCustomerSubsidiaryTestParameter();
		testBrowseExportAsyncMethod(
				(e) -> customerSubsidiaryFacade.getCustomerSubsidiaryBrowseExportAsyncProcess(
						customerSubsidiaryTestParameter.getCustomerId(),
						e),
				customerSubsidiaryTestParameter.getCustomerSubsidiaryFilterCondition(),
				BCcgTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.class,
				customerSubsidiaryTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCustomerSubsidiaryFacade#getCustomerSubsidiaryDetail(BCcDataId)}
	 */
	@Test
	public void testGetCustomerSubsidiaryDetail() {

		BCiCustomerSubsidiaryTestParameter customerSubsidiaryTestParameter = customerSubsidiaryFacadeTestParameter.getCustomerSubsidiaryTestParameter();
		testViewDetailMethod(
				customerSubsidiaryTestParameter.getCustomerRelationId(),
				customerSubsidiaryFacade::getCustomerSubsidiaryDetail,
				customerSubsidiaryTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests
	 * {@link BCiCustomerSubsidiaryFacade#createCustomerSubsidiary(BCiNewCustomerSubsidiaryITO)}
	 */
	@Test
	public void testCreateCustomerSubsidiary() {

		BCiCustomerSubsidiaryTestParameter customerSubsidiaryTestParameter = customerSubsidiaryFacadeTestParameter.getCustomerSubsidiaryTestParameter();

		BCcDataId customerSubsidiaryId = customerSubsidiaryTestParameter.getNewCustomerSubsidiaryId();
		BCcDataId customerId = customerSubsidiaryTestParameter.getCustomerId();
		if (customerSubsidiaryId == null || customerId == null) {
			return;
		}

		final BCigdNewCustomerSubsidiaryITO newCustomerSubsidiaryITO = new BCcgdNewCustomerSubsidiaryITO();
		newCustomerSubsidiaryITO.setCustomerId(customerId);
		newCustomerSubsidiaryITO.setSubsidiaryId(customerSubsidiaryId);
		newCustomerSubsidiaryITO.setValidSince(customerSubsidiaryTestParameter.getValidSince());
		newCustomerSubsidiaryITO.setValidUntil(customerSubsidiaryTestParameter.getValidUntil());
		newCustomerSubsidiaryITO.setReuseCustomerPaymentTerm(true);

		BCiMethodCallResult<BCiCustomerSubsidiaryCreationResultOTO> createCustomerSubsidiaryCreationResult = BCsAssert.assertMethodCall(
				() -> customerSubsidiaryFacade.createCustomerSubsidiary(newCustomerSubsidiaryITO),
				customerSubsidiaryTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (createCustomerSubsidiaryCreationResult.isTestSkipped()) {
			return;
		}

		BCiCustomerSubsidiaryCreationResultOTO resultOTO = createCustomerSubsidiaryCreationResult.getResult();
		Assert.assertNotNull(resultOTO.getCustomerRelationId());

		BCiCustomerSubsidiaryDetailOTO customerSubsidiaryDetailOTO = customerSubsidiaryFacade.getCustomerSubsidiaryDetail(
				resultOTO.getCustomerRelationId());
		Assert.assertNotNull(customerSubsidiaryDetailOTO);
	}

	/**
	 * Tests
	 * {@link BCiCustomerSubsidiaryFacade#modifyCustomerSubsidiary(BCiChangedCustomerSubsidiaryITO)}
	 */
	@Test
	public void testModifyCustomerSubsidiary() {

		BCiCustomerSubsidiaryTestParameter customerSubsidiaryTestParameter = customerSubsidiaryFacadeTestParameter.getCustomerSubsidiaryTestParameter();

		BCcDataId customerRelationId = customerSubsidiaryTestParameter.getCustomerRelationId();
		if (customerRelationId == null) {
			return;
		}

		BCiMethodCallResult<BCiCustomerSubsidiaryDetailOTO> customerSubsidiaryDetailResult = BCsAssert.assertMethodCall(
				() -> customerSubsidiaryFacade.getCustomerSubsidiaryDetail(customerRelationId),
				customerSubsidiaryTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (customerSubsidiaryDetailResult.isTestSkipped()) {
			return;
		}

		BCiCustomerSubsidiaryDetailOTO customerSubsidiaryDetailOTO = customerSubsidiaryDetailResult.getResult();

		final BCigdChangedCustomerSubsidiaryITO changedCustomerSubsidiaryITO = new BCcgdChangedCustomerSubsidiaryITO();
		changedCustomerSubsidiaryITO.setCustomerRelationId(customerSubsidiaryDetailOTO.getCustomerRelationId());
		changedCustomerSubsidiaryITO.setValidSince(customerSubsidiaryTestParameter.getValidSince());
		changedCustomerSubsidiaryITO.setValidUntil(customerSubsidiaryTestParameter.getValidUntil());
		changedCustomerSubsidiaryITO.setChangeTimestamp(customerSubsidiaryDetailOTO.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyCustomerSubsidiaryResult = BCsAssert.assertMethodCall(() -> customerSubsidiaryFacade.modifyCustomerSubsidiary(
				changedCustomerSubsidiaryITO), customerSubsidiaryTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyCustomerSubsidiaryResult.isTestSkipped()) {
			return;
		}

		BCiCustomerSubsidiaryDetailOTO modifiedCustomerSubsidiaryDetailOTO = customerSubsidiaryFacade.getCustomerSubsidiaryDetail(
				customerRelationId);
		Assert.assertNotNull(modifiedCustomerSubsidiaryDetailOTO);
	}

	/**
	 * Tests {@link BCiCustomerSubsidiaryFacade#deleteCustomerSubsidiary(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteCustomerSubsidiary() {

		BCiCustomerSubsidiaryTestParameter customerSubsidiaryTestParameter = customerSubsidiaryFacadeTestParameter.getCustomerSubsidiaryTestParameter();
		testDeleteMethod(
				customerSubsidiaryTestParameter.getCustomerRelationId(),
				customerSubsidiaryFacade::deleteCustomerSubsidiary,
				customerSubsidiaryFacade::getCustomerSubsidiaryDetail,
				customerSubsidiaryTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiCustomerSubsidiaryFacade#getCustomerSubsidiaryDataImportTemplateAsyncProcess(BCcDataId)}
	 */
	@Test
	public void testGetCustomerSubsidiaryDataImportTemplateAsyncProcess() {

		BCiCustomerSubsidiaryTestParameter customerSubsidiaryTestParameter = customerSubsidiaryFacadeTestParameter.getCustomerSubsidiaryTestParameter();

		assertDataGenerationAsyncMethodCall(
				() -> customerSubsidiaryFacade.getCustomerSubsidiaryDataImportTemplateAsyncProcess(customerSubsidiaryTestParameter.getCustomerId()),
				customerSubsidiaryTestParameter.getExpectedExceptions().getExpectedGenerationCustomerSubsidiaryDataImportTemplateException());
	}

	/**
	 * Tests {@link BCiCustomerSubsidiaryFacade#getImportCustomerSubsidiaryDataAsyncProcess(BCcDataId, BCcDataId)}
	 *
	 * @throws IOException exception if test import file is not found
	 */
	@Test
	public void testGetImportCustomerSubsidiaryDataAsyncProcess() throws IOException {

		BCiCustomerSubsidiaryTestParameter customerSubsidiaryTestParameter = customerSubsidiaryFacadeTestParameter.getCustomerSubsidiaryTestParameter();

		String importCustomerSubsidiaryDataFileName = customerSubsidiaryTestParameter.getImportCustomerSubsidiaryDataFileName();
		if (importCustomerSubsidiaryDataFileName == null) {
			return;
		}

		BCcDataId documentId = uploadDocument(importCustomerSubsidiaryDataFileName);

		assertAsyncProcessMethodCall(
				() -> customerSubsidiaryFacade.getImportCustomerSubsidiaryDataAsyncProcess(
						customerSubsidiaryTestParameter.getCustomerId(), documentId),
				BCiCustomerSubsidiaryImportResultOTO.class,
				customerSubsidiaryTestParameter.getExpectedExceptions().getExpectedImportingCustomerSubsidiaryDataException());
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return this.customerSubsidiaryFacadeTestParameter;
	}
}
