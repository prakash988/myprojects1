package com.bcpraha.prj.psafs.bl.facade.admin;

import java.math.BigDecimal;
import java.util.List;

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
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.admin.system.BCiExternalSystemConfigurationTestParameter;
import com.bcpraha.prj.psafs.bl.facade.admin.system.BCiMarketMandantSystemConfigurationTestParameter;
import com.bcpraha.prj.psafs.bl.facade.admin.system.BCiMarketSystemConfigurationTestParameter;
import com.bcpraha.prj.psafs.bl.facade.admin.system.BCiSystemConfigurationFacadeTestParameter;
import com.bcpraha.prj.psafs.bl.facade.admin.system.BCsSystemConfigurationFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCcgdMarketMandantSystemConfigurationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCcgdMarketSystemConfigurationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketMandantSystemConfigurationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketMandantSystemConfigurationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketMandantSystemConfigurationValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketSystemConfigurationBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCiMarketSystemConfigurationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCigdMarketMandantSystemConfigurationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.system.BCigdMarketSystemConfigurationITO;

/**
 * <p>
 * Title: {@link BCtcSystemConfigurationFacadeTest}
 * </p>
 * <p>
 * Description: System configuration facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 25.10.2022 10:19
 */
public class BCtcSystemConfigurationFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiSystemConfigurationFacade systemConfigurationFacade;

	private final BCiSystemConfigurationFacadeTestParameter systemConfigurationFacadeTestParameter;

	/**
	 * Constructs {@link BCtcSystemConfigurationFacadeTest}
	 *
	 * @param aSystemConfigurationFacadeTestParameter Test parameter
	 */

	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsSystemConfigurationFacadeTestParameterProvider.class)
	public BCtcSystemConfigurationFacadeTest(BCiSystemConfigurationFacadeTestParameter aSystemConfigurationFacadeTestParameter) {
		super();
		systemConfigurationFacadeTestParameter = aSystemConfigurationFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return this.systemConfigurationFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiSystemConfigurationFacade#getMarketSystemConfigurationBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testGetMarketSystemConfigurationBrowseView() {

		BCiMarketSystemConfigurationTestParameter marketSystemConfigurationTestParameter = systemConfigurationFacadeTestParameter.getMarketSystemConfigurationTestParameter();

		testBrowseViewMethod(
				aDataFilterITO -> systemConfigurationFacade.getMarketSystemConfigurationBrowseView(
						aDataFilterITO),
				null,
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_ITEM_OTO.MARKET_NAME,
				marketSystemConfigurationTestParameter.getExpectedMarketSystemConfigurationCount(),
				marketSystemConfigurationTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiSystemConfigurationFacade#getMarketSystemConfigurationBrowseExportAsyncProcess(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetMarketSystemConfigurationBrowseExportAsyncProcess() {

		BCiMarketSystemConfigurationTestParameter marketSystemConfigurationTestParameter = systemConfigurationFacadeTestParameter.getMarketSystemConfigurationTestParameter();

		testBrowseExportAsyncMethod(
				aDataFilterITO -> systemConfigurationFacade.getMarketSystemConfigurationBrowseExportAsyncProcess(
						aDataFilterITO),
				null,
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_SYSTEM_CONFIGURATION_ITEM_OTO.class,
				marketSystemConfigurationTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiSystemConfigurationFacade#getMarketSystemConfigurationDetail(BCcDataId)}
	 */
	@Test
	public void testGetMarketSystemConfigurationDetail() {
		BCiMarketSystemConfigurationTestParameter marketSystemConfigurationTestParameter = systemConfigurationFacadeTestParameter.getMarketSystemConfigurationTestParameter();

		testViewDetailMethod(
				marketSystemConfigurationTestParameter.getMarketId(),
				systemConfigurationFacade::getMarketSystemConfigurationDetail,
				marketSystemConfigurationTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiSystemConfigurationFacade#getMarketSystemConfigurationBaseData(BCcDataId)}
	 */
	@Test
	public void testGetMarketSystemConfigurationBaseData() {
		BCiMarketSystemConfigurationTestParameter marketSystemConfigurationTestParameter = systemConfigurationFacadeTestParameter.getMarketSystemConfigurationTestParameter();

		BCcDataId marketId = marketSystemConfigurationTestParameter.getMarketId();

		BCiMethodCallResult<BCiMarketSystemConfigurationBaseDataOTO> getMarketSystemConfigurationBaseDataResult = BCsAssert.assertMethodCall(
				() -> systemConfigurationFacade.getMarketSystemConfigurationBaseData(marketId),
				marketSystemConfigurationTestParameter.getExpectedExceptions().getExpectedViewMarketSystemConfigurationBaseDataException());

		if (getMarketSystemConfigurationBaseDataResult.isTestSkipped()) {
			return;
		}
		BCiMarketSystemConfigurationBaseDataOTO result = getMarketSystemConfigurationBaseDataResult.getResult();
		Assert.assertNotNull(result);
	}

	/**
	 * Tests {@link BCiSystemConfigurationFacade#modifyMarketSystemConfiguration(BCiMarketSystemConfigurationITO)}
	 */
	@Test
	public void testModifyMarketSystemConfiguration() {
		BCiMarketSystemConfigurationTestParameter marketSystemConfigurationTestParameter = systemConfigurationFacadeTestParameter.getMarketSystemConfigurationTestParameter();

		BCcDataId marketId = marketSystemConfigurationTestParameter.getMarketId();

		BCiMethodCallResult<BCiMarketSystemConfigurationBaseDataOTO> getMarketSystemConfigurationBaseDataResult = BCsAssert.assertMethodCall(
				() -> systemConfigurationFacade.getMarketSystemConfigurationBaseData(marketId),
				marketSystemConfigurationTestParameter.getExpectedExceptions().getExpectedViewMarketSystemConfigurationBaseDataException());

		if (getMarketSystemConfigurationBaseDataResult.isTestSkipped()) {
			return;
		}

		BCiMarketSystemConfigurationBaseDataOTO result = getMarketSystemConfigurationBaseDataResult.getResult();

		BCigdMarketSystemConfigurationITO marketSystemConfigurationITO = new BCcgdMarketSystemConfigurationITO();
		marketSystemConfigurationITO.setMarketId(result.getMarketId());
		marketSystemConfigurationITO.setChangeTimestamp(result.getChangeTimestamp());
		marketSystemConfigurationITO.setPreferredLanguageId(result.getPreferredLanguage().getId());
		marketSystemConfigurationITO.setDistanceUnitType(result.getDistanceUnitType());
		marketSystemConfigurationITO.setIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroen(result.isIfdbProtocolAccountingDefinitionDsMandantCodeIndependentOnCitroen());
		marketSystemConfigurationITO.setCustomerNationalIdentName(result.getCustomerNationalIdentName());
		marketSystemConfigurationITO.setProtocolRemainingDaysThreshold(result.getProtocolRemainingDaysThreshold());
		marketSystemConfigurationITO.setCustomerWithoutProtocolInDays(result.getCustomerWithoutProtocolInDays());
		marketSystemConfigurationITO.setProtocolManagementSupported(result.isProtocolManagementSupported());
		marketSystemConfigurationITO.setFinancialApprovalSupported(result.isFinancialApprovalSupported());
		marketSystemConfigurationITO.setAlphanumericZipCodeSupported(!result.isAlphanumericZipCodeSupported());
		marketSystemConfigurationITO.setDvlaSupported(!result.isDvlaSupported());
		marketSystemConfigurationITO.setCapReferenceSupported(result.isCapReferenceSupported());
		marketSystemConfigurationITO.setLoginEnabled(!result.isLoginEnabled());
		marketSystemConfigurationITO.setShortTermSolicitationAnalysisInDays(result.getShortTermSolicitationAnalysisInDays());
		marketSystemConfigurationITO.setLongTermSolicitationAnalysisInDays(result.getLongTermSolicitationAnalysisInDays());
		marketSystemConfigurationITO.setScoringPointsValidityInDays(result.getScoringPointsValidityInDays());
		marketSystemConfigurationITO.setScoringToolProtocolSolicitationDocumentMandatory(
				result.isScoringToolProtocolSolicitationDocumentMandatory());
		marketSystemConfigurationITO.setMultiMandantProtocolCreationSupported(result.isMultiMandantProtocolCreationSupported());
		marketSystemConfigurationITO.setDefaultDiscountGeneratedInProtocolSolicitation(
				result.isDefaultDiscountGeneratedInProtocolSolicitation());
		BCiMethodCallResult<Void> modifyResult = BCsAssert.assertMethodCall(
				() -> systemConfigurationFacade.modifyMarketSystemConfiguration(marketSystemConfigurationITO),
				marketSystemConfigurationTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyResult.isTestSkipped()) {
			return;
		}

		BCiMarketSystemConfigurationBaseDataOTO baseDataAfterModification = systemConfigurationFacade.getMarketSystemConfigurationBaseData(
				marketId);
		Assert.assertNotNull(baseDataAfterModification);
		Assert.assertEquals(
				baseDataAfterModification.isLoginEnabled(),
				marketSystemConfigurationITO.isLoginEnabled());
		Assert.assertEquals(
				baseDataAfterModification.getShortTermSolicitationAnalysisInDays(),
				marketSystemConfigurationITO.getShortTermSolicitationAnalysisInDays());
		Assert.assertEquals(
				baseDataAfterModification.getLongTermSolicitationAnalysisInDays(),
				marketSystemConfigurationITO.getLongTermSolicitationAnalysisInDays());
		Assert.assertEquals(
				baseDataAfterModification.getScoringPointsValidityInDays(), marketSystemConfigurationITO.getScoringPointsValidityInDays());
	}

	/**
	 * Tests {@link BCiSystemConfigurationFacade#getMarketMandantSystemConfigurationBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetMarketMandantSystemConfigurationBrowseView() {

		BCiMarketMandantSystemConfigurationTestParameter marketMandantSystemConfigurationTestParameter = systemConfigurationFacadeTestParameter.getMarketMandantSystemConfigurationTestParameter();

		testBrowseViewMethod(
				aDataFilterITO -> systemConfigurationFacade.getMarketMandantSystemConfigurationBrowseView(
						marketMandantSystemConfigurationTestParameter.getMarketId(),
						aDataFilterITO),
				null,
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.MARKET_NAME,
				marketMandantSystemConfigurationTestParameter.getExpectedMarketMandantSystemConfigurationCount(),
				marketMandantSystemConfigurationTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiSystemConfigurationFacade#getMarketMandantSystemConfigurationBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetMarketMandantSystemConfigurationBrowseExportAsyncProcess() {

		BCiMarketMandantSystemConfigurationTestParameter marketMandantSystemConfigurationTestParameter = systemConfigurationFacadeTestParameter.getMarketMandantSystemConfigurationTestParameter();

		testBrowseExportAsyncMethod(
				aDataFilterITO -> systemConfigurationFacade.getMarketMandantSystemConfigurationBrowseExportAsyncProcess(
						marketMandantSystemConfigurationTestParameter.getMarketId(),
						aDataFilterITO),
				null,
				BCcgTOMetadata.ADMIN_SYSTEM_MARKET_MANDANT_SYSTEM_CONFIGURATION_ITEM_OTO.class,
				marketMandantSystemConfigurationTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiSystemConfigurationFacade#getMarketMandantSystemConfigurationDetail(BCcDataId)}
	 */
	@Test
	public void testGetMarketMandantSystemConfigurationDetail() {
		BCiMarketMandantSystemConfigurationTestParameter marketMandantSystemConfigurationTestParameter = systemConfigurationFacadeTestParameter.getMarketMandantSystemConfigurationTestParameter();

		testViewDetailMethod(
				marketMandantSystemConfigurationTestParameter.getSystemConfigurationId(),
				systemConfigurationFacade::getMarketMandantSystemConfigurationDetail,
				marketMandantSystemConfigurationTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiSystemConfigurationFacade#modifyMarketMandantSystemConfiguration(BCiMarketMandantSystemConfigurationITO)}
	 */
	@Test
	public void testModifyMarketMandantSystemConfiguration() {
		BCiMarketMandantSystemConfigurationTestParameter marketMandantSystemConfigurationTestParameter = systemConfigurationFacadeTestParameter.getMarketMandantSystemConfigurationTestParameter();

		BCcDataId systemConfigurationId = marketMandantSystemConfigurationTestParameter.getSystemConfigurationId();

		BCiMethodCallResult<BCiMarketMandantSystemConfigurationDetailOTO> getSystemConfigurationDetailResult = BCsAssert.assertMethodCall(
				() -> systemConfigurationFacade.getMarketMandantSystemConfigurationDetail(systemConfigurationId),
				marketMandantSystemConfigurationTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (getSystemConfigurationDetailResult.isTestSkipped()) {
			return;
		}

		BCiMarketMandantSystemConfigurationDetailOTO result = getSystemConfigurationDetailResult.getResult();

		List<String> centralAccountActorTypeList = result.getCentralAccountActorTypeList();
		centralAccountActorTypeList.add("FL");

		BCigdMarketMandantSystemConfigurationITO marketMandantSystemConfigurationITO = new BCcgdMarketMandantSystemConfigurationITO();
		marketMandantSystemConfigurationITO.setSystemConfigurationId(result.getSystemConfigurationId());
		marketMandantSystemConfigurationITO.setChangeTimestamp(result.getChangeTimestamp());
		marketMandantSystemConfigurationITO.setProtocolManagementSupported(result.isProtocolManagementSupported());
		marketMandantSystemConfigurationITO.setFinancialApprovalSupported(result.isFinancialApprovalSupported());
		marketMandantSystemConfigurationITO.setProfitabilityStudyMandatoryForFinancialApproval(!result.isProfitabilityStudyMandatoryForFinancialApproval());
		marketMandantSystemConfigurationITO.setFinancialApprovalOpinionAuthorizationExpirationInHours(10);
		marketMandantSystemConfigurationITO.setCommercialCarSupported(!result.isCommercialCarSupported());
		marketMandantSystemConfigurationITO.setFtExportTerminatedProtocolsThresholdInMonths(10);
		marketMandantSystemConfigurationITO.setPassengerCarSupported(!result.isPassengerCarSupported());
		marketMandantSystemConfigurationITO.setScoringToolSupported(true);
		marketMandantSystemConfigurationITO.setScoringToolSupportedForAllDealers(true);
		marketMandantSystemConfigurationITO.setMaxAutomaticSolicitationCarPoolCarCountRatioThreshold(BigDecimal.valueOf(10.45));
		marketMandantSystemConfigurationITO.setMaxAutomaticSolicitationCarPoolsRatioThreshold(BigDecimal.valueOf(5.25));
		marketMandantSystemConfigurationITO.setMinAutomaticSolicitationCarCountThreshold(5);
		marketMandantSystemConfigurationITO.setCentralAccountActorTypeList(centralAccountActorTypeList);

		BCiMethodCallResult<Void> modifyResult = BCsAssert.assertMethodCall(
				() -> systemConfigurationFacade.modifyMarketMandantSystemConfiguration(marketMandantSystemConfigurationITO),
				marketMandantSystemConfigurationTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyResult.isTestSkipped()) {
			return;
		}

		BCiMarketMandantSystemConfigurationDetailOTO detailAfterModification = systemConfigurationFacade.getMarketMandantSystemConfigurationDetail(
				systemConfigurationId);
		Assert.assertNotNull(detailAfterModification);
		Assert.assertEquals(
				detailAfterModification.getFinancialApprovalOpinionAuthorizationExpirationInHours(),
				marketMandantSystemConfigurationITO.getFinancialApprovalOpinionAuthorizationExpirationInHours());
		BCsAssert.assertListsEqual(
				detailAfterModification.getCentralAccountActorTypeList(), marketMandantSystemConfigurationITO.getCentralAccountActorTypeList());
	}

	/**
	 * Tests {@link BCiSystemConfigurationFacade#validateMarketMandantSystemConfigurationAttributes(BCcDataId, boolean, boolean, boolean, boolean, BigDecimal, BigDecimal, Integer)}
	 */
	@Test
	public void testValidateMarketMandantSystemConfigurationAttributes() {
		BCiMarketMandantSystemConfigurationTestParameter marketMandantSystemConfigurationTestParameter = systemConfigurationFacadeTestParameter.getMarketMandantSystemConfigurationTestParameter();

		BCcDataId systemConfigurationId = marketMandantSystemConfigurationTestParameter.getSystemConfigurationId();

		BCiMethodCallResult<BCiMarketMandantSystemConfigurationValidationResultOTO> getSystemConfigurationValidationResult = BCsAssert.assertMethodCall(
				() -> systemConfigurationFacade.validateMarketMandantSystemConfigurationAttributes(
						systemConfigurationId,
						false, false, true,
						false,
						null,
						null,
						null),
				marketMandantSystemConfigurationTestParameter.getExpectedExceptions().getExpectedValidateMarketMandantSystemConfigurationAttributesException());

		if (getSystemConfigurationValidationResult.isTestSkipped()) {
			return;
		}

		BCiMarketMandantSystemConfigurationValidationResultOTO result = getSystemConfigurationValidationResult.getResult();
		Assert.assertNotNull(result);
	}

	/**
	 * Tests {@link BCiSystemConfigurationFacade#getExternalSystemConfigurationBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetExternalSystemConfigurationBrowseView() {

		BCiExternalSystemConfigurationTestParameter externalSystemConfigurationTestParameter = systemConfigurationFacadeTestParameter.getExternalSystemConfigurationTestParameter();

		testBrowseViewMethod(
				aDataFilterITO -> systemConfigurationFacade.getExternalSystemConfigurationBrowseView(
						externalSystemConfigurationTestParameter.getMarketId(),
						aDataFilterITO),
				null,
				BCcgTOMetadata.ADMIN_SYSTEM_EXTERNAL_SYSTEM_CONFIGURATION_ITEM_OTO.MARKET_NAME,
				externalSystemConfigurationTestParameter.getExpectedExternalSystemConfigurationCount(),
				externalSystemConfigurationTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiSystemConfigurationFacade#getExternalSystemConfigurationBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetExternalSystemConfigurationBrowseExportAsyncProcess() {

		BCiExternalSystemConfigurationTestParameter externalSystemConfigurationTestParameter = systemConfigurationFacadeTestParameter.getExternalSystemConfigurationTestParameter();

		testBrowseExportAsyncMethod(
				aDataFilterITO -> systemConfigurationFacade.getExternalSystemConfigurationBrowseExportAsyncProcess(
						externalSystemConfigurationTestParameter.getMarketId(),
						aDataFilterITO),
				null,
				BCcgTOMetadata.ADMIN_SYSTEM_EXTERNAL_SYSTEM_CONFIGURATION_ITEM_OTO.class,
				externalSystemConfigurationTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiSystemConfigurationFacade#getExternalSystemConfigurationDetail(BCcDataId)}
	 */
	@Test
	public void testGetExternalSystemConfigurationDetail() {
		BCiExternalSystemConfigurationTestParameter externalSystemConfigurationTestParameter = systemConfigurationFacadeTestParameter.getExternalSystemConfigurationTestParameter();

		testViewDetailMethod(
				externalSystemConfigurationTestParameter.getExternalSystemConfigurationId(),
				systemConfigurationFacade::getExternalSystemConfigurationDetail,
				externalSystemConfigurationTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiSystemConfigurationFacade#getAvailableCentralAccountActorTypeList(BCcDataId)}
	 */
	@Test
	public void testGetAvailableCentralAccountActorTypeList() {

		BCiMarketMandantSystemConfigurationTestParameter marketMandantSystemConfigurationTestParameter =
				systemConfigurationFacadeTestParameter.getMarketMandantSystemConfigurationTestParameter();

		List<String> availableCentralAccountActorTypeList = systemConfigurationFacade.getAvailableCentralAccountActorTypeList(
				marketMandantSystemConfigurationTestParameter.getSystemConfigurationId());

		Assert.assertNotNull(availableCentralAccountActorTypeList);
		Assert.assertFalse(availableCentralAccountActorTypeList.isEmpty());
	}

	/**
	 * Tests {@link BCiSystemConfigurationFacade#getAvailableLanguageList()}
	 */
	@Test
	public void testGetAvailableLanguageList() {

		List<BCiKeyValueOTO<BCcDataId, String>> languageList = systemConfigurationFacade.getAvailableLanguageList();

		Assert.assertNotNull(languageList);
		Assert.assertFalse(languageList.isEmpty());
	}

	/**
	 * Tests {@link BCiSystemConfigurationFacade#getAvailableFilterMarketNameList()}
	 */
	@Test
	public void testGetAvailableFilterMarketNameList() {

		List<BCiKeyValueOTO<String, String>> marketNameList = systemConfigurationFacade.getAvailableFilterMarketNameList();

		Assert.assertNotNull(marketNameList);
		Assert.assertFalse(marketNameList.isEmpty());
	}

	/**
	 * Tests {@link BCiSystemConfigurationFacade#getAvailableFilterMandantList()}
	 */
	@Test
	public void testGetAvailableFilterMandantList() {

		List<BCnMandant> mandantList = systemConfigurationFacade.getAvailableFilterMandantList();

		Assert.assertNotNull(mandantList);
		Assert.assertFalse(mandantList.isEmpty());

	}

}
