package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.math.BigDecimal;
import java.util.Collections;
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
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.protocol.solicitation.BCiProtocolSolicitationFacadeTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.solicitation.BCiProtocolSolicitationTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.solicitation.BCsProtocolSolicitationFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCcgdProtocolSolicitationCommentDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCcgdProtocolSolicitationITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarModelDataModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarPoolDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarPoolDescriptionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarPoolModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCarPoolSegmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationCommentDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiProtocolSolicitationModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCiScoringGroupKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.BCigdProtocolSolicitationCommentDataITO;

/**
 * <p>
 * Title: {@link BCtcProtocolSolicitationFacadeTest}
 * </p>
 * <p>
 * Description: Protocol solicitation facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.03.2023 14:29
 */
public class BCtcProtocolSolicitationFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiProtocolSolicitationFacade protocolSolicitationFacade;

	private final BCiProtocolSolicitationFacadeTestParameter protocolSolicitationFacadeTestParameter;

	/**
	 * Constructs {@link BCtcProtocolSolicitationFacadeTest}
	 *
	 * @param aProtocolSolicitationFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsProtocolSolicitationFacadeTestParameterProvider.class)
	public BCtcProtocolSolicitationFacadeTest(BCiProtocolSolicitationFacadeTestParameter aProtocolSolicitationFacadeTestParameter) {
		super();
		protocolSolicitationFacadeTestParameter = aProtocolSolicitationFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiProtocolSolicitationFacade#getProtocolSolicitationDataForNew(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetProtocolSolicitationDataForNew() {
		BCiProtocolSolicitationTestParameter protocolSolicitationTestParameter = protocolSolicitationFacadeTestParameter.getProtocolSolicitationTestParameter();

		BCsAssert.assertMethodCall(
				() -> protocolSolicitationFacade.getProtocolSolicitationDataForNew(
						protocolSolicitationTestParameter.getCustomerId(),
						protocolSolicitationTestParameter.getDealerId()),
				protocolSolicitationTestParameter.getExpectedExceptions().getExpectedProtocolSolicitationDataForNewViewingException());
	}

	/**
	 * Tests {@link BCiProtocolSolicitationFacade#applyProtocolSolicitationSelectionData(BCiProtocolSolicitationITO)}
	 */
	@Test
	public void testApplyProtocolSolicitationData() {
		resolveConfiguredProtocolSolicitation(true);
	}

	/**
	 * Tests {@link BCiProtocolSolicitationFacade#getProtocolSolicitationCarPoolData(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetProtocolSolicitationCarPoolData() {

		BCiProtocolSolicitationTestParameter protocolSolicitationTestParameter = protocolSolicitationFacadeTestParameter.getProtocolSolicitationTestParameter();

		BCcProtocolSolicitationData protocolSolicitationData = resolveConfiguredProtocolSolicitation(true);
		if (protocolSolicitationData == null) {
			return;
		}

		BCsAssert.assertMethodCall(
				() -> protocolSolicitationFacade.getProtocolSolicitationCarPoolData(
						protocolSolicitationData.protocolSolicitationDataId,
						protocolSolicitationData.getTransactionId()),
				protocolSolicitationTestParameter.getExpectedExceptions().getExpectedProtocolSolicitationCarPoolViewingException());

	}

	/**
	 * Tests {@link BCiProtocolSolicitationFacade#getProtocolSolicitationCarPoolData(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetProtocolSolicitationCarPoolData2() {
		BCcProtocolSolicitationData protocolSolicitationData = resolveConfiguredProtocolSolicitation(false);
		if (protocolSolicitationData == null) {
			return;
		}
		BCiProtocolSolicitationTestParameter protocolSolicitationTestParameter = protocolSolicitationFacadeTestParameter.getProtocolSolicitationTestParameter();

		BCiMethodCallResult<BCiProtocolSolicitationCarPoolDataOTO> carPoolDataMethodCallResult = BCsAssert.assertMethodCall(
				() -> protocolSolicitationFacade.getProtocolSolicitationCarPoolData(
						protocolSolicitationData.protocolSolicitationDataId,
						protocolSolicitationData.getTransactionId()),
				protocolSolicitationTestParameter.getExpectedExceptions().getExpectedProtocolSolicitationCarPoolViewingException());
		if (carPoolDataMethodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolSolicitationCarPoolDataOTO protocolSolicitationCarPoolDataOTO = carPoolDataMethodCallResult.getResult();

		Assert.assertFalse(protocolSolicitationCarPoolDataOTO.getCarPoolSegmentList().isEmpty());
		Assert.assertFalse(protocolSolicitationCarPoolDataOTO.getCarPoolDescriptionList().isEmpty());

		BCiProtocolSolicitationCarPoolDescriptionOTO protocolSolicitationCarPoolDescriptionOTO = protocolSolicitationCarPoolDataOTO.getCarPoolDescriptionList().get(
				0);

		BCsAssert.assertMethodCall(() -> {
			for (BCiProtocolSolicitationCarPoolSegmentItemOTO protocolSolicitationCarPoolSegmentItemOTO : protocolSolicitationCarPoolDataOTO.getCarPoolSegmentList()) {
				protocolSolicitationFacade.modifyProtocolSolicitationCarPoolCarCount(
						protocolSolicitationData.protocolSolicitationDataId,
						protocolSolicitationData.getTransactionId(),
						protocolSolicitationCarPoolSegmentItemOTO.getCarSegmentId(),
						protocolSolicitationCarPoolDescriptionOTO.getBrandIdent(),
						20);
			}
		}, protocolSolicitationTestParameter.getExpectedExceptions().getExpectedProtocolSolicitationCarPoolModificationException());

	}

	/**
	 * Tests {@link BCiProtocolSolicitationFacade#getProtocolSolicitationCarModelBrowseView(BCcDataId, BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetProtocolSolicitationCarModelBrowseView() {

		BCcProtocolSolicitationData protocolSolicitationData = resolveConfiguredProtocolSolicitation(true);
		if (protocolSolicitationData == null) {
			return;
		}

		BCiProtocolSolicitationTestParameter protocolSolicitationTestParameter = protocolSolicitationFacadeTestParameter.getProtocolSolicitationTestParameter();

		testBrowseViewMethod(
				(e) -> protocolSolicitationFacade.getProtocolSolicitationCarModelBrowseView(
						protocolSolicitationData.protocolSolicitationDataId,
						protocolSolicitationData.getTransactionId(),
						e),
				null,
				BCsFilterUtils.createAnd(),
				BCcgTOMetadata.PROTOCOL_SOLICITATION_PROTOCOL_SOLICITATION_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_NAME,
				protocolSolicitationTestParameter.getProtocolSolicitationCarModelCount(),
				protocolSolicitationTestParameter.getExpectedExceptions().getExpectedProtocolSolicitationCarModelBrowseViewingException());

	}

	/**
	 * Tests {@link BCiProtocolSolicitationFacade#getProtocolSolicitationCarModelBrowseExportAsyncProcess(BCcDataId, BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetProtocolSolicitationCarModelBrowseExportAsyncProcess() {

		BCcProtocolSolicitationData protocolSolicitationData = resolveConfiguredProtocolSolicitation(true);
		if (protocolSolicitationData == null) {
			return;
		}

		BCiProtocolSolicitationTestParameter protocolSolicitationTestParameter = protocolSolicitationFacadeTestParameter.getProtocolSolicitationTestParameter();

		testBrowseExportAsyncMethod(
				(e) -> protocolSolicitationFacade.getProtocolSolicitationCarModelBrowseExportAsyncProcess(
						protocolSolicitationData.protocolSolicitationDataId,
						protocolSolicitationData.getTransactionId(),
						e),
				null,
				List.of(BCcgTOMetadata.PROTOCOL_SOLICITATION_PROTOCOL_SOLICITATION_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_NAME),
				protocolSolicitationTestParameter.getExpectedExceptions().getExpectedProtocolSolicitationCarModelBrowseViewingException());

	}

	/**
	 * Tests {@link BCiProtocolSolicitationFacade#modifyRequestedCarModelCarCount(BCcDataId, BCcDataId, BCcDataId, Integer, BCiDataFilterITO)}
	 */
	@Test
	public void testModifyRequestedCarModelCarCount() {

		BCcProtocolSolicitationData protocolSolicitationData = resolveConfiguredProtocolSolicitation(true);
		if (protocolSolicitationData == null) {
			return;
		}

		BCiProtocolSolicitationTestParameter protocolSolicitationTestParameter = protocolSolicitationFacadeTestParameter.getProtocolSolicitationTestParameter();
		Integer carCount = 20;
		BCiMethodCallResult<BCiProtocolSolicitationCarModelModificationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolSolicitationFacade.modifyRequestedCarModelCarCount(
						protocolSolicitationTestParameter.getCarModelId(),
						protocolSolicitationData.protocolSolicitationDataId,
						protocolSolicitationData.getTransactionId(),
						carCount,
						BCsFilterUtils.createFilter()),
				protocolSolicitationTestParameter.getExpectedExceptions().getExpectedProtocolSolicitationRequestedCarModelCarCountModificationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolSolicitationCarModelModificationResultOTO protocolSolicitationCarModelModificationResultOTO = methodCallResult.getResult();
		BCiProtocolSolicitationCarModelItemOTO currentProtocolSolicitationCarModelItemOTO = protocolSolicitationCarModelModificationResultOTO.getCurrentProtocolSolicitationCarModelItem();
		Assert.assertNotNull(currentProtocolSolicitationCarModelItemOTO);

		Assert.assertEquals(carCount, currentProtocolSolicitationCarModelItemOTO.getRequestedCarCount().getValue());

	}

	/**
	 * Tests {@link BCiProtocolSolicitationFacade#modifyRequestedCarModelDiscount(BCcDataId, BCcDataId, BCcDataId, BigDecimal, BCiDataFilterITO)}
	 */
	@Test
	public void testModifyRequestedCarModelDiscount() {

		BCcProtocolSolicitationData protocolSolicitationData = resolveConfiguredProtocolSolicitation(true);
		if (protocolSolicitationData == null) {
			return;
		}

		BCiProtocolSolicitationTestParameter protocolSolicitationTestParameter = protocolSolicitationFacadeTestParameter.getProtocolSolicitationTestParameter();
		BigDecimal discount = BigDecimal.TEN;
		BCiMethodCallResult<BCiProtocolSolicitationCarModelModificationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolSolicitationFacade.modifyRequestedCarModelDiscount(
						protocolSolicitationTestParameter.getCarModelId(),
						protocolSolicitationData.protocolSolicitationDataId,
						protocolSolicitationData.getTransactionId(),
						discount,
						BCsFilterUtils.createFilter()),
				protocolSolicitationTestParameter.getExpectedExceptions().getExpectedProtocolSolicitationRequestedCarModelDiscountModificationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolSolicitationCarModelModificationResultOTO protocolSolicitationCarModelModificationResultOTO = methodCallResult.getResult();
		BCiProtocolSolicitationCarModelItemOTO currentProtocolSolicitationCarModelItemOTO = protocolSolicitationCarModelModificationResultOTO.getCurrentProtocolSolicitationCarModelItem();
		Assert.assertNotNull(currentProtocolSolicitationCarModelItemOTO);

		Assert.assertTrue(BCsCommonUtils.bigDecimalsEqual(
				currentProtocolSolicitationCarModelItemOTO.getRequestedDiscount().getValue(),
				discount));

	}

	/**
	 * Tests {@link BCiProtocolSolicitationFacade#modifyRequestedCarModelComment(BCcDataId, BCcDataId, BCcDataId, String, BCiDataFilterITO)}
	 */
	@Test
	public void testModifyRequestedCarModelComment() {

		BCcProtocolSolicitationData protocolSolicitationData = resolveConfiguredProtocolSolicitation(true);
		if (protocolSolicitationData == null) {
			return;
		}

		BCiProtocolSolicitationTestParameter protocolSolicitationTestParameter = protocolSolicitationFacadeTestParameter.getProtocolSolicitationTestParameter();
		String comment = "Test comment";
		BCiMethodCallResult<BCiProtocolSolicitationCarModelModificationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolSolicitationFacade.modifyRequestedCarModelComment(
						protocolSolicitationTestParameter.getCarModelId(),
						protocolSolicitationData.protocolSolicitationDataId,
						protocolSolicitationData.getTransactionId(),
						comment,
						BCsFilterUtils.createFilter()),
				protocolSolicitationTestParameter.getExpectedExceptions().getExpectedProtocolSolicitationRequestedCarModelCommentModificationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolSolicitationCarModelModificationResultOTO protocolSolicitationCarModelModificationResultOTO = methodCallResult.getResult();
		BCiProtocolSolicitationCarModelItemOTO currentProtocolSolicitationCarModelItemOTO = protocolSolicitationCarModelModificationResultOTO.getCurrentProtocolSolicitationCarModelItem();
		Assert.assertNotNull(currentProtocolSolicitationCarModelItemOTO);

		Assert.assertEquals(comment, currentProtocolSolicitationCarModelItemOTO.getCarModelComment().getValue());

	}

	/**
	 * Tests {@link BCiProtocolSolicitationFacade#submitProtocolSolicitation(BCcDataId, BCcDataId, BCiProtocolSolicitationCommentDataITO)}
	 */
	@Test
	public void testCommitProtocolSolicitationTransaction() {

		BCcProtocolSolicitationData protocolSolicitationData = resolveConfiguredProtocolSolicitation(true);
		if (protocolSolicitationData == null) {
			return;
		}

		BCiProtocolSolicitationTestParameter protocolSolicitationTestParameter = protocolSolicitationFacadeTestParameter.getProtocolSolicitationTestParameter();
		BigDecimal discount = BigDecimal.ONE;
		BCiMethodCallResult<BCiProtocolSolicitationCarModelModificationResultOTO> protocolSolicitationCarModelModificationMethodCallResult = BCsAssert.assertMethodCall(
				() -> protocolSolicitationFacade.modifyRequestedCarModelDiscount(
						protocolSolicitationTestParameter.getCarModelId(),
						protocolSolicitationData.protocolSolicitationDataId,
						protocolSolicitationData.getTransactionId(),
						discount,
						BCsFilterUtils.createFilter()),
				protocolSolicitationTestParameter.getExpectedExceptions().getExpectedProtocolSolicitationRequestedCarModelDiscountModificationException());

		if (protocolSolicitationCarModelModificationMethodCallResult.isTestSkipped()) {
			return;
		}

		BCigdProtocolSolicitationCommentDataITO protocolSolicitationCommentDataITO = new BCcgdProtocolSolicitationCommentDataITO();
		protocolSolicitationCommentDataITO.setComment("test");
		protocolSolicitationCommentDataITO.setDocumentIdList(Collections.emptyList());

		BCsAssert.assertMethodCall(() -> {
			protocolSolicitationFacade.submitProtocolSolicitation(
					protocolSolicitationData.getProtocolSolicitationDataId(),
					protocolSolicitationData.getTransactionId(),
					protocolSolicitationCommentDataITO);

		}, protocolSolicitationTestParameter.getExpectedExceptions().getExpectedProtocolSolicitationDataForNewViewingException());

	}

	/**
	 * Tests {@link BCiProtocolSolicitationFacade#getProtocolSolicitationDataForNew(BCcDataId, BCcDataId)}
	 */
	@Test
	public void getAvailableProtocolTypeList() {

		BCcProtocolSolicitationData protocolSolicitation = createProtocolSolicitation();
		if (protocolSolicitation == null) {
			return;
		}

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolSolicitationFacade.getAvailableProtocolTypeList(protocolSolicitation.getProtocolSolicitationDataId()));

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		List<BCiKeyValueOTO<BCcDataId, String>> list = methodCallResult.getResult();
		Assert.assertFalse(list.isEmpty());
	}

	/**
	 * Tests {@link BCiProtocolSolicitationFacade#getAvailableScoringGroupList(BCcDataId)} }
	 */
	@Test
	public void testGetAvailableScoringGroupList() {

		BCcProtocolSolicitationData protocolSolicitation = createProtocolSolicitation();
		if (protocolSolicitation == null) {
			return;
		}

		BCiMethodCallResult<List<BCiScoringGroupKeyValueOTO>> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolSolicitationFacade.getAvailableScoringGroupList(protocolSolicitation.getProtocolSolicitationDataId()));

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		List<BCiScoringGroupKeyValueOTO> list = methodCallResult.getResult();
		Assert.assertFalse(list.isEmpty());
	}

	/**
	 * Tests {@link BCiProtocolSolicitationFacade#getAvailablePromoCodeList(BCcDataId, BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetAvailablePromoCodeList() {
		BCiProtocolSolicitationTestParameter protocolSolicitationTestParameter = protocolSolicitationFacadeTestParameter.getProtocolSolicitationTestParameter();

		if (protocolSolicitationTestParameter.getProtocolTypeId() == null) {
			return;
		}

		BCcProtocolSolicitationData protocolSolicitation = createProtocolSolicitation();
		if (protocolSolicitation == null) {
			return;
		}

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolSolicitationFacade.getAvailablePromoCodeList(
						protocolSolicitation.getProtocolSolicitationDataId(),
						protocolSolicitationTestParameter.getProtocolTypeId(),
						null));

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		List<BCiKeyValueOTO<BCcDataId, String>> list = methodCallResult.getResult();
		Assert.assertFalse(list.isEmpty());
	}

	private BCcProtocolSolicitationData createProtocolSolicitation() {

		BCiProtocolSolicitationTestParameter protocolSolicitationTestParameter = protocolSolicitationFacadeTestParameter.getProtocolSolicitationTestParameter();

		BCiMethodCallResult<BCiProtocolSolicitationDataOTO> protocolSolicitationDataMethodCallResult = BCsAssert.assertMethodCall(
				() -> protocolSolicitationFacade.getProtocolSolicitationDataForNew(
						protocolSolicitationTestParameter.getCustomerId(),
						protocolSolicitationTestParameter.getDealerId()),
				protocolSolicitationTestParameter.getExpectedExceptions().getExpectedProtocolSolicitationDataForNewViewingException());

		if (protocolSolicitationDataMethodCallResult.isTestSkipped()) {
			return null;
		}

		BCiProtocolSolicitationDataOTO protocolSolicitationDataOTO = protocolSolicitationDataMethodCallResult.getResult();
		return new BCcProtocolSolicitationData(
				protocolSolicitationDataOTO.getProtocolSolicitationId(),
				protocolSolicitationDataOTO.getTransactionId());

	}

	private BCcProtocolSolicitationData resolveConfiguredProtocolSolicitation(boolean aCommitData) {

		BCcProtocolSolicitationData protocolSolicitationData = createProtocolSolicitation();
		if (protocolSolicitationData == null) {
			return null;
		}
		BCiProtocolSolicitationTestParameter protocolSolicitationTestParameter = protocolSolicitationFacadeTestParameter.getProtocolSolicitationTestParameter();

		BCcgdProtocolSolicitationITO protocolSolicitationITO = new BCcgdProtocolSolicitationITO();
		protocolSolicitationITO.setProtocolSolicitationId(protocolSolicitationData.getProtocolSolicitationDataId());
		protocolSolicitationITO.setTransactionId(protocolSolicitationData.getTransactionId());
		protocolSolicitationITO.setProtocolTypeId(protocolSolicitationTestParameter.getProtocolTypeId());
		protocolSolicitationITO.setScoringGroupId(protocolSolicitationTestParameter.getScoringGroupId());
		protocolSolicitationITO.setPromoCodeId(protocolSolicitationTestParameter.getPromoCodeId());

		BCiMethodCallResult<BCiProtocolSolicitationModificationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolSolicitationFacade.applyProtocolSolicitationSelectionData(protocolSolicitationITO),
				protocolSolicitationTestParameter.getExpectedExceptions().getExpectedProtocolSolicitationDataApplyingException());

		if (methodCallResult.isTestSkipped()) {
			return null;
		}

		BCcProtocolSolicitationData committedProtocolSolicitationData = protocolSolicitationData;
		if (aCommitData) {

			BCsAssert.assertMethodCall(() -> {
				protocolSolicitationFacade.modifyProtocolSolicitationCarPoolCarCount(
						protocolSolicitationData.protocolSolicitationDataId,
						protocolSolicitationData.getTransactionId(),
						protocolSolicitationTestParameter.getCarSegmentId(),
						protocolSolicitationTestParameter.getBrandIdent(),
						30);
			}, protocolSolicitationTestParameter.getExpectedExceptions().getExpectedProtocolSolicitationCarPoolModificationException());


			BCiMethodCallResult<BCiProtocolSolicitationCarPoolModificationResultOTO> carPoolModificationResultMethodCallResult = BCsAssert.assertMethodCall(
					() -> protocolSolicitationFacade.applyProtocolSolicitationCarPoolData(
							protocolSolicitationData.getProtocolSolicitationDataId(),
							protocolSolicitationData.getTransactionId(),
							List.of("CPVM01")),
					protocolSolicitationTestParameter.getExpectedExceptions().getExpectedProtocolSolicitationDataApplyingException());

			if (carPoolModificationResultMethodCallResult.isTestSkipped()) {
				return null;
			}

			BCiMethodCallResult<BCiProtocolSolicitationCarModelModificationResultOTO> requestedCarModelModifictionResult = BCsAssert.assertMethodCall(
					() -> protocolSolicitationFacade.modifyRequestedCarModelCarCount(
							protocolSolicitationTestParameter.getCarModelId(),
							protocolSolicitationData.protocolSolicitationDataId,
							protocolSolicitationData.getTransactionId(),
							5,
							BCsFilterUtils.createFilter()),
					protocolSolicitationTestParameter.getExpectedExceptions().getExpectedProtocolSolicitationRequestedCarModelCarCountModificationException());

			if (requestedCarModelModifictionResult.isTestSkipped()) {
				return null;
			}

			BCigdProtocolSolicitationCommentDataITO protocolSolicitationCommentDataITO = new BCcgdProtocolSolicitationCommentDataITO();
			protocolSolicitationCommentDataITO.setComment("test");
			protocolSolicitationCommentDataITO.setDocumentIdList(Collections.emptyList());

			BCiMethodCallResult<BCiProtocolSolicitationCarModelDataModificationResultOTO> carModelDataMethodCallResult = BCsAssert.assertMethodCall(
					() -> protocolSolicitationFacade.applyProtocolSolicitationCarModelData(
							protocolSolicitationData.protocolSolicitationDataId,
							protocolSolicitationData.getTransactionId(),
							protocolSolicitationCommentDataITO),
					protocolSolicitationTestParameter.getExpectedExceptions().getExpectedProtocolSolicitationCarModelDataApplyingException());

			if (!carModelDataMethodCallResult.isTestSkipped()) {
				BCiProtocolSolicitationCarModelDataModificationResultOTO protocolSolicitationCarModelDataModificationResultOTO = carModelDataMethodCallResult.getResult();
				BCiProtocolSolicitationDataOTO newProtocolSolicitationDataOTO = protocolSolicitationCarModelDataModificationResultOTO.getNewProtocolSolicitationData();
				if (newProtocolSolicitationDataOTO != null) {
					committedProtocolSolicitationData = new BCcProtocolSolicitationData(
							newProtocolSolicitationDataOTO.getProtocolSolicitationId(),
							newProtocolSolicitationDataOTO.getTransactionId());
				}

			}
		}

		return committedProtocolSolicitationData;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return protocolSolicitationFacadeTestParameter;
	}

	private static class BCcProtocolSolicitationData {
		private final BCcDataId protocolSolicitationDataId;
		private final BCcDataId transactionId;

		private BCcProtocolSolicitationData(BCcDataId aProtocolSolicitationDataId, BCcDataId aTransactionId) {
			protocolSolicitationDataId = aProtocolSolicitationDataId;
			transactionId = aTransactionId;
		}

		public BCcDataId getProtocolSolicitationDataId() {
			return protocolSolicitationDataId;
		}

		public BCcDataId getTransactionId() {
			return transactionId;
		}
	}
}
