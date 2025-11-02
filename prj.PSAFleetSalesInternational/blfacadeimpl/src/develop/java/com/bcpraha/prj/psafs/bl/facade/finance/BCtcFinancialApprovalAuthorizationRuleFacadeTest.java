package com.bcpraha.prj.psafs.bl.facade.finance;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCcgdGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCcgdGridConfigurationOTO;
import com.bcpraha.common.common.grid.BCiGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCigdGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCigdGridConfigurationOTO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationRuleType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalFinancingType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalAuthorizationRuleGridViewType;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.rule.BCiFinancialApprovalAuthorizationRuleFacadeTestParameter;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.rule.BCiFinancialApprovalAuthorizationRuleTestParameter;
import com.bcpraha.prj.psafs.bl.facade.finance.approval.rule.BCsFinancialApprovalAuthorizationRuleFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCcgdChangedFinancialApprovalAuthorizationRuleITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCcgdFinancialApprovalAuthorizationRuleBigDecimalRestrictionITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCcgdFinancialApprovalAuthorizationRuleBooleanRestrictionITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCcgdFinancialApprovalAuthorizationRuleBuybackRestrictionsITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCcgdFinancialApprovalAuthorizationRuleGcrvMandantRestrictionITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCcgdFinancialApprovalAuthorizationRuleGcrvRestrictionsITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCcgdFinancialApprovalAuthorizationRuleIntegerRestrictionITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCcgdFinancialApprovalAuthorizationRuleMandantRestrictionITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCcgdFinancialApprovalAuthorizationRuleVolumeMandantRestrictionITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCcgdFinancialApprovalAuthorizationRuleVolumeRestrictionsITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCcgdNewFinancialApprovalAuthorizationRuleITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiChangedFinancialApprovalAuthorizationRuleITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleBooleanRestrictionITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleBooleanRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleBuybackRestrictionsITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleGcrvMandantRestrictionITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleGcrvRestrictionsITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleGcrvRestrictionsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleIntegerRestrictionITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleIntegerRestrictionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleMandantRestrictionITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleVolumeMandantRestrictionITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleVolumeRestrictionsITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiFinancialApprovalAuthorizationRuleVolumeRestrictionsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCiNewFinancialApprovalAuthorizationRuleITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCigdChangedFinancialApprovalAuthorizationRuleITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCigdFinancialApprovalAuthorizationRuleBuybackRestrictionsITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCigdFinancialApprovalAuthorizationRuleGcrvRestrictionsITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCigdFinancialApprovalAuthorizationRuleITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCigdFinancialApprovalAuthorizationRuleMandantRestrictionITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCigdFinancialApprovalAuthorizationRuleVolumeRestrictionsITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCigdNewFinancialApprovalAuthorizationRuleITO;
import com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule.BCnFinancialApprovalAuthorizationRuleGcrvMandantRestrictionType;

/**
 * <p>
 * Title: {@link BCtcFinancialApprovalAuthorizationRuleFacadeTest}
 * </p>
 * <p>
 * Description:  Financial Approval Authorization Rule Facade Test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 29.06.2022 6:46
 */
