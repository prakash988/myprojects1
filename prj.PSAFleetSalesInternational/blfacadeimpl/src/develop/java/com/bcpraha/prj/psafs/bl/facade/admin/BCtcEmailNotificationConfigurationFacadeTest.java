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
import com.bcpraha.prj.psafs.bl.facade.admin.email.BCiEmailNotificationConfigurationTestParameter;
import com.bcpraha.prj.psafs.bl.facade.admin.email.BCsEmailNotificationConfigurationFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.to.admin.benefit.BCiNewBenefitITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCcgdChangedEmailNotificationConfigurationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCcgdNewEmailNotificationConfigurationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiChangedEmailNotificationConfigurationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiEmailNotificationConfigurationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCiEmailNotificationUserOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCigdChangedEmailNotificationConfigurationITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.email.BCigdNewEmailNotificationConfigurationITO;

/**
 * <p>
 * Title: {@link BCtcEmailNotificationConfigurationFacadeTest}
 * </p>
 * <p>
 * Description: Email Notification Configuration Facade Test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 6/12/2023 12:36 PM
 */
public class BCtcEmailNotificationConfigurationFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiEmailNotificationConfigurationFacade emailNotificationConfigurationFacade;

	private final BCiEmailNotificationConfigurationTestParameter emailNotificationConfigurationTestParameter;

	/**
	 * Constructs {@link BCtcEmailTemplateConfigurationFacadeTest}.
	 *
	 * @param aEmailNotificationConfigurationTestParameter email notification configuration test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsEmailNotificationConfigurationFacadeTestParameterProvider.class)
	public BCtcEmailNotificationConfigurationFacadeTest(BCiEmailNotificationConfigurationTestParameter aEmailNotificationConfigurationTestParameter) {
		emailNotificationConfigurationTestParameter = aEmailNotificationConfigurationTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return emailNotificationConfigurationTestParameter;
	}

	/**
	 * Tests {@link BCiEmailNotificationConfigurationFacade#getEmailNotificationConfigurationBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testGetEmailNotificationConfigurationBrowseView() {
		testBrowseViewMethod(
				emailNotificationConfigurationFacade::getEmailNotificationConfigurationBrowseView,
				null,
				BCcgTOMetadata.ADMIN_EMAIL_EMAIL_NOTIFICATION_CONFIGURATION_ITEM_OTO.MARKET_NAME,
				emailNotificationConfigurationTestParameter.getExpectedEmailNotificationConfigurationCount(),
				emailNotificationConfigurationTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiEmailNotificationConfigurationFacade#getEmailNotificationConfigurationBrowseExportAsyncProcess(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetEmailNotificationConfigurationBrowseExportAsyncProcess() {
		testBrowseExportAsyncMethod(
				emailNotificationConfigurationFacade::getEmailNotificationConfigurationBrowseExportAsyncProcess,
				null,
				BCcgTOMetadata.ADMIN_EMAIL_EMAIL_NOTIFICATION_CONFIGURATION_ITEM_OTO.class,
				emailNotificationConfigurationTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiEmailNotificationConfigurationFacade#getEmailNotificationConfigurationDetail(BCcDataId)}.
	 */
	@Test
	public void testGetEmailNotificationConfigurationDetail() {
		testViewDetailMethod(
				emailNotificationConfigurationTestParameter.getEmailNotificationConfigurationId(),
				emailNotificationConfigurationFacade::getEmailNotificationConfigurationDetail,
				emailNotificationConfigurationTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiEmailNotificationConfigurationFacade#getEmailNotificationConfigurationDetailForNew()}.
	 */
	@Test
	public void testGetEmailNotificationConfigurationDetailForNew() {
		BCiMethodCallResult<BCiEmailNotificationConfigurationDetailOTO> result = BCsAssert.assertMethodCall(
				() -> emailNotificationConfigurationFacade.getEmailNotificationConfigurationDetailForNew(),
				emailNotificationConfigurationTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiEmailNotificationConfigurationDetailOTO detailOTO = result.getResult();
		Assert.assertNotNull(detailOTO);
	}

	/**
	 * Tests {@link BCiBenefitFacade#createBenefit(BCiNewBenefitITO)}.
	 */
	@Test
	public void testCreateEmailNotificationConfiguration() {

		String comment = "comment";
		final BCigdNewEmailNotificationConfigurationITO newITO = new BCcgdNewEmailNotificationConfigurationITO();
		newITO.setMarketId(emailNotificationConfigurationTestParameter.getMarketId());
		newITO.setUserId(emailNotificationConfigurationTestParameter.getUserId());
		newITO.setEmail(emailNotificationConfigurationTestParameter.getEmail());
		newITO.setComment(comment);
		newITO.setEmailNotificationEventTypeList(emailNotificationConfigurationTestParameter.getEventTypeList());

		BCiMethodCallResult<BCcDataId> result = BCsAssert.assertMethodCall(
				() -> emailNotificationConfigurationFacade.createEmailNotificationConfiguration(newITO),
				emailNotificationConfigurationTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCcDataId emailNotificationConfigurationId = result.getResult();
		BCiEmailNotificationConfigurationDetailOTO modifiedDetail = emailNotificationConfigurationFacade.getEmailNotificationConfigurationDetail(
				emailNotificationConfigurationId);
		Assert.assertNotNull(modifiedDetail);
		Assert.assertEquals(modifiedDetail.getComment(), comment);
	}

	/**
	 * Tests {@link BCiEmailNotificationConfigurationFacade#modifyEmailNotificationConfiguration(BCiChangedEmailNotificationConfigurationITO)}.
	 */
	@Test
	public void testModifyEmailNotificationConfiguration() {
		BCcDataId emailNotificationConfigurationId = emailNotificationConfigurationTestParameter.getEmailNotificationConfigurationId();

		if (emailNotificationConfigurationId == null) {
			return;
		}

		BCiMethodCallResult<BCiEmailNotificationConfigurationDetailOTO> emailNotificationConfigurationDetailResult = BCsAssert.assertMethodCall(
				() -> emailNotificationConfigurationFacade.getEmailNotificationConfigurationDetail(emailNotificationConfigurationId),
				emailNotificationConfigurationTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (emailNotificationConfigurationDetailResult.isTestSkipped()) {
			return;
		}

		BCiEmailNotificationConfigurationDetailOTO detailOTO = emailNotificationConfigurationDetailResult.getResult();

		String comment = "comment";

		BCigdChangedEmailNotificationConfigurationITO changedEmailNotificationConfigurationITO = new BCcgdChangedEmailNotificationConfigurationITO();
		changedEmailNotificationConfigurationITO.setEmailNotificationConfigurationId(detailOTO.getEmailNotificationConfigurationId());
		changedEmailNotificationConfigurationITO.setEmail(emailNotificationConfigurationTestParameter.getEmail());
		changedEmailNotificationConfigurationITO.setUserId(emailNotificationConfigurationTestParameter.getUserId());
		changedEmailNotificationConfigurationITO.setComment(comment);
		changedEmailNotificationConfigurationITO.setChangeTimestamp(detailOTO.getChangeTimestamp());
		changedEmailNotificationConfigurationITO.setEmailNotificationEventTypeList(emailNotificationConfigurationTestParameter.getEventTypeList());

		BCiMethodCallResult<Void> modifyResult = BCsAssert.assertMethodCall(
				() -> emailNotificationConfigurationFacade.modifyEmailNotificationConfiguration(changedEmailNotificationConfigurationITO),
				emailNotificationConfigurationTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyResult.isTestSkipped()) {
			return;
		}

		BCiEmailNotificationConfigurationDetailOTO modifiedDetail = emailNotificationConfigurationFacade.getEmailNotificationConfigurationDetail(
				emailNotificationConfigurationId);
		Assert.assertNotNull(modifiedDetail);
		Assert.assertEquals(modifiedDetail.getComment(), comment);
	}

	/**
	 * Tests {@link BCiEmailNotificationConfigurationFacade#deleteEmailNotificationConfiguration(BCcDataId, Long)}.
	 */
	@Test
	public void testDeleteEmailNotificationConfiguration() {
		testDeleteMethod(
				emailNotificationConfigurationTestParameter.getEmailNotificationConfigurationId(),
				emailNotificationConfigurationFacade::deleteEmailNotificationConfiguration,
				emailNotificationConfigurationFacade::getEmailNotificationConfigurationDetail,
				emailNotificationConfigurationTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiEmailNotificationConfigurationFacade#getAvailableMarketList()}.
	 */
	@Test
	public void testGetAvailableMarketList() {
		List<BCiKeyValueOTO<BCcDataId, String>> availableMarketList = emailNotificationConfigurationFacade.getAvailableMarketList();
		Assert.assertNotNull(availableMarketList);
		Assert.assertFalse(availableMarketList.isEmpty());
	}

	/**
	 * Tests {@link BCiEmailNotificationConfigurationFacade#getAvailableUserList(BCcDataId, String)}.
	 */
	@Test
	public void testGetAvailableUserList() {
		List<BCiEmailNotificationUserOTO> availableUserList = emailNotificationConfigurationFacade.getAvailableUserList(
				emailNotificationConfigurationTestParameter.getMarketId(), null);
		Assert.assertNotNull(availableUserList);
		Assert.assertFalse(availableUserList.isEmpty());
	}

	/**
	 * Tests {@link BCiEmailNotificationConfigurationFacade#getAvailableFilterMarketNameList()}.
	 */
	@Test
	public void testGetAvailableFilterMarketNameList() {
		List<BCiKeyValueOTO<String, String>> availableFilterMarketNameList = emailNotificationConfigurationFacade.getAvailableFilterMarketNameList();
		Assert.assertNotNull(availableFilterMarketNameList);
		Assert.assertFalse(availableFilterMarketNameList.isEmpty());
	}

}
