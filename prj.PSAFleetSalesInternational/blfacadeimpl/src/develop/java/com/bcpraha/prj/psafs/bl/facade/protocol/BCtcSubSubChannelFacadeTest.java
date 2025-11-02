package com.bcpraha.prj.psafs.bl.facade.protocol;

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
import com.bcpraha.prj.psafs.bl.facade.protocol.channel.BCiSubSubChannelFacadeTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.channel.BCiSubSubChannelTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.channel.BCsSubSubChannelFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.channel.BCcgdChangedSubSubChannelITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.channel.BCcgdNewSubSubChannelITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.channel.BCiChangedSubSubChannelITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.channel.BCiNewSubSubChannelITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.channel.BCiSubSubChannelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.channel.BCigdNewSubSubChannelITO;

/**
 * <p>
 * Title: {@link BCtcSubSubChannelFacadeTest}
 * </p>
 * <p>
 * Description: sub sub channel facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.04.2023 23:08
 */
public class BCtcSubSubChannelFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiSubSubChannelFacade subSubChannelFacade;

	private final BCiSubSubChannelFacadeTestParameter subSubChannelFacadeTestParameter;

	/**
	 * Constructs {@link BCtcSubSubChannelFacadeTest}
	 *
	 * @param aSubSubChannelFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsSubSubChannelFacadeTestParameterProvider.class)
	public BCtcSubSubChannelFacadeTest(BCiSubSubChannelFacadeTestParameter aSubSubChannelFacadeTestParameter) {
		super();
		subSubChannelFacadeTestParameter = aSubSubChannelFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return subSubChannelFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiSubSubChannelFacade#getSubSubChannelBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testGetSubSubChannelBrowseView() {

		BCiSubSubChannelTestParameter testParameter = subSubChannelFacadeTestParameter.getSubSubChannelTestParameter();

		testBrowseViewMethod(
				subSubChannelFacade::getSubSubChannelBrowseView,
				null,
				BCcgTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_ITEM_OTO.SUB_SUB_CHANNEL_NAME,
				testParameter.getExpectedSubSubChannelCount(),
				testParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiSubSubChannelFacade#getSubSubChannelBrowseExportAsyncProcess(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetSubSubChannelBrowseExportAsyncProcess() {

		BCiSubSubChannelTestParameter testParameter = subSubChannelFacadeTestParameter.getSubSubChannelTestParameter();

		testBrowseExportAsyncMethod(
				subSubChannelFacade::getSubSubChannelBrowseExportAsyncProcess,
				testParameter.getSubSubChannelFilterCondition(),
				BCcgTOMetadata.PROTOCOL_CHANNEL_SUB_SUB_CHANNEL_ITEM_OTO.class,
				testParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiSubSubChannelFacade#getSubSubChannelDetail(BCcDataId)}
	 */
	@Test
	public void testGetSubSubChannelDetail() {

		BCiSubSubChannelTestParameter testParameter = subSubChannelFacadeTestParameter.getSubSubChannelTestParameter();

		testViewDetailMethod(
				testParameter.getSubSubChannelId(),
				subSubChannelFacade::getSubSubChannelDetail,
				testParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiSubSubChannelFacade#getSubSubChannelDetailForNew()}
	 */
	@Test
	public void testGetSubSubChannelDetailForNew() {

		BCiSubSubChannelTestParameter testParameter = subSubChannelFacadeTestParameter.getSubSubChannelTestParameter();

		BCiMethodCallResult<BCiSubSubChannelDetailOTO> result = BCsAssert.assertMethodCall(
				() -> subSubChannelFacade.getSubSubChannelDetailForNew(),
				testParameter.getExpectedExceptions().getExpectedCreationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiSubSubChannelDetailOTO subSubChannelDetailOTO = result.getResult();
		Assert.assertNotNull(subSubChannelDetailOTO);
	}

	/**
	 * Tests {@link BCiSubSubChannelFacade#createSubSubChannel(BCiNewSubSubChannelITO)}
	 */
	@Test
	public void testCreateSubSubChannel() {

		BCiSubSubChannelTestParameter testParameter = subSubChannelFacadeTestParameter.getSubSubChannelTestParameter();

		final BCigdNewSubSubChannelITO newSubSubChannelITO = new BCcgdNewSubSubChannelITO();
		newSubSubChannelITO.setMarketId(testParameter.getMarketId());
		newSubSubChannelITO.setSubSubChannelName(testParameter.getSubSubChannelName());
		newSubSubChannelITO.setValidSince(testParameter.getNewValidSince());
		newSubSubChannelITO.setValidUntil(testParameter.getNewValidUntil());

		BCiMethodCallResult<BCcDataId> createSubSubChannelResult = BCsAssert.assertMethodCall(
				() -> subSubChannelFacade.createSubSubChannel(newSubSubChannelITO),
				testParameter.getExpectedExceptions().getExpectedCreationException());

		if (createSubSubChannelResult.isTestSkipped()) {
			return;
		}

		BCcDataId subSubChannelId = createSubSubChannelResult.getResult();
		BCiSubSubChannelDetailOTO subSubChannelDetail = subSubChannelFacade.getSubSubChannelDetail(subSubChannelId);

		Assert.assertNotNull(subSubChannelDetail);
		Assert.assertEquals(subSubChannelDetail.getSubSubChannelName(), newSubSubChannelITO.getSubSubChannelName());
		Assert.assertEquals(
				subSubChannelDetail.getValidSince(),
				BCsCommonUtils.normalizeValidSince(testParameter.getNewValidSince()));
		Assert.assertEquals(
				subSubChannelDetail.getValidUntil(),
				BCsCommonUtils.normalizeValidUntil(testParameter.getNewValidUntil()));
	}

	/**
	 * Tests {@link BCiSubSubChannelFacade#modifySubSubChannel(BCiChangedSubSubChannelITO)}
	 */
	@Test
	public void testModifySubSubChannel() {

		BCiSubSubChannelTestParameter testParameter = subSubChannelFacadeTestParameter.getSubSubChannelTestParameter();

		final BCcDataId subSubChannelId = testParameter.getSubSubChannelId();

		if (subSubChannelId == null) {
			return;
		}

		BCiMethodCallResult<BCiSubSubChannelDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> subSubChannelFacade.getSubSubChannelDetail(subSubChannelId),
				testParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSubSubChannelDetailOTO subSubChannelDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(subSubChannelDetailOTO);

		String newName = testParameter.getSubSubChannelName();

		BCcgdChangedSubSubChannelITO changedSubSubChannelITO = new BCcgdChangedSubSubChannelITO();
		changedSubSubChannelITO.setChangeTimestamp(subSubChannelDetailOTO.getChangeTimestamp());
		changedSubSubChannelITO.setSubSubChannelId(subSubChannelDetailOTO.getSubSubChannelId());
		changedSubSubChannelITO.setSubSubChannelName(newName);
		changedSubSubChannelITO.setValidSince(testParameter.getModifiedValidSince());
		changedSubSubChannelITO.setValidUntil(testParameter.getModifiedValidUntil());

		BCiMethodCallResult<Void> modifySubSubChannelResult = BCsAssert.assertMethodCall(
				() -> subSubChannelFacade.modifySubSubChannel(changedSubSubChannelITO),
				testParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifySubSubChannelResult.isTestSkipped()) {
			return;
		}

		BCiSubSubChannelDetailOTO subSubChannelDetail = subSubChannelFacade.getSubSubChannelDetail(subSubChannelId);
		Assert.assertNotNull(subSubChannelDetail);
		Assert.assertEquals(subSubChannelDetail.getSubSubChannelName(), newName);
		Assert.assertEquals(
				subSubChannelDetail.getValidSince(),
				BCsCommonUtils.normalizeValidSince(testParameter.getModifiedValidSince()));
		Assert.assertEquals(
				subSubChannelDetail.getValidUntil(),
				BCsCommonUtils.normalizeValidUntil(testParameter.getModifiedValidUntil()));
	}

	/**
	 * Tests {@link BCiSubSubChannelFacade#deleteSubSubChannel(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteSubSubChannel() {

		BCiSubSubChannelTestParameter testParameter = subSubChannelFacadeTestParameter.getSubSubChannelTestParameter();

		testDeleteMethod(
				testParameter.getSubSubChannelId(),
				subSubChannelFacade::deleteSubSubChannel,
				subSubChannelFacade::getSubSubChannelDetail,
				testParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiSubSubChannelFacade#terminateSubSubChannel(BCcDataId, Long)}
	 */
	@Test
	public void testTerminateSubSubChannel() {

		BCiSubSubChannelTestParameter testParameter = subSubChannelFacadeTestParameter.getSubSubChannelTestParameter();

		final BCcDataId subSubChannelId = testParameter.getSubSubChannelId();

		if (subSubChannelId == null) {
			return;
		}

		BCiMethodCallResult<BCiSubSubChannelDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> subSubChannelFacade.getSubSubChannelDetail(subSubChannelId),
				testParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiSubSubChannelDetailOTO subSubChannelDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(subSubChannelDetailOTO);

		BCsAssert.assertMethodCall(
				() -> subSubChannelFacade.terminateSubSubChannel(subSubChannelId, subSubChannelDetailOTO.getChangeTimestamp()),
				testParameter.getExpectedExceptions().getExpectedSubSubChannelTerminatingException());
	}

	/**
	 * Tests {@link BCiSubSubChannelFacade#getAvailableMarketList()}
	 */
	@Test
	public void testGetAvailableMarketList() {

		List<BCiKeyValueOTO<BCcDataId, String>> availableMarketList = subSubChannelFacade.getAvailableMarketList();
		Assert.assertNotNull(availableMarketList);
	}

	/**
	 * Tests {@link BCiSubSubChannelFacade#getAvailableFilterMarketNameList()}
	 */
	@Test
	public void testGetAvailableFilterMarketNameList() {

		List<BCiKeyValueOTO<String, String>> availableMarketNameList = subSubChannelFacade.getAvailableFilterMarketNameList();
		Assert.assertNotNull(availableMarketNameList);
	}

}
