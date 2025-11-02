package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.Collections;
import java.util.Date;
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
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.protocol.promocode.BCiPromoCodeFacadeTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.promocode.BCiPromoCodeGroupTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.promocode.BCiPromoCodeTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.promocode.BCsPromoCodeFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCcgdChangedPromoCodeGroupITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCcgdChangedPromoCodeITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCcgdNewPromoCodeGroupITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCcgdNewPromoCodeITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiChangedPromoCodeGroupITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiChangedPromoCodeITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiNewPromoCodeGroupITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiNewPromoCodeITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeGroupDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCiPromoCodeSubSubChannelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCigdNewPromoCodeGroupITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.promocode.BCigdNewPromoCodeITO;

/**
 * <p>
 * Title: {@link BCtcPromoCodeFacadeTest}
 * </p>
 * <p>
 * Description: promo code facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/26/2020 9:45 AM
 */
public class BCtcPromoCodeFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiPromoCodeFacade promoCodeFacade;

	private final BCiPromoCodeFacadeTestParameter promoCodeFacadeTestParameter;

	/**
	 * Constructs {@link BCtcPromoCodeFacadeTest}
	 *
	 * @param aPromoCodeFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsPromoCodeFacadeTestParameterProvider.class)
	public BCtcPromoCodeFacadeTest(BCiPromoCodeFacadeTestParameter aPromoCodeFacadeTestParameter) {
		super();
		promoCodeFacadeTestParameter = aPromoCodeFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return promoCodeFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiPromoCodeFacade#getPromoCodeGroupBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testGetPromoCodeGroupBrowseView() {

		BCiPromoCodeGroupTestParameter promoCodeGroupTestParameter = promoCodeFacadeTestParameter.getPromoCodeGroupTestParameter();

		testBrowseViewMethod(
				promoCodeFacade::getPromoCodeGroupBrowseView,
				null,
				BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_GROUP_ITEM_OTO.PROMO_CODE_GROUP_NAME,
				promoCodeGroupTestParameter.getExpectedPromoCodeGroupCount(),
				promoCodeGroupTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPromoCodeFacade#getPromoCodeGroupBrowseExportAsyncProcess(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetPromoCodeGroupBrowseExportAsyncProcess() {

		BCiPromoCodeGroupTestParameter promoCodeGroupTestParameter = promoCodeFacadeTestParameter.getPromoCodeGroupTestParameter();

		testBrowseExportAsyncMethod(
				promoCodeFacade::getPromoCodeGroupBrowseExportAsyncProcess,
				promoCodeGroupTestParameter.getPromoCodeGroupFilterCondition(),
				BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_GROUP_ITEM_OTO.class,
				promoCodeGroupTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPromoCodeFacade#getPromoCodeGroupDetail(BCcDataId)}
	 */
	@Test
	public void testGetPromoCodeGroupDetail() {

		BCiPromoCodeGroupTestParameter promoCodeGroupTestParameter = promoCodeFacadeTestParameter.getPromoCodeGroupTestParameter();

		testViewDetailMethod(
				promoCodeGroupTestParameter.getPromoCodeGroupId(),
				promoCodeFacade::getPromoCodeGroupDetail,
				promoCodeGroupTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPromoCodeFacade#createPromoCodeGroup(BCiNewPromoCodeGroupITO)}
	 */
	@Test
	public void testCreatePromoCodeGroup() {

		BCiPromoCodeGroupTestParameter promoCodeGroupTestParameter = promoCodeFacadeTestParameter.getPromoCodeGroupTestParameter();

		final BCigdNewPromoCodeGroupITO newPromoCodeGroupITO = new BCcgdNewPromoCodeGroupITO();
		newPromoCodeGroupITO.setPromoCodeGroupName("promo code group name");
		newPromoCodeGroupITO.setActive(true);

		BCiMethodCallResult<BCcDataId> createPromoCodeGroupResult = BCsAssert.assertMethodCall(
				() -> promoCodeFacade.createPromoCodeGroup(newPromoCodeGroupITO),
				promoCodeGroupTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (createPromoCodeGroupResult.isTestSkipped()) {
			return;
		}

		BCcDataId promoCodeGroupId = createPromoCodeGroupResult.getResult();
		BCiPromoCodeGroupDetailOTO promoCodeGroupDetailOTO = promoCodeFacade.getPromoCodeGroupDetail(promoCodeGroupId);

		Assert.assertNotNull(promoCodeGroupDetailOTO);
		Assert.assertEquals(promoCodeGroupDetailOTO.getPromoCodeGroupName(), newPromoCodeGroupITO.getPromoCodeGroupName());

	}

	/**
	 * Tests {@link BCiPromoCodeFacade#modifyPromoCodeGroup(BCiChangedPromoCodeGroupITO)}
	 */
	@Test
	public void testModifyPromoCodeGroup() {
		BCiPromoCodeGroupTestParameter promoCodeGroupTestParameter = promoCodeFacadeTestParameter.getPromoCodeGroupTestParameter();

		final BCcDataId promoCodeGroupId = promoCodeGroupTestParameter.getPromoCodeGroupId();

		if (promoCodeGroupId == null) {
			return;
		}

		BCiMethodCallResult<BCiPromoCodeGroupDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> promoCodeFacade.getPromoCodeGroupDetail(promoCodeGroupId),
				promoCodeGroupTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiPromoCodeGroupDetailOTO promoCodeGroupDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(promoCodeGroupDetailOTO);

		final String newName = "new name";
		final boolean newIsActive = false;

		BCcgdChangedPromoCodeGroupITO changedPromoCodeGroupITO = new BCcgdChangedPromoCodeGroupITO();
		changedPromoCodeGroupITO.setChangeTimestamp(promoCodeGroupDetailOTO.getChangeTimestamp());
		changedPromoCodeGroupITO.setPromoCodeGroupId(promoCodeGroupDetailOTO.getPromoCodeGroupId());
		changedPromoCodeGroupITO.setActive(newIsActive);
		changedPromoCodeGroupITO.setPromoCodeGroupName(newName);

		BCiMethodCallResult<Void> modifyPromoCodeGroupResult = BCsAssert.assertMethodCall(
				() -> promoCodeFacade.modifyPromoCodeGroup(changedPromoCodeGroupITO),
				promoCodeGroupTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyPromoCodeGroupResult.isTestSkipped()) {
			return;
		}

		promoCodeGroupDetailOTO = promoCodeFacade.getPromoCodeGroupDetail(promoCodeGroupId);
		Assert.assertNotNull(promoCodeGroupDetailOTO);
		Assert.assertEquals(promoCodeGroupDetailOTO.getPromoCodeGroupName(), newName);
		Assert.assertEquals(promoCodeGroupDetailOTO.isActive(), newIsActive);
	}

	/**
	 * Tests {@link BCiPromoCodeFacade#deletePromoCodeGroup(BCcDataId, Long)}
	 */
	@Test
	public void testDeletePromoCodeGroup() {

		BCiPromoCodeGroupTestParameter promoCodeGroupTestParameter = promoCodeFacadeTestParameter.getPromoCodeGroupTestParameter();

		testDeleteMethod(
				promoCodeGroupTestParameter.getPromoCodeGroupId(),
				promoCodeFacade::deletePromoCodeGroup,
				promoCodeFacade::getPromoCodeGroupDetail,
				promoCodeGroupTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPromoCodeFacade#getPromoCodeBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testGetPromoCodeBrowseView() {

		BCiPromoCodeTestParameter promoCodeTestParameter = promoCodeFacadeTestParameter.getPromoCodeTestParameter();

		testBrowseViewMethod(
				promoCodeFacade::getPromoCodeBrowseView,
				null,
				BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.PROMO_CODE_NAME,
				promoCodeTestParameter.getExpectedPromoCodeCount(),
				promoCodeTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPromoCodeFacade#getPromoCodeBrowseExportAsyncProcess(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetPromoCodeBrowseExportAsyncProcess() {

		BCiPromoCodeTestParameter promoCodeTestParameter = promoCodeFacadeTestParameter.getPromoCodeTestParameter();

		testBrowseExportAsyncMethod(
				promoCodeFacade::getPromoCodeBrowseExportAsyncProcess,
				promoCodeTestParameter.getPromoCodeFilterCondition(),
				BCcgTOMetadata.PROTOCOL_PROMOCODE_PROMO_CODE_ITEM_OTO.class,
				promoCodeTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPromoCodeFacade#getPromoCodeDetail(BCcDataId)}
	 */
	@Test
	public void testGetPromoCodeDetail() {

		BCiPromoCodeTestParameter promoCodeTestParameter = promoCodeFacadeTestParameter.getPromoCodeTestParameter();

		testViewDetailMethod(
				promoCodeTestParameter.getPromoCodeId(),
				promoCodeFacade::getPromoCodeDetail,
				promoCodeTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPromoCodeFacade#getPromoCodeHistoryList(BCcDataId)}
	 */
	@Test
	public void testGetPromoCodeHistoryList() {

		BCiPromoCodeTestParameter promoCodeTestParameter = promoCodeFacadeTestParameter.getPromoCodeTestParameter();

		BCsAssert.assertMethodCall(
				() -> promoCodeFacade.getPromoCodeHistoryList(promoCodeTestParameter.getPromoCodeId()),
				promoCodeTestParameter.getExpectedExceptions().getExpectedViewDetailException());
	}

	/**
	 * Tests {@link BCiPromoCodeFacade#getPromoCodeDetailForNew()}
	 */
	@Test
	public void testGetPromoCodeDetailForNew() {

		BCiPromoCodeTestParameter promoCodeTestParameter = promoCodeFacadeTestParameter.getPromoCodeTestParameter();

		BCiMethodCallResult<BCiPromoCodeDetailOTO> result = BCsAssert.assertMethodCall(
				() -> promoCodeFacade.getPromoCodeDetailForNew(),
				promoCodeTestParameter.getExpectedExceptions().getExpectedPromoCodeDetailForNewException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiPromoCodeDetailOTO promoCodeDetailOTO = result.getResult();
		Assert.assertNotNull(promoCodeDetailOTO);
	}

	/**
	 * Tests {@link BCiPromoCodeFacade#createPromoCode(BCiNewPromoCodeITO)}
	 */
	@Test
	public void testCreatePromoCode() {

		BCiPromoCodeTestParameter promoCodeTestParameter = promoCodeFacadeTestParameter.getPromoCodeTestParameter();

		final BCigdNewPromoCodeITO newPromoCodeITO = new BCcgdNewPromoCodeITO();
		newPromoCodeITO.setMarketId(promoCodeTestParameter.getMarketId());
		newPromoCodeITO.setMandantId(promoCodeTestParameter.getMandantId());
		newPromoCodeITO.setPromoCodeGroupId(promoCodeTestParameter.getPromoCodeGroupId());
		newPromoCodeITO.setPromoCode(promoCodeTestParameter.getPromoCode());
		newPromoCodeITO.setPromoCodeName(promoCodeTestParameter.getPromoCodeName());
		newPromoCodeITO.setValidSince(promoCodeTestParameter.getNewValidSince());
		newPromoCodeITO.setValidUntil(promoCodeTestParameter.getNewValidUntil());
		newPromoCodeITO.setSubSubChannelIdList(Collections.emptyList());

		BCiMethodCallResult<BCcDataId> createPromoCodeResult = BCsAssert.assertMethodCall(
				() -> promoCodeFacade.createPromoCode(newPromoCodeITO),
				promoCodeTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (createPromoCodeResult.isTestSkipped()) {
			return;
		}

		BCcDataId promoCodeId = createPromoCodeResult.getResult();
		BCiPromoCodeDetailOTO promoCodeDetailOTO = promoCodeFacade.getPromoCodeDetail(promoCodeId);

		Assert.assertNotNull(promoCodeDetailOTO);
		Assert.assertEquals(promoCodeDetailOTO.getPromoCodeName(), newPromoCodeITO.getPromoCodeName());
		Assert.assertEquals(promoCodeDetailOTO.getPromoCode(), newPromoCodeITO.getPromoCode());
		Assert.assertEquals(
				promoCodeDetailOTO.getValidSince(),
				BCsCommonUtils.normalizeValidSince(promoCodeTestParameter.getNewValidSince()));
		Assert.assertEquals(
				promoCodeDetailOTO.getValidUntil(),
				BCsCommonUtils.normalizeValidUntil(promoCodeTestParameter.getNewValidUntil()));
	}

	/**
	 * Tests {@link BCiPromoCodeFacade#modifyPromoCode(BCiChangedPromoCodeITO)}
	 */
	@Test
	public void testModifyPromoCode() {
		BCiPromoCodeTestParameter promoCodeTestParameter = promoCodeFacadeTestParameter.getPromoCodeTestParameter();

		final BCcDataId promoCodeId = promoCodeTestParameter.getPromoCodeId();

		if (promoCodeId == null) {
			return;
		}

		BCiMethodCallResult<BCiPromoCodeDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> promoCodeFacade.getPromoCodeDetail(promoCodeId),
				promoCodeTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiPromoCodeDetailOTO promoCodeDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(promoCodeDetailOTO);

		String newName = promoCodeTestParameter.getPromoCodeName();

		BCcgdChangedPromoCodeITO changedPromoCodeITO = new BCcgdChangedPromoCodeITO();
		changedPromoCodeITO.setChangeTimestamp(promoCodeDetailOTO.getChangeTimestamp());
		changedPromoCodeITO.setPromoCodeId(promoCodeDetailOTO.getPromoCodeId());
		changedPromoCodeITO.setPromoCodeGroupId(
				promoCodeDetailOTO.getPromoCodeGroup() == null ? null : promoCodeDetailOTO.getPromoCodeGroup().getId());
		changedPromoCodeITO.setPromoCode(promoCodeDetailOTO.getPromoCode());
		changedPromoCodeITO.setPromoCodeName(newName);
		changedPromoCodeITO.setValidSince(promoCodeTestParameter.getModifiedValidSince());
		changedPromoCodeITO.setValidUntil(promoCodeTestParameter.getModifiedValidUntil());
		changedPromoCodeITO.setSubSubChannelIdList(Collections.emptyList());

		BCiMethodCallResult<Void> modifyPromoCodeResult = BCsAssert.assertMethodCall(
				() -> promoCodeFacade.modifyPromoCode(changedPromoCodeITO),
				promoCodeTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyPromoCodeResult.isTestSkipped()) {
			return;
		}

		BCiPromoCodeDetailOTO promoCodeDetail = promoCodeFacade.getPromoCodeDetail(promoCodeId);
		Assert.assertNotNull(promoCodeDetail);
		Assert.assertEquals(promoCodeDetail.getPromoCodeName(), newName);
		Assert.assertEquals(
				promoCodeDetail.getValidSince(),
				BCsCommonUtils.normalizeValidSince(promoCodeTestParameter.getModifiedValidSince()));
		Assert.assertEquals(
				promoCodeDetail.getValidUntil(),
				BCsCommonUtils.normalizeValidUntil(promoCodeTestParameter.getModifiedValidUntil()));
	}

	/**
	 * Tests {@link BCiPromoCodeFacade#deletePromoCode(BCcDataId, Long)}
	 */
	@Test
	public void testDeletePromoCode() {

		BCiPromoCodeTestParameter promoCodeTestParameter = promoCodeFacadeTestParameter.getPromoCodeTestParameter();

		testDeleteMethod(
				promoCodeTestParameter.getPromoCodeId(),
				promoCodeFacade::deletePromoCode,
				promoCodeFacade::getPromoCodeDetail,
				promoCodeTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiPromoCodeFacade#getAvailablePromoCodeGroupList(BCcDataId, String)}
	 */
	@Test
	public void testGetAvailablePromoCodeList() {

		BCiPromoCodeTestParameter promoCodeTestParameter = promoCodeFacadeTestParameter.getPromoCodeTestParameter();

		List<BCiKeyValueOTO<BCcDataId, String>> availablePromoCodeGroupList = promoCodeFacade.getAvailablePromoCodeGroupList(
				promoCodeTestParameter.getPromoCodeId(),
				promoCodeTestParameter.getSearchPattern());

		Assert.assertNotNull(availablePromoCodeGroupList);
	}

	/**
	 * Tests {@link BCiPromoCodeFacade#getAvailableSubSubChannelList(BCcDataId, BCcDataId, Date, Date)}
	 */
	@Test
	public void testGetAvailableSubSubChannelList() {

		BCiPromoCodeTestParameter promoCodeTestParameter = promoCodeFacadeTestParameter.getPromoCodeTestParameter();

		List<BCiPromoCodeSubSubChannelOTO> availableSubSubChannelList = promoCodeFacade.getAvailableSubSubChannelList(
				promoCodeTestParameter.getMarketId(),
				promoCodeTestParameter.getPromoCodeId(),
				promoCodeTestParameter.getNewValidSince(),
				promoCodeTestParameter.getNewValidUntil());

		Assert.assertNotNull(availableSubSubChannelList);
	}

}
