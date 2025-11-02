package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCcgdDocumentITO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCigdDocumentITO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.BCsStreamUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionCcbUsageType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionTcoUsageType;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelVersionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.protocol.condition.BCiProtocolBaseConditionCarModelTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.condition.BCiProtocolBaseConditionCarModelVersionTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.condition.BCiProtocolBaseConditionFacadeTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.condition.BCiProtocolBaseConditionOptionTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.condition.BCiProtocolBaseConditionTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.condition.BCsProtocolBaseConditionFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.resource.BCiDocumentFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelVersionBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiStartTransactionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.common.BCiProtocolBehaviorInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCcgdChangedProtocolBaseConditionBaseDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCcgdNewProtocolBaseConditionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCcgdProtocolBaseConditionOptionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiChangedProtocolBaseConditionBaseDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiNewProtocolBaseConditionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionLeaserItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionOptionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionOptionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCigdNewProtocolBaseConditionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCnProtocolBaseConditionSplitType;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCiProtocolTypeKeyValueOTO;

/**
 * <p>
 * Title: {@link BCtcProtocolBaseConditionFacadeTest}
 * </p>
 * <p>
 * Description: protocol facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/25/2020 5:42 PM
 */
public class BCtcProtocolBaseConditionFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiProtocolBaseConditionFacade protocolBaseConditionFacade;

	@Autowired
	private BCiDocumentFacade documentFacade;

	private final BCiProtocolBaseConditionFacadeTestParameter protocolBaseConditionFacadeTestParameter;

	/**
	 * Constructs {@link BCtcProtocolBaseConditionFacadeTest}
	 *
	 * @param aProtocolBaseConditionFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsProtocolBaseConditionFacadeTestParameterProvider.class)
	public BCtcProtocolBaseConditionFacadeTest(BCiProtocolBaseConditionFacadeTestParameter aProtocolBaseConditionFacadeTestParameter) {
		super();
		protocolBaseConditionFacadeTestParameter = aProtocolBaseConditionFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return protocolBaseConditionFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#getProtocolBaseConditionBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testGetProtocolBaseConditionBrowseView() {

		BCiProtocolBaseConditionTestParameter protocolBaseConditionTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionTestParameter();

		testBrowseViewMethod(
				protocolBaseConditionFacade::getProtocolBaseConditionBrowseView,
				null,
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.PROTOCOL_BASE_CONDITION_NAME,
				protocolBaseConditionTestParameter.getExpectedProtocolBaseConditionCount(),
				protocolBaseConditionTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests
	 * {@link BCiProtocolBaseConditionFacade#getProtocolBaseConditionBrowseExportAsyncProcess(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetProtocolBaseConditionBrowseExportAsyncProcess() {

		BCiProtocolBaseConditionTestParameter protocolBaseConditionTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionTestParameter();

		testBrowseExportAsyncMethod(
				protocolBaseConditionFacade::getProtocolBaseConditionBrowseExportAsyncProcess,
				protocolBaseConditionTestParameter.getProtocolBaseConditionFilterCondition(),
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_ITEM_OTO.class,
				protocolBaseConditionTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#getProtocolBaseConditionDetail(BCcDataId)}
	 */
	@Test
	public void testGetProtocolBaseConditionDetail() {

		BCiProtocolBaseConditionTestParameter protocolBaseConditionTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionTestParameter();

		testViewDetailMethod(
				protocolBaseConditionTestParameter.getProtocolBaseConditionId(),
				protocolBaseConditionFacade::getProtocolBaseConditionDetail,
				protocolBaseConditionTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#getProtocolBaseConditionDetailForNew(BCcDataId, com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCnProtocolBaseConditionSplitType)}
	 */
	@Test
	public void testGetProtocolBaseConditionDetailForNew() {

		BCiProtocolBaseConditionTestParameter protocolBaseConditionTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionTestParameter();

		BCcDataId sourceProtocolBaseConditionId = protocolBaseConditionTestParameter.getSourceProtocolBaseConditionId();

		BCiMethodCallResult<BCiProtocolBaseConditionDetailOTO> result = BCsAssert.assertMethodCall(
				() -> protocolBaseConditionFacade.getProtocolBaseConditionDetailForNew(
						sourceProtocolBaseConditionId,
						sourceProtocolBaseConditionId != null ? BCnProtocolBaseConditionSplitType.BASE_DATA_ONLY : null),
				protocolBaseConditionTestParameter.getExpectedExceptions().getExpectedProtocolBaseConditionForNewException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiProtocolBaseConditionDetailOTO protocolBaseConditionDetailOTO = result.getResult();
		Assert.assertNotNull(protocolBaseConditionDetailOTO);
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#getProtocolBaseConditionBaseData(BCcDataId)}
	 */
	@Test
	public void testGetProtocolBaseConditionBaseData() {

		BCiProtocolBaseConditionTestParameter protocolBaseConditionTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionTestParameter();

		BCiMethodCallResult<BCiProtocolBaseConditionBaseDataOTO> result = BCsAssert.assertMethodCall(
				() -> protocolBaseConditionFacade.getProtocolBaseConditionBaseData(protocolBaseConditionTestParameter.getProtocolBaseConditionId()),
				protocolBaseConditionTestParameter.getExpectedExceptions().getExpectedProtocolBaseConditionBaseDataViewingException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiProtocolBaseConditionBaseDataOTO protocolBaseConditionBaseDataOTO = result.getResult();
		Assert.assertNotNull(protocolBaseConditionBaseDataOTO);
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#getProtocolBaseConditionBaseDataForNew(BCcDataId, BCnProtocolBaseConditionSplitType)}
	 */
	@Test
	public void testGetProtocolBaseConditionBaseDataForNew() {

		BCiProtocolBaseConditionTestParameter protocolBaseConditionTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionTestParameter();

		BCiMethodCallResult<BCiProtocolBaseConditionBaseDataOTO> result = BCsAssert.assertMethodCall(
				() -> protocolBaseConditionFacade.getProtocolBaseConditionBaseDataForNew(
						protocolBaseConditionTestParameter.getSourceProtocolBaseConditionId(),
						protocolBaseConditionTestParameter.getSourceProtocolBaseConditionId() != null
								? BCnProtocolBaseConditionSplitType.BASE_DATA_ONLY
								: null),
				protocolBaseConditionTestParameter.getExpectedExceptions().getExpectedProtocolBaseConditionForNewException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiProtocolBaseConditionBaseDataOTO protocolBaseConditionBaseDataOTO = result.getResult();
		Assert.assertNotNull(protocolBaseConditionBaseDataOTO);
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#getProtocolBaseConditionOptionBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetProtocolBaseConditionOptionBrowseView() {

		BCiProtocolBaseConditionOptionTestParameter protocolBaseConditionOptionTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionOptionTestParameter();

		final BCcDataId protocolBaseConditionId = protocolBaseConditionOptionTestParameter.getProtocolBaseConditionId();

		if (protocolBaseConditionId == null) {
			return;
		}

		testBrowseViewMethod(
				aDataFilterITO -> protocolBaseConditionFacade.getProtocolBaseConditionOptionBrowseView(protocolBaseConditionId, aDataFilterITO),
				null,
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_OPTION_ITEM_OTO.CAR_MODEL_OPTION_NAME,
				protocolBaseConditionOptionTestParameter.getExpectedProtocolBaseConditionOptionCount(),
				protocolBaseConditionOptionTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests
	 * {@link BCiProtocolBaseConditionFacade#getProtocolBaseConditionOptionBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetProtocolBaseConditionOptionBrowseExportAsyncProcess() {

		BCiProtocolBaseConditionOptionTestParameter protocolBaseConditionOptionTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionOptionTestParameter();

		final BCcDataId protocolBaseConditionId = protocolBaseConditionOptionTestParameter.getProtocolBaseConditionId();

		if (protocolBaseConditionId == null) {
			return;
		}
		testBrowseExportAsyncMethod(
				aExportDataFilterITO -> protocolBaseConditionFacade.getProtocolBaseConditionOptionBrowseExportAsyncProcess(
						protocolBaseConditionId,
						aExportDataFilterITO),
				protocolBaseConditionOptionTestParameter.getProtocolBaseConditionOptionFilterCondition(),
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_OPTION_ITEM_OTO.class,
				protocolBaseConditionOptionTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#getProtocolBaseConditionOptionDetail(BCcDataId)}
	 */
	@Test
	public void testGetProtocolBaseConditionOptionDetail() {

		BCiProtocolBaseConditionOptionTestParameter protocolBaseConditionOptionTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionOptionTestParameter();

		testViewDetailMethod(
				protocolBaseConditionOptionTestParameter.getProtocolBaseConditionOptionId(),
				protocolBaseConditionFacade::getProtocolBaseConditionOptionDetail,
				protocolBaseConditionOptionTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#modifyProtocolBaseConditionOption(BCiProtocolBaseConditionOptionITO)}
	 */
	@Test
	public void testModifyProtocolBaseConditionOption() {

		BCiProtocolBaseConditionOptionTestParameter protocolBaseConditionOptionTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionOptionTestParameter();

		BCcDataId protocolBaseConditionOptionId = protocolBaseConditionOptionTestParameter.getProtocolBaseConditionOptionId();
		if (protocolBaseConditionOptionId == null) {
			return;
		}

		BCiMethodCallResult<BCiProtocolBaseConditionOptionDetailOTO> detailCallResult = BCsAssert.assertMethodCall(
				() -> protocolBaseConditionFacade.getProtocolBaseConditionOptionDetail(protocolBaseConditionOptionId),
				protocolBaseConditionOptionTestParameter.getExpectedExceptions().getExpectedViewDetailException());
		if (detailCallResult.isTestSkipped()) {
			return;
		}
		BCiProtocolBaseConditionOptionDetailOTO protocolBaseConditionOptionDetailOTO = detailCallResult.getResult();

		BCcgdProtocolBaseConditionOptionITO protocolBaseConditionOptionITO = new BCcgdProtocolBaseConditionOptionITO();
		protocolBaseConditionOptionITO.setProtocolBaseConditionOptionId(protocolBaseConditionOptionDetailOTO.getProtocolBaseConditionOptionId());
		protocolBaseConditionOptionITO.setChangeTimestamp(protocolBaseConditionOptionDetailOTO.getChangeTimestamp());
		protocolBaseConditionOptionITO.setDiscount(BigDecimal.TEN);

		BCsAssert.assertMethodCall(
				() -> protocolBaseConditionFacade.modifyProtocolBaseConditionOption(protocolBaseConditionOptionITO),
				protocolBaseConditionOptionTestParameter.getExpectedExceptions().getExpectedModificationException());
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#getProtocolBaseConditionHistoryList(BCcDataId)}
	 */
	@Test
	public void testGetProtocolBaseConditionHistoryList() {

		BCiProtocolBaseConditionTestParameter protocolBaseConditionTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionTestParameter();

		BCsAssert.assertMethodCall(
				() -> protocolBaseConditionFacade.getProtocolBaseConditionHistoryList(protocolBaseConditionTestParameter.getProtocolBaseConditionId()),
				protocolBaseConditionTestParameter.getExpectedExceptions().getExpectedViewDetailException());
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#createProtocolBaseCondition(BCiNewProtocolBaseConditionITO)}
	 */
	@Test
	public void testCreateProtocolBaseCondition() {

		BCiProtocolBaseConditionTestParameter protocolBaseConditionTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionTestParameter();

		BCcDataId sourceProtocolBaseConditionId;
		BCcDataId marketId;
		BCcDataId mandantId;
		BCcDataId protocolTypeId;
		BCcDataId carModelSetId;
		Date validSince;
		Date validUntil;
		List<BCcDataId> promoCodeIdList;
		BCnProtocolBaseConditionSplitType splitType;
		if (protocolBaseConditionTestParameter.getSourceProtocolBaseConditionId() == null) {
			sourceProtocolBaseConditionId = null;
			marketId = protocolBaseConditionTestParameter.getMarketId();
			mandantId = protocolBaseConditionTestParameter.getMandantId();
			protocolTypeId = protocolBaseConditionTestParameter.getProtocolTypeId();
			validSince = protocolBaseConditionTestParameter.getNewValidSince();
			validUntil = protocolBaseConditionTestParameter.getNewValidUntil();
			splitType = null;
		}
		else {
			splitType = BCnProtocolBaseConditionSplitType.COPY_ALL_CONDITIONS;
			BCiMethodCallResult<BCiProtocolBaseConditionBaseDataOTO> result = BCsAssert.assertMethodCall(
					() -> protocolBaseConditionFacade.getProtocolBaseConditionBaseDataForNew(
							protocolBaseConditionTestParameter.getSourceProtocolBaseConditionId(),
							splitType),
					protocolBaseConditionTestParameter.getExpectedExceptions().getExpectedProtocolBaseConditionForNewException());

			if (result.isTestSkipped()) {
				return;
			}

			BCiProtocolBaseConditionBaseDataOTO protocolBaseConditionBaseDataOTO = result.getResult();

			sourceProtocolBaseConditionId = protocolBaseConditionTestParameter.getSourceProtocolBaseConditionId();
			marketId = protocolBaseConditionBaseDataOTO.getMarket().getId();
			mandantId = protocolBaseConditionBaseDataOTO.getMandant().getId();
			protocolTypeId = protocolBaseConditionBaseDataOTO.getProtocolType().getId();
			validSince = protocolBaseConditionBaseDataOTO.getValidSince();
			validUntil = protocolBaseConditionBaseDataOTO.getValidUntil();
		}
		promoCodeIdList = protocolBaseConditionTestParameter.getNewPromoCodeIdList();
		carModelSetId = protocolBaseConditionTestParameter.getNewCarModelSetId();

		final BCigdNewProtocolBaseConditionITO newProtocolBaseConditionITO = new BCcgdNewProtocolBaseConditionITO();
		newProtocolBaseConditionITO.setMarketId(marketId);
		newProtocolBaseConditionITO.setMandantId(mandantId);
		newProtocolBaseConditionITO.setSourceProtocolBaseConditionId(sourceProtocolBaseConditionId);
		newProtocolBaseConditionITO.setProtocolBaseConditionName("Test protocol base condition #1");
		newProtocolBaseConditionITO.setProtocolTypeId(protocolTypeId);
		newProtocolBaseConditionITO.setValidSince(validSince);
		newProtocolBaseConditionITO.setValidUntil(validUntil);
		newProtocolBaseConditionITO.setCarModelSetId(carModelSetId);
		newProtocolBaseConditionITO.setDefaultDiscountType(protocolBaseConditionTestParameter.getDefaultDiscountType());
		newProtocolBaseConditionITO.setAvailablePromoCodeList(Collections.emptyList());
		newProtocolBaseConditionITO.setDefaultPromoCodeList(promoCodeIdList);
		newProtocolBaseConditionITO.setProtocolBaseConditionLeaserIdList(protocolBaseConditionTestParameter.getCustomerIdList());
		newProtocolBaseConditionITO.setTcoUsageType(BCnProtocolBaseConditionTcoUsageType.PROTOCOL_BASE_CONDITION);
		newProtocolBaseConditionITO.setTcoCodeList(Collections.emptyList());
		newProtocolBaseConditionITO.setCcbUsageType(BCnProtocolBaseConditionCcbUsageType.SHARED);
		newProtocolBaseConditionITO.setCashCcbCodeList(Collections.emptyList());
		newProtocolBaseConditionITO.setLeaserCcbCodeList(Collections.emptyList());
		newProtocolBaseConditionITO.setProtocolBaseConditionSplitType(splitType);

		BCiMethodCallResult<BCcDataId> createProtocolTypeResult = BCsAssert.assertMethodCall(
				() -> protocolBaseConditionFacade.createProtocolBaseCondition(newProtocolBaseConditionITO),
				protocolBaseConditionTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (createProtocolTypeResult.isTestSkipped()) {
			return;
		}

		BCcDataId protocolBaseConditionId = createProtocolTypeResult.getResult();
		BCiProtocolBaseConditionBaseDataOTO protocolBaseConditionBaseDataOTO = protocolBaseConditionFacade.getProtocolBaseConditionBaseData(
				protocolBaseConditionId);

		Assert.assertNotNull(protocolBaseConditionBaseDataOTO);
		Assert.assertEquals(protocolBaseConditionBaseDataOTO.getProtocolType().getId(), newProtocolBaseConditionITO.getProtocolTypeId());
		if (newProtocolBaseConditionITO.getCarModelSetId() == null) {
			Assert.assertNull(protocolBaseConditionBaseDataOTO.getCarModelSet());
		}
		else {
			Assert.assertEquals(protocolBaseConditionBaseDataOTO.getCarModelSet().getId(), newProtocolBaseConditionITO.getCarModelSetId());
		}
		Assert.assertEquals(
				protocolBaseConditionBaseDataOTO.getProtocolBaseConditionName(),
				newProtocolBaseConditionITO.getProtocolBaseConditionName());

	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#modifyProtocolBaseConditionBaseData(BCiChangedProtocolBaseConditionBaseDataITO)}
	 */
	@Test
	public void testModifyProtocolBaseCondition() {
		BCiProtocolBaseConditionTestParameter protocolBaseConditionTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionTestParameter();

		final BCcDataId protocolBaseConditionId = protocolBaseConditionTestParameter.getProtocolBaseConditionId();

		if (protocolBaseConditionId == null) {
			return;
		}

		BCiMethodCallResult<BCiProtocolBaseConditionBaseDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolBaseConditionFacade.getProtocolBaseConditionBaseData(protocolBaseConditionId),
				protocolBaseConditionTestParameter.getExpectedExceptions().getExpectedProtocolBaseConditionBaseDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolBaseConditionBaseDataOTO protocolBaseConditionBaseDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(protocolBaseConditionBaseDataOTO);

		List<BCcDataId> defaultPromoCodeIdList = protocolBaseConditionTestParameter.getPromoCodeIdList();

		BCcgdChangedProtocolBaseConditionBaseDataITO changedProtocolBaseConditionITO = new BCcgdChangedProtocolBaseConditionBaseDataITO();
		changedProtocolBaseConditionITO.setProtocolBaseConditionId(protocolBaseConditionBaseDataOTO.getProtocolBaseConditionId());
		changedProtocolBaseConditionITO.setProtocolBaseConditionName(protocolBaseConditionBaseDataOTO.getProtocolBaseConditionName());
		changedProtocolBaseConditionITO.setValidSince(protocolBaseConditionBaseDataOTO.getValidSince());
		changedProtocolBaseConditionITO.setValidUntil(protocolBaseConditionBaseDataOTO.getValidUntil());
		changedProtocolBaseConditionITO.setProtocolTypeId(protocolBaseConditionTestParameter.getProtocolTypeId());
		changedProtocolBaseConditionITO.setCarModelSetId(protocolBaseConditionTestParameter.getCarModelSetId());
		changedProtocolBaseConditionITO.setDefaultDiscountType(protocolBaseConditionTestParameter.getDefaultDiscountType());
		changedProtocolBaseConditionITO.setTcoUsageType(protocolBaseConditionBaseDataOTO.getTcoUsageType());
		changedProtocolBaseConditionITO.setTcoCodeList(protocolBaseConditionBaseDataOTO.getTcoCodeList().stream().map(BCiKeyValueOTO::getId).collect(
				Collectors.toList()));
		changedProtocolBaseConditionITO.setCcbUsageType(protocolBaseConditionBaseDataOTO.getCcbUsageType());
		changedProtocolBaseConditionITO.setCashCcbCodeList(protocolBaseConditionBaseDataOTO.getCashCcbCodeList().stream().map(BCiKeyValueOTO::getId).collect(
				Collectors.toList()));
		changedProtocolBaseConditionITO.setLeaserCcbCodeList(protocolBaseConditionBaseDataOTO.getLeaserCcbCodeList().stream().map(BCiKeyValueOTO::getId).collect(
				Collectors.toList()));
		changedProtocolBaseConditionITO.setProtocolBaseConditionLeaserIdList(protocolBaseConditionTestParameter.getCustomerIdList());
		changedProtocolBaseConditionITO.setDefaultPromoCodeList(defaultPromoCodeIdList);
		changedProtocolBaseConditionITO.setAvailablePromoCodeList(Collections.emptyList());
		changedProtocolBaseConditionITO.setChangeTimestamp(protocolBaseConditionBaseDataOTO.getChangeTimestamp());

		BCiMethodCallResult<Void> modifyProtocolBaseConditionResult = BCsAssert.assertMethodCall(
				() -> protocolBaseConditionFacade.modifyProtocolBaseConditionBaseData(changedProtocolBaseConditionITO),
				protocolBaseConditionTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyProtocolBaseConditionResult.isTestSkipped()) {
			return;
		}

		BCiProtocolBaseConditionBaseDataOTO protocolBaseConditionBaseData = protocolBaseConditionFacade.getProtocolBaseConditionBaseData(
				protocolBaseConditionId);
		Assert.assertNotNull(protocolBaseConditionBaseData);
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#validateProtocolBaseConditionAttributes(BCcDataId, BCcDataId, BCcDataId, Date, Date, BCcDataId, List, List, BCcDataId, List, BCnProtocolBaseConditionTcoUsageType, List, com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionCcbUsageType, List, List, BCcDataId)}
	 */
	@Test
	public void testValidateProtocolBaseConditionAttributes() {

		BCiProtocolBaseConditionTestParameter protocolBaseConditionTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionTestParameter();

		BCiMethodCallResult<BCiProtocolBaseConditionValidationResultOTO> validateProtocolBaseConditionAttributesResult = BCsAssert.assertMethodCall(
				() -> protocolBaseConditionFacade.validateProtocolBaseConditionAttributes(
						protocolBaseConditionTestParameter.getMarketId(),
						protocolBaseConditionTestParameter.getMandantId(),
						null,
						protocolBaseConditionTestParameter.getNewValidSince(),
						protocolBaseConditionTestParameter.getNewValidUntil(),
						protocolBaseConditionTestParameter.getProtocolTypeId(),
						protocolBaseConditionTestParameter.getNewPromoCodeIdList(),
						null,
						protocolBaseConditionTestParameter.getNewCarModelSetId(),
						protocolBaseConditionTestParameter.getCustomerIdList(),
						BCnProtocolBaseConditionTcoUsageType.PROTOCOL_BASE_CONDITION,
						null,
						BCnProtocolBaseConditionCcbUsageType.SHARED,
						null,
						null,
						protocolBaseConditionTestParameter.getSourceProtocolBaseConditionId()),
				protocolBaseConditionTestParameter.getExpectedExceptions().getExpectedProtocolBaseConditionAttributesValidationException());

		if (validateProtocolBaseConditionAttributesResult.isTestSkipped()) {
			return;
		}

		BCiProtocolBaseConditionValidationResultOTO protocolBaseConditionValidationResultOTO = validateProtocolBaseConditionAttributesResult.getResult();

		Assert.assertNotNull(protocolBaseConditionValidationResultOTO);
		Assert.assertEquals(
				protocolBaseConditionValidationResultOTO.isSuccess(),
				protocolBaseConditionTestParameter.isValidationSuccessExpected());
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#deleteProtocolBaseCondition(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteProtocolBaseCondition() {

		BCiProtocolBaseConditionTestParameter protocolBaseConditionTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionTestParameter();

		testDeleteMethod(
				protocolBaseConditionTestParameter.getProtocolBaseConditionId(),
				protocolBaseConditionFacade::deleteProtocolBaseCondition,
				protocolBaseConditionFacade::getProtocolBaseConditionDetail,
				protocolBaseConditionTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#uploadProtocolBaseConditionData(BCcDataId, BCcDataId, Long)}
	 *
	 * @throws IOException e
	 */
	@Test
	public void testUploadProtocolBaseConditionData() throws IOException {

		BCiProtocolBaseConditionTestParameter protocolBaseConditionTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionTestParameter();

		BCcDataId protocolBaseConditionId = protocolBaseConditionTestParameter.getProtocolBaseConditionId();
		if (protocolBaseConditionId == null) {
			return;
		}

		BCiMethodCallResult<BCiProtocolBaseConditionDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolBaseConditionFacade.getProtocolBaseConditionDetail(protocolBaseConditionId),
				protocolBaseConditionTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolBaseConditionDetailOTO protocolBaseConditionDetailOTO = methodCallResult.getResult();

		BCcDataId documentId = resolveProtocolBaseConditionDocumentId();

		BCsAssert.assertMethodCall(
				() -> protocolBaseConditionFacade.uploadProtocolBaseConditionData(
						protocolBaseConditionId,
						documentId,
						protocolBaseConditionDetailOTO.getChangeTimestamp()),
				protocolBaseConditionTestParameter.getExpectedExceptions().getExpectedProtocolBaseConditionDataUploadException());
	}

	private BCcDataId resolveProtocolBaseConditionDocumentId() throws IOException {
		String importConditionFileName = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionTestParameter().getImportConditionFileName();
		if (importConditionFileName == null) {
			return null;
		}

		InputStream is = BCsStreamUtils.loadStream(
				null,
				importConditionFileName,
				true);

		byte[] data = BCsStreamUtils.streamToByteArray(is);

		BCigdDocumentITO documentITO = new BCcgdDocumentITO();
		documentITO.setCreateDate(new Date());
		documentITO.setDocumentData(data);
		documentITO.setDocumentExtension("xlsx");
		documentITO.setDocumentName("protocolBaseConditions");
		documentITO.setTemporary(true);

		BCcDataId documentId = documentFacade.uploadDocument(documentITO);

		return documentId;
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#getProtocolBehaviorInfo(BCcDataId)}
	 */
	@Test
	public void testGetProtocolBehaviorInfo() {

		BCiProtocolBaseConditionTestParameter protocolBaseConditionTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionTestParameter();

		BCiProtocolBehaviorInfoOTO protocolBehaviorInfoOTO = protocolBaseConditionFacade.getProtocolBehaviorInfo(
				protocolBaseConditionTestParameter.getProtocolTypeId());

		Assert.assertNotNull(protocolBehaviorInfoOTO);
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#getProtocolBaseConditionTemplateAsyncProcess(BCcDataId)}
	 */
	@Test
	public void testGetProtocolBaseConditionTemplateAsyncProcess() {

		BCiProtocolBaseConditionTestParameter protocolBaseConditionTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionTestParameter();

		if (protocolBaseConditionTestParameter.getProtocolBaseConditionId() == null) {
			return;
		}

		assertDataGenerationAsyncMethodCall(
				() -> protocolBaseConditionFacade.getProtocolBaseConditionTemplateAsyncProcess(
						protocolBaseConditionTestParameter.getProtocolBaseConditionId()),
				protocolBaseConditionTestParameter.getExpectedExceptions().getExpectedProtocolBaseConditionTemplateGenerationException());
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#getProtocolBaseConditionDataExportAsyncProcess(BCcDataId)}
	 */
	@Test
	public void testGetProtocolBaseConditionDataExportAsyncProcess() {

		BCiProtocolBaseConditionTestParameter protocolBaseConditionTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionTestParameter();

		if (protocolBaseConditionTestParameter.getProtocolBaseConditionId() == null) {
			return;
		}

		assertDataGenerationAsyncMethodCall(
				() -> protocolBaseConditionFacade.getProtocolBaseConditionDataExportAsyncProcess(
						protocolBaseConditionTestParameter.getProtocolBaseConditionId()),
				protocolBaseConditionTestParameter.getExpectedExceptions().getExpectedProtocolBaseConditionDataExportException());
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#modifyProtocolBaseConditionState(BCcDataId, BCnProtocolBaseConditionState, Long, List)}
	 */
	@Test
	public void testProtocolBaseConditionStateModification() {

		BCiProtocolBaseConditionTestParameter protocolBaseConditionTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionTestParameter();

		BCiMethodCallResult<BCiProtocolBaseConditionDetailOTO> detailMethodCallResult = BCsAssert.assertMethodCall(
				() -> protocolBaseConditionFacade.getProtocolBaseConditionDetail(protocolBaseConditionTestParameter.getProtocolBaseConditionId()),
				protocolBaseConditionTestParameter.getExpectedExceptions().getExpectedViewDetailException());
		if (detailMethodCallResult.isTestSkipped()) {
			return;
		}
		BCiProtocolBaseConditionDetailOTO protocolBaseConditionDetailOTO = detailMethodCallResult.getResult();
		BCsAssert.assertMethodCall(
				() -> protocolBaseConditionFacade.modifyProtocolBaseConditionState(
						protocolBaseConditionDetailOTO.getProtocolBaseConditionId(),
						BCnProtocolBaseConditionState.RELEASED,
						protocolBaseConditionDetailOTO.getChangeTimestamp(), null),
				protocolBaseConditionTestParameter.getExpectedExceptions().getExpectedProtocolBaseConditionStateModificationException());
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#getProtocolBaseConditionCarModelBrowseView(BCcDataId, BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetProtocolBaseConditionCarModelBrowseView() {

		BCiProtocolBaseConditionCarModelTestParameter protocolBaseConditionCarModelTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionCarModelTestParameter();

		testBrowseViewMethod(
				(e) -> protocolBaseConditionFacade.getProtocolBaseConditionCarModelBrowseView(
						protocolBaseConditionCarModelTestParameter.getProtocolBaseConditionId(),
						null,
						e),
				protocolBaseConditionCarModelTestParameter.getProtocolBaseConditionCarModelFilterCondition(),
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_NAME,
				protocolBaseConditionCarModelTestParameter.getExpectedProtocolBaseConditionCarModelCount(),
				protocolBaseConditionCarModelTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#getProtocolBaseConditionCarModelBrowseExportAsyncProcess(BCcDataId, BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetProtocolBaseConditionCarModelBrowseExportAsyncProcess() {

		BCiProtocolBaseConditionCarModelTestParameter protocolBaseConditionCarModelTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionCarModelTestParameter();

		testBrowseExportAsyncMethod(
				(e) -> protocolBaseConditionFacade.getProtocolBaseConditionCarModelBrowseExportAsyncProcess(
						protocolBaseConditionCarModelTestParameter.getProtocolBaseConditionId(),
						null,
						e),
				protocolBaseConditionCarModelTestParameter.getProtocolBaseConditionCarModelFilterCondition(),
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_CAR_MODEL_FLAT_ITEM_OTO.class,
				protocolBaseConditionCarModelTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#modifyProtocolBaseConditionCarModelDefaultDiscount(BCcDataId, BCcDataId, BigDecimal, Long)}
	 */
	@Test
	public void testModifyProtocolBaseConditionCarModelDefaultDiscount() {
		BCiProtocolBaseConditionCarModelTestParameter protocolBaseConditionCarModelTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionCarModelTestParameter();

		BigDecimal newDiscount = new BigDecimal(48);
		assertProtocolBaseConditionCarModelModificationTransactionalOperation(
				protocolBaseConditionCarModelTestParameter.getProtocolBaseConditionId(),
				protocolBaseConditionCarModelTestParameter.getCarModelId(),
				(aTransactionId, aProtocolBaseConditionCarModelItemOTO) -> {

					Assert.assertNotNull(aProtocolBaseConditionCarModelItemOTO);
					protocolBaseConditionFacade.modifyProtocolBaseConditionCarModelDefaultDiscount(
							aProtocolBaseConditionCarModelItemOTO.getProtocolBaseConditionCarModelId(),
							aTransactionId,
							newDiscount,
							aProtocolBaseConditionCarModelItemOTO.getChangeTimestamp());

				},
				aProtocolBaseConditionCarModelItemOTO -> {
					Assert.assertNotNull(aProtocolBaseConditionCarModelItemOTO);
					Assert.assertNotNull(aProtocolBaseConditionCarModelItemOTO.getDefaultDiscount());
					Assert.assertTrue(BCsCommonUtils.bigDecimalsEqual(
							aProtocolBaseConditionCarModelItemOTO.getDefaultDiscount().getValue(),
							newDiscount));
				},
				protocolBaseConditionCarModelTestParameter.getExpectedExceptions().getExpectedProtocolBaseConditionCarModelDefaultDiscountModificationException());
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#modifyProtocolBaseConditionCarModelDefaultDealerRestMargin(BCcDataId, BCcDataId, BigDecimal, Long)}}
	 */
	@Test
	public void testModifyProtocolBaseConditionCarModelDefaultDealerRestMargin() {
		BCiProtocolBaseConditionCarModelTestParameter protocolBaseConditionCarModelTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionCarModelTestParameter();

		BigDecimal newDealerRestMargin = new BigDecimal(31);
		assertProtocolBaseConditionCarModelModificationTransactionalOperation(
				protocolBaseConditionCarModelTestParameter.getProtocolBaseConditionId(),
				protocolBaseConditionCarModelTestParameter.getCarModelId(),
				(aTransactionId, aProtocolBaseConditionCarModelItemOTO) -> {

					Assert.assertNotNull(aProtocolBaseConditionCarModelItemOTO);
					protocolBaseConditionFacade.modifyProtocolBaseConditionCarModelDefaultDealerRestMargin(
							aProtocolBaseConditionCarModelItemOTO.getProtocolBaseConditionCarModelId(),
							aTransactionId,
							newDealerRestMargin,
							aProtocolBaseConditionCarModelItemOTO.getChangeTimestamp());

				},
				aProtocolBaseConditionCarModelItemOTO -> {
					Assert.assertNotNull(aProtocolBaseConditionCarModelItemOTO);
					Assert.assertNotNull(aProtocolBaseConditionCarModelItemOTO.getDefaultDealerRestMargin());
					Assert.assertTrue(BCsCommonUtils.bigDecimalsEqual(
							aProtocolBaseConditionCarModelItemOTO.getDefaultDealerRestMargin().getValue(),
							newDealerRestMargin));
				},
				protocolBaseConditionCarModelTestParameter.getExpectedExceptions().getExpectedProtocolBaseConditionCarModelDefaultDealerRestMarginModificationException());
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#modifyProtocolBaseConditionCarModelDefaultDealerRestMarginAmount(BCcDataId, BCcDataId, BigDecimal, Long)}}
	 */
	@Test
	public void testModifyProtocolBaseConditionCarModelDefaultDealerRestMarginAmount() {
		BCiProtocolBaseConditionCarModelTestParameter protocolBaseConditionCarModelTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionCarModelTestParameter();

		BigDecimal newDealerRestMarginAmount = new BigDecimal(31);
		assertProtocolBaseConditionCarModelModificationTransactionalOperation(
				protocolBaseConditionCarModelTestParameter.getProtocolBaseConditionId(),
				protocolBaseConditionCarModelTestParameter.getCarModelId(),
				(aTransactionId, aProtocolBaseConditionCarModelItemOTO) -> {

					Assert.assertNotNull(aProtocolBaseConditionCarModelItemOTO);
					protocolBaseConditionFacade.modifyProtocolBaseConditionCarModelDefaultDealerRestMarginAmount(
							aProtocolBaseConditionCarModelItemOTO.getProtocolBaseConditionCarModelId(),
							aTransactionId,
							newDealerRestMarginAmount,
							aProtocolBaseConditionCarModelItemOTO.getChangeTimestamp());

				},
				aProtocolBaseConditionCarModelItemOTO -> {
					Assert.assertNotNull(aProtocolBaseConditionCarModelItemOTO);
					Assert.assertNotNull(aProtocolBaseConditionCarModelItemOTO.getDefaultDealerRestMarginAmount());
					Assert.assertTrue(BCsCommonUtils.bigDecimalsEqual(
							aProtocolBaseConditionCarModelItemOTO.getDefaultDealerRestMarginAmount().getValue(),
							newDealerRestMarginAmount));
				},
				protocolBaseConditionCarModelTestParameter.getExpectedExceptions().getExpectedProtocolBaseConditionCarModelDefaultDealerRestMarginAmountModificationException());
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#getAvailableCarModelList(BCcDataId, BCcDataId, String)}
	 */
	@Test
	public void testGetAvailableCarModelList() {
		BCiProtocolBaseConditionCarModelTestParameter protocolBaseConditionCarModelTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionCarModelTestParameter();

		BCcDataId protocolBaseConditionId = protocolBaseConditionCarModelTestParameter.getProtocolBaseConditionId();
		assertProtocolBaseConditionCarModelTransactionalOperation(
				aDataId -> {

					List<BCiKeyValueOTO<BCcDataId, String>> availableCarModelList = protocolBaseConditionFacade.getAvailableCarModelList(
							protocolBaseConditionId,
							aDataId,
							null);
					Assert.assertNotNull(availableCarModelList);
					Assert.assertFalse(availableCarModelList.isEmpty());
					return true;
				},
				protocolBaseConditionId);
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#addCarModel(BCcDataId, BCcDataId, BCcDataId)}}
	 */
	@Test
	public void testAddCarModel() {
		BCiProtocolBaseConditionCarModelTestParameter protocolBaseConditionCarModelTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionCarModelTestParameter();

		BCcDataId newCarModelId = protocolBaseConditionCarModelTestParameter.getNewCarModelId();
		if (newCarModelId == null) {
			return;
		}

		assertProtocolBaseConditionCarModelModificationTransactionalOperation(
				protocolBaseConditionCarModelTestParameter.getProtocolBaseConditionId(),
				newCarModelId,
				(aTransactionId, aProtocolBaseConditionCarModelItemOTO) -> {
					Assert.assertNull(aProtocolBaseConditionCarModelItemOTO);

					BCiProtocolBaseConditionCarModelModificationResultOTO protocolBaseConditionCarModelModificationResultOTO = protocolBaseConditionFacade.addCarModel(
							protocolBaseConditionCarModelTestParameter.getProtocolBaseConditionId(),
							newCarModelId,
							aTransactionId);
					BCiProtocolBaseConditionCarModelItemOTO currentProtocolBaseConditionCarModelItemOTO = protocolBaseConditionCarModelModificationResultOTO.getCurrentProtocolBaseConditionCarModelItem();
					protocolBaseConditionFacade.modifyProtocolBaseConditionCarModelDefaultDiscount(
							currentProtocolBaseConditionCarModelItemOTO.getProtocolBaseConditionCarModelId(),
							aTransactionId,
							BigDecimal.TEN,
							currentProtocolBaseConditionCarModelItemOTO.getChangeTimestamp());

				},
				aProtocolBaseConditionCarModelItemOTO -> {
					Assert.assertNotNull(aProtocolBaseConditionCarModelItemOTO);
					Assert.assertNotNull(aProtocolBaseConditionCarModelItemOTO.getProtocolBaseConditionCarModelId());
				},
				protocolBaseConditionCarModelTestParameter.getExpectedExceptions().getExpectedProtocolBaseConditionCarModelAdditionException());
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#getProtocolBaseConditionCarModelVersionListDetail(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetProtocolBaseConditionCarModelVersionListDetail() {
		BCiProtocolBaseConditionCarModelVersionTestParameter protocolBaseConditionCarModelVersionTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionCarModelVersionTestParameter();
		testViewDetailMethod(
				protocolBaseConditionCarModelVersionTestParameter.getProtocolBaseConditionCarModelId(),
				protocolBaseConditionCarModelId -> protocolBaseConditionFacade.getProtocolBaseConditionCarModelVersionListDetail(
						protocolBaseConditionCarModelId, null),
				protocolBaseConditionCarModelVersionTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#getProtocolBaseConditionCarModelVersionBrowseView(BCcDataId, BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetProtocolBaseConditionCarModelVersionBrowseView() {

		BCiProtocolBaseConditionCarModelVersionTestParameter protocolBaseConditionCarModelVersionTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionCarModelVersionTestParameter();

		testBrowseViewMethod(
				aDataFilterITO -> protocolBaseConditionFacade.getProtocolBaseConditionCarModelVersionBrowseView(
						protocolBaseConditionCarModelVersionTestParameter.getProtocolBaseConditionCarModelId(),
						null,
						aDataFilterITO),
				BCsFilterUtils.createAnd(),
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.CAR_MODEL_VERSION_CODE,
				protocolBaseConditionCarModelVersionTestParameter.getExpectedCarModelVersionCount(),
				protocolBaseConditionCarModelVersionTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#getProtocolBaseConditionCarModelVersionBrowseExportAsyncProcess(BCcDataId, BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetProtocolBaseConditionCarModelVersionBrowseExportAsyncProcess() {

		BCiProtocolBaseConditionCarModelVersionTestParameter protocolBaseConditionCarModelVersionTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionCarModelVersionTestParameter();

		testBrowseExportAsyncMethod(
				aDataFilterITO -> protocolBaseConditionFacade.getProtocolBaseConditionCarModelVersionBrowseExportAsyncProcess(
						protocolBaseConditionCarModelVersionTestParameter.getProtocolBaseConditionCarModelId(), null,
						aDataFilterITO),
				null,
				BCcgTOMetadata.ADMIN_CAR_MODEL_VERSION_ITEM_OTO.class,
				protocolBaseConditionCarModelVersionTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#modifyDefaultProtocolBaseConditionCarModelVersion(BCcDataId, BCcDataId, BCcDataId, Long)}}
	 */
	@Test
	public void testModifyDefaultProtocolBaseConditionCarModelVersion() {

		BCiProtocolBaseConditionCarModelVersionTestParameter protocolBaseConditionCarModelVersionTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionCarModelVersionTestParameter();
		BCiProtocolBaseConditionCarModelTestParameter protocolBaseConditionCarModelTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionCarModelTestParameter();

		if (protocolBaseConditionCarModelVersionTestParameter.getProtocolBaseConditionCarModelId() == null
				|| protocolBaseConditionCarModelVersionTestParameter.getCarModelVersionId() == null) {

			return;
		}

		assertProtocolBaseConditionCarModelModificationTransactionalOperation(
				protocolBaseConditionCarModelTestParameter.getProtocolBaseConditionId(),
				protocolBaseConditionCarModelTestParameter.getCarModelId(),
				(aTransactionId, aProtocolBaseConditionCarModelItemOTO) -> {
					Assert.assertNotNull(aProtocolBaseConditionCarModelItemOTO);
					protocolBaseConditionFacade.modifyDefaultProtocolBaseConditionCarModelVersion(
							aProtocolBaseConditionCarModelItemOTO.getProtocolBaseConditionCarModelId(),
							aTransactionId,
							protocolBaseConditionCarModelVersionTestParameter.getCarModelVersionId(),
							aProtocolBaseConditionCarModelItemOTO.getChangeTimestamp());

					BCiCarModelVersionBrowseViewOTO protocolBaseConditionCarModelVersionBrowseViewOTO = protocolBaseConditionFacade.getProtocolBaseConditionCarModelVersionBrowseView(
							aProtocolBaseConditionCarModelItemOTO.getProtocolBaseConditionCarModelId(),
							aTransactionId,
							BCsFilterUtils.createFilter());
					BCiCarModelVersionItemOTO carModelVersionItemOTO = protocolBaseConditionCarModelVersionBrowseViewOTO.getData().stream().filter(
							e -> BCsObjectUtils.objectsEqual(
									e.getCarModelVersionId(),
									protocolBaseConditionCarModelVersionTestParameter.getCarModelVersionId())).findFirst().orElse(null);
					Assert.assertNotNull(carModelVersionItemOTO);
					Assert.assertTrue(carModelVersionItemOTO.isDefaultVersion());

				},
				aProtocolBaseConditionCarModelItemOTO -> {
					Assert.assertNotNull(aProtocolBaseConditionCarModelItemOTO);
					Assert.assertEquals(
							aProtocolBaseConditionCarModelItemOTO.getDefaultCarModelVersionId(),
							protocolBaseConditionCarModelVersionTestParameter.getCarModelVersionId());

				},
				protocolBaseConditionCarModelVersionTestParameter.getExpectedExceptions().getExpectedModificationException());
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#getAvailableProtocolBaseConditionStateList(BCcDataId)}
	 */
	@Test
	public void testAvailableProtocolBaseConditionStateList() {
		BCiProtocolBaseConditionTestParameter protocolBaseConditionTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionTestParameter();
		List<BCnProtocolBaseConditionState> protocolBaseConditionStateList = protocolBaseConditionFacade.getAvailableProtocolBaseConditionStateList(
				protocolBaseConditionTestParameter.getProtocolBaseConditionId());
		Assert.assertNotNull(protocolBaseConditionStateList);
		Assert.assertFalse(protocolBaseConditionStateList.isEmpty());
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#getAvailablePromoCodeList(BCcDataId, BCcDataId, BCcDataId, Date, Date)}
	 */
	@Test
	public void testAvailablePromoCodeList() {

		BCiProtocolBaseConditionTestParameter protocolBaseConditionTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionTestParameter();

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> result = BCsAssert.assertMethodCall(
				() -> protocolBaseConditionFacade.getAvailablePromoCodeList(
						protocolBaseConditionTestParameter.getMarketId(),
						protocolBaseConditionTestParameter.getMandantId(),
						null,
						currentDate,
						currentDate
				),
				protocolBaseConditionTestParameter.getExpectedExceptions().getExpectedAvailablePromoCodeListException());

		if (result.isTestSkipped()) {
			return;
		}

		List<BCiKeyValueOTO<BCcDataId, String>> availablePromoCodeList = result.getResult();

		Assert.assertNotNull(availablePromoCodeList);
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#getAvailableProtocolTypeList(BCcDataId, BCcDataId, BCcDataId, String)}
	 */
	@Test
	public void testAvailableProtocolTypeList() {

		BCiProtocolBaseConditionTestParameter protocolBaseConditionTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionTestParameter();

		BCiMethodCallResult<List<BCiProtocolTypeKeyValueOTO>> result = BCsAssert.assertMethodCall(
				() -> protocolBaseConditionFacade.getAvailableProtocolTypeList(
						protocolBaseConditionTestParameter.getMarketId(),
						protocolBaseConditionTestParameter.getMandantId(),
						null,
						null),
				protocolBaseConditionTestParameter.getExpectedExceptions().getExpectedAvailableProtocolTypeListException());

		if (result.isTestSkipped()) {
			return;
		}

		List<BCiProtocolTypeKeyValueOTO> availableProtocolTypeList = result.getResult();

		Assert.assertNotNull(availableProtocolTypeList);
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#getAvailableCarModelSetList(BCcDataId, BCcDataId, Date, Date)}
	 */
	@Test
	public void testAvailableCarModelSetList() {

		BCiProtocolBaseConditionTestParameter protocolBaseConditionTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionTestParameter();

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCiMethodCallResult<List<BCiKeyValueOTO<BCcDataId, String>>> result = BCsAssert.assertMethodCall(
				() -> protocolBaseConditionFacade.getAvailableCarModelSetList(
						protocolBaseConditionTestParameter.getProtocolBaseConditionId(),
						protocolBaseConditionTestParameter.getProtocolTypeId(),
						currentDate,
						currentDate),
				protocolBaseConditionTestParameter.getExpectedExceptions().getExpectedAvailableProtocolTypeListException());

		if (result.isTestSkipped()) {
			return;
		}

		List<BCiKeyValueOTO<BCcDataId, String>> availableCarModelSetList = result.getResult();

		Assert.assertNotNull(availableCarModelSetList);
	}

	/**
	 * Tests {@link BCiProtocolBaseConditionFacade#getAvailableProtocolBaseConditionLeaserList(BCcDataId, String, List)}
	 */
	@Test
	public void testAvailableProtocolBaseConditionLeaserList() {

		BCiProtocolBaseConditionTestParameter protocolBaseConditionTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionTestParameter();

		List<BCiProtocolBaseConditionLeaserItemOTO> availableData = protocolBaseConditionFacade.getAvailableProtocolBaseConditionLeaserList(
				protocolBaseConditionTestParameter.getMarketId(),
				null,
				null);

		Assert.assertNotNull(availableData);
	}

	private void assertProtocolBaseConditionCarModelModificationTransactionalOperation(
			BCcDataId aProtocolBaseConditionId,
			BCcDataId aCarModelId,
			BiConsumer<BCcDataId, BCiProtocolBaseConditionCarModelItemOTO> aModifier,
			Consumer<BCiProtocolBaseConditionCarModelItemOTO> aAsserter,
			Class<?> aExpectedException) {

		boolean isSuccess = assertProtocolBaseConditionCarModelTransactionalOperation(aDataId -> {

			BCiProtocolBaseConditionCarModelBrowseViewOTO protocolBaseConditionCarModelBrowseViewOTO = protocolBaseConditionFacade.getProtocolBaseConditionCarModelBrowseView(
					aProtocolBaseConditionId,
					aDataId,
					BCsFilterUtils.createFilter());
			Assert.assertNotNull(protocolBaseConditionCarModelBrowseViewOTO);

			BCiProtocolBaseConditionCarModelItemOTO protocolBaseConditionCarModelItemOTO = protocolBaseConditionCarModelBrowseViewOTO.getData()
					.stream().filter(e -> BCsObjectUtils.objectsEqual(e.getCarModelId(), aCarModelId))
					.findFirst()
					.orElse(null);

			BCiMethodCallResult<Void> methodCallResult = BCsAssert.assertMethodCall(() -> aModifier.accept(
					aDataId,
					protocolBaseConditionCarModelItemOTO), aExpectedException);
			if (methodCallResult.isTestSkipped()) {
				return false;
			}
			protocolBaseConditionCarModelBrowseViewOTO = protocolBaseConditionFacade.getProtocolBaseConditionCarModelBrowseView(
					aProtocolBaseConditionId,
					aDataId,
					BCsFilterUtils.createFilter());

			BCiProtocolBaseConditionCarModelItemOTO resultItemOTO = protocolBaseConditionCarModelBrowseViewOTO.getData()
					.stream().filter(e -> BCsObjectUtils.objectsEqual(e.getCarModelId(), aCarModelId))
					.findFirst()
					.orElse(null);

			aAsserter.accept(resultItemOTO);

			return true;
		}, aProtocolBaseConditionId);

		if (isSuccess) {
			BCiProtocolBaseConditionCarModelBrowseViewOTO protocolBaseConditionCarModelBrowseViewOTO = protocolBaseConditionFacade.getProtocolBaseConditionCarModelBrowseView(
					aProtocolBaseConditionId,
					null,
					BCsFilterUtils.createFilter());
			Assert.assertNotNull(protocolBaseConditionCarModelBrowseViewOTO);

			BCiProtocolBaseConditionCarModelItemOTO protocolBaseConditionCarModelItemOTO = protocolBaseConditionCarModelBrowseViewOTO.getData()
					.stream().filter(e -> BCsObjectUtils.objectsEqual(e.getCarModelId(), aCarModelId))
					.findFirst()
					.orElse(null);
			aAsserter.accept(protocolBaseConditionCarModelItemOTO);
		}
	}

	private boolean assertProtocolBaseConditionCarModelTransactionalOperation(
			Function<BCcDataId, Boolean> aTransactionOperation,
			BCcDataId aProtocolBaseConditionId) {

		BCiProtocolBaseConditionCarModelTestParameter protocolBaseConditionCarModelTestParameter = protocolBaseConditionFacadeTestParameter.getProtocolBaseConditionCarModelTestParameter();

		BCiMethodCallResult<BCiStartTransactionResultOTO> startTransactionMethodCall = BCsAssert.assertMethodCall(
				() -> protocolBaseConditionFacade.startProtocolBaseConditionCarModelTransaction(
						aProtocolBaseConditionId),
				protocolBaseConditionCarModelTestParameter.getExpectedExceptions().getExpectedProtocolBaseConditionCarModelDataModificationException());

		if (startTransactionMethodCall.isTestSkipped()) {
			return false;
		}

		BCiStartTransactionResultOTO resultOTO = startTransactionMethodCall.getResult();
		Assert.assertNotNull(resultOTO);
		Assert.assertNotNull(resultOTO.getTransactionId());

		BCcDataId transactionId = resultOTO.getTransactionId();

		Boolean result = aTransactionOperation.apply(transactionId);
		if (!Boolean.TRUE.equals(result)) {
			return false;
		}

		BCiMethodCallResult<Void> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolBaseConditionFacade.commitProtocolBaseConditionCarModelTransaction(
						aProtocolBaseConditionId, transactionId),
				protocolBaseConditionCarModelTestParameter.getExpectedExceptions().getExpectedProtocolBaseConditionCarModelDataModificationException());

		if (methodCallResult.isTestSkipped()) {
			return false;
		}
		return true;
	}
}