public class BCtcFinancialApprovalAuthorizationRuleFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiFinancialApprovalAuthorizationRuleFacade financialApprovalAuthorizationRuleFacade;

	private final BCiFinancialApprovalAuthorizationRuleFacadeTestParameter financialApprovalAuthorizationRuleFacadeTestParameter;

	/**
	 * Constructs {@link BCtcFinancialApprovalAuthorizationRuleFacadeTest}
	 *
	 * @param aFinancialApprovalAuthorizationRuleFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsFinancialApprovalAuthorizationRuleFacadeTestParameterProvider.class)
	public BCtcFinancialApprovalAuthorizationRuleFacadeTest(BCiFinancialApprovalAuthorizationRuleFacadeTestParameter aFinancialApprovalAuthorizationRuleFacadeTestParameter) {
		financialApprovalAuthorizationRuleFacadeTestParameter = aFinancialApprovalAuthorizationRuleFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return financialApprovalAuthorizationRuleFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiFinancialApprovalAuthorizationRuleFacade#getFinancialApprovalAuthorizationRuleBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testGetFinancialApprovalAuthorizationRuleBrowseView() {

		BCiFinancialApprovalAuthorizationRuleTestParameter financialApprovalAuthorizationRuleTestParameter = financialApprovalAuthorizationRuleFacadeTestParameter.getFinancialApprovalAuthorizationRuleTestParameter();

		testBrowseViewMethod(
				financialApprovalAuthorizationRuleFacade::getFinancialApprovalAuthorizationRuleBrowseView,
				financialApprovalAuthorizationRuleTestParameter.getFinancialApprovalAuthorizationRuleFilterCondition(),
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_RULE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ITEM_OTO.FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ID,
				financialApprovalAuthorizationRuleTestParameter.getExpectedFinancialApprovalAuthorizationRuleCount(),
				financialApprovalAuthorizationRuleTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests
	 * {@link BCiFinancialApprovalAuthorizationRuleFacade#getFinancialApprovalAuthorizationRuleBrowseExportAsyncProcess(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetFinancialApprovalAuthorizationRuleBrowseExport() {

		BCiFinancialApprovalAuthorizationRuleTestParameter financialApprovalAuthorizationRuleTestParameter = financialApprovalAuthorizationRuleFacadeTestParameter.getFinancialApprovalAuthorizationRuleTestParameter();

		List<String> fieldNameList = Arrays.asList(
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_RULE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ITEM_OTO.AUTHORIZATION_RULE_NAME,
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_RULE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ITEM_OTO.FINANCING_TYPE,
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_RULE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ITEM_OTO.CUSTOMER_CATEGORY_NAME,
				BCcgTOMetadata.FINANCE_APPROVAL_AUTHORIZATION_RULE_FINANCIAL_APPROVAL_AUTHORIZATION_RULE_ITEM_OTO.DESCRIPTION);

		List<BCiGridConfigFieldOTO> gridConfigFieldList = fieldNameList.stream()
				.map(e -> {
					BCigdGridConfigFieldOTO gridConfigFieldOTO = new BCcgdGridConfigFieldOTO();
					gridConfigFieldOTO.setName(e);
					gridConfigFieldOTO.setIsSelected(true);
					gridConfigFieldOTO.setWidth(100);

					return gridConfigFieldOTO;
				}).collect(Collectors.toList());

		BCigdGridConfigurationOTO gridConfigurationOTO = new BCcgdGridConfigurationOTO();
		gridConfigurationOTO.setIdGridConfig(null);
		gridConfigurationOTO.setName(null);
		gridConfigurationOTO.setRecordCount(null);
		gridConfigurationOTO.setAdvancedCriteria(null);
		gridConfigurationOTO.setFields(gridConfigFieldList);
		gridConfigurationOTO.setSort(null);
		gridConfigurationOTO.setSimpleCriteria(BCsFilterUtils.createAnd());

		BCiMethodCallResult<BCiFinancialApprovalAuthorizationRuleGridConfigurationOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> financialApprovalAuthorizationRuleFacade.modifyFinancialApprovalAuthorizationRuleGridConfiguration(
						BCnFinancialApprovalAuthorizationRuleGridViewType.DEFAULT,
						gridConfigurationOTO),
				financialApprovalAuthorizationRuleTestParameter.getExpectedExceptions().getExpectedBrowseViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiFinancialApprovalAuthorizationRuleGridConfigurationOTO result = methodCallResult.getResult();
		List<BCiGridConfigFieldOTO> exportFieldList = result.getFields();
		List<String> exportFieldNames = exportFieldList.stream().map(BCiGridConfigFieldOTO::getName).collect(Collectors.toList());

		testBrowseExportAsyncMethod(
				(e) -> financialApprovalAuthorizationRuleFacade.getFinancialApprovalAuthorizationRuleBrowseExportAsyncProcess(e),
				null,
				exportFieldNames,
				financialApprovalAuthorizationRuleTestParameter.getExpectedExceptions().getExpectedBrowseExportException());
	}

	/**
	 * Tests {@link BCiFinancialApprovalAuthorizationRuleFacade#getFinancialApprovalAuthorizationRuleDetail(BCcDataId)}
	 */
	@Test
	public void testGetFinancialApprovalAuthorizationRuleDetail() {

		BCiFinancialApprovalAuthorizationRuleTestParameter financialApprovalAuthorizationRuleTestParameter = financialApprovalAuthorizationRuleFacadeTestParameter.getFinancialApprovalAuthorizationRuleTestParameter();
		testViewDetailMethod(
				financialApprovalAuthorizationRuleTestParameter.getFinancialApprovalAuthorizationRuleId(),
				financialApprovalAuthorizationRuleFacade::getFinancialApprovalAuthorizationRuleDetail,
				financialApprovalAuthorizationRuleTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiFinancialApprovalAuthorizationRuleFacade#getFinancialApprovalAuthorizationRuleDetailForNew(BCnFinancialApprovalAuthorizationRuleType)}
	 */
	@Test
	public void testGetFinancialApprovalAuthorizationRuleDetailForNew() {

		BCiFinancialApprovalAuthorizationRuleTestParameter financialApprovalAuthorizationRuleTestParameter = financialApprovalAuthorizationRuleFacadeTestParameter.getFinancialApprovalAuthorizationRuleTestParameter();

		BCiMethodCallResult<BCiFinancialApprovalAuthorizationRuleDetailOTO> result = BCsAssert.assertMethodCall(
				() -> financialApprovalAuthorizationRuleFacade.getFinancialApprovalAuthorizationRuleDetailForNew(
						financialApprovalAuthorizationRuleTestParameter.getFinancialApprovalAuthorizationRuleType()),
				financialApprovalAuthorizationRuleTestParameter.getExpectedExceptions().getExpectedFinancialApprovalAuthorizationRuleDetailForNewViewingException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiFinancialApprovalAuthorizationRuleDetailOTO financialApprovalAuthorizationRuleDetailOTO = result.getResult();
		Assert.assertNotNull(financialApprovalAuthorizationRuleDetailOTO);
	}

	/**
	 * Tests
	 * {@link BCiFinancialApprovalAuthorizationRuleFacade#createFinancialApprovalAuthorizationRule(BCiNewFinancialApprovalAuthorizationRuleITO, boolean)}
	 */
	@Test
	public void testCreateFinancialApprovalAuthorizationRule() {

		BCiFinancialApprovalAuthorizationRuleTestParameter financialApprovalAuthorizationRuleTestParameter = financialApprovalAuthorizationRuleFacadeTestParameter.getFinancialApprovalAuthorizationRuleTestParameter();

		BCiMethodCallResult<BCiFinancialApprovalAuthorizationRuleDetailOTO> financialApprovalAuthorizationRuleDetailResult = BCsAssert.assertMethodCall(
				() -> financialApprovalAuthorizationRuleFacade.getFinancialApprovalAuthorizationRuleDetailForNew(
						financialApprovalAuthorizationRuleTestParameter.getFinancialApprovalAuthorizationRuleType()),
				financialApprovalAuthorizationRuleTestParameter.getExpectedExceptions().getExpectedFinancialApprovalAuthorizationRuleDetailForNewViewingException());

		if (financialApprovalAuthorizationRuleDetailResult.isTestSkipped()) {
			return;
		}

		BCiFinancialApprovalAuthorizationRuleDetailOTO financialApprovalAuthorizationRuleDetailOTO = financialApprovalAuthorizationRuleDetailResult.getResult();

		final BCigdNewFinancialApprovalAuthorizationRuleITO newFinancialApprovalAuthorizationRuleITO = new BCcgdNewFinancialApprovalAuthorizationRuleITO();
		fillFinancialApprovalAuthorizationRuleITO(newFinancialApprovalAuthorizationRuleITO, financialApprovalAuthorizationRuleDetailOTO);

		newFinancialApprovalAuthorizationRuleITO.setAuthorizationRuleType(financialApprovalAuthorizationRuleTestParameter.getFinancialApprovalAuthorizationRuleType());
		newFinancialApprovalAuthorizationRuleITO.setAuthorizationRuleName("Test rule");
		newFinancialApprovalAuthorizationRuleITO.setFinancialApprovalCustomerCategoryId(financialApprovalAuthorizationRuleTestParameter.getFinancialApprovalCustomerCategoryId());
		newFinancialApprovalAuthorizationRuleITO.setFinancingType(BCnFinancialApprovalFinancingType.ALL);

		BCiMethodCallResult<BCiFinancialApprovalAuthorizationRuleModificationResultOTO> createFinancialApprovalAuthorizationRuleResult = BCsAssert.assertMethodCall(
				() -> financialApprovalAuthorizationRuleFacade.createFinancialApprovalAuthorizationRule(
						newFinancialApprovalAuthorizationRuleITO,
						financialApprovalAuthorizationRuleTestParameter.isForceUpdate()),
				financialApprovalAuthorizationRuleTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (createFinancialApprovalAuthorizationRuleResult.isTestSkipped()) {
			return;
		}

		BCiFinancialApprovalAuthorizationRuleModificationResultOTO result = createFinancialApprovalAuthorizationRuleResult.getResult();

		BCcDataId newFinancialApprovalAuthorizationRuleId = result.getFinancialApprovalAuthorizationRuleId();
		Assert.assertNotNull(newFinancialApprovalAuthorizationRuleId);

		BCiFinancialApprovalAuthorizationRuleDetailOTO financialApprovalDetailAuthorizationRuleOTO = financialApprovalAuthorizationRuleFacade.getFinancialApprovalAuthorizationRuleDetail(
				newFinancialApprovalAuthorizationRuleId);
		Assert.assertNotNull(financialApprovalDetailAuthorizationRuleOTO);
	}

	/**
	 * Tests {@link BCiFinancialApprovalAuthorizationRuleFacade#modifyFinancialApprovalAuthorizationRule(BCiChangedFinancialApprovalAuthorizationRuleITO, boolean)}
	 */
	@Test
	public void testModifyFinancialApprovalAuthorizationRule() {
		BCiFinancialApprovalAuthorizationRuleTestParameter financialApprovalAuthorizationRuleTestParameter = financialApprovalAuthorizationRuleFacadeTestParameter.getFinancialApprovalAuthorizationRuleTestParameter();

		final BCcDataId financialApprovalAuthorizationRuleId = financialApprovalAuthorizationRuleTestParameter.getFinancialApprovalAuthorizationRuleId();

		if (financialApprovalAuthorizationRuleId == null) {
			return;
		}

		BCiMethodCallResult<BCiFinancialApprovalAuthorizationRuleDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> financialApprovalAuthorizationRuleFacade.getFinancialApprovalAuthorizationRuleDetail(financialApprovalAuthorizationRuleId),
				financialApprovalAuthorizationRuleTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiFinancialApprovalAuthorizationRuleDetailOTO financialApprovalAuthorizationRuleDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(financialApprovalAuthorizationRuleDetailOTO);

		BCigdChangedFinancialApprovalAuthorizationRuleITO changedFinancialApprovalAuthorizationRuleITO = new BCcgdChangedFinancialApprovalAuthorizationRuleITO();
		changedFinancialApprovalAuthorizationRuleITO.setChangeTimestamp(financialApprovalAuthorizationRuleDetailOTO.getChangeTimestamp());
		changedFinancialApprovalAuthorizationRuleITO.setFinancialApprovalAuthorizationRuleId(financialApprovalAuthorizationRuleId);
		fillFinancialApprovalAuthorizationRuleITO(
				changedFinancialApprovalAuthorizationRuleITO,
				financialApprovalAuthorizationRuleDetailOTO);

		BCiMethodCallResult<BCiFinancialApprovalAuthorizationRuleModificationResultOTO> modifyFinancialApprovalAuthorizationRuleResult = BCsAssert.assertMethodCall(
				() -> financialApprovalAuthorizationRuleFacade.modifyFinancialApprovalAuthorizationRule(
						changedFinancialApprovalAuthorizationRuleITO,
						financialApprovalAuthorizationRuleTestParameter.isForceUpdate()),
				financialApprovalAuthorizationRuleTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyFinancialApprovalAuthorizationRuleResult.isTestSkipped()) {
			return;
		}

		financialApprovalAuthorizationRuleDetailOTO = financialApprovalAuthorizationRuleFacade.getFinancialApprovalAuthorizationRuleDetail(
				financialApprovalAuthorizationRuleId);
		Assert.assertNotNull(financialApprovalAuthorizationRuleDetailOTO);
	}

	private void fillFinancialApprovalAuthorizationRuleITO(
			BCigdFinancialApprovalAuthorizationRuleITO aRuleITO,
			BCiFinancialApprovalAuthorizationRuleDetailOTO aRuleDetailOTO) {

		BCiFinancialApprovalAuthorizationRuleTestParameter testParameter = financialApprovalAuthorizationRuleFacadeTestParameter.getFinancialApprovalAuthorizationRuleTestParameter();
		List<BCcDataId> marketIdList = testParameter.getMarketIdList();

		BCnFinancialApprovalAuthorizationRuleType authorizationRuleType = aRuleDetailOTO.getAuthorizationRuleType();

		BCigdFinancialApprovalAuthorizationRuleVolumeRestrictionsITO volumeRestrictionsITO;
		BCigdFinancialApprovalAuthorizationRuleGcrvRestrictionsITO gcrvRestrictionsITO;
		BCigdFinancialApprovalAuthorizationRuleBuybackRestrictionsITO buybackRestrictionsITO;
		if (BCnFinancialApprovalAuthorizationRuleType.VOLUME.equals(authorizationRuleType)) {
			volumeRestrictionsITO = new BCcgdFinancialApprovalAuthorizationRuleVolumeRestrictionsITO();
			fillFinancialApprovalAuthorizationRuleVolumeRestrictionsITO(
					aRuleDetailOTO.getVolumeRestrictions(),
					volumeRestrictionsITO);

			gcrvRestrictionsITO = null;
			buybackRestrictionsITO = null;
		}
		else if (BCnFinancialApprovalAuthorizationRuleType.GCRV.equals(authorizationRuleType)) {
			volumeRestrictionsITO = null;
			buybackRestrictionsITO = null;

			gcrvRestrictionsITO = new BCcgdFinancialApprovalAuthorizationRuleGcrvRestrictionsITO();
			fillFinancialApprovalAuthorizationRuleGcrvRestrictionsITO(
					aRuleDetailOTO.getGcrvRestrictions(),
					gcrvRestrictionsITO);

			BCcgdFinancialApprovalAuthorizationRuleBigDecimalRestrictionITO restrictionITO = new BCcgdFinancialApprovalAuthorizationRuleBigDecimalRestrictionITO();
			restrictionITO.setValue(BigDecimal.TEN);
			restrictionITO.setOperator(BCnComparisonOperator.LESS_THAN_OR_EQUALS);

			gcrvRestrictionsITO.setGcrvPercentageRestriction(restrictionITO);
		}
		else {
			volumeRestrictionsITO = null;
			gcrvRestrictionsITO = null;

			buybackRestrictionsITO = new BCcgdFinancialApprovalAuthorizationRuleBuybackRestrictionsITO();
			fillFinancialApprovalAuthorizationRuleBuybackRestrictionsITO(
					aRuleDetailOTO.getBuybackRestrictions(),
					buybackRestrictionsITO);

			BCcgdFinancialApprovalAuthorizationRuleIntegerRestrictionITO integerRestrictionITO = new BCcgdFinancialApprovalAuthorizationRuleIntegerRestrictionITO();
			integerRestrictionITO.setOperator(BCnComparisonOperator.LESS_THAN_OR_EQUALS);
			integerRestrictionITO.setValue(50);

			BCcgdFinancialApprovalAuthorizationRuleBooleanRestrictionITO booleanRestrictionITO = new BCcgdFinancialApprovalAuthorizationRuleBooleanRestrictionITO();
			booleanRestrictionITO.setValue(true);

			buybackRestrictionsITO.setIceCarCount(integerRestrictionITO);
			buybackRestrictionsITO.setBuyback(booleanRestrictionITO);
		}

		aRuleITO.setAuthorizationRuleName(aRuleDetailOTO.getAuthorizationRuleName());
		aRuleITO.setFinancingType(aRuleDetailOTO.getFinancingType());
		aRuleITO.setDescription(aRuleDetailOTO.getDescription());
		aRuleITO.setAuthorizationRuleState(BCnFinancialApprovalAuthorizationRuleState.ACTIVE);
		aRuleITO.setMarketIdList(marketIdList);
		aRuleITO.setVolumeRestrictions(volumeRestrictionsITO);
		aRuleITO.setGcrvRestrictions(gcrvRestrictionsITO);
		aRuleITO.setBuybackRestrictions(buybackRestrictionsITO);

	}

	private void fillFinancialApprovalAuthorizationRuleVolumeRestrictionsITO(
			BCiFinancialApprovalAuthorizationRuleVolumeRestrictionsOTO aVolumeRestrictionsOTO,
			BCigdFinancialApprovalAuthorizationRuleVolumeRestrictionsITO aVolumeRestrictionsITO) {

		if (aVolumeRestrictionsITO == null) {
			return;
		}

		BCiFinancialApprovalAuthorizationRuleTestParameter testParameter = financialApprovalAuthorizationRuleFacadeTestParameter.getFinancialApprovalAuthorizationRuleTestParameter();

		aVolumeRestrictionsITO.setCommercialCarMandantRestrictionList(resolveVolumeMandantRestrictions(testParameter.getCommercialMandantIdList()));
		aVolumeRestrictionsITO.setPassengerCarMandantRestrictionList(resolveVolumeMandantRestrictions(testParameter.getPassengerMandantIdList()));

	}

	private List<BCiFinancialApprovalAuthorizationRuleVolumeMandantRestrictionITO> resolveVolumeMandantRestrictions(List<BCcDataId> aMandantIdList) {

		List<BCiFinancialApprovalAuthorizationRuleVolumeMandantRestrictionITO> mandantRestrictions = aMandantIdList.stream().map(e -> {

			BCcgdFinancialApprovalAuthorizationRuleVolumeMandantRestrictionITO mandantRestrictionITO = new BCcgdFinancialApprovalAuthorizationRuleVolumeMandantRestrictionITO();
			mandantRestrictionITO.setOperator(BCnComparisonOperator.GREATER_THAN_OR_EQUALS);
			mandantRestrictionITO.setValue(500);
			mandantRestrictionITO.setMandantId(e);

			return mandantRestrictionITO;

		}).collect(Collectors.toList());
		return mandantRestrictions;
	}

	private void fillFinancialApprovalAuthorizationRuleGcrvRestrictionsITO(
			BCiFinancialApprovalAuthorizationRuleGcrvRestrictionsOTO aGcrvRestrictionsOTO,
			BCigdFinancialApprovalAuthorizationRuleGcrvRestrictionsITO aGcrvRestrictionsITO) {

		if (aGcrvRestrictionsITO == null) {
			return;
		}

		BCiFinancialApprovalAuthorizationRuleTestParameter testParameter = financialApprovalAuthorizationRuleFacadeTestParameter.getFinancialApprovalAuthorizationRuleTestParameter();

		aGcrvRestrictionsITO.setGcrvAmountRestriction(resolveFinancialApprovalAuthorizationRuleBigDecimalRestrictionITO(aGcrvRestrictionsOTO.getGcrvAmountRestriction()));
		aGcrvRestrictionsITO.setGcrvPercentageRestriction(resolveFinancialApprovalAuthorizationRuleBigDecimalRestrictionITO(aGcrvRestrictionsOTO.getGcrvPercentageRestriction()));
		aGcrvRestrictionsITO.setGcrvGapRestriction(resolveFinancialApprovalAuthorizationRuleBigDecimalRestrictionITO(aGcrvRestrictionsOTO.getGcrvGapRestriction()));

		aGcrvRestrictionsITO.setCommercialCarMandantRestrictionList(resolveGcrvMandantRestrictions(testParameter.getCommercialMandantIdList()));
		aGcrvRestrictionsITO.setPassengerCarMandantRestrictionList(resolveGcrvMandantRestrictions(testParameter.getPassengerMandantIdList()));

	}

	private BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionITO resolveFinancialApprovalAuthorizationRuleBigDecimalRestrictionITO(
			BCiFinancialApprovalAuthorizationRuleBigDecimalRestrictionOTO aRestrictionOTO) {

		if (aRestrictionOTO == null || !aRestrictionOTO.isRestrictionActive()) {
			return null;
		}

		BCcgdFinancialApprovalAuthorizationRuleBigDecimalRestrictionITO restrictionITO = new BCcgdFinancialApprovalAuthorizationRuleBigDecimalRestrictionITO();
		restrictionITO.setOperator(aRestrictionOTO.getOperator());
		restrictionITO.setValue(aRestrictionOTO.getValue());

		return restrictionITO;
	}

	private BCiFinancialApprovalAuthorizationRuleIntegerRestrictionITO resolveFinancialApprovalAuthorizationRuleIntegerRestrictionITO(
			BCiFinancialApprovalAuthorizationRuleIntegerRestrictionOTO aRestrictionOTO) {

		if (aRestrictionOTO == null || !aRestrictionOTO.isRestrictionActive()) {
			return null;
		}

		BCcgdFinancialApprovalAuthorizationRuleIntegerRestrictionITO restrictionITO = new BCcgdFinancialApprovalAuthorizationRuleIntegerRestrictionITO();
		restrictionITO.setOperator(aRestrictionOTO.getOperator());
		restrictionITO.setValue(aRestrictionOTO.getValue());

		return restrictionITO;
	}

	private BCiFinancialApprovalAuthorizationRuleBooleanRestrictionITO resolveFinancialApprovalAuthorizationRuleBooleanRestrictionITO(
			BCiFinancialApprovalAuthorizationRuleBooleanRestrictionOTO aRestrictionOTO) {

		if (aRestrictionOTO == null || !aRestrictionOTO.isRestrictionActive()) {
			return null;
		}

		BCcgdFinancialApprovalAuthorizationRuleBooleanRestrictionITO restrictionITO = new BCcgdFinancialApprovalAuthorizationRuleBooleanRestrictionITO();
		restrictionITO.setValue(aRestrictionOTO.getValue());

		return restrictionITO;
	}

	private List<BCiFinancialApprovalAuthorizationRuleGcrvMandantRestrictionITO> resolveGcrvMandantRestrictions(List<BCcDataId> aMandantIdList) {

		List<BCiFinancialApprovalAuthorizationRuleGcrvMandantRestrictionITO> mandantRestrictions = aMandantIdList.stream().map(e -> {

			BCcgdFinancialApprovalAuthorizationRuleGcrvMandantRestrictionITO mandantRestrictionITO = new BCcgdFinancialApprovalAuthorizationRuleGcrvMandantRestrictionITO();
			mandantRestrictionITO.setMandantId(e);
			mandantRestrictionITO.setRestrictionType(BCnFinancialApprovalAuthorizationRuleGcrvMandantRestrictionType.ALL);
			mandantRestrictionITO.setRestrictionDescription(null);
//			mandantRestrictionITO.setRestrictionType(BCnFinancialApprovalAuthorizationRuleGcrvMandantRestrictionType.INCLUDE);
//			mandantRestrictionITO.setRestrictionDescription("test");

			return mandantRestrictionITO;

		}).collect(Collectors.toList());
		return mandantRestrictions;
	}

	private void fillFinancialApprovalAuthorizationRuleBuybackRestrictionsITO(
			BCiFinancialApprovalAuthorizationRuleBuybackRestrictionsOTO aBuybackRestrictionsOTO,
			BCigdFinancialApprovalAuthorizationRuleBuybackRestrictionsITO aBuybackRestrictionsITO) {

		if (aBuybackRestrictionsITO == null) {
			return;
		}

		BCiFinancialApprovalAuthorizationRuleTestParameter testParameter = financialApprovalAuthorizationRuleFacadeTestParameter.getFinancialApprovalAuthorizationRuleTestParameter();

		aBuybackRestrictionsITO.setBuyback(resolveFinancialApprovalAuthorizationRuleBooleanRestrictionITO(aBuybackRestrictionsOTO.getBuyback()));
		aBuybackRestrictionsITO.setMinimalRetentionInMonths(resolveFinancialApprovalAuthorizationRuleIntegerRestrictionITO(
				aBuybackRestrictionsOTO.getMinimalRetentionInMonths()));
		aBuybackRestrictionsITO.setMaximalMileage(resolveFinancialApprovalAuthorizationRuleIntegerRestrictionITO(aBuybackRestrictionsOTO.getMaximalMileage()));
		aBuybackRestrictionsITO.setTotalCarCount(resolveFinancialApprovalAuthorizationRuleIntegerRestrictionITO(aBuybackRestrictionsOTO.getTotalCarCount()));
		aBuybackRestrictionsITO.setIceCarCount(resolveFinancialApprovalAuthorizationRuleIntegerRestrictionITO(aBuybackRestrictionsOTO.getIceCarCount()));
		aBuybackRestrictionsITO.setLevCarCount(resolveFinancialApprovalAuthorizationRuleIntegerRestrictionITO(aBuybackRestrictionsOTO.getLevCarCount()));

		aBuybackRestrictionsITO.setCommercialCarMandantRestrictionList(resolveBuybackMandantRestrictions(testParameter.getCommercialMandantIdList()));
		aBuybackRestrictionsITO.setPassengerCarMandantRestrictionList(resolveBuybackMandantRestrictions(testParameter.getPassengerMandantIdList()));

	}

	private List<BCiFinancialApprovalAuthorizationRuleMandantRestrictionITO> resolveBuybackMandantRestrictions(List<BCcDataId> aMandantIdList) {

		List<BCiFinancialApprovalAuthorizationRuleMandantRestrictionITO> mandantRestrictions = aMandantIdList.stream().map(e -> {

			BCigdFinancialApprovalAuthorizationRuleMandantRestrictionITO mandantRestrictionITO = new BCcgdFinancialApprovalAuthorizationRuleMandantRestrictionITO();
			mandantRestrictionITO.setMandantId(e);

			return mandantRestrictionITO;

		}).collect(Collectors.toList());
		return mandantRestrictions;
	}

	/**
	 * Tests {@link BCiFinancialApprovalAuthorizationRuleFacade#validateFinancialApprovalAuthorizationRuleAttributes(BCcDataId, BCnFinancialApprovalAuthorizationRuleType, List, BCiFinancialApprovalAuthorizationRuleVolumeRestrictionsITO, BCiFinancialApprovalAuthorizationRuleGcrvRestrictionsITO, BCiFinancialApprovalAuthorizationRuleBuybackRestrictionsITO)}
	 */
	@Test
	public void testValidateFinancialApprovalAttributes() {
		BCiFinancialApprovalAuthorizationRuleTestParameter financialApprovalAuthorizationRuleTestParameter = financialApprovalAuthorizationRuleFacadeTestParameter.getFinancialApprovalAuthorizationRuleTestParameter();

		final BCcDataId financialApprovalAuthorizationRuleId = financialApprovalAuthorizationRuleTestParameter.getFinancialApprovalAuthorizationRuleId();

		if (financialApprovalAuthorizationRuleId == null) {
			return;
		}

		BCiMethodCallResult<BCiFinancialApprovalAuthorizationRuleDetailOTO> detailMethodCallResult = BCsAssert.assertMethodCall(
				() -> financialApprovalAuthorizationRuleFacade.getFinancialApprovalAuthorizationRuleDetail(financialApprovalAuthorizationRuleId),
				financialApprovalAuthorizationRuleTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (detailMethodCallResult.isTestSkipped()) {
			return;
		}
		BCiFinancialApprovalAuthorizationRuleDetailOTO detailOTO = detailMethodCallResult.getResult();
		List<BCcDataId> marketIdList = detailOTO.getMarketList().stream().map(BCiKeyValueOTO::getId).collect(Collectors.toList());

		/* HPTASK simon.kohout 18.07.2022 12:12 fill ITO */
		BCnFinancialApprovalAuthorizationRuleType authorizationRuleType = detailOTO.getAuthorizationRuleType();

		BCigdFinancialApprovalAuthorizationRuleVolumeRestrictionsITO volumeRestrictionsITO;
		BCigdFinancialApprovalAuthorizationRuleGcrvRestrictionsITO gcrvRestrictionsITO;
		BCigdFinancialApprovalAuthorizationRuleBuybackRestrictionsITO buybackRestrictionsITO;
		if (BCnFinancialApprovalAuthorizationRuleType.VOLUME.equals(authorizationRuleType)) {
			volumeRestrictionsITO = new BCcgdFinancialApprovalAuthorizationRuleVolumeRestrictionsITO();
			fillFinancialApprovalAuthorizationRuleVolumeRestrictionsITO(
					detailOTO.getVolumeRestrictions(),
					volumeRestrictionsITO);

			gcrvRestrictionsITO = null;
			buybackRestrictionsITO = null;
		}
		else if (BCnFinancialApprovalAuthorizationRuleType.GCRV.equals(authorizationRuleType)) {
			volumeRestrictionsITO = null;
			buybackRestrictionsITO = null;

			gcrvRestrictionsITO = new BCcgdFinancialApprovalAuthorizationRuleGcrvRestrictionsITO();
			fillFinancialApprovalAuthorizationRuleGcrvRestrictionsITO(
					detailOTO.getGcrvRestrictions(),
					gcrvRestrictionsITO);
		}
		else {
			volumeRestrictionsITO = null;
			gcrvRestrictionsITO = null;

			buybackRestrictionsITO = new BCcgdFinancialApprovalAuthorizationRuleBuybackRestrictionsITO();
			fillFinancialApprovalAuthorizationRuleBuybackRestrictionsITO(
					detailOTO.getBuybackRestrictions(),
					buybackRestrictionsITO);
		}

		BCiMethodCallResult<BCiFinancialApprovalAuthorizationRuleValidationResultOTO> validationMethodCallResult = BCsAssert.assertMethodCall(
				() -> financialApprovalAuthorizationRuleFacade.validateFinancialApprovalAuthorizationRuleAttributes(
						financialApprovalAuthorizationRuleId,
						authorizationRuleType,
						marketIdList,
						volumeRestrictionsITO,
						gcrvRestrictionsITO,
						buybackRestrictionsITO),
				financialApprovalAuthorizationRuleTestParameter.getExpectedExceptions().getExpectedFinancialApprovalAuthorizationRuleAttributesValidationException());

		Assert.assertNotNull(validationMethodCallResult.getResult());
	}

	/**
	 * Tests {@link BCiFinancialApprovalAuthorizationRuleFacade#deleteFinancialApprovalAuthorizationRule(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteFinancialApprovalAuthorizationRule() {

		BCiFinancialApprovalAuthorizationRuleTestParameter financialApprovalAuthorizationRuleTestParameter = financialApprovalAuthorizationRuleFacadeTestParameter.getFinancialApprovalAuthorizationRuleTestParameter();
		testDeleteMethod(
				financialApprovalAuthorizationRuleTestParameter.getFinancialApprovalAuthorizationRuleId(),
				financialApprovalAuthorizationRuleFacade::deleteFinancialApprovalAuthorizationRule,
				financialApprovalAuthorizationRuleFacade::getFinancialApprovalAuthorizationRuleDetail,
				financialApprovalAuthorizationRuleTestParameter.getExpectedExceptions());
	}

}
