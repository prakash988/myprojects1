package com.bcpraha.prj.psafs.bl.facade.finance;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalTypeState;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.type.BCiFinancialApprovalTypeFacadeTestParameter;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.type.BCiFinancialApprovalTypeTestParameter;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.type.BCsFinancialApprovalTypeFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.type.authorization.BCiFinancialApprovalTypeAuthorizationTestParameter;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiStartTransactionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCcgdChangedFinancialApprovalTypeAuthorizationITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCcgdChangedFinancialApprovalTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCcgdNewFinancialApprovalTypeAuthorizationITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCcgdNewFinancialApprovalTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiChangedFinancialApprovalTypeAuthorizationITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiChangedFinancialApprovalTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeAuthorizationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeAuthorizationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeAuthorizationItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeAuthorizationModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiFinancialApprovalTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiNewFinancialApprovalTypeAuthorizationITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCiNewFinancialApprovalTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCigdChangedFinancialApprovalTypeAuthorizationITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCigdChangedFinancialApprovalTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCigdFinancialApprovalTypeAuthorizationITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCigdFinancialApprovalTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCigdNewFinancialApprovalTypeAuthorizationITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type.BCigdNewFinancialApprovalTypeITO;

/**
 * <p>
 * Title: {@link BCtcFinancialApprovalTypeFacadeTest}
 * </p>
 * <p>
 * Description: Financial Approval Type Facade Test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 01.05.2022 14:20
 */
public class BCtcFinancialApprovalTypeFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiFinancialApprovalTypeFacade financialApprovalTypeFacade;

	private final BCiFinancialApprovalTypeFacadeTestParameter financialApprovalTypeFacadeTestParameter;

	/**
	 * Constructs {@link BCtcFinancialApprovalTypeFacadeTest}
	 *
	 * @param aFinancialApprovalTypeFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsFinancialApprovalTypeFacadeTestParameterProvider.class)
	public BCtcFinancialApprovalTypeFacadeTest(BCiFinancialApprovalTypeFacadeTestParameter aFinancialApprovalTypeFacadeTestParameter) {
		financialApprovalTypeFacadeTestParameter = aFinancialApprovalTypeFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return financialApprovalTypeFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiFinancialApprovalTypeFacade#getFinancialApprovalTypeBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testGetFinancialApprovalTypeBrowseView() {

		BCiFinancialApprovalTypeTestParameter financialApprovalTypeTestParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeTestParameter();

		testBrowseViewMethod(
				financialApprovalTypeFacade::getFinancialApprovalTypeBrowseView,
				financialApprovalTypeTestParameter.getFinancialApprovalTypeFilterCondition(),
				BCcgTOMetadata.FINANCE_APPROVAL_FINANCIAL_APPROVAL_ITEM_OTO.MANDANT,
				financialApprovalTypeTestParameter.getExpectedFinancialApprovalTypeCount(),
				financialApprovalTypeTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests
	 * {@link BCiFinancialApprovalTypeFacade#getFinancialApprovalTypeBrowseExportAsyncProcess(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetFinancialApprovalTypeBrowseExportAsyncProcess() {

		BCiFinancialApprovalTypeTestParameter financialApprovalTypeTestParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeTestParameter();
		testBrowseExportAsyncMethod(
				financialApprovalTypeFacade::getFinancialApprovalTypeBrowseExportAsyncProcess,
				financialApprovalTypeTestParameter.getFinancialApprovalTypeFilterCondition(),
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_ITEM_OTO.class,
				financialApprovalTypeTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiFinancialApprovalTypeFacade#getFinancialApprovalTypeDetail(BCcDataId)}
	 */
	@Test
	public void testGetFinancialApprovalTypeDetail() {

		BCiFinancialApprovalTypeTestParameter financialApprovalTypeTestParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeTestParameter();
		testViewDetailMethod(
				financialApprovalTypeTestParameter.getFinancialApprovalTypeId(),
				financialApprovalTypeFacade::getFinancialApprovalTypeDetail,
				financialApprovalTypeTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiFinancialApprovalTypeFacade#getFinancialApprovalTypeDetailForNew(BCcDataId)}
	 */
	@Test
	public void testGetFinancialApprovalTypeDetailForNew() {

		BCiFinancialApprovalTypeTestParameter financialApprovalTypeTestParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeTestParameter();

		BCiMethodCallResult<BCiFinancialApprovalTypeDetailOTO> result = BCsAssert.assertMethodCall(
				() -> financialApprovalTypeFacade.getFinancialApprovalTypeDetailForNew(financialApprovalTypeTestParameter.getSourceFinancialApprovalTypeId()),
				financialApprovalTypeTestParameter.getExpectedExceptions().getExpectedFinancialApprovalTypeDetailForNewViewingException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiFinancialApprovalTypeDetailOTO financialApprovalTypeDetailOTO = result.getResult();
		Assert.assertNotNull(financialApprovalTypeDetailOTO);

		/* Calling get*BrowseView using the generated transaction ID */

		BCiFinancialApprovalTypeAuthorizationTestParameter financialApprovalTypeAuthorizationTestParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeAuthorizationTestParameter();

		BCcDataId financialApprovalTypeId = financialApprovalTypeDetailOTO.getFinancialApprovalTypeId();
		final BCnFinancialApprovalAuthorizationLevel authorizationLevel = financialApprovalTypeAuthorizationTestParameter.getAuthorizationLevel();
		BCcDataId transactionId = financialApprovalTypeDetailOTO.getTransactionId();

		if (authorizationLevel == null) {
			return;
		}

		testBrowseViewMethod(
				(aDataFilterITO) -> financialApprovalTypeFacade.getFinancialApprovalTypeAuthorizationBrowseView(
						financialApprovalTypeId,
						authorizationLevel,
						transactionId,
						aDataFilterITO),
				financialApprovalTypeAuthorizationTestParameter.getFinancialApprovalTypeAuthorizationFilterCondition(),
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_AUTHORIZATION_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_FLAT_ITEM_OTO.RANKING,
				financialApprovalTypeTestParameter.getSourceFinancialApprovalTypeId() == null
						? 0
						: financialApprovalTypeAuthorizationTestParameter.getExpectedFinancialApprovalTypeAuthorizationCount(),
				financialApprovalTypeAuthorizationTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiFinancialApprovalTypeFacade#createFinancialApprovalType(BCiNewFinancialApprovalTypeITO)}
	 */
	@Test
	public void testCreateFinancialApprovalType() {

		BCiFinancialApprovalTypeTestParameter financialApprovalTypeTestParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeTestParameter();

		final BCcDataId sourceFinancialApprovalTypeId = financialApprovalTypeTestParameter.getSourceFinancialApprovalTypeId();

		BCiMethodCallResult<BCiFinancialApprovalTypeDetailOTO> result = BCsAssert.assertMethodCall(
				() -> financialApprovalTypeFacade.getFinancialApprovalTypeDetailForNew(sourceFinancialApprovalTypeId),
				financialApprovalTypeTestParameter.getExpectedExceptions().getExpectedFinancialApprovalTypeDetailForNewViewingException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiFinancialApprovalTypeDetailOTO financialApprovalTypeDetailOTO = result.getResult();
		Assert.assertNotNull(financialApprovalTypeDetailOTO);

		final BCcDataId transactionId = financialApprovalTypeDetailOTO.getTransactionId();

		createFinancialApprovalTypeAuthorization(null, transactionId);

		final BCigdNewFinancialApprovalTypeITO newFinancialApprovalTypeITO = new BCcgdNewFinancialApprovalTypeITO();
		fillFinancialApprovalTypeITO(
				newFinancialApprovalTypeITO,
				financialApprovalTypeDetailOTO,
				financialApprovalTypeTestParameter,
				transactionId);

		newFinancialApprovalTypeITO.setSourceFinancialApprovalTypeId(sourceFinancialApprovalTypeId);
		newFinancialApprovalTypeITO.setMandantId(financialApprovalTypeDetailOTO.getMandant() != null
				? financialApprovalTypeDetailOTO.getMandant().getId()
				: financialApprovalTypeTestParameter.getMandantId());

		BCiMethodCallResult<BCcDataId> createFinancialApprovalTypeResult = BCsAssert.assertMethodCall(
				() -> financialApprovalTypeFacade.createFinancialApprovalType(newFinancialApprovalTypeITO),
				financialApprovalTypeTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (createFinancialApprovalTypeResult.isTestSkipped()) {
			return;
		}

		BCcDataId newFinancialApprovalTypeId = createFinancialApprovalTypeResult.getResult();
		Assert.assertNotNull(newFinancialApprovalTypeId);

		BCiMethodCallResult<BCiFinancialApprovalTypeDetailOTO> viewDetailMethodCallResult = BCsAssert.assertMethodCall(
				() -> financialApprovalTypeFacade.getFinancialApprovalTypeDetail(newFinancialApprovalTypeId),
				financialApprovalTypeTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (viewDetailMethodCallResult.isTestSkipped()) {
			return;
		}

		financialApprovalTypeDetailOTO = viewDetailMethodCallResult.getResult();
		Assert.assertNotNull(financialApprovalTypeDetailOTO);
	}

	/**
	 * Tests {@link BCiFinancialApprovalTypeFacade#modifyFinancialApprovalType(BCiChangedFinancialApprovalTypeITO)}
	 */
	/* HPTASK simon.kohout 09.01.2024 12:41 temp. disabled - we have to generate users with confidential access for all authorizations */
	public void testModifyFinancialApprovalType() {

		BCiFinancialApprovalTypeTestParameter financialApprovalTypeTestParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeTestParameter();

		final BCcDataId financialApprovalTypeId = financialApprovalTypeTestParameter.getFinancialApprovalTypeId();

		BCiMethodCallResult<BCiFinancialApprovalTypeDetailOTO> viewDetailMethodCallResult = BCsAssert.assertMethodCall(
				() -> financialApprovalTypeFacade.getFinancialApprovalTypeDetail(financialApprovalTypeId),
				financialApprovalTypeTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (viewDetailMethodCallResult.isTestSkipped()) {
			return;
		}

		final BCiFinancialApprovalTypeDetailOTO financialApprovalTypeDetailOTO = viewDetailMethodCallResult.getResult();

		assertFinancialApprovalTypeTransaction(
				(aTransactionId) -> {

					createFinancialApprovalTypeAuthorization(financialApprovalTypeId, aTransactionId);

					final BCigdChangedFinancialApprovalTypeITO changedFinancialApprovalTypeITO = new BCcgdChangedFinancialApprovalTypeITO();
					fillFinancialApprovalTypeITO(
							changedFinancialApprovalTypeITO,
							financialApprovalTypeDetailOTO,
							financialApprovalTypeTestParameter,
							aTransactionId);

					changedFinancialApprovalTypeITO.setFinancialApprovalTypeId(financialApprovalTypeId);
					changedFinancialApprovalTypeITO.setChangeTimestamp(financialApprovalTypeDetailOTO.getChangeTimestamp());

					BCiMethodCallResult<Void> modifyFinancialApprovalTypeResult = BCsAssert.assertMethodCall(
							() -> financialApprovalTypeFacade.modifyFinancialApprovalType(changedFinancialApprovalTypeITO),
							financialApprovalTypeTestParameter.getExpectedExceptions().getExpectedModificationException());

					if (modifyFinancialApprovalTypeResult.isTestSkipped()) {
						return;
					}

					/* HPTASK simon.kohout 27.07.2022 15:53 terminate funkce? */
					BCiFinancialApprovalTypeDetailOTO modifiedFinancialApprovalTypeDetailOTO =
							financialApprovalTypeFacade.getFinancialApprovalTypeDetail(financialApprovalTypeId);
					Assert.assertNotNull(modifiedFinancialApprovalTypeDetailOTO);
				},
				financialApprovalTypeTestParameter.getExpectedExceptions().getExpectedModificationException(),
				false,
				financialApprovalTypeId);
	}

	private void fillFinancialApprovalTypeITO(
			BCigdFinancialApprovalTypeITO aFinancialApprovalTypeITO,
			BCiFinancialApprovalTypeDetailOTO aFinancialApprovalTypeDetailOTO,
			BCiFinancialApprovalTypeTestParameter aFinancialApprovalTypeTestParameter,
			BCcDataId aTransactionId) {

		List<BCcDataId> customerCategoryIdList = aFinancialApprovalTypeDetailOTO.getFinancialApprovalCustomerCategoryList().stream()
				.map(BCiKeyValueOTO::getId)
				.collect(Collectors.toList());
		if (customerCategoryIdList.isEmpty() && aFinancialApprovalTypeTestParameter.getFinancialApprovalCustomerCategoryId() != null) {
			customerCategoryIdList = Collections.singletonList(aFinancialApprovalTypeTestParameter.getFinancialApprovalCustomerCategoryId());
		}

		aFinancialApprovalTypeITO.setFinancialApprovalTypeName(aFinancialApprovalTypeDetailOTO.getFinancialApprovalTypeName() != null
				? aFinancialApprovalTypeDetailOTO.getFinancialApprovalTypeName()
				: "test");
		aFinancialApprovalTypeITO.setFinancialApprovalTypeState(BCnFinancialApprovalTypeState.ACTIVE);
		aFinancialApprovalTypeITO.setCarUtilizationType(
				aFinancialApprovalTypeDetailOTO.getCarUtilizationType() != null
						? aFinancialApprovalTypeDetailOTO.getCarUtilizationType()
						: BCnFinancialApprovalTypeCarUtilizationType.ALL);
		aFinancialApprovalTypeITO.setFinancialApprovalCustomerCategoryIdList(customerCategoryIdList);
		aFinancialApprovalTypeITO.setTransactionId(aTransactionId);
	}

	private void createFinancialApprovalTypeAuthorization(
			BCcDataId aFinancialApprovalTypeId,
			BCcDataId aTransactionId) {

		BCiFinancialApprovalTypeAuthorizationTestParameter financialApprovalTypeAuthorizationTestParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeAuthorizationTestParameter();
		final BCnFinancialApprovalAuthorizationLevel authorizationLevel = financialApprovalTypeAuthorizationTestParameter.getAuthorizationLevel();

		BCiFinancialApprovalTypeAuthorizationDetailOTO financialApprovalTypeAuthorizationDetailOTO = financialApprovalTypeFacade.getFinancialApprovalTypeAuthorizationDetailForNew(
				aFinancialApprovalTypeId,
				authorizationLevel,
				aTransactionId);

		final BCigdNewFinancialApprovalTypeAuthorizationITO newFinancialApprovalTypeAuthorizationITO = new BCcgdNewFinancialApprovalTypeAuthorizationITO();
		fillFinancialApprovalTypeAuthorizationITO(
				newFinancialApprovalTypeAuthorizationITO,
				financialApprovalTypeAuthorizationDetailOTO,
				aFinancialApprovalTypeId,
				aTransactionId);

		financialApprovalTypeFacade.createFinancialApprovalTypeAuthorization(newFinancialApprovalTypeAuthorizationITO);
	}

	/**
	 * Tests {@link BCiFinancialApprovalTypeFacade#deleteFinancialApprovalType(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteFinancialApprovalType() {

		BCiFinancialApprovalTypeTestParameter financialApprovalTypeTestParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeTestParameter();
		testDeleteMethod(
				financialApprovalTypeTestParameter.getFinancialApprovalTypeId(),
				financialApprovalTypeFacade::deleteFinancialApprovalType,
				financialApprovalTypeFacade::getFinancialApprovalTypeDetail,
				financialApprovalTypeTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiFinancialApprovalTypeFacade#getFinancialApprovalTypeAuthorizationBrowseView(BCcDataId, BCnFinancialApprovalAuthorizationLevel, BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetFinancialApprovalTypeAuthorizationBrowseView() {

		BCiFinancialApprovalTypeTestParameter financialApprovalTypeTestParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeTestParameter();
		BCiFinancialApprovalTypeAuthorizationTestParameter financialApprovalTypeAuthorizationTestParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeAuthorizationTestParameter();

		final BCcDataId financialApprovalTypeId = financialApprovalTypeTestParameter.getFinancialApprovalTypeId();
		final BCnFinancialApprovalAuthorizationLevel authorizationLevel = financialApprovalTypeAuthorizationTestParameter.getAuthorizationLevel();

		if (authorizationLevel == null) {
			return;
		}

		testBrowseViewMethod(
				(aDataFilterITO) -> financialApprovalTypeFacade.getFinancialApprovalTypeAuthorizationBrowseView(
						financialApprovalTypeId,
						authorizationLevel,
						null,
						aDataFilterITO),
				financialApprovalTypeAuthorizationTestParameter.getFinancialApprovalTypeAuthorizationFilterCondition(),
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_AUTHORIZATION_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_FLAT_ITEM_OTO.RANKING,
				financialApprovalTypeAuthorizationTestParameter.getExpectedFinancialApprovalTypeAuthorizationCount(),
				financialApprovalTypeAuthorizationTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiFinancialApprovalTypeFacade#getFinancialApprovalTypeAuthorizationBrowseExportAsyncProcess(BCcDataId, BCnFinancialApprovalAuthorizationLevel, BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetFinancialApprovalTypeAuthorizationBrowseExportAsyncProcess() {

		BCiFinancialApprovalTypeTestParameter financialApprovalTypeTestParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeTestParameter();
		BCiFinancialApprovalTypeAuthorizationTestParameter financialApprovalTypeAuthorizationTestParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeAuthorizationTestParameter();

		final BCcDataId financialApprovalTypeId = financialApprovalTypeTestParameter.getFinancialApprovalTypeId();
		final BCnFinancialApprovalAuthorizationLevel authorizationLevel = financialApprovalTypeAuthorizationTestParameter.getAuthorizationLevel();

		if (authorizationLevel == null) {
			return;
		}

		testBrowseExportAsyncMethod(
				(aDataFilterITO) -> financialApprovalTypeFacade.getFinancialApprovalTypeAuthorizationBrowseExportAsyncProcess(
						financialApprovalTypeId,
						authorizationLevel,
						null,
						aDataFilterITO),
				financialApprovalTypeAuthorizationTestParameter.getFinancialApprovalTypeAuthorizationFilterCondition(),
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_AUTHORIZATION_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_FLAT_ITEM_OTO.class,
				financialApprovalTypeAuthorizationTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiFinancialApprovalTypeFacade#getFinancialApprovalTypeAuthorizationDetail(BCcDataId, BCcDataId, BCcDataId)}}
	 */
	@Test
	public void testFinancialApprovalTypeAuthorizationDetail() {

		BCiFinancialApprovalTypeAuthorizationTestParameter financialApprovalTypeAuthorizationTestParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeAuthorizationTestParameter();
		testViewDetailMethod(
				financialApprovalTypeAuthorizationTestParameter.getFinancialApprovalTypeAuthorizationId(),
				aDataId -> financialApprovalTypeFacade.getFinancialApprovalTypeAuthorizationDetail(null, aDataId, null),
				financialApprovalTypeAuthorizationTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiFinancialApprovalTypeFacade#getFinancialApprovalTypeAuthorizationDetail(BCcDataId, BCcDataId, BCcDataId)}} with transaction
	 */
	@Test
	public void testGetFinancialApprovalTypeAuthorizationDetailTransactional() {

		BCiFinancialApprovalTypeTestParameter financialApprovalTypeTestParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeTestParameter();
		BCiFinancialApprovalTypeAuthorizationTestParameter financialApprovalTypeAuthorizationTestParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeAuthorizationTestParameter();

		final BCcDataId financialApprovalTypeId = financialApprovalTypeTestParameter.getFinancialApprovalTypeId();

		assertFinancialApprovalTypeTransaction(
				(aTransactionId) -> testViewDetailMethod(
						financialApprovalTypeAuthorizationTestParameter.getFinancialApprovalTypeAuthorizationId(),
						aDataId -> financialApprovalTypeFacade.getFinancialApprovalTypeAuthorizationDetail(
								financialApprovalTypeId,
								aDataId,
								aTransactionId),
						financialApprovalTypeAuthorizationTestParameter.getExpectedExceptions()),
				null,
				true,
				financialApprovalTypeId);
	}

	/**
	 * Tests {@link BCiFinancialApprovalTypeFacade#getFinancialApprovalTypeAuthorizationDetailForNew(BCcDataId, BCnFinancialApprovalAuthorizationLevel, BCcDataId)}
	 */
	@Test
	public void testGetFinancialApprovalTypeAuthorizationDetailForNew() {

		BCiFinancialApprovalTypeTestParameter financialApprovalTypeTestParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeTestParameter();
		BCiFinancialApprovalTypeAuthorizationTestParameter financialApprovalTypeAuthorizationTestParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeAuthorizationTestParameter();

		final BCcDataId financialApprovalTypeId = financialApprovalTypeTestParameter.getFinancialApprovalTypeId();
		final BCnFinancialApprovalAuthorizationLevel authorizationLevel = financialApprovalTypeAuthorizationTestParameter.getAuthorizationLevel();

		if (authorizationLevel == null) {
			return;
		}

		assertFinancialApprovalTypeTransaction(
				(aTransactionId) -> financialApprovalTypeFacade.getFinancialApprovalTypeAuthorizationDetailForNew(
						financialApprovalTypeId,
						authorizationLevel,
						aTransactionId),
				financialApprovalTypeAuthorizationTestParameter.getExpectedExceptions().getExpectedViewDetailForNewException(),
				true,
				financialApprovalTypeId);
	}

	/**
	 * Tests {@link BCiFinancialApprovalTypeFacade#createFinancialApprovalTypeAuthorization(BCiNewFinancialApprovalTypeAuthorizationITO)}
	 */
	@Test
	public void testCreateFinancialApprovalTypeAuthorization() {

		BCiFinancialApprovalTypeTestParameter financialApprovalTypeTestParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeTestParameter();
		BCiFinancialApprovalTypeAuthorizationTestParameter financialApprovalTypeAuthorizationTestParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeAuthorizationTestParameter();

		final BCcDataId financialApprovalTypeId = financialApprovalTypeTestParameter.getFinancialApprovalTypeId();
		final BCnFinancialApprovalAuthorizationLevel authorizationLevel = financialApprovalTypeAuthorizationTestParameter.getAuthorizationLevel();

		if (authorizationLevel == null) {
			return;
		}

		assertFinancialApprovalTypeAuthorizationTransaction(
				(aTransactionId) -> {

					BCiMethodCallResult<BCiFinancialApprovalTypeAuthorizationDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
							() -> financialApprovalTypeFacade.getFinancialApprovalTypeAuthorizationDetailForNew(
									financialApprovalTypeId,
									authorizationLevel,
									aTransactionId),
							financialApprovalTypeAuthorizationTestParameter.getExpectedExceptions().getExpectedViewDetailForNewException());
					return methodCallResult;
				},
				(aTransactionId, aFinancialApprovalTypeAuthorizationDetailOTO) -> {

					final BCigdNewFinancialApprovalTypeAuthorizationITO newFinancialApprovalTypeAuthorizationITO = new BCcgdNewFinancialApprovalTypeAuthorizationITO();
					fillFinancialApprovalTypeAuthorizationITO(
							newFinancialApprovalTypeAuthorizationITO,
							aFinancialApprovalTypeAuthorizationDetailOTO,
							financialApprovalTypeId,
							aTransactionId);

					BCiMethodCallResult<BCiFinancialApprovalTypeAuthorizationModificationResultOTO> createFinancialApprovalTypeAuthorizationResult =
							BCsAssert.assertMethodCall(
									() -> financialApprovalTypeFacade.createFinancialApprovalTypeAuthorization(newFinancialApprovalTypeAuthorizationITO),
									financialApprovalTypeAuthorizationTestParameter.getExpectedExceptions().getExpectedCreationException());

					if (createFinancialApprovalTypeAuthorizationResult.isTestSkipped()) {
						return createFinancialApprovalTypeAuthorizationResult;
					}

					BCiFinancialApprovalTypeAuthorizationModificationResultOTO modificationResultOTO = createFinancialApprovalTypeAuthorizationResult.getResult();
					BCiFinancialApprovalTypeAuthorizationItemOTO financialApprovalTypeAuthorizationItem = modificationResultOTO.getCurrentFinancialApprovalTypeAuthorizationItem();

					BCcDataId newFinancialApprovalTypeAuthorizationId = financialApprovalTypeAuthorizationItem.getFinancialApprovalTypeAuthorizationId();
					Assert.assertNotNull(newFinancialApprovalTypeAuthorizationId);

					BCiFinancialApprovalTypeAuthorizationDetailOTO updatedFinancialApprovalTypeAuthorizationDetailOTO =
							financialApprovalTypeFacade.getFinancialApprovalTypeAuthorizationDetail(
									financialApprovalTypeId,
									newFinancialApprovalTypeAuthorizationId,
									aTransactionId);
					Assert.assertNotNull(updatedFinancialApprovalTypeAuthorizationDetailOTO);

					return createFinancialApprovalTypeAuthorizationResult;
				},
				financialApprovalTypeId,
				true);
	}

	/**
	 * Tests {@link BCiFinancialApprovalTypeFacade#modifyFinancialApprovalTypeAuthorization(BCiChangedFinancialApprovalTypeAuthorizationITO)}
	 */
	@Test
	public void testModifyFinancialApprovalTypeAuthorization() {

		BCiFinancialApprovalTypeTestParameter financialApprovalTypeTestParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeTestParameter();
		BCiFinancialApprovalTypeAuthorizationTestParameter financialApprovalTypeAuthorizationTestParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeAuthorizationTestParameter();

		final BCcDataId financialApprovalTypeId = financialApprovalTypeTestParameter.getFinancialApprovalTypeId();
		final BCcDataId financialApprovalTypeAuthorizationId = financialApprovalTypeAuthorizationTestParameter.getFinancialApprovalTypeAuthorizationId();

		assertFinancialApprovalTypeAuthorizationTransaction(
				(aTransactionId) -> {

					BCiMethodCallResult<BCiFinancialApprovalTypeAuthorizationDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
							() -> financialApprovalTypeFacade.getFinancialApprovalTypeAuthorizationDetail(
									financialApprovalTypeId,
									financialApprovalTypeAuthorizationId,
									aTransactionId),
							financialApprovalTypeAuthorizationTestParameter.getExpectedExceptions().getExpectedViewDetailException());
					return methodCallResult;
				},
				(aTransactionId, aFinancialApprovalTypeAuthorizationDetailOTO) -> {

					final BCigdChangedFinancialApprovalTypeAuthorizationITO changedFinancialApprovalTypeAuthorizationITO = new BCcgdChangedFinancialApprovalTypeAuthorizationITO();
					fillFinancialApprovalTypeAuthorizationITO(
							changedFinancialApprovalTypeAuthorizationITO,
							aFinancialApprovalTypeAuthorizationDetailOTO,
							financialApprovalTypeId,
							aTransactionId);
					changedFinancialApprovalTypeAuthorizationITO.setFinancialApprovalTypeAuthorizationId(
							aFinancialApprovalTypeAuthorizationDetailOTO.getFinancialApprovalTypeAuthorizationId());

					BCiMethodCallResult<BCiFinancialApprovalTypeAuthorizationModificationResultOTO> modifyFinancialApprovalTypeAuthorizationResult =
							BCsAssert.assertMethodCall(
									() -> financialApprovalTypeFacade.modifyFinancialApprovalTypeAuthorization(changedFinancialApprovalTypeAuthorizationITO),
									financialApprovalTypeAuthorizationTestParameter.getExpectedExceptions().getExpectedModificationException());

					return modifyFinancialApprovalTypeAuthorizationResult;
				},
				financialApprovalTypeId,
				true);
	}

	private void fillFinancialApprovalTypeAuthorizationITO(
			BCigdFinancialApprovalTypeAuthorizationITO aFinancialApprovalTypeAuthorizationITO,
			BCiFinancialApprovalTypeAuthorizationDetailOTO aFinancialApprovalTypeAuthorizationDetailOTO,
			BCcDataId aFinancialApprovalTypeId,
			BCcDataId aTransactionId) {

		BCiFinancialApprovalTypeAuthorizationTestParameter testParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeAuthorizationTestParameter();

		aFinancialApprovalTypeAuthorizationITO.setFinancialApprovalTypeId(aFinancialApprovalTypeId);
		aFinancialApprovalTypeAuthorizationITO.setTransactionId(aTransactionId);
		aFinancialApprovalTypeAuthorizationITO.setChangeTimestamp(aFinancialApprovalTypeAuthorizationDetailOTO.getChangeTimestamp());
		aFinancialApprovalTypeAuthorizationITO.setAuthorizationGroupId(testParameter.getAuthorizationGroupId());
		aFinancialApprovalTypeAuthorizationITO.setRanking(testParameter.getRanking());
		aFinancialApprovalTypeAuthorizationITO.setAuthorizationType(testParameter.getAuthorizationType());
		aFinancialApprovalTypeAuthorizationITO.setAuthorizationLevel(aFinancialApprovalTypeAuthorizationDetailOTO.getAuthorizationLevel());
		aFinancialApprovalTypeAuthorizationITO.setBuyback(aFinancialApprovalTypeAuthorizationDetailOTO.isBuyback());
		aFinancialApprovalTypeAuthorizationITO.setF2m(aFinancialApprovalTypeAuthorizationDetailOTO.isF2m());
		aFinancialApprovalTypeAuthorizationITO.setMandatory(aFinancialApprovalTypeAuthorizationDetailOTO.isMandatory());
		aFinancialApprovalTypeAuthorizationITO.setMarketRestrictionType(aFinancialApprovalTypeAuthorizationDetailOTO.getMarketRestrictionType());
		aFinancialApprovalTypeAuthorizationITO.setMarketRestrictionIdList(Collections.emptyList());
		aFinancialApprovalTypeAuthorizationITO.setRestrictionList(Collections.emptyList());
	}

	/**
	 * Tests {@link BCiFinancialApprovalTypeFacade#deleteFinancialApprovalTypeAuthorization(BCcDataId, BCcDataId, BCcDataId)}
	 */
	@Test
	public void testDeleteFinancialApprovalTypeAuthorization() {

		BCiFinancialApprovalTypeTestParameter financialApprovalTypeTestParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeTestParameter();
		BCiFinancialApprovalTypeAuthorizationTestParameter financialApprovalTypeAuthorizationTestParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeAuthorizationTestParameter();

		final BCcDataId financialApprovalTypeId = financialApprovalTypeTestParameter.getFinancialApprovalTypeId();
		final BCcDataId financialApprovalTypeAuthorizationId = financialApprovalTypeAuthorizationTestParameter.getFinancialApprovalTypeAuthorizationId();

		assertFinancialApprovalTypeAuthorizationTransaction(
				(aTransactionId) -> {

					BCiMethodCallResult<BCiFinancialApprovalTypeAuthorizationDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
							() -> financialApprovalTypeFacade.getFinancialApprovalTypeAuthorizationDetail(
									financialApprovalTypeId,
									financialApprovalTypeAuthorizationId,
									aTransactionId),
							financialApprovalTypeAuthorizationTestParameter.getExpectedExceptions().getExpectedViewDetailException());
					return methodCallResult;
				},
				(aTransactionId, aFinancialApprovalTypeAuthorizationDetailOTO) -> {

					BCiMethodCallResult<BCiFinancialApprovalTypeAuthorizationModificationResultOTO> deleteFinancialApprovalTypeAuthorizationResult =
							BCsAssert.assertMethodCall(
									() -> financialApprovalTypeFacade.deleteFinancialApprovalTypeAuthorization(
											financialApprovalTypeId,
											financialApprovalTypeAuthorizationId,
											aTransactionId),
									financialApprovalTypeAuthorizationTestParameter.getExpectedExceptions().getExpectedDeletionException());

					return deleteFinancialApprovalTypeAuthorizationResult;
				},
				financialApprovalTypeId,
				false);
	}

	/**
	 * Tests {@link BCiFinancialApprovalTypeFacade#getFinancialApprovalTypeAuthorizationUserBrowseView(BCcDataId, BCcDataId, BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetFinancialApprovalTypeAuthorizationUserBrowseView() {

		BCiFinancialApprovalTypeTestParameter financialApprovalTypeTestParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeTestParameter();
		BCiFinancialApprovalTypeAuthorizationTestParameter financialApprovalTypeAuthorizationTestParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeAuthorizationTestParameter();

		testBrowseViewMethod(
				(aDataFilterITO) -> financialApprovalTypeFacade.getFinancialApprovalTypeAuthorizationUserBrowseView(
						financialApprovalTypeTestParameter.getFinancialApprovalTypeId(),
						financialApprovalTypeAuthorizationTestParameter.getFinancialApprovalTypeAuthorizationId(),
						null,
						aDataFilterITO),
				null,
				null,
				BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_USER_ITEM_OTO.LAST_NAME,
				financialApprovalTypeAuthorizationTestParameter.getExpectedFinancialApprovalTypeAuthorizationUserCount(),
				financialApprovalTypeAuthorizationTestParameter.getExpectedExceptions().getExpectedFinancialApprovalAuthorizationUserBrowseViewException());
	}

	/**
	 * Tests {@link BCiFinancialApprovalTypeFacade#getFinancialApprovalTypeAuthorizationUserBrowseExportAsyncProcess(BCcDataId, BCcDataId, BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetFinancialApprovalTypeAuthorizationUserBrowseExportAsyncProcess() {

		BCiFinancialApprovalTypeTestParameter financialApprovalTypeTestParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeTestParameter();
		BCiFinancialApprovalTypeAuthorizationTestParameter financialApprovalTypeAuthorizationTestParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeAuthorizationTestParameter();

		testBrowseExportAsyncMethod(
				(aDataFilterITO) -> financialApprovalTypeFacade.getFinancialApprovalTypeAuthorizationUserBrowseExportAsyncProcess(
						financialApprovalTypeTestParameter.getFinancialApprovalTypeId(),
						financialApprovalTypeAuthorizationTestParameter.getFinancialApprovalTypeAuthorizationId(),
						null,
						aDataFilterITO),
				null,
				List.of(BCcgTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_USER_ITEM_OTO.LAST_NAME),
				financialApprovalTypeAuthorizationTestParameter.getExpectedExceptions().getExpectedFinancialApprovalAuthorizationUserBrowseViewException());
	}

	/**
	 * Tests {@link BCiFinancialApprovalTypeFacade#getAvailableFinancialApprovalCustomerCategoryList(BCcDataId)}
	 */
	@Test
	public void testGetAvailableFinancialApprovalCustomerCategoryList() {
		List<BCiKeyValueOTO<BCcDataId, String>> availableFinancialApprovalCustomerCategoryList = financialApprovalTypeFacade.getAvailableFinancialApprovalCustomerCategoryList(
				null);
		Assert.assertNotNull(availableFinancialApprovalCustomerCategoryList);
	}

	/**
	 * Tests {@link BCiFinancialApprovalTypeFacade#getAvailableFilterMarketNameList()}
	 */
	@Test
	public void testGetAvailableFilterMarketNameList() {
		List<BCiKeyValueOTO<String, String>> availableFilterMarketNameList = financialApprovalTypeFacade.getAvailableFilterMarketNameList();
		Assert.assertNotNull(availableFilterMarketNameList);
	}

	/**
	 * Tests {@link BCiFinancialApprovalTypeFacade#getAvailableFilterMandantList()}
	 */
	@Test
	public void testGetAvailableFilterMandantList() {
		List<BCnMandant> availableFilterMandantList = financialApprovalTypeFacade.getAvailableFilterMandantList();
		Assert.assertNotNull(availableFilterMandantList);
	}

	/**
	 * Tests {@link BCiFinancialApprovalTypeFacade#getAvailableFinancialApprovalTypeStateList(BCcDataId)}
	 */
	@Test
	public void testAvailableFinancialApprovalTypeStateList() {
		List<BCnFinancialApprovalTypeState> availableFinancialApprovalTypeStateList = financialApprovalTypeFacade.getAvailableFinancialApprovalTypeStateList(
				null);
		Assert.assertNotNull(availableFinancialApprovalTypeStateList);
	}

	/**
	 * Tests {@link BCiFinancialApprovalTypeFacade#getAvailableFilterFinancialApprovalCustomerCategoryNameList()} ()}
	 */
	@Test
	public void testGetAvailableFilterFinancialApprovalCustomerCategoryNameList() {
		List<BCiKeyValueOTO<String, String>> availableFilterFinancialApprovalCustomerCategoryNameList = financialApprovalTypeFacade.getAvailableFilterFinancialApprovalCustomerCategoryNameList();
		Assert.assertNotNull(availableFilterFinancialApprovalCustomerCategoryNameList);
	}

	/**
	 * Tests {@link BCiFinancialApprovalTypeFacade#getAvailableFinancialApprovalGroupList(BCcDataId, BCcDataId, BCnFinancialApprovalAuthorizationLevel, BCcDataId)}
	 */
	@Test
	public void testGetAvailableFinancialApprovalGroupList() {

		BCiFinancialApprovalTypeTestParameter financialApprovalTypeTestParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeTestParameter();
		BCiFinancialApprovalTypeAuthorizationTestParameter financialApprovalTypeAuthorizationTestParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeAuthorizationTestParameter();

		final BCcDataId financialApprovalTypeId = financialApprovalTypeTestParameter.getFinancialApprovalTypeId();
		final BCcDataId financialApprovalTypeAuthorizationId = financialApprovalTypeAuthorizationTestParameter.getFinancialApprovalTypeAuthorizationId();
		final BCnFinancialApprovalAuthorizationLevel authorizationLevel = financialApprovalTypeAuthorizationTestParameter.getAuthorizationLevel();

		if (authorizationLevel == null) {
			return;
		}

		assertFinancialApprovalTypeTransaction(
				(aTransactionId) -> {

					BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> methodCallResult = BCsAssert.assertMethodCall(
							() -> financialApprovalTypeFacade.getAvailableFinancialApprovalGroupList(
									financialApprovalTypeId,
									financialApprovalTypeAuthorizationId,
									authorizationLevel,
									aTransactionId));

					if (methodCallResult.isTestSkipped()) {
						return;
					}

					List<BCiKeyValueOTO<BCcDataId, String>> availableFinancialApprovalGroupList = methodCallResult.getResult();
					Assert.assertNotNull(availableFinancialApprovalGroupList);
				},
				null,
				true,
				financialApprovalTypeId);
	}

	private void assertFinancialApprovalTypeAuthorizationTransaction(
			Function<BCcDataId, BCiMethodCallResult<BCiFinancialApprovalTypeAuthorizationDetailOTO>> aGetDetailResultFunction,
			BiFunction<BCcDataId, BCiFinancialApprovalTypeAuthorizationDetailOTO, BCiMethodCallResult<BCiFinancialApprovalTypeAuthorizationModificationResultOTO>> aModificationResultFunction,
			BCcDataId aFinancialApprovalTypeId,
			boolean aIsModified) {

		assertFinancialApprovalTypeTransaction(
				(aTransactionId) -> {

					BCiMethodCallResult<BCiFinancialApprovalTypeAuthorizationDetailOTO> getDetailMethodCallResult = aGetDetailResultFunction.apply(
							aTransactionId);

					if (getDetailMethodCallResult.isTestSkipped()) {
						return;
					}

					BCiFinancialApprovalTypeAuthorizationDetailOTO financialApprovalTypeAuthorizationDetailOTO = getDetailMethodCallResult.getResult();
					Assert.assertNotNull(financialApprovalTypeAuthorizationDetailOTO);

					/* browseView before */

					boolean isTestSkipped = assertFinancialApprovalTypeAuthorizationBrowseView(
							financialApprovalTypeAuthorizationDetailOTO,
							aFinancialApprovalTypeId,
							aTransactionId,
							aIsModified,
							!aIsModified);

					if (isTestSkipped) {
						return;
					}

					/* update */

					BCiMethodCallResult<BCiFinancialApprovalTypeAuthorizationModificationResultOTO> modificationResult =
							aModificationResultFunction.apply(aTransactionId, financialApprovalTypeAuthorizationDetailOTO);

					if (modificationResult.isTestSkipped()) {
						return;
					}

					/* browseView after */

					assertFinancialApprovalTypeAuthorizationBrowseView(
							financialApprovalTypeAuthorizationDetailOTO,
							aFinancialApprovalTypeId,
							aTransactionId,
							aIsModified,
							aIsModified);
				},
				null,
				true,
				aFinancialApprovalTypeId);
	}

	private boolean assertFinancialApprovalTypeAuthorizationBrowseView(
			BCiFinancialApprovalTypeAuthorizationDetailOTO aFinancialApprovalTypeAuthorizationDetailOTO,
			BCcDataId aFinancialApprovalTypeId,
			BCcDataId aTransactionId,
			boolean aIsModified,
			boolean aIsExpected) {

		BCiFinancialApprovalTypeAuthorizationTestParameter financialApprovalTypeAuthorizationTestParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeAuthorizationTestParameter();

		BCcFilterLogicalNode filterCondition = BCsFilterUtils.createAnd();

		String authorizationGroupName;
		if (aIsModified) {
			authorizationGroupName = financialApprovalTypeAuthorizationTestParameter.getAuthorizationGroupName();

			filterCondition.getChildList().add(BCsFilterUtils.createCondition(
					BCcgFacadeTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ITEM_OTO.AUTHORIZATION_GROUP_NAME,
					BCnComparisonOperator.EQUALS,
					authorizationGroupName));
			filterCondition.getChildList().add(BCsFilterUtils.createCondition(
					BCcgFacadeTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ITEM_OTO.RANKING,
					BCnComparisonOperator.EQUALS,
					financialApprovalTypeAuthorizationTestParameter.getRanking()));
			filterCondition.getChildList().add(BCsFilterUtils.createCondition(
					BCcgFacadeTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ITEM_OTO.AUTHORIZATION_TYPE,
					BCnComparisonOperator.EQUALS,
					financialApprovalTypeAuthorizationTestParameter.getAuthorizationType()));
		}
		else {
			authorizationGroupName = aFinancialApprovalTypeAuthorizationDetailOTO.getAuthorizationGroup().getText();
			filterCondition.getChildList().add(BCsFilterUtils.createCondition(
					BCcgFacadeTOMetadata.FINANCE_APPROVAL_TYPE_FINANCIAL_APPROVAL_TYPE_AUTHORIZATION_ITEM_OTO.AUTHORIZATION_GROUP_NAME,
					BCnComparisonOperator.EQUALS,
					authorizationGroupName));
		}

		BCiDataFilterITO<String> dataFilterITO = BCsFilterUtils.createFilter(filterCondition, new ArrayList<>());

		BCiMethodCallResult<BCiFinancialApprovalTypeAuthorizationBrowseViewOTO> financialApprovalTypeAuthorizationBrowseViewResult =
				BCsAssert.assertMethodCall(
						() -> financialApprovalTypeFacade.getFinancialApprovalTypeAuthorizationBrowseView(
								aFinancialApprovalTypeId,
								aFinancialApprovalTypeAuthorizationDetailOTO.getAuthorizationLevel(),
								aTransactionId,
								dataFilterITO),
						financialApprovalTypeAuthorizationTestParameter.getExpectedExceptions().getExpectedBrowseViewException());

		if (financialApprovalTypeAuthorizationBrowseViewResult.isTestSkipped()) {
			return true;
		}

		BCiFinancialApprovalTypeAuthorizationBrowseViewOTO financialApprovalTypeAuthorizationBrowseViewOTO =
				financialApprovalTypeAuthorizationBrowseViewResult.getResult();

		/* Asserts */

		Optional<BCiFinancialApprovalTypeAuthorizationItemOTO> authorizationItemOTO = financialApprovalTypeAuthorizationBrowseViewOTO.getData().stream()
				.filter(e -> BCsObjectUtils.objectsEqual(e.getAuthorizationGroupName(), authorizationGroupName))
				.findAny();
		Assert.assertEquals(aIsExpected, authorizationItemOTO.isPresent());

		return false;
	}

	/**
	 * @param aFinancialApprovalTypeTransactionConsumerFunction transaction consumer function
	 * @param aExpectedException expected exception
	 * @param aIsRollback whether rollback should be executed at the end of the transaction or not (otherwise some "commit" method should be executed)
	 * @param aFinancialApprovalTypeId identifier of the financial approval type
	 */
	private void assertFinancialApprovalTypeTransaction(
			Consumer<BCcDataId> aFinancialApprovalTypeTransactionConsumerFunction,
			Class<?> aExpectedException, boolean aIsRollback,
			BCcDataId aFinancialApprovalTypeId) {

		BCiFinancialApprovalTypeAuthorizationTestParameter financialApprovalTypeAuthorizationTestParameter = financialApprovalTypeFacadeTestParameter.getFinancialApprovalTypeAuthorizationTestParameter();

		BCiMethodCallResult<BCiStartTransactionResultOTO> startTransactionResult = BCsAssert.assertMethodCall(
				() -> financialApprovalTypeFacade.startFinancialApprovalAuthorizationTransaction(aFinancialApprovalTypeId),
				financialApprovalTypeAuthorizationTestParameter.getExpectedExceptions().getExpectedStartFinancialApprovalAuthorizationTransactionException());

		if (startTransactionResult.isTestSkipped()) {
			return;
		}

		final BCcDataId transactionId = startTransactionResult.getResult().getTransactionId();
		Assert.assertNotNull(transactionId);

		BCsAssert.assertMethodCall(() -> aFinancialApprovalTypeTransactionConsumerFunction.accept(transactionId), aExpectedException);

		if (aIsRollback) {
			BCsAssert.assertMethodCall(
					() -> financialApprovalTypeFacade.rollbackFinancialApprovalAuthorizationTransaction(aFinancialApprovalTypeId, transactionId),
					financialApprovalTypeAuthorizationTestParameter.getExpectedExceptions().getExpectedRollbackFinancialApprovalAuthorizationTransactionException());
		}
	}
}
