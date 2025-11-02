package com.bcpraha.prj.psafs.bl.facade.admin;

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
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.admin.email.BCiEmailTemplateConfigurationTestParameter;
import com.bcpraha.prj.psafs.bl.facade.admin.email.BCsEmailTemplateConfigurationFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCcgdChangedEmailTemplateConfigurationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCcgdNewEmailTemplateConfigurationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiChangedEmailTemplateConfigurationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiEmailTemplateConfigurationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiNewEmailTemplateConfigurationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCigdChangedEmailTemplateConfigurationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCigdEmailTemplateConfigurationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCigdNewEmailTemplateConfigurationITO;

/**
 * <p>
 * Title: {@link BCtcEmailTemplateConfigurationFacadeTest}
 * </p>
 * <p>
 * Description: Email Template Configuration Facade Test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.09.2022 10:07
 */
public class BCtcEmailTemplateConfigurationFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiEmailTemplateConfigurationFacade emailTemplateConfigurationFacade;

	private final BCiEmailTemplateConfigurationTestParameter emailTemplateConfigurationTestParameter;

	/**
	 * Constructs {@link BCtcEmailTemplateConfigurationFacadeTest}.
	 *
	 * @param aEmailTemplateConfigurationFacadeTestParameter email template configuration test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsEmailTemplateConfigurationFacadeTestParameterProvider.class)
	public BCtcEmailTemplateConfigurationFacadeTest(BCiEmailTemplateConfigurationTestParameter aEmailTemplateConfigurationFacadeTestParameter) {
		emailTemplateConfigurationTestParameter = aEmailTemplateConfigurationFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return emailTemplateConfigurationTestParameter;
	}

	/**
	 * Tests {@link BCiEmailTemplateConfigurationFacade#getEmailTemplateConfigurationBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testGetEmailTemplateConfigurationBrowseView() {
		testBrowseViewMethod(
				emailTemplateConfigurationFacade::getEmailTemplateConfigurationBrowseView,
				null,
				BCcgTOMetadata.ADMIN_EMAIL_EMAIL_TEMPLATE_CONFIGURATION_ITEM_OTO.MARKET_NAME,
				emailTemplateConfigurationTestParameter.getExpectedEmailTemplateConfigurationCount(),
				emailTemplateConfigurationTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiEmailTemplateConfigurationFacade#getEmailTemplateConfigurationBrowseExportAsyncProcess(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetEmailTemplateConfigurationBrowseExportAsyncProcess() {
		testBrowseExportAsyncMethod(
				emailTemplateConfigurationFacade::getEmailTemplateConfigurationBrowseExportAsyncProcess,
				null,
				BCcgTOMetadata.ADMIN_EMAIL_EMAIL_TEMPLATE_CONFIGURATION_ITEM_OTO.class,
				emailTemplateConfigurationTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiEmailTemplateConfigurationFacade#getEmailTemplateConfigurationDetail(BCcDataId)}.
	 */
	@Test
	public void testGetEmailTemplateConfigurationDetail() {
		testViewDetailMethod(
				emailTemplateConfigurationTestParameter.getEmailTemplateConfigurationId(),
				emailTemplateConfigurationFacade::getEmailTemplateConfigurationDetail,
				emailTemplateConfigurationTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiEmailTemplateConfigurationFacade#getEmailTemplateConfigurationDetailForNew()}.
	 */
	@Test
	public void testGetEmailTemplateConfigurationDetailForNew() {
		BCiMethodCallResult<BCiEmailTemplateConfigurationDetailOTO> result = BCsAssert.assertMethodCall(
				() -> emailTemplateConfigurationFacade.getEmailTemplateConfigurationDetailForNew(),
				emailTemplateConfigurationTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiEmailTemplateConfigurationDetailOTO financialApprovalEmailNotificationDetailOTO = result.getResult();
		Assert.assertNotNull(financialApprovalEmailNotificationDetailOTO);
	}

	/**
	 * Tests {@link BCiEmailTemplateConfigurationFacade#createEmailTemplateConfiguration(BCiNewEmailTemplateConfigurationITO)}
	 */
	@Test
	public void testCreateEmailTemplateConfiguration() {
		final BCigdNewEmailTemplateConfigurationITO newEmailTemplateConfigurationITO = new BCcgdNewEmailTemplateConfigurationITO();
		fillEmailTemplateConfigurationITO(newEmailTemplateConfigurationITO);

		BCiMethodCallResult<BCcDataId> result = BCsAssert.assertMethodCall(
				() -> emailTemplateConfigurationFacade.createEmailTemplateConfiguration(newEmailTemplateConfigurationITO),
				emailTemplateConfigurationTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCcDataId emailTemplateConfigurationId = result.getResult();
		BCiEmailTemplateConfigurationDetailOTO emailTemplateConfigurationDetailOTO = emailTemplateConfigurationFacade.getEmailTemplateConfigurationDetail(
				emailTemplateConfigurationId);

		Assert.assertNotNull(emailTemplateConfigurationDetailOTO);
		Assert.assertEquals(
				emailTemplateConfigurationDetailOTO.getSubject(),
				emailTemplateConfigurationTestParameter.getSubject());
	}

	/**
	 * Tests {@link BCiEmailTemplateConfigurationFacade#modifyEmailTemplateConfiguration(BCiChangedEmailTemplateConfigurationITO)}
	 */
	@Test
	public void testModifyEmailTemplateConfiguration() {
		BCcDataId emailTemplateConfigurationId = emailTemplateConfigurationTestParameter.getEmailTemplateConfigurationId();

		if (emailTemplateConfigurationId == null) {
			return;
		}

		BCiMethodCallResult<BCiEmailTemplateConfigurationDetailOTO> getEmailTemplateConfigurationDetailResult = BCsAssert.assertMethodCall(
				() -> emailTemplateConfigurationFacade.getEmailTemplateConfigurationDetail(emailTemplateConfigurationId),
				emailTemplateConfigurationTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (getEmailTemplateConfigurationDetailResult.isTestSkipped()) {
			return;
		}

		BCiEmailTemplateConfigurationDetailOTO emailTemplateConfigurationDetailOTO = getEmailTemplateConfigurationDetailResult.getResult();

		BCigdChangedEmailTemplateConfigurationITO changedEmailTemplateConfigurationITO = new BCcgdChangedEmailTemplateConfigurationITO();
		fillEmailTemplateConfigurationITO(changedEmailTemplateConfigurationITO);
		changedEmailTemplateConfigurationITO.setEmailTemplateConfigurationId(emailTemplateConfigurationDetailOTO.getEmailTemplateConfigurationId());
		changedEmailTemplateConfigurationITO.setChangeTimestamp(emailTemplateConfigurationDetailOTO.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyFinancialApprovalEmailNotificationResult = BCsAssert.assertMethodCall(
				() -> emailTemplateConfigurationFacade.modifyEmailTemplateConfiguration(changedEmailTemplateConfigurationITO),
				emailTemplateConfigurationTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyFinancialApprovalEmailNotificationResult.isTestSkipped()) {
			return;
		}

		BCiEmailTemplateConfigurationDetailOTO modifiedEmailTemplateConfigurationDetail = emailTemplateConfigurationFacade.getEmailTemplateConfigurationDetail(
				emailTemplateConfigurationId);
		Assert.assertNotNull(modifiedEmailTemplateConfigurationDetail);
		Assert.assertEquals(
				modifiedEmailTemplateConfigurationDetail.getSubject(),
				modifiedEmailTemplateConfigurationDetail.getSubject());
	}

	private void fillEmailTemplateConfigurationITO(BCigdEmailTemplateConfigurationITO aEmailTemplateConfigurationITO) {

		aEmailTemplateConfigurationITO.setEmailTemplateType(emailTemplateConfigurationTestParameter.getEmailTemplateType());
		aEmailTemplateConfigurationITO.setEmailTemplateContext(emailTemplateConfigurationTestParameter.getEmailTemplateType().getContext());
		aEmailTemplateConfigurationITO.setMarketId(emailTemplateConfigurationTestParameter.getMarketId());
		aEmailTemplateConfigurationITO.setLanguageId(emailTemplateConfigurationTestParameter.getLanguageId());
		aEmailTemplateConfigurationITO.setSubject(emailTemplateConfigurationTestParameter.getSubject());
		aEmailTemplateConfigurationITO.setBody(emailTemplateConfigurationTestParameter.getBody());
	}

	/**
	 * Tests {@link BCiEmailTemplateConfigurationFacade#deleteEmailTemplateConfiguration(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteEmailTemplateConfiguration() {
		testDeleteMethod(
				emailTemplateConfigurationTestParameter.getEmailTemplateConfigurationId(),
				emailTemplateConfigurationFacade::deleteEmailTemplateConfiguration,
				emailTemplateConfigurationFacade::getEmailTemplateConfigurationDetail,
				emailTemplateConfigurationTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiEmailTemplateConfigurationFacade#getAvailableMarketList()}.
	 */
	@Test
	public void testGetAvailableMarketList() {
		List<BCiKeyValueOTO<BCcDataId, String>> availableMarketList = emailTemplateConfigurationFacade.getAvailableMarketList();
		Assert.assertNotNull(availableMarketList);
		Assert.assertFalse(availableMarketList.isEmpty());
	}

	/**
	 * Tests {@link BCiEmailTemplateConfigurationFacade#getAvailableLanguageList()}
	 */
	@Test
	public void testGetAvailableLanguageList() {
		List<BCiKeyValueOTO<BCcDataId, String>> availableLanguageList = emailTemplateConfigurationFacade.getAvailableLanguageList();
		Assert.assertNotNull(availableLanguageList);
		Assert.assertFalse(availableLanguageList.isEmpty());
	}

	/**
	 * Tests {@link BCiEmailTemplateConfigurationFacade#getAvailableFilterMarketNameList()}.
	 */
	@Test
	public void testGetAvailableFilterMarketNameList() {
		List<BCiKeyValueOTO<String, String>> availableFilterMarketNameList = emailTemplateConfigurationFacade.getAvailableFilterMarketNameList();
		Assert.assertNotNull(availableFilterMarketNameList);
		Assert.assertFalse(availableFilterMarketNameList.isEmpty());
	}

	/**
	 * Tests {@link BCiEmailTemplateConfigurationFacade#getAvailableFilterLanguageNameList()}.
	 */
	@Test
	public void testGetAvailableFilterLanguageNameList() {
		List<BCiKeyValueOTO<String, String>> availableFilterLanguageNameList = emailTemplateConfigurationFacade.getAvailableFilterLanguageNameList();
		Assert.assertNotNull(availableFilterLanguageNameList);
		Assert.assertFalse(availableFilterLanguageNameList.isEmpty());
	}

}
