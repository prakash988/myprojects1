package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.lang3.tuple.Pair;
import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiBigDecimalCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiIntegerCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.discount.BCiProtocolCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.discount.BCiProtocolCarModelOptionTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.discount.BCiProtocolCarModelTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.discount.BCiProtocolCarModelVersionTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.discount.BCiProtocolDiscountFacadeTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.discount.BCiProtocolDiscountTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.discount.BCsProtocolDiscountFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelAttributeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCcgdCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelAttributeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelAttributeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelYearAttributeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiAvailableProtocolBaseConditionCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.condition.BCiProtocolBaseConditionCarModelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelModificationInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelStartTransactionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolDiscountDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCnProtocolCarModelRemovalType;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyCarModelDetailOTO;

/**
 * <p>
 * Title: {@link BCtcProtocolDiscountFacadeTest}
 * </p>
 * <p>
 * Description: protocol discount facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/19/2020 3:08 AM
 */
public class BCtcProtocolDiscountFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiProtocolDiscountFacade protocolDiscountFacade;

	private final BCiProtocolDiscountFacadeTestParameter protocolDiscountFacadeTestParameter;

	/**
	 * Constructs {@link BCtcProtocolDiscountFacadeTest}
	 *
	 * @param aProtocolDiscountFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsProtocolDiscountFacadeTestParameterProvider.class)
	public BCtcProtocolDiscountFacadeTest(BCiProtocolDiscountFacadeTestParameter aProtocolDiscountFacadeTestParameter) {
		super();
		protocolDiscountFacadeTestParameter = aProtocolDiscountFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return protocolDiscountFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiProtocolDiscountFacade#getProtocolDiscountData(BCcDataId)}
	 */
	@Test
	public void testGetProtocolDiscountData() {

		BCiProtocolDiscountTestParameter protocolDiscountTestParameter = protocolDiscountFacadeTestParameter.getProtocolDiscountTestParameter();

		BCiMethodCallResult<BCiProtocolDiscountDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> {
					BCiProtocolDiscountDataOTO protocolDiscountDataOTO = protocolDiscountFacade.getProtocolDiscountData(
							protocolDiscountTestParameter.getProtocolId());
					return protocolDiscountDataOTO;
				},
				protocolDiscountTestParameter.getExpectedExceptions().getExpectedProtocolDiscountDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolDiscountDataOTO protocolDiscountDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(protocolDiscountDataOTO);
	}

	/**
	 * Tests {@link BCiProtocolDiscountFacade#getProtocolCarModelBrowseView(BCcDataId, Date, BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetProtocolCarModelBrowseView() {

		BCiProtocolCarModelTestParameter protocolCarModelTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelTestParameter();

		testBrowseViewMethod(
				(e) -> protocolDiscountFacade.getProtocolCarModelBrowseView(protocolCarModelTestParameter.getProtocolId(), null, null, e),
				protocolCarModelTestParameter.getProtocolCarModelFilterCondition(),
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.VALID_SINCE,
				protocolCarModelTestParameter.getExpectedProtocolCarModelCount(),
				protocolCarModelTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolDiscountFacade#getProtocolCarModelBrowseExportAsyncProcess(BCcDataId, Date, BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetProtocolCarModelBrowseExportAsyncProcess() {

		BCiProtocolCarModelTestParameter protocolCarModelTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelTestParameter();

		testBrowseExportAsyncMethod(
				(e) -> protocolDiscountFacade.getProtocolCarModelBrowseExportAsyncProcess(
						protocolCarModelTestParameter.getProtocolId(),
						null,
						null,
						e),
				protocolCarModelTestParameter.getProtocolCarModelFilterCondition(),
				Arrays.asList(
						BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.PROTOCOL_CAR_MODEL_ID,
						BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.CAR_COUNT,
						BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.DISCOUNT,
						BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.VALID_SINCE,
						BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.VALID_UNTIL),
				protocolCarModelTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolDiscountFacade#modifyProtocolCarModelCarCount(BCcDataId, BCcDataId, Integer, Long, BCiDataFilterITO)}
	 */
	@Test
	public void testModifyProtocolCarModelCarCount() {

		modifyProtocolCarModelWithRollback(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.CAR_COUNT,
				false,
				BCiProtocolCarModelItemOTO::getCarCount,
				BCiIntegerCellValueOTO::getMinValue,
				(aProtocolCarModelId, aTransactionId, aModifyValue, aChangeTimestamp, aDataFilter) -> protocolDiscountFacade.modifyProtocolCarModelCarCount(
						aProtocolCarModelId,
						aTransactionId,
						aModifyValue,
						aChangeTimestamp,
						aDataFilter),
				protocolDiscountFacadeTestParameter.getProtocolCarModelTestParameter().getExpectedExceptions().getExpectedProtocolCarModelCarCountModificationException());

		modifyProtocolCarModelWithCommit(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.CAR_COUNT,
				true,
				BCiProtocolCarModelItemOTO::getCarCount,
				BCiIntegerCellValueOTO::getMinValue,
				(aProtocolCarModelId, aTransactionId, aModifyValue, aChangeTimestamp, aDataFilter) -> protocolDiscountFacade.modifyProtocolCarModelCarCount(
						aProtocolCarModelId,
						aTransactionId,
						aModifyValue,
						aChangeTimestamp,
						aDataFilter),
				protocolDiscountFacadeTestParameter.getProtocolCarModelTestParameter().getExpectedExceptions().getExpectedProtocolCarModelCarCountModificationException());
	}

	/**
	 * Tests {@link BCiProtocolDiscountFacade#modifyProtocolCarModelDiscount(BCcDataId, BCcDataId, BigDecimal, Long, BCiDataFilterITO)}
	 */
	@Test
	public void testModifyProtocolCarModelDiscount() {

		modifyProtocolCarModelWithRollback(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.DISCOUNT,
				false,
				BCiProtocolCarModelItemOTO::getDiscount,
				BCiBigDecimalCellValueOTO::getMinValue,
				(aProtocolCarModelId, aTransactionId, aModifyValue, aChangeTimestamp, aDataFilter) -> protocolDiscountFacade.modifyProtocolCarModelDiscount(
						aProtocolCarModelId,
						aTransactionId,
						aModifyValue,
						aChangeTimestamp,
						aDataFilter),
				protocolDiscountFacadeTestParameter.getProtocolCarModelTestParameter().getExpectedExceptions().getExpectedProtocolCarModelDiscountModificationException());

		modifyProtocolCarModelWithCommit(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.DISCOUNT,
				true,
				BCiProtocolCarModelItemOTO::getDiscount,
				BCiBigDecimalCellValueOTO::getMinValue,
				(aProtocolCarModelId, aTransactionId, aModifyValue, aChangeTimestamp, aDataFilter) -> protocolDiscountFacade.modifyProtocolCarModelDiscount(
						aProtocolCarModelId,
						aTransactionId,
						aModifyValue,
						aChangeTimestamp,
						aDataFilter),
				protocolDiscountFacadeTestParameter.getProtocolCarModelTestParameter().getExpectedExceptions().getExpectedProtocolCarModelDiscountModificationException());

	}

	/**
	 * Tests {@link BCiProtocolDiscountFacade#modifyProtocolCarModelDiscountType(BCcDataId, BCcDataId, com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType, Long, BCiDataFilterITO)}}
	 */
	@Test
	public void testModifyProtocolCarModelDiscountType() {

		modifyProtocolCarModelWithRollback(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.DISCOUNT_TYPE,
				false,
				BCiProtocolCarModelItemOTO::getDiscountType,
				aDiscountTypeCellValueOTO -> BCnDiscountType.DISCOUNT_WITH_OPTIONS,
				(aProtocolCarModelId, aTransactionId, aModifyValue, aChangeTimestamp, aDataFilter) -> protocolDiscountFacade.modifyProtocolCarModelDiscountType(
						aProtocolCarModelId,
						aTransactionId,
						aModifyValue,
						aChangeTimestamp,
						aDataFilter),
				protocolDiscountFacadeTestParameter.getProtocolCarModelTestParameter().getExpectedExceptions().getExpectedProtocolCarModelDiscountTypeModificationException());

		modifyProtocolCarModelWithCommit(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.DISCOUNT_TYPE,
				true,
				BCiProtocolCarModelItemOTO::getDiscountType,
				aDiscountTypeCellValueOTO -> BCnDiscountType.DISCOUNT_WITH_OPTIONS,
				(aProtocolCarModelId, aTransactionId, aModifyValue, aChangeTimestamp, aDataFilter) -> protocolDiscountFacade.modifyProtocolCarModelDiscountType(
						aProtocolCarModelId,
						aTransactionId,
						aModifyValue,
						aChangeTimestamp,
						aDataFilter),
				protocolDiscountFacadeTestParameter.getProtocolCarModelTestParameter().getExpectedExceptions().getExpectedProtocolCarModelDiscountTypeModificationException());
	}

	/**
	 * Tests {@link BCiProtocolDiscountFacade#modifyProtocolCarModelDealerRestMargin(BCcDataId, BCcDataId, BigDecimal, Long, BCiDataFilterITO)}}
	 */
	@Test
	public void testModifyProtocolCarModelDealerRestMargin() {

		modifyProtocolCarModelWithRollback(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.DEALER_REST_MARGIN,
				false,
				BCiProtocolCarModelItemOTO::getDealerRestMargin,
				BCiBigDecimalCellValueOTO::getMinValue,
				(aProtocolCarModelId, aTransactionId, aModifyValue, aChangeTimestamp, aDataFilter) -> protocolDiscountFacade.modifyProtocolCarModelDealerRestMargin(
						aProtocolCarModelId,
						aTransactionId,
						aModifyValue,
						aChangeTimestamp,
						aDataFilter),
				protocolDiscountFacadeTestParameter.getProtocolCarModelTestParameter().getExpectedExceptions().getExpectedProtocolCarModelDealerRestMarginModificationException());

		modifyProtocolCarModelWithCommit(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.DEALER_REST_MARGIN,
				true,
				BCiProtocolCarModelItemOTO::getDealerRestMargin,
				BCiBigDecimalCellValueOTO::getMinValue,
				(aProtocolCarModelId, aTransactionId, aModifyValue, aChangeTimestamp, aDataFilter) -> protocolDiscountFacade.modifyProtocolCarModelDealerRestMargin(
						aProtocolCarModelId,
						aTransactionId,
						aModifyValue,
						aChangeTimestamp,
						aDataFilter),
				protocolDiscountFacadeTestParameter.getProtocolCarModelTestParameter().getExpectedExceptions().getExpectedProtocolCarModelDealerRestMarginModificationException());
	}

	/**
	 * Tests {@link BCiProtocolDiscountFacade#modifyProtocolCarModelDealerRestMarginAmount(BCcDataId, BCcDataId, BigDecimal, Long, BCiDataFilterITO)}}
	 */
	@Test
	public void testModifyProtocolCarModelDealerRestMarginAmount() {

		modifyProtocolCarModelWithRollback(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.DEALER_REST_MARGIN_AMOUNT,
				false,
				BCiProtocolCarModelItemOTO::getDealerRestMarginAmount,
				BCiBigDecimalCellValueOTO::getMinValue,
				(aProtocolCarModelId, aTransactionId, aModifyValue, aChangeTimestamp, aDataFilter) -> protocolDiscountFacade.modifyProtocolCarModelDealerRestMarginAmount(
						aProtocolCarModelId,
						aTransactionId,
						aModifyValue,
						aChangeTimestamp,
						aDataFilter),
				protocolDiscountFacadeTestParameter.getProtocolCarModelTestParameter().getExpectedExceptions().getExpectedProtocolCarModelDealerRestMarginAmountModificationException());

		modifyProtocolCarModelWithCommit(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.DEALER_REST_MARGIN_AMOUNT,
				true,
				BCiProtocolCarModelItemOTO::getDealerRestMarginAmount,
				BCiBigDecimalCellValueOTO::getMinValue,
				(aProtocolCarModelId, aTransactionId, aModifyValue, aChangeTimestamp, aDataFilter) -> protocolDiscountFacade.modifyProtocolCarModelDealerRestMarginAmount(
						aProtocolCarModelId,
						aTransactionId,
						aModifyValue,
						aChangeTimestamp,
						aDataFilter),
				protocolDiscountFacadeTestParameter.getProtocolCarModelTestParameter().getExpectedExceptions().getExpectedProtocolCarModelDealerRestMarginAmountModificationException());
	}

	/**
	 * Tests {@link BCiProtocolDiscountFacade#modifyProtocolCarModelCarModelComment(BCcDataId, BCcDataId, String, Long, BCiDataFilterITO)}
	 */
	@Test
	public void testModifyProtocolCarModelCarModelComment() {
		modifyProtocolCarModelWithRollback(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.CAR_MODEL_COMMENT,
				false,
				BCiProtocolCarModelItemOTO::getCarModelComment,
				a -> "new car model comment",
				(aProtocolCarModelId, aTransactionId, aModifyValue, aChangeTimestamp, aDataFilter) -> protocolDiscountFacade.modifyProtocolCarModelCarModelComment(
						aProtocolCarModelId,
						aTransactionId,
						aModifyValue,
						aChangeTimestamp,
						aDataFilter),
				protocolDiscountFacadeTestParameter.getProtocolCarModelTestParameter().getExpectedExceptions().getExpectedProtocolCarModelCarModelCommentModificationException());

		modifyProtocolCarModelWithCommit(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.CAR_MODEL_COMMENT,
				false,
				BCiProtocolCarModelItemOTO::getCarModelComment,
				a -> "new car model comment",
				(aProtocolCarModelId, aTransactionId, aModifyValue, aChangeTimestamp, aDataFilter) -> protocolDiscountFacade.modifyProtocolCarModelCarModelComment(
						aProtocolCarModelId,
						aTransactionId,
						aModifyValue,
						aChangeTimestamp,
						aDataFilter),
				protocolDiscountFacadeTestParameter.getProtocolCarModelTestParameter().getExpectedExceptions().getExpectedProtocolCarModelCarModelCommentModificationException());
	}

	/**
	 * Tests {@link BCiProtocolDiscountFacade#modifyProtocolCarModelPremiumComment(BCcDataId, BCcDataId, String, Long, BCiDataFilterITO)}
	 */
	@Test
	public void testModifyProtocolCarModelPremiumComment() {
		modifyProtocolCarModelWithRollback(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.PREMIUM_COMMENT,
				false,
				BCiProtocolCarModelItemOTO::getPremiumComment,
				a -> "new premium comment",
				(aProtocolCarModelId, aTransactionId, aModifyValue, aChangeTimestamp, aDataFilter) -> protocolDiscountFacade.modifyProtocolCarModelPremiumComment(
						aProtocolCarModelId,
						aTransactionId,
						aModifyValue,
						aChangeTimestamp,
						aDataFilter),
				protocolDiscountFacadeTestParameter.getProtocolCarModelTestParameter().getExpectedExceptions().getExpectedProtocolCarModelPremiumCommentModificationException());

		modifyProtocolCarModelWithCommit(
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.PREMIUM_COMMENT,
				false,
				BCiProtocolCarModelItemOTO::getPremiumComment,
				a -> "new premium comment",
				(aProtocolCarModelId, aTransactionId, aModifyValue, aChangeTimestamp, aDataFilter) -> protocolDiscountFacade.modifyProtocolCarModelPremiumComment(
						aProtocolCarModelId,
						aTransactionId,
						aModifyValue,
						aChangeTimestamp,
						aDataFilter),
				protocolDiscountFacadeTestParameter.getProtocolCarModelTestParameter().getExpectedExceptions().getExpectedProtocolCarModelPremiumCommentModificationException());
	}

	private BCiProtocolCarModelItemOTO resolveProtocolCarModelItemOTO(
			BCcDataId aProtocolId,
			BCcDataId aTransactionId,
			BCcDataId aProtocolCarModelId,
			Date aReferenceDate,
			Date aValidSince,
			String aCarModelCode,
			boolean aIsSplitExpected,
			boolean aIsRecordExpected,
			BCiDataFilterITO<?> aFilter) {

		BCiProtocolCarModelBrowseViewOTO protocolCarModelBrowseView = protocolDiscountFacade.getProtocolCarModelBrowseView(
				aProtocolId,
				aReferenceDate,
				aTransactionId,
				aFilter);

		List<BCiProtocolCarModelItemOTO> protocolCarModelList = protocolCarModelBrowseView.getData();

		Optional<BCiProtocolCarModelItemOTO> protocolCarModelItem;
		if (aIsSplitExpected) {
			protocolCarModelItem = protocolCarModelList.stream().filter(
					item -> BCsObjectUtils.objectsEqual(item.getCarModelCode(), aCarModelCode)
							&& BCsObjectUtils.objectsEqual(item.getValidSince(), aValidSince)).findFirst();
		}
		else {
			protocolCarModelItem = protocolCarModelList.stream().filter(
					item -> BCsObjectUtils.objectsEqual(item.getProtocolCarModelId(), aProtocolCarModelId)).findFirst();
		}
		Assert.assertEquals(protocolCarModelItem.isPresent(), aIsRecordExpected);

		return protocolCarModelItem.orElse(null);
	}

	private <S, T extends BCiCellValueOTO<S>> void modifyProtocolCarModel(
			String aField,
			boolean aIsSplitExpected,
			Function<BCiProtocolCarModelItemOTO, T> aGetCell,
			Function<T, S> aGetNewValue,
			BCiModifyProtocolCarModelMethod<S> aModifyMethod,
			BiConsumer<BCcDataId, BCcDataId> aCommitRollbackFunction,
			BiFunction<S, S, S> aValueAfterCommitRollback,
			Class<?> aExpectedModifyProtocolCarModelException) {
		BCiProtocolCarModelTestParameter protocolCarModelTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelTestParameter();

		BCcDataId protocolId = protocolCarModelTestParameter.getProtocolId();
		BCcDataId protocolCarModelId = protocolCarModelTestParameter.getProtocolCarModelId();
		if (protocolCarModelId == null) {
			return;
		}
//---------------------------------- TRANSACTION

		BCiProtocolCarModelStartTransactionResultOTO protocolCarModelStartTransactionResultOTO = startProtocolCarModelTransaction(protocolId);
		if (protocolCarModelStartTransactionResultOTO == null) {
			return;
		}
		BCcDataId transactionId = protocolCarModelStartTransactionResultOTO.getTransactionId();
//----------------------------------- protocolCarModelItemOTO
		BCigdDataFilterITO<?> emptyFilter = BCsFilterUtils.createFilter();
		BCiProtocolCarModelItemOTO protocolCarModelItemOTO = resolveProtocolCarModelItemOTO(
				protocolId,
				transactionId,
				protocolCarModelId,
				null,
				null,
				null,
				false,
				true,
				emptyFilter);

		String carModelCode = protocolCarModelItemOTO.getCarModelCode();

		T cellValueOTO = aGetCell.apply(protocolCarModelItemOTO);
		S originalValue = cellValueOTO.getValue();
		S newValue = aGetNewValue.apply(cellValueOTO);
//----------------------------------- MODIFY
		BCiMethodCallResult<BCiProtocolCarModelModificationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() ->
						aModifyMethod.modify(
								protocolCarModelItemOTO.getProtocolCarModelId(),
								transactionId,
								newValue,
								cellValueOTO.getChangeTimestamp(),
								emptyFilter),
				aExpectedModifyProtocolCarModelException);

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO = methodCallResult.getResult();
		Assert.assertNotNull(protocolCarModelModificationResultOTO);
//----------------------------------- FILTER
		BCcFilterBinaryCondition<S> originalCondition = BCsFilterUtils.createCondition(
				aField,
				BCnComparisonOperator.EQUALS,
				newValue);

		BCigdDataFilterITO<Object> filter = BCsFilterUtils.createFilter(originalCondition);
//----------------------------------- BROWSE VIEW WITH FILTER

		BCiProtocolCarModelModificationInfoOTO protocolCarModelModificationInfo = protocolCarModelStartTransactionResultOTO.getProtocolCarModelModificationInfo();
		Date newValidSince = protocolCarModelModificationInfo.getNewValidSince();

		BCiProtocolCarModelItemOTO protocolCarModelAfterModificationItemOTO = resolveProtocolCarModelItemOTO(
				protocolId,
				transactionId,
				protocolCarModelId,
				null,
				newValidSince,
				carModelCode,
				aIsSplitExpected,
				true,
				filter);
		Assert.assertNotNull(protocolCarModelAfterModificationItemOTO);

		S cellValue = aGetCell.apply(protocolCarModelAfterModificationItemOTO).getValue();
		enhancedAssertEquals(cellValue, newValue);

//----------------------------------- COMMIT ROLLBACK
		S value = aValueAfterCommitRollback.apply(originalValue, newValue);

		BCcFilterBinaryCondition<S> condition = BCsFilterUtils.createCondition(
				aField,
				value == null ? BCnComparisonOperator.IS_NULL : BCnComparisonOperator.EQUALS,
				value);

		BCigdDataFilterITO<Object> dataFilter = BCsFilterUtils.createFilter(condition);

		aCommitRollbackFunction.accept(protocolId, transactionId);
		BCiProtocolCarModelItemOTO protocolCarModelAfterCommitRollback = resolveProtocolCarModelItemOTO(
				protocolId,
				null,
				protocolCarModelId,
				null,
				newValidSince,
				carModelCode,
				aIsSplitExpected,
				true,
				dataFilter);
		Assert.assertNotNull(protocolCarModelAfterCommitRollback);
		enhancedAssertEquals(
				aGetCell.apply(protocolCarModelAfterCommitRollback).getValue(),
				value);
	}

	private <S, T extends BCiCellValueOTO<S>> void modifyProtocolCarModelWithCommit(
			String aField,
			boolean aIsSplitExpected,
			Function<BCiProtocolCarModelItemOTO, T> aGetCell,
			Function<T, S> aGetNewValue,
			BCiModifyProtocolCarModelMethod<S> aModifyMethod,
			Class<?> aExpectedModifyProtocolCarModelException) {

		modifyProtocolCarModel(aField, aIsSplitExpected, aGetCell, aGetNewValue, aModifyMethod,
				(protocolId, transactionId) -> protocolDiscountFacade.commitProtocolCarModelTransaction(protocolId, transactionId),
				(originalValue, newValue) -> newValue,
				aExpectedModifyProtocolCarModelException);
	}

	private <S, T extends BCiCellValueOTO<S>> void modifyProtocolCarModelWithRollback(
			String aField,
			boolean aIsSplitExpected,
			Function<BCiProtocolCarModelItemOTO, T> aGetCell,
			Function<T, S> aGetNewValue,
			BCiModifyProtocolCarModelMethod<S> aModifyMethod,
			Class<?> aExpectedModifyProtocolCarModelException) {

		modifyProtocolCarModel(aField, aIsSplitExpected, aGetCell, aGetNewValue, aModifyMethod,
				(protocolId, transactionId) -> protocolDiscountFacade.rollbackProtocolCarModelTransaction(protocolId, transactionId),
				(originalValue, newValue) -> originalValue,
				aExpectedModifyProtocolCarModelException);
	}

	private interface BCiModifyProtocolCarModelMethod<T> {
		/**
		 * @param aProtocolCarModelId protocol car model id
		 * @param aTransactionId transaction id
		 * @param aModifyValue modify value
		 * @param aChangeTimestamp change timestamp
		 * @param aDataFilter data filter
		 * @return protocol car model modification
		 */
		BCiProtocolCarModelModificationResultOTO modify(
				BCcDataId aProtocolCarModelId,
				BCcDataId aTransactionId,
				T aModifyValue,
				Long aChangeTimestamp,
				BCiDataFilterITO<?> aDataFilter);
	}

	/**
	 * Tests {@link BCiProtocolDiscountFacade#getCarModelDetail(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetCarModelDetail() {
		BCiProtocolCarModelTestParameter protocolCarModelTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelTestParameter();

		BCcDataId protocolCarModelId = protocolCarModelTestParameter.getProtocolCarModelId();
		if (protocolCarModelId == null) {
			return;
		}

		BCiMethodCallResult<BCiCarModelDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolDiscountFacade.getCarModelDetail(
						protocolCarModelId,
						null),
				protocolCarModelTestParameter.getExpectedExceptions().getExpectedViewCarModelDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCarModelDetailOTO carModelDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(carModelDetailOTO);
	}

	/**
	 * Tests {@link BCiProtocolDiscountFacade#getCarModelDetailForNew(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetCarModelDetailForNew() {
		BCiProtocolCarModelTestParameter protocolCarModelTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelTestParameter();

		BCiProtocolCarModelStartTransactionResultOTO protocolCarModelStartTransactionResultOTO = startProtocolCarModelTransaction(
				protocolCarModelTestParameter.getProtocolId());
		if (protocolCarModelStartTransactionResultOTO == null) {
			return;
		}

		BCiMethodCallResult<BCiCarModelDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolDiscountFacade.getCarModelDetailForNew(
						protocolCarModelTestParameter.getProtocolId(),
						protocolCarModelStartTransactionResultOTO.getTransactionId()),
				protocolCarModelTestParameter.getExpectedExceptions().getExpectedViewCarModelDetailForNewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiCarModelDetailOTO carModelDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(carModelDetailOTO);
	}

	/**
	 * Tests {@link BCiProtocolDiscountFacade#createCarModel(BCcDataId, BCcDataId, BCiCarModelITO)}
	 */
	@Test
	public void testCreateCarModel() {

		BCiProtocolCarModelTestParameter protocolCarModelTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelTestParameter();

		BCiProtocolCarModelStartTransactionResultOTO protocolCarModelStartTransactionResultOTO = startProtocolCarModelTransaction(
				protocolCarModelTestParameter.getProtocolId());
		if (protocolCarModelStartTransactionResultOTO == null) {
			return;
		}

		BCiMethodCallResult<BCiCarModelDetailOTO> carModelDetailForNewResult = BCsAssert.assertMethodCall(
				() -> protocolDiscountFacade.getCarModelDetailForNew(
						protocolCarModelTestParameter.getProtocolId(),
						protocolCarModelStartTransactionResultOTO.getTransactionId()),
				protocolCarModelTestParameter.getExpectedExceptions().getExpectedViewCarModelDetailForNewException());

		if (carModelDetailForNewResult.isTestSkipped()) {
			return;
		}

		BCiCarModelDetailOTO carModelDetailForNew = carModelDetailForNewResult.getResult();

		BCiCarModelITO carModelITO = getCarModelITO(
				carModelDetailForNew,
				BCsFacadeTestUtils.createExternalCarLineId(2L),
				"test car model name",
				"VP");

		BCiMethodCallResult<BCiProtocolCarModelModificationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolDiscountFacade.createCarModel(
						protocolCarModelTestParameter.getProtocolId(),
						protocolCarModelStartTransactionResultOTO.getTransactionId(),
						carModelITO),
				protocolCarModelTestParameter.getExpectedExceptions().getExpectedCarModelCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolCarModelModificationResultOTO carModelModificationResult = methodCallResult.getResult();
		Assert.assertNotNull(carModelModificationResult);
	}

	private BCcgdCarModelAttributeITO getCarModelAttributeITO(BCiCarModelAttributeOTO aCarModelAttributeOTO) {
		if (aCarModelAttributeOTO == null) {
			return null;
		}

		List<String> carModelAttributeValueList = aCarModelAttributeOTO.getValueList().stream()
				.map(BCiKeyValueOTO::getId).collect(Collectors.toList());
		BCcgdCarModelAttributeITO carModelAttributeITO = new BCcgdCarModelAttributeITO();
		carModelAttributeITO.setCarModelAttributeAssignmentType(aCarModelAttributeOTO.getCarModelAttributeAssignmentType());
		carModelAttributeITO.setValueList(carModelAttributeValueList);

		return carModelAttributeITO;
	}

	/**
	 * Tests {@link BCiProtocolDiscountFacade#modifyCarModel(BCcDataId, BCcDataId, Long, BCiCarModelITO, Long, BCiDataFilterITO)}
	 */
	@Test
	public void testModifyCarModel() {
		BCiProtocolCarModelTestParameter protocolCarModelTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelTestParameter();

		BCiProtocolCarModelStartTransactionResultOTO protocolCarModelStartTransactionResultOTO = startProtocolCarModelTransaction(
				protocolCarModelTestParameter.getProtocolId());
		if (protocolCarModelStartTransactionResultOTO == null) {
			return;
		}

		BCiMethodCallResult<BCiCarModelDetailOTO> carModelDetailForNewResult = BCsAssert.assertMethodCall(
				() -> protocolDiscountFacade.getCarModelDetailForNew(
						protocolCarModelTestParameter.getProtocolId(),
						protocolCarModelStartTransactionResultOTO.getTransactionId()),
				protocolCarModelTestParameter.getExpectedExceptions().getExpectedViewCarModelDetailForNewException());

		if (carModelDetailForNewResult.isTestSkipped()) {
			return;
		}

		BCiCarModelDetailOTO carModelDetailForNew = carModelDetailForNewResult.getResult();

		BCiCarModelITO carModelITO = getCarModelITO(
				carModelDetailForNew,
				BCsFacadeTestUtils.createExternalCarLineId(2L),
				"test car model name",
				"VP");

		BCiMethodCallResult<BCiProtocolCarModelModificationResultOTO> result = BCsAssert.assertMethodCall(
				() -> protocolDiscountFacade.createCarModel(
						protocolCarModelTestParameter.getProtocolId(),
						protocolCarModelStartTransactionResultOTO.getTransactionId(),
						carModelITO),
				protocolCarModelTestParameter.getExpectedExceptions().getExpectedCarModelCreationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiProtocolCarModelModificationResultOTO createCarModelResult = result.getResult();

		BCiMethodCallResult<BCiCarModelDetailOTO> carModelDetailResult = BCsAssert.assertMethodCall(
				() -> protocolDiscountFacade.getCarModelDetail(
						createCarModelResult.getCurrentProtocolCarModelItem().getProtocolCarModelId(),
						protocolCarModelStartTransactionResultOTO.getTransactionId()),
				protocolCarModelTestParameter.getExpectedExceptions().getExpectedViewCarModelDetailForNewException());

		if (carModelDetailResult.isTestSkipped()) {
			return;
		}

		BCiCarModelDetailOTO carModelDetail = carModelDetailResult.getResult();

		BCigdDataFilterITO<?> emptyFilter = BCsFilterUtils.createFilter();

		BCiCarModelITO carModelITO2 = getCarModelITO(
				carModelDetail,
				BCsFacadeTestUtils.createExternalCarLineId(3L),
				"test car model name new",
				"VP");

		BCiProtocolCarModelItemOTO currentProtocolCarModelItemOTO = createCarModelResult.getCurrentProtocolCarModelItem();

		BCiMethodCallResult<BCiProtocolCarModelModificationResultOTO> modifyCarModelResult = BCsAssert.assertMethodCall(
				() -> protocolDiscountFacade.modifyCarModel(
						currentProtocolCarModelItemOTO.getProtocolCarModelId(),
						protocolCarModelStartTransactionResultOTO.getTransactionId(),
						currentProtocolCarModelItemOTO.getCarCount().getChangeTimestamp(),
						carModelITO2,
						carModelDetail.getChangeTimestamp(),
						emptyFilter),
				protocolCarModelTestParameter.getExpectedExceptions().getExpectedCarModelModificationException());

		if (modifyCarModelResult.isTestSkipped()) {
			return;
		}

		BCiProtocolCarModelModificationResultOTO carModelModificationResult = modifyCarModelResult.getResult();
		Assert.assertNotNull(carModelModificationResult);
	}

	private BCiCarModelITO getCarModelITO(
			BCiCarModelDetailOTO aCarModelDetailForNew,
			BCcDataId aDefaultCarLineId,
			String aDefaultCarName,
			String aDefaultCarUtilization) {

		BCiCarModelAttributeITO carBodyITO = getCarModelAttributeITO(aCarModelDetailForNew.getCarBody());
		BCiCarModelAttributeITO carCountryITO = getCarModelAttributeITO(aCarModelDetailForNew.getCarCountry());
		BCiCarModelAttributeITO carCustomerSegmentITO = getCarModelAttributeITO(aCarModelDetailForNew.getCarCustomerSegment());
		BCiCarModelAttributeITO carDesignITO = getCarModelAttributeITO(aCarModelDetailForNew.getCarDesign());
		BCiCarModelAttributeITO carEngineITO = getCarModelAttributeITO(aCarModelDetailForNew.getCarEngine());
		BCiCarModelAttributeITO carFuelITO = getCarModelAttributeITO(aCarModelDetailForNew.getCarFuel());
		BCiCarModelAttributeITO carGearBoxITO = getCarModelAttributeITO(aCarModelDetailForNew.getCarGearBox());
		BCiCarModelAttributeITO commercialCarModelITO = getCarModelAttributeITO(aCarModelDetailForNew.getCommercialCarModel());
		BCiCarModelAttributeITO commercialCarModelVersionITO = getCarModelAttributeITO(aCarModelDetailForNew.getCommercialCarModelVersion());
		BCiCarModelAttributeITO logisticCarModelVersionITO = getCarModelAttributeITO(aCarModelDetailForNew.getLogisticCarModelVersion());
		BCiCarModelAttributeITO carSerieITO = getCarModelAttributeITO(aCarModelDetailForNew.getCarSerie());
		BCiCarModelAttributeITO carSpecialSerieITO = getCarModelAttributeITO(aCarModelDetailForNew.getCarSpecialSerie());

		BCiCarModelYearAttributeOTO carModelYearOTO = aCarModelDetailForNew.getCarModelYear();
		BCcgdCarModelAttributeITO carModelYearITO = new BCcgdCarModelAttributeITO();
		carModelYearITO.setCarModelAttributeAssignmentType(carModelYearOTO.getCarModelAttributeAssignmentType());
		carModelYearITO.setValueList(carModelYearOTO.getValueList());

		BCcgdCarModelITO carModelITO = new BCcgdCarModelITO();
		carModelITO.setActive(aCarModelDetailForNew.isActive());
		carModelITO.setCarBody(carBodyITO);
		carModelITO.setCarCountry(carCountryITO);
		carModelITO.setCarCustomerSegment(carCustomerSegmentITO);
		carModelITO.setCarDesign(carDesignITO);
		carModelITO.setCarEngine(carEngineITO);
		carModelITO.setCarFuel(carFuelITO);
		carModelITO.setCarGearBox(carGearBoxITO);
		carModelITO.setCommercialCarModel(commercialCarModelITO);
		carModelITO.setCommercialCarModelVersion(commercialCarModelVersionITO);
		carModelITO.setLogisticCarModelVersion(logisticCarModelVersionITO);
		carModelITO.setCarSerie(carSerieITO);
		carModelITO.setCarSpecialSerie(carSpecialSerieITO);
		carModelITO.setCarLineId(aCarModelDetailForNew.getCarLine() != null
				? aCarModelDetailForNew.getCarLine().getId() : aDefaultCarLineId);
		carModelITO.setCarModelName(
				aCarModelDetailForNew.getCarModelName() != null ? aCarModelDetailForNew.getCarModelName() : aDefaultCarName);
		carModelITO.setCarModelYear(carModelYearITO);
		carModelITO.setCarUtilization(
				aCarModelDetailForNew.getCarUtilization() != null ? aCarModelDetailForNew.getCarUtilization().getId() : aDefaultCarUtilization);
		carModelITO.setDescription(aCarModelDetailForNew.getDescription());
		carModelITO.setYear(aCarModelDetailForNew.getYear());

		return carModelITO;
	}

	/**
	 * Tests {@link BCiProtocolDiscountFacade#addCarModel(BCcDataId, BCcDataId, BCcDataId)}
	 */
	@Test
	public void testAddCarModel() {
		BCiProtocolCarModelTestParameter protocolCarModelTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelTestParameter();

		// start the transaction
		BCiProtocolCarModelStartTransactionResultOTO protocolCarModelStartTransactionResultOTO = startProtocolCarModelTransaction(
				protocolCarModelTestParameter.getProtocolId());
		if (protocolCarModelStartTransactionResultOTO == null) {
			return;
		}

		// add the record
		BCiMethodCallResult<BCiProtocolCarModelModificationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolDiscountFacade.addCarModel(
						protocolCarModelTestParameter.getProtocolId(),
						protocolCarModelTestParameter.getProtocolBaseConditionCarModelId(),
						protocolCarModelStartTransactionResultOTO.getTransactionId()),
				protocolCarModelTestParameter.getExpectedExceptions().getExpectedCarModelAddingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolCarModelModificationResultOTO addCarModelResult = methodCallResult.getResult();
		Assert.assertNotNull(addCarModelResult);

		// test that the browse view has one more record than before
		testBrowseViewMethod(
				e -> protocolDiscountFacade.getProtocolCarModelBrowseView(
						protocolCarModelTestParameter.getProtocolId(),
						null,
						protocolCarModelStartTransactionResultOTO.getTransactionId(),
						e),
				protocolCarModelTestParameter.getProtocolCarModelFilterCondition(),
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.VALID_SINCE,
				protocolCarModelTestParameter.getExpectedProtocolCarModelCount() + 1,
				protocolCarModelTestParameter.getExpectedExceptions());

		// test that the new record can be modified
		BCiMethodCallResult<BCiProtocolCarModelModificationResultOTO> modifyCarCountMethodCallResult = BCsAssert.assertMethodCall(
				() -> protocolDiscountFacade.modifyProtocolCarModelCarCount(
						addCarModelResult.getCurrentProtocolCarModelItem().getProtocolCarModelId(),
						protocolCarModelStartTransactionResultOTO.getTransactionId(),
						666,
						addCarModelResult.getCurrentProtocolCarModelItem().getChangeTimestamp(),
						BCsFilterUtils.createFilter()),
				protocolCarModelTestParameter.getExpectedExceptions().getExpectedProtocolCarModelCarCountModificationException());

		if (modifyCarCountMethodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolCarModelModificationResultOTO modifyCarCountResult = modifyCarCountMethodCallResult.getResult();
		Assert.assertNotNull(modifyCarCountResult);

		// test that the new record can be deleted
		BCiMethodCallResult<BCiProtocolCarModelModificationResultOTO> removeCarModelMethodCallResult = BCsAssert.assertMethodCall(
				() -> protocolDiscountFacade.removeCarModel(
						addCarModelResult.getCurrentProtocolCarModelItem().getProtocolCarModelId(),
						protocolCarModelStartTransactionResultOTO.getTransactionId(),
						BCnProtocolCarModelRemovalType.DELETION),
				protocolCarModelTestParameter.getExpectedExceptions().getExpectedDeletionException());

		if (modifyCarCountMethodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolCarModelModificationResultOTO removeCarModelResult = removeCarModelMethodCallResult.getResult();
		Assert.assertNotNull(removeCarModelResult);

		// test that the browse view has the original record count again
		testBrowseViewMethod(
				e -> protocolDiscountFacade.getProtocolCarModelBrowseView(
						protocolCarModelTestParameter.getProtocolId(),
						null,
						protocolCarModelStartTransactionResultOTO.getTransactionId(),
						e),
				protocolCarModelTestParameter.getProtocolCarModelFilterCondition(),
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.VALID_SINCE,
				protocolCarModelTestParameter.getExpectedProtocolCarModelCount(),
				protocolCarModelTestParameter.getExpectedExceptions());

		// test that the record can be added again after removing it
		BCiMethodCallResult<BCiProtocolCarModelModificationResultOTO> methodCallResult2 = BCsAssert.assertMethodCall(
				() -> protocolDiscountFacade.addCarModel(
						protocolCarModelTestParameter.getProtocolId(),
						protocolCarModelTestParameter.getProtocolBaseConditionCarModelId(),
						protocolCarModelStartTransactionResultOTO.getTransactionId()),
				protocolCarModelTestParameter.getExpectedExceptions().getExpectedCarModelAddingException());

		if (methodCallResult2.isTestSkipped()) {
			return;
		}

		BCiProtocolCarModelModificationResultOTO addCarModelResult2 = methodCallResult2.getResult();
		Assert.assertNotNull(addCarModelResult2);

	}

	/**
	 * Tests {@link BCiProtocolDiscountFacade#removeCarModel(BCcDataId, BCcDataId, BCnProtocolCarModelRemovalType)}
	 */
	@Test
	public void testRemoveCarModel() {
		BCiProtocolCarModelTestParameter protocolCarModelTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelTestParameter();

		BCcDataId protocolId = protocolCarModelTestParameter.getProtocolId();

		BCiProtocolCarModelStartTransactionResultOTO protocolCarModelStartTransactionResultOTO = startProtocolCarModelTransaction(protocolId);
		if (protocolCarModelStartTransactionResultOTO == null) {
			return;
		}

		BCigdDataFilterITO<?> emptyFilter = BCsFilterUtils.createFilter();

		BCcDataId protocolCarModelId = protocolCarModelTestParameter.getProtocolCarModelId();
		BCcDataId transactionId = protocolCarModelStartTransactionResultOTO.getTransactionId();
		if (protocolCarModelId == null) {
			return;
		}

		BCiProtocolCarModelItemOTO protocolCarModelItemOTO = resolveProtocolCarModelItemOTO(
				protocolId,
				transactionId,
				protocolCarModelId,
				null,
				null,
				null,
				false,
				true,
				emptyFilter);

		Assert.assertNotNull(protocolCarModelItemOTO);

		BCiMethodCallResult<BCiProtocolCarModelModificationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolDiscountFacade.removeCarModel(
						protocolCarModelId,
						transactionId,
						protocolCarModelTestParameter.getProtocolCarModelRemovalType()),
				protocolCarModelTestParameter.getExpectedExceptions().getExpectedCarModelRemovingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolCarModelModificationResultOTO removeCarModelResult = methodCallResult.getResult();
		Assert.assertNotNull(removeCarModelResult);

		protocolCarModelItemOTO = resolveProtocolCarModelItemOTO(
				protocolId,
				transactionId,
				protocolCarModelId,
				null,
				null,
				null,
				false,
				false,
				emptyFilter);

		Assert.assertNull(protocolCarModelItemOTO);

		protocolDiscountFacade.commitProtocolCarModelTransaction(
				protocolId,
				transactionId);

		protocolCarModelItemOTO = resolveProtocolCarModelItemOTO(
				protocolId,
				null,
				protocolCarModelId,
				null,
				null,
				null,
				false,
				false,
				emptyFilter);

		Assert.assertNull(protocolCarModelItemOTO);
	}

	/**
	 * Tests {@link BCiProtocolDiscountFacade#removeCarModel(BCcDataId, BCcDataId, BCnProtocolCarModelRemovalType)}
	 * and {@link BCiProtocolDiscountFacade#addCarModel(BCcDataId, BCcDataId, BCcDataId)}
	 */
	@Test
	public void testRemoveAndAddCarModel() {
		BCiProtocolCarModelTestParameter protocolCarModelTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelTestParameter();

		// start transaction
		BCcDataId protocolId = protocolCarModelTestParameter.getProtocolId();

		BCiProtocolCarModelStartTransactionResultOTO protocolCarModelStartTransactionResultOTO = startProtocolCarModelTransaction(protocolId);
		if (protocolCarModelStartTransactionResultOTO == null) {
			return;
		}

		BCigdDataFilterITO<?> emptyFilter = BCsFilterUtils.createFilter();

		BCcDataId protocolCarModelId = protocolCarModelTestParameter.getProtocolCarModelId();
		BCcDataId transactionId = protocolCarModelStartTransactionResultOTO.getTransactionId();
		if (protocolCarModelId == null) {
			return;
		}

		// assert that the record exists
		BCiProtocolCarModelItemOTO protocolCarModelItemOTO = resolveProtocolCarModelItemOTO(
				protocolId,
				transactionId,
				protocolCarModelId,
				null,
				null,
				null,
				false,
				true,
				emptyFilter);

		Assert.assertNotNull(protocolCarModelItemOTO);
		String carModelName = protocolCarModelItemOTO.getCarModelName();
		BCcDataId protocolBaseConditionCarModelId = protocolCarModelItemOTO.getProtocolBaseConditionCarModelId();

		// test that the record can be removed
		BCiMethodCallResult<BCiProtocolCarModelModificationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolDiscountFacade.removeCarModel(
						protocolCarModelId,
						transactionId,
						protocolCarModelTestParameter.getProtocolCarModelRemovalType()),
				protocolCarModelTestParameter.getExpectedExceptions().getExpectedCarModelRemovingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolCarModelModificationResultOTO removeCarModelResult = methodCallResult.getResult();
		Assert.assertNotNull(removeCarModelResult);

		protocolCarModelItemOTO = resolveProtocolCarModelItemOTO(
				protocolId,
				transactionId,
				protocolCarModelId,
				null,
				null,
				null,
				false,
				false,
				emptyFilter);

		Assert.assertNull(protocolCarModelItemOTO);

		List<BCiProtocolBaseConditionCarModelOTO> availableCarModelList = protocolDiscountFacade.getAvailableCarModelList(
				protocolId,
				transactionId,
				false,
				false,
				carModelName);

		boolean containsTestedProtocolBaseConditionId = availableCarModelList.stream()
				.anyMatch(cm -> cm.getProtocolBaseConditionCarModelId().equals(protocolBaseConditionCarModelId) && cm.isSelectable());
		Assert.assertTrue(containsTestedProtocolBaseConditionId);

		//test that the record can be added again
		protocolDiscountFacade.addCarModel(
				protocolId,
				protocolBaseConditionCarModelId,
				transactionId);

		protocolCarModelItemOTO = resolveProtocolCarModelItemOTO(
				protocolId,
				transactionId,
				protocolCarModelId,
				null,
				null,
				null,
				false,
				true,
				emptyFilter);

		Assert.assertNotNull(protocolCarModelItemOTO);

	}

	/**
	 * Tests {@link BCiProtocolDiscountFacade#getAvailableCarModelList(BCcDataId, BCcDataId, Boolean, Boolean, String)}
	 */
	@Test
	public void testGetAvailableCarModelList() {

		BCiProtocolCarModelTestParameter protocolCarModelTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelTestParameter();

		BCiProtocolCarModelStartTransactionResultOTO protocolCarModelStartTransactionResultOTO = startProtocolCarModelTransaction(
				protocolCarModelTestParameter.getProtocolId());
		if (protocolCarModelStartTransactionResultOTO == null) {
			return;
		}

		BCiMethodCallResult<List<BCiProtocolBaseConditionCarModelOTO>> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolDiscountFacade.getAvailableCarModelList(
						protocolCarModelTestParameter.getProtocolId(),
						protocolCarModelStartTransactionResultOTO.getTransactionId(),
						protocolCarModelTestParameter.isOnlyOpenCarModels(),
						protocolCarModelTestParameter.isOnlySignificantCarModels(),
						null),
				protocolCarModelTestParameter.getExpectedExceptions().getExpectedAvailableCarModelListException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		List<BCiProtocolBaseConditionCarModelOTO> availableCarModelList = methodCallResult.getResult();
		Assert.assertNotNull(availableCarModelList);
	}

	/**
	 * Tests {@link BCiProtocolDiscountFacade#addCarModelList(BCcDataId, BCcDataId, List)}
	 */
	@Test
	public void testAddCarModelList() {
		BCiProtocolCarModelTestParameter protocolCarModelTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelTestParameter();

		// start the transaction
		BCiMethodCallResult<BCiProtocolCarModelStartTransactionResultOTO> startTransactionCallResult = BCsAssert.assertMethodCall(
				() -> protocolDiscountFacade.startProtocolCarModelTransaction(protocolCarModelTestParameter.getProtocolId()),
				protocolCarModelTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (startTransactionCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolCarModelStartTransactionResultOTO protocolCarModelStartTransactionResultOTO = startTransactionCallResult.getResult();

		// add the record
		BCiMethodCallResult<BCiModificationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolDiscountFacade.addCarModelList(
						protocolCarModelTestParameter.getProtocolId(),
						protocolCarModelStartTransactionResultOTO.getTransactionId(),
						List.of(protocolCarModelTestParameter.getProtocolBaseConditionCarModelId())),
				protocolCarModelTestParameter.getExpectedExceptions().getExpectedCarModelAddingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiModificationResultOTO addCarModelResult = methodCallResult.getResult();
		Assert.assertNotNull(addCarModelResult);
	}

	/**
	 * Tests {@link BCiProtocolDiscountFacade#getAvailableCarModelDetail(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetAvailableCarModelDetail() {

		BCiProtocolCarModelTestParameter protocolCarModelTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelTestParameter();

		BCiMethodCallResult<BCiProtocolCarModelStartTransactionResultOTO> startTransactionCallResult = BCsAssert.assertMethodCall(
				() -> protocolDiscountFacade.startProtocolCarModelTransaction(protocolCarModelTestParameter.getProtocolId()),
				protocolCarModelTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (startTransactionCallResult.isTestSkipped()) {
			return;
		}
		BCiProtocolCarModelStartTransactionResultOTO protocolCarModelStartTransactionResultOTO = startTransactionCallResult.getResult();

		BCiMethodCallResult<BCiAvailableProtocolBaseConditionCarModelDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolDiscountFacade.getAvailableCarModelDetail(
						protocolCarModelTestParameter.getProtocolId(),
						protocolCarModelStartTransactionResultOTO.getTransactionId()),
				protocolCarModelTestParameter.getExpectedExceptions().getExpectedAvailableCarModelListException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiAvailableProtocolBaseConditionCarModelDetailOTO availableCarModelDetail = methodCallResult.getResult();
		Assert.assertNotNull(availableCarModelDetail);

		List<BCiProtocolBaseConditionCarModelOTO> availableCarModelList = availableCarModelDetail.getAvailableProtocolBaseConditionCarModelList();
		Assert.assertNotNull(availableCarModelList);
	}

	/**
	 * Tests protocol car model option assignment detail
	 */
	@Test
	public void testGetProtocolCarModelOptionAssignmentDetail() {
		BCiProtocolCarModelOptionTestParameter protocolCarModelOptionTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelOptionTestParameter();

		BCcDataId protocolId = protocolCarModelOptionTestParameter.getProtocolId();
		BCcDataId protocolCarModelId = protocolCarModelOptionTestParameter.getProtocolCarModelId();

		if (protocolCarModelId == null) {
			return;
		}

		BCiProtocolCarModelStartTransactionResultOTO protocolCarModelStartTransactionResultOTO = startProtocolCarModelTransaction(
				protocolId);
		if (protocolCarModelStartTransactionResultOTO == null) {
			return;
		}

		BCcDataId transactionId = protocolCarModelStartTransactionResultOTO.getTransactionId();

		BCiCarModelOptionAssignmentDetailOTO carModelOptionAssignmentDetailOTO = getProtocolCarModelOptionAssignmentDetail(
				protocolCarModelId,
				transactionId);

		if (carModelOptionAssignmentDetailOTO == null) {
			return;
		}

		protocolDiscountFacade.rollbackProtocolCarModelOptionAssignmentTransaction(
				protocolCarModelId,
				transactionId,
				carModelOptionAssignmentDetailOTO.getCarModelOptionAssignmentTransactionId());

		protocolDiscountFacade.rollbackProtocolCarModelTransaction(
				protocolId,
				transactionId);
	}

	/**
	 * Tests protocol car model option browse view
	 */
	@Test
	public void testGetProtocolCarModelOptionBrowseView() {

		BCiProtocolCarModelOptionTestParameter protocolCarModelOptionTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelOptionTestParameter();
		BCcDataId protocolId = protocolCarModelOptionTestParameter.getProtocolId();
		BCcDataId protocolCarModelId = protocolCarModelOptionTestParameter.getProtocolCarModelId();

		testCarModelOptionWithRollback(
				protocolId,
				aTransactionId -> {
					if (protocolCarModelId != null) {
						return protocolCarModelId;
					}

					BCiProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO = addCarModel(
							protocolId,
							protocolCarModelOptionTestParameter.getProtocolBaseConditionCarModelId(),
							aTransactionId);

					if (protocolCarModelModificationResultOTO == null) {
						return null;
					}

					return protocolCarModelModificationResultOTO.getCurrentProtocolCarModelItem().getProtocolCarModelId();
				},
				(aProtocolCarModelId, aTransactionId, aCarModelOptionAssignmentTransactionId) -> {
					getProtocolCarModelOptionBrowseView(aProtocolCarModelId, aTransactionId, aCarModelOptionAssignmentTransactionId);
					return null;
				});
	}

	private BCiCarModelOptionAssignmentBrowseViewOTO getProtocolCarModelOptionBrowseView(
			BCcDataId aProtocolCarModelId, BCcDataId aTransactionId, BCcDataId aCarModelOptionAssignmentTransactionId) {

		BCiProtocolCarModelOptionTestParameter protocolCarModelOptionTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelOptionTestParameter();

		BCiMethodCallResult<BCiCarModelOptionAssignmentBrowseViewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolDiscountFacade.getProtocolCarModelOptionBrowseView(
						aProtocolCarModelId,
						aTransactionId,
						aCarModelOptionAssignmentTransactionId,
						BCsFilterUtils.createFilter()),
				protocolCarModelOptionTestParameter.getExpectedExceptions().getExpectedBrowseViewException());

		if (methodCallResult.isTestSkipped()) {
			return null;
		}

		BCiCarModelOptionAssignmentBrowseViewOTO carModelOptionAssignmentBrowseViewOTO = methodCallResult.getResult();

		Assert.assertNotNull(carModelOptionAssignmentBrowseViewOTO);
		Assert.assertEquals(
				carModelOptionAssignmentBrowseViewOTO.getTotalCount().intValue(),
				protocolCarModelOptionTestParameter.getExpectedProtocolCarModelOptionCount().intValue());

		return carModelOptionAssignmentBrowseViewOTO;
	}

	/**
	 * Tests protocol car model option browse export
	 */
	@Test
	public void testGetProtocolCarModelOptionBrowseExportAsyncProcess() {

		BCiProtocolCarModelOptionTestParameter protocolCarModelOptionTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelOptionTestParameter();
		BCcDataId protocolId = protocolCarModelOptionTestParameter.getProtocolId();
		BCcDataId protocolCarModelId = protocolCarModelOptionTestParameter.getProtocolCarModelId();

		testCarModelOptionWithRollback(
				protocolId,
				aTransactionId -> {
					if (protocolCarModelId != null) {
						return protocolCarModelId;
					}

					BCiProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO = addCarModel(
							protocolId,
							protocolCarModelOptionTestParameter.getProtocolBaseConditionCarModelId(),
							aTransactionId);
					if (protocolCarModelModificationResultOTO == null) {
						return null;
					}

					return protocolCarModelModificationResultOTO.getCurrentProtocolCarModelItem().getProtocolCarModelId();
				},
				(aProtocolCarModelId, aTransactionId, aCarModelOptionAssignmentTransactionId) -> {
					getProtocolCarModelOptionBrowseExportAsyncProcess(aProtocolCarModelId, aTransactionId, aCarModelOptionAssignmentTransactionId);
					return null;
				});
	}

	private void getProtocolCarModelOptionBrowseExportAsyncProcess(
			BCcDataId aProtocolCarModelId, BCcDataId aTransactionId, BCcDataId aCarModelOptionAssignmentTransactionId) {

		BCiProtocolCarModelOptionTestParameter protocolCarModelOptionTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelOptionTestParameter();

		testBrowseExportAsyncMethod(
				(e) -> protocolDiscountFacade.getProtocolCarModelOptionBrowseExportAsyncProcess(
						aProtocolCarModelId, aTransactionId, aCarModelOptionAssignmentTransactionId, e),
				null,
				Arrays.asList(
						BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.DISCOUNT,
						BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_OPTION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_MODEL_OPTION_CODE),
				protocolCarModelOptionTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests protocol car model option discount amount modification
	 */
	@Test
	public void testModifyProtocolCarModelOptionSelection() {

		BCiProtocolCarModelOptionTestParameter protocolCarModelOptionTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelOptionTestParameter();

		testModifyCarModelOption(
				true,
				null,
				protocolCarModelOptionTestParameter.getDiscountAmount(),
				(aProtocolCarModelId, aCarModelOptionId, aTransactionId, aCarModelOptionAssignmentTransactionId, aIsSelected, aDiscount, aDiscountAmount, aChangeTimestamp) ->
						protocolDiscountFacade.modifyProtocolCarModelOptionSelection(
								aProtocolCarModelId,
								aCarModelOptionId,
								aTransactionId,
								aCarModelOptionAssignmentTransactionId,
								aIsSelected,
								aChangeTimestamp));
	}

	/**
	 * Tests protocol car model option discount modification
	 */
	@Test
	public void testModifyProtocolCarModelOptionDiscount() {

		BCiProtocolCarModelOptionTestParameter protocolCarModelOptionTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelOptionTestParameter();

		testModifyCarModelOption(
				null,
				protocolCarModelOptionTestParameter.getDiscount(),
				null,
				(aProtocolCarModelId, aCarModelOptionId, aTransactionId, aCarModelOptionAssignmentTransactionId, aIsSelected, aDiscount, aDiscountAmount, aChangeTimestamp) ->
						protocolDiscountFacade.modifyProtocolCarModelOptionDiscount(
								aProtocolCarModelId,
								aCarModelOptionId,
								aTransactionId,
								aCarModelOptionAssignmentTransactionId,
								aDiscount,
								aChangeTimestamp));
	}

	/**
	 * Tests protocol car model option discount amount modification
	 */
	@Test
	public void testModifyProtocolCarModelOptionDiscountAmount() {

		BCiProtocolCarModelOptionTestParameter protocolCarModelOptionTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelOptionTestParameter();

		testModifyCarModelOption(
				null,
				null,
				protocolCarModelOptionTestParameter.getDiscountAmount(),
				(aProtocolCarModelId, aCarModelOptionId, aTransactionId, aCarModelOptionAssignmentTransactionId, aIsSelected, aDiscount, aDiscountAmount, aChangeTimestamp) ->
						protocolDiscountFacade.modifyProtocolCarModelOptionDiscountAmount(
								aProtocolCarModelId,
								aCarModelOptionId,
								aTransactionId,
								aCarModelOptionAssignmentTransactionId,
								aDiscountAmount,
								aChangeTimestamp));
	}

	private void testModifyCarModelOption(
			Boolean aIsSelected,
			BigDecimal aDiscount,
			BigDecimal aDiscountAmount,
			BCiProtocolCarModelOptionModificationFunction aOptionModificationFunction) {
		BCiProtocolCarModelOptionTestParameter protocolCarModelOptionTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelOptionTestParameter();
		BCcDataId protocolId = protocolCarModelOptionTestParameter.getProtocolId();
		BCcDataId protocolCarModelId = protocolCarModelOptionTestParameter.getProtocolCarModelId();
		BCcDataId carModeOptionId = protocolCarModelOptionTestParameter.getCarModelOptionId();

		BCigdDataFilterITO<?> filter = BCsFilterUtils.createFilter();
		Pair<BCiProtocolCarModelStartTransactionResultOTO, BCiCarModelOptionAssignmentBrowseViewOTO> result = testCarModelOptionWithCommit(
				protocolId,
				aTransactionId -> {
					if (protocolCarModelId != null) {
						return protocolCarModelId;
					}

					BCiProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO = addCarModel(
							protocolId,
							protocolCarModelOptionTestParameter.getProtocolBaseConditionCarModelId(),
							aTransactionId);
					if (protocolCarModelModificationResultOTO == null) {
						return null;
					}

					return protocolCarModelModificationResultOTO.getCurrentProtocolCarModelItem().getProtocolCarModelId();
				},
				(aProtocolCarModelId, aTransactionId, aCarModelOptionAssignmentTransactionId) -> {

					BCiCarModelOptionAssignmentBrowseViewOTO carModelOptionAssignmentBrowseViewOTO = getProtocolCarModelOptionBrowseView(
							aProtocolCarModelId,
							aTransactionId,
							aCarModelOptionAssignmentTransactionId,
							filter);
					if (carModelOptionAssignmentBrowseViewOTO == null || carModelOptionAssignmentBrowseViewOTO.getData().isEmpty()) {
						return null;
					}

					BCiCarModelOptionAssignmentItemOTO carModelOptionAssignmentItemOTO = carModelOptionAssignmentBrowseViewOTO.getData().stream()
							.filter(aCarModelOptionAssignmentItemOTO -> aCarModelOptionAssignmentItemOTO.getCarModelOptionId().equals(carModeOptionId))
							.findFirst()
							.orElse(null);

					if (carModelOptionAssignmentItemOTO == null) {
						return null;
					}

					BCcDataId carModelOptionId = carModelOptionAssignmentItemOTO.getCarModelOptionId();
					Long changeTimestamp = carModelOptionAssignmentItemOTO.getChangeTimestamp();

					BCiMethodCallResult<BCiCarModelOptionAssignmentModificationResultOTO> modifyCarModelOptionCallResult = BCsAssert.assertMethodCall(
							() -> aOptionModificationFunction.apply(
									aProtocolCarModelId,
									carModelOptionId,
									aTransactionId,
									aCarModelOptionAssignmentTransactionId,
									aIsSelected,
									aDiscount,
									aDiscountAmount,
									changeTimestamp),
							protocolCarModelOptionTestParameter.getExpectedExceptions().getExpectedModificationException());

					if (modifyCarModelOptionCallResult.isTestSkipped()) {
						return null;
					}

					BCiCarModelOptionAssignmentModificationResultOTO carModelOptionAssignmentModificationResultOTO = modifyCarModelOptionCallResult.getResult();
					BCiCarModelOptionAssignmentItemOTO currentCarModelOptionAssignmentItem = carModelOptionAssignmentModificationResultOTO.getCurrentCarModelOptionAssignmentItem();

					if (aIsSelected == null) {
						Assert.assertTrue(BCsCommonUtils.bigDecimalsEqual(currentCarModelOptionAssignmentItem.getDiscount().getValue(), aDiscount));
						Assert.assertTrue(BCsCommonUtils.bigDecimalsEqual(
								currentCarModelOptionAssignmentItem.getDiscountAmount().getValue(),
								aDiscountAmount));
					}
					else {
						Assert.assertEquals(currentCarModelOptionAssignmentItem.getIsSelected().getValue(), aIsSelected);
					}
					return carModelOptionAssignmentBrowseViewOTO;
				});

		if (result == null) {
			return;
		}

		BCiProtocolCarModelStartTransactionResultOTO protocolCarModelStartTransactionResultOTO = result.getLeft();
		BCiProtocolCarModelItemOTO protocolCarModelItemOTO = resolveProtocolCarModelItemOTO(
				protocolId,
				null,
				protocolCarModelId,
				null,
				null,
				null,
				false,
				true,
				filter);
		BCiProtocolCarModelItemOTO newProtocolCarModelItemOTO = resolveProtocolCarModelItemOTO(
				protocolId,
				null,
				null,
				null,
				protocolCarModelStartTransactionResultOTO.getProtocolCarModelModificationInfo().getNewValidSince(),
				protocolCarModelItemOTO.getCarModelCode(),
				true,
				true,
				filter);

		BCcDataId newProtocolCarModelId = newProtocolCarModelItemOTO != null
				? newProtocolCarModelItemOTO.getProtocolCarModelId()
				: protocolCarModelItemOTO.getProtocolCarModelId();

		BCiCarModelOptionAssignmentBrowseViewOTO carModelOptionAssignmentBrowseViewOTO = getProtocolCarModelOptionBrowseView(
				newProtocolCarModelId,
				null,
				null,
				filter);
		if (carModelOptionAssignmentBrowseViewOTO == null || carModelOptionAssignmentBrowseViewOTO.getData().isEmpty()) {
			return;
		}

		BCiCarModelOptionAssignmentItemOTO resultCarModelOptionAssignmentItemOTO = carModelOptionAssignmentBrowseViewOTO.getData().stream()
				.filter(aCarModelOptionAssignmentItemOTO -> aCarModelOptionAssignmentItemOTO.getCarModelOptionId().equals(carModeOptionId))
				.findFirst()
				.orElse(null);

		Assert.assertNotNull(resultCarModelOptionAssignmentItemOTO);
		if (aIsSelected == null) {
			Assert.assertTrue(BCsCommonUtils.bigDecimalsEqual(resultCarModelOptionAssignmentItemOTO.getDiscount().getValue(), aDiscount));
			Assert.assertTrue(BCsCommonUtils.bigDecimalsEqual(
					resultCarModelOptionAssignmentItemOTO.getDiscountAmount().getValue(),
					aDiscountAmount));
		}
		else {
			Assert.assertEquals(resultCarModelOptionAssignmentItemOTO.getIsSelected().getValue(), aIsSelected);
		}
	}

	interface BCiProtocolCarModelOptionModificationFunction {
		BCiCarModelOptionAssignmentModificationResultOTO apply(
				BCcDataId aProtocolCarModelId,
				BCcDataId aCarModelOptionId,
				BCcDataId aTransactionId,
				BCcDataId aCarModelOptionAssignmentTransactionId,
				Boolean aIsSelected,
				BigDecimal aDiscount,
				BigDecimal aDiscountAmount,
				Long aChangeTimestamp);
	}

	private <T> Pair<BCiProtocolCarModelStartTransactionResultOTO, T> testCarModelOptionWithCommit(
			BCcDataId aProtocolId,
			Function<BCcDataId, BCcDataId> aProtocolCarModelIdFunction,
			BCiTriIdFunction<T> aTestFunction) {

		return testCarModelOption(
				aProtocolId,
				aProtocolCarModelIdFunction,
				aTestFunction,
				(aProtocolCarModelId1, aTransactionId, aCarModelOptionAssignmentTransactionId) -> {

					BCiProtocolCarModelBrowseViewOTO protocolCarModelBrowseViewOTO = protocolDiscountFacade.getProtocolCarModelBrowseView(
							aProtocolId,
							null,
							aTransactionId,
							BCsFilterUtils.createFilter());

					BCiProtocolCarModelItemOTO protocolCarModelItemOTO = protocolCarModelBrowseViewOTO.getData().stream()
							.filter(aProtocolCarModelItemOTO -> aProtocolCarModelItemOTO.getProtocolCarModelId().equals(aProtocolCarModelId1))
							.findFirst()
							.orElse(null);

					if (protocolCarModelItemOTO == null) {
						return null;
					}

					protocolDiscountFacade.commitProtocolCarModelOptionAssignmentTransaction(
							aProtocolCarModelId1,
							aTransactionId,
							aCarModelOptionAssignmentTransactionId,
							protocolCarModelItemOTO.getChangeTimestamp(),
							BCsFilterUtils.createFilter());

					protocolDiscountFacade.commitProtocolCarModelTransaction(
							aProtocolId,
							aTransactionId);
					return null;
				});
	}

	private <T> Pair<BCiProtocolCarModelStartTransactionResultOTO, T> testCarModelOptionWithRollback(
			BCcDataId aProtocolId,
			Function<BCcDataId, BCcDataId> aProtocolCarModelIdFunction,
			BCiTriIdFunction<T> aTestFunction) {

		return testCarModelOption(
				aProtocolId,
				aProtocolCarModelIdFunction,
				aTestFunction,
				(aProtocolCarModelId, aTransactionId, aCarModelOptionAssignmentTransactionId) -> {
					protocolDiscountFacade.rollbackProtocolCarModelOptionAssignmentTransaction(
							aProtocolCarModelId,
							aTransactionId,
							aCarModelOptionAssignmentTransactionId);
					protocolDiscountFacade.rollbackProtocolCarModelTransaction(
							aProtocolId,
							aTransactionId);
					return null;
				});
	}

	private <T> Pair<BCiProtocolCarModelStartTransactionResultOTO, T> testCarModelOption(
			BCcDataId aProtocolId,
			Function<BCcDataId, BCcDataId> aProtocolCarModelIdFunction,
			BCiTriIdFunction<T> aTestFunction,
			BCiTriIdFunction<T> aCommitRollbackFunction) {

		return testCarModelAssignment(
				aProtocolId,
				aProtocolCarModelIdFunction,
				(aProtocolCarModelId, aTransactionId) -> {
					BCiCarModelOptionAssignmentDetailOTO carModelOptionAssignmentDetailOTO = getProtocolCarModelOptionAssignmentDetail(
							aProtocolCarModelId,
							aTransactionId);

					if (carModelOptionAssignmentDetailOTO == null) {
						return null;
					}

					return carModelOptionAssignmentDetailOTO.getCarModelOptionAssignmentTransactionId();
				},
				aTestFunction,
				aCommitRollbackFunction);
	}

	private <T> Pair<BCiProtocolCarModelStartTransactionResultOTO, T> testCarModelAssignment(
			BCcDataId aProtocolId,
			Function<BCcDataId, BCcDataId> aProtocolCarModelIdFunction,
			BiFunction<BCcDataId, BCcDataId, BCcDataId> aCarModelAssignmentTransactionIdFunction,
			BCiTriIdFunction<T> aTestFunction,
			BCiTriIdFunction<T> aCommitRollbackFunction) {

		// start car model transaction
		BCiProtocolCarModelStartTransactionResultOTO protocolCarModelStartTransactionResultOTO = startProtocolCarModelTransaction(
				aProtocolId);
		if (protocolCarModelStartTransactionResultOTO == null) {
			return null;
		}

		BCcDataId transactionId = protocolCarModelStartTransactionResultOTO.getTransactionId();
		BCcDataId protocolCarModelId = aProtocolCarModelIdFunction.apply(transactionId);
		if (protocolCarModelId == null) {
			return null;
		}

		// start version transaction
		BCcDataId carModelVersionAssignmentTransactionId = aCarModelAssignmentTransactionIdFunction.apply(protocolCarModelId, transactionId);

		// test
		T result = aTestFunction.apply(protocolCarModelId, transactionId, carModelVersionAssignmentTransactionId);
		if (result == null) {
			return null;
		}

		// commit rollback
		aCommitRollbackFunction.apply(protocolCarModelId, transactionId, carModelVersionAssignmentTransactionId);

		return Pair.of(protocolCarModelStartTransactionResultOTO, result);
	}

	interface BCiTriIdFunction<T> {
		T apply(BCcDataId aProtocolCarModelId, BCcDataId aTransactionId, BCcDataId aCarModelOptionAssignmentTransactionId);
	}

	/**
	 * Tests protocol car model version assignment detail
	 */
	@Test
	public void testGetProtocolCarModelVersionAssignmentDetail() {
		BCiProtocolCarModelVersionTestParameter protocolCarModelVersionTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelVersionTestParameter();

		BCcDataId protocolId = protocolCarModelVersionTestParameter.getProtocolId();
		BCcDataId protocolCarModelId = protocolCarModelVersionTestParameter.getProtocolCarModelId();

		if (protocolCarModelId == null) {
			return;
		}

		BCiProtocolCarModelStartTransactionResultOTO protocolCarModelStartTransactionResultOTO = startProtocolCarModelTransaction(
				protocolId);
		if (protocolCarModelStartTransactionResultOTO == null) {
			return;
		}

		BCcDataId transactionId = protocolCarModelStartTransactionResultOTO.getTransactionId();

		BCiCarModelVersionAssignmentDetailOTO carModelVersionAssignmentDetailOTO = getProtocolCarModelVersionAssignmentDetail(
				protocolCarModelId,
				transactionId);

		if (carModelVersionAssignmentDetailOTO == null) {
			return;
		}

		protocolDiscountFacade.rollbackProtocolCarModelVersionAssignmentTransaction(
				protocolCarModelId,
				transactionId,
				carModelVersionAssignmentDetailOTO.getCarModelVersionAssignmentTransactionId());

		protocolDiscountFacade.rollbackProtocolCarModelTransaction(
				protocolId,
				transactionId);
	}

	/**
	 * Tests protocol car model version browse view
	 */
	@Test
	public void testGetProtocolCarModelVersionBrowseView() {

		BCiProtocolCarModelVersionTestParameter protocolCarModelVersionTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelVersionTestParameter();
		BCcDataId protocolId = protocolCarModelVersionTestParameter.getProtocolId();
		BCcDataId protocolCarModelId = protocolCarModelVersionTestParameter.getProtocolCarModelId();

		testCarModelVersionWithRollback(
				protocolId,
				aTransactionId -> {

					if (protocolCarModelId != null) {
						return protocolCarModelId;
					}

					BCiProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO = addCarModel(
							protocolId,
							protocolCarModelVersionTestParameter.getProtocolBaseConditionCarModelId(),
							aTransactionId);
					if (protocolCarModelModificationResultOTO == null) {
						return null;
					}

					return protocolCarModelModificationResultOTO.getCurrentProtocolCarModelItem().getProtocolCarModelId();
				},
				(aProtocolCarModelId, aTransactionId, aCarModelVersionAssignmentTransactionId) -> {
					getProtocolCarModelVersionBrowseView(aProtocolCarModelId, aTransactionId, aCarModelVersionAssignmentTransactionId);
					return null;
				});
	}

	private BCiCarModelVersionAssignmentBrowseViewOTO getProtocolCarModelVersionBrowseView(
			BCcDataId aProtocolCarModelId, BCcDataId aTransactionId, BCcDataId aCarModelVersionAssignmentTransactionId) {

		BCiProtocolCarModelVersionTestParameter protocolCarModelVersionTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelVersionTestParameter();

		BCiMethodCallResult<BCiCarModelVersionAssignmentBrowseViewOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolDiscountFacade.getProtocolCarModelVersionBrowseView(
						aProtocolCarModelId,
						aTransactionId,
						aCarModelVersionAssignmentTransactionId,
						BCsFilterUtils.createFilter()),
				protocolCarModelVersionTestParameter.getExpectedExceptions().getExpectedBrowseViewException());

		if (methodCallResult.isTestSkipped()) {
			return null;
		}

		BCiCarModelVersionAssignmentBrowseViewOTO carModelVersionAssignmentBrowseViewOTO = methodCallResult.getResult();

		Assert.assertNotNull(carModelVersionAssignmentBrowseViewOTO);
		Assert.assertEquals(
				carModelVersionAssignmentBrowseViewOTO.getTotalCount().intValue(),
				protocolCarModelVersionTestParameter.getExpectedProtocolCarModelVersionCount().intValue());

		return carModelVersionAssignmentBrowseViewOTO;
	}

	/**
	 * Tests protocol car model version browse export
	 */
	@Test
	public void testGetProtocolCarModelVersionBrowseExportAsyncProcess() {

		BCiProtocolCarModelVersionTestParameter protocolCarModelVersionTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelVersionTestParameter();
		BCcDataId protocolId = protocolCarModelVersionTestParameter.getProtocolId();
		BCcDataId protocolCarModelId = protocolCarModelVersionTestParameter.getProtocolCarModelId();

		testCarModelVersionWithRollback(
				protocolId,
				aTransactionId -> {

					if (protocolCarModelId != null) {
						return protocolCarModelId;
					}

					BCiProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO = addCarModel(
							protocolId,
							protocolCarModelVersionTestParameter.getProtocolBaseConditionCarModelId(),
							aTransactionId);
					if (protocolCarModelModificationResultOTO == null) {
						return null;
					}

					return protocolCarModelModificationResultOTO.getCurrentProtocolCarModelItem().getProtocolCarModelId();
				},
				(aProtocolCarModelId, aTransactionId, aCarModelVersionAssignmentTransactionId) -> {
					getProtocolCarModelVersionBrowseExportAsyncProcess(aProtocolCarModelId, aTransactionId, aCarModelVersionAssignmentTransactionId);
					return null;
				});
	}

	private void getProtocolCarModelVersionBrowseExportAsyncProcess(
			BCcDataId aProtocolCarModelId, BCcDataId aTransactionId, BCcDataId aCarModelVersionAssignmentTransactionId) {

		BCiProtocolCarModelVersionTestParameter protocolCarModelVersionTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelVersionTestParameter();

		testBrowseExportAsyncMethod(
				(e) -> protocolDiscountFacade.getProtocolCarModelVersionBrowseExportAsyncProcess(
						aProtocolCarModelId, aTransactionId, aCarModelVersionAssignmentTransactionId, e),
				null,
				Arrays.asList(
						BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.IS_SELECTED,
						BCcgTOMetadata.PROTOCOL_CARMODEL_CAR_MODEL_VERSION_ASSIGNMENT_FLAT_ITEM_OTO.CAR_COUNT),
				protocolCarModelVersionTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests protocol car model version selection modification
	 */
	@Test
	public void testModifyProtocolCarModelVersionSelection() {

		BCiProtocolCarModelVersionTestParameter protocolCarModelVersionTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelVersionTestParameter();

		BCcDataId protocolCarModelId = protocolCarModelVersionTestParameter.getProtocolCarModelId();

		testModifyCarModelVersion(
				protocolCarModelId,
				protocolCarModelVersionTestParameter.getIsSelected(),
				protocolCarModelVersionTestParameter.getIsSelected() ? 0 : null,
				(aProtocolCarModelId, aCarModelVersionId, aTransactionId, aCarModelVersionAssignmentTransactionId, aIsSelected, aCarCount, aChangeTimestamp) ->
						protocolDiscountFacade.modifyProtocolCarModelVersionSelection(
								aProtocolCarModelId,
								aCarModelVersionId,
								aTransactionId,
								aCarModelVersionAssignmentTransactionId,
								aIsSelected,
								aChangeTimestamp));
	}

	/**
	 * Tests protocol car model version car count modification
	 */
	@Test
	public void testModifyProtocolCarModelVersionCarCount() {

		BCiProtocolCarModelVersionTestParameter protocolCarModelVersionTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelVersionTestParameter();

		BCcDataId protocolCarModelId = protocolCarModelVersionTestParameter.getProtocolCarModelId();

		BCcDataId protocolCarModelIdResult = testModifyCarModelVersion(
				protocolCarModelId,
				true,
				0,
				(aProtocolCarModelId, aCarModelVersionId, aTransactionId, aCarModelVersionAssignmentTransactionId, aIsSelected, aCarCount, aChangeTimestamp) ->
						protocolDiscountFacade.modifyProtocolCarModelVersionSelection(
								aProtocolCarModelId,
								aCarModelVersionId,
								aTransactionId,
								aCarModelVersionAssignmentTransactionId,
								aIsSelected,
								aChangeTimestamp));

		if (protocolCarModelIdResult == null) {
			return;
		}

		testModifyCarModelVersion(
				protocolCarModelIdResult,
				true,
				protocolCarModelVersionTestParameter.getCarCount(),
				(aProtocolCarModelId, aCarModelVersionId, aTransactionId, aCarModelVersionAssignmentTransactionId, aIsSelected, aCarCount, aChangeTimestamp) ->
						protocolDiscountFacade.modifyProtocolCarModelVersionCarCount(
								aProtocolCarModelId,
								aCarModelVersionId,
								aTransactionId,
								aCarModelVersionAssignmentTransactionId,
								aCarCount,
								aChangeTimestamp));
	}

	private BCcDataId testModifyCarModelVersion(
			BCcDataId aProtocolCarModelId,
			Boolean aIsSelected,
			Integer aCarCount,
			BCiProtocolCarModelVersionModificationFunction aVersionModificationFunction) {
		BCiProtocolCarModelVersionTestParameter protocolCarModelVersionTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelVersionTestParameter();
		BCcDataId protocolId = protocolCarModelVersionTestParameter.getProtocolId();
		BCcDataId carModeVersionId = protocolCarModelVersionTestParameter.getCarModelVersionId();

		if (carModeVersionId == null) {
			return null;
		}

		BCigdDataFilterITO<?> filter = BCsFilterUtils.createFilter();
		Pair<BCiProtocolCarModelStartTransactionResultOTO, BCiCarModelVersionAssignmentBrowseViewOTO> result = testCarModelVersionWithCommit(
				protocolId,
				aTransactionId -> {
					if (aProtocolCarModelId != null) {
						return aProtocolCarModelId;
					}

					BCiProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO = addCarModel(
							protocolId,
							protocolCarModelVersionTestParameter.getProtocolBaseConditionCarModelId(),
							aTransactionId);
					if (protocolCarModelModificationResultOTO == null) {
						return null;
					}

					return protocolCarModelModificationResultOTO.getCurrentProtocolCarModelItem().getProtocolCarModelId();
				},
				(aProtocolCarModelId1, aTransactionId, aCarModelVersionAssignmentTransactionId) -> {

					BCiCarModelVersionAssignmentBrowseViewOTO carModelVersionAssignmentBrowseViewOTO = getProtocolCarModelVersionBrowseView(
							aProtocolCarModelId1,
							aTransactionId,
							aCarModelVersionAssignmentTransactionId,
							filter);
					if (carModelVersionAssignmentBrowseViewOTO == null || carModelVersionAssignmentBrowseViewOTO.getData().isEmpty()) {
						return null;
					}

					BCiCarModelVersionAssignmentItemOTO carModelVersionAssignmentItemOTO = carModelVersionAssignmentBrowseViewOTO.getData().stream()
							.filter(aCarModelVersionAssignmentItemOTO -> aCarModelVersionAssignmentItemOTO.getCarModelVersionId().equals(carModeVersionId))
							.findFirst()
							.orElse(null);

					if (carModelVersionAssignmentItemOTO == null) {
						return null;
					}

					BCcDataId carModelVersionId = carModelVersionAssignmentItemOTO.getCarModelVersionId();
					Long changeTimestamp = carModelVersionAssignmentItemOTO.getChangeTimestamp();

					BCiMethodCallResult<BCiCarModelVersionAssignmentModificationResultOTO> modifyCarModelVersionCallResult = BCsAssert.assertMethodCall(
							() -> aVersionModificationFunction.apply(
									aProtocolCarModelId1,
									carModelVersionId,
									aTransactionId,
									aCarModelVersionAssignmentTransactionId,
									aIsSelected,
									aCarCount,
									changeTimestamp),
							protocolCarModelVersionTestParameter.getExpectedExceptions().getExpectedModificationException());

					if (modifyCarModelVersionCallResult.isTestSkipped()) {
						return null;
					}

					BCiCarModelVersionAssignmentModificationResultOTO carModelVersionAssignmentModificationResultOTO = modifyCarModelVersionCallResult.getResult();
					BCiCarModelVersionAssignmentItemOTO currentCarModelVersionAssignmentItem = carModelVersionAssignmentModificationResultOTO.getCurrentCarModelVersionAssignmentItem();
					Assert.assertEquals(currentCarModelVersionAssignmentItem.getIsSelected().getValue(), aIsSelected);
					Assert.assertEquals(currentCarModelVersionAssignmentItem.getCarCount().getValue(), aCarCount);
					return carModelVersionAssignmentBrowseViewOTO;
				});

		if (result == null) {
			return null;
		}

		BCiProtocolCarModelStartTransactionResultOTO protocolCarModelStartTransactionResultOTO = result.getLeft();
		BCiProtocolCarModelItemOTO protocolCarModelItemOTO = resolveProtocolCarModelItemOTO(
				protocolId,
				null,
				aProtocolCarModelId,
				null,
				null,
				null,
				false,
				true,
				filter);
		BCiProtocolCarModelItemOTO newProtocolCarModelItemOTO = resolveProtocolCarModelItemOTO(
				protocolId,
				null,
				null,
				null,
				protocolCarModelStartTransactionResultOTO.getProtocolCarModelModificationInfo().getNewValidSince(),
				protocolCarModelItemOTO.getCarModelCode(),
				true,
				true,
				filter);

		BCcDataId newProtocolCarModelId = newProtocolCarModelItemOTO != null
				? newProtocolCarModelItemOTO.getProtocolCarModelId()
				: protocolCarModelItemOTO.getProtocolCarModelId();

		BCiCarModelVersionAssignmentBrowseViewOTO carModelVersionAssignmentBrowseViewOTO = getProtocolCarModelVersionBrowseView(
				newProtocolCarModelId,
				null,
				null,
				filter);
		if (carModelVersionAssignmentBrowseViewOTO == null || carModelVersionAssignmentBrowseViewOTO.getData().isEmpty()) {
			return null;
		}

		BCiCarModelVersionAssignmentItemOTO resultCarModelVersionAssignmentItemOTO = carModelVersionAssignmentBrowseViewOTO.getData().stream()
				.filter(aCarModelVersionAssignmentItemOTO -> aCarModelVersionAssignmentItemOTO.getCarModelVersionId().equals(carModeVersionId))
				.findFirst()
				.orElse(null);

		Assert.assertNotNull(resultCarModelVersionAssignmentItemOTO);
		Assert.assertEquals(resultCarModelVersionAssignmentItemOTO.getIsSelected().getValue(), aIsSelected);

		return newProtocolCarModelId;
	}

	interface BCiProtocolCarModelVersionModificationFunction {
		BCiCarModelVersionAssignmentModificationResultOTO apply(
				BCcDataId aProtocolCarModelId,
				BCcDataId aCarModelVersionId,
				BCcDataId aTransactionId,
				BCcDataId aCarModelVersionAssignmentTransactionId,
				Boolean aIsSelected,
				Integer aCarCount,
				Long aChangeTimestamp);
	}

	private <T> Pair<BCiProtocolCarModelStartTransactionResultOTO, T> testCarModelVersionWithCommit(
			BCcDataId aProtocolId,
			Function<BCcDataId, BCcDataId> aProtocolCarModelIdFunction,
			BCiTriIdFunction<T> aTestFunction) {

		return testCarModelVersion(
				aProtocolId,
				aProtocolCarModelIdFunction,
				aTestFunction,
				(aProtocolCarModelId1, aTransactionId, aCarModelVersionAssignmentTransactionId) -> {

					BCiProtocolCarModelBrowseViewOTO protocolCarModelBrowseViewOTO = protocolDiscountFacade.getProtocolCarModelBrowseView(
							aProtocolId,
							null,
							aTransactionId,
							BCsFilterUtils.createFilter());

					BCiProtocolCarModelItemOTO protocolCarModelItemOTO = protocolCarModelBrowseViewOTO.getData().stream()
							.filter(aProtocolCarModelItemOTO -> aProtocolCarModelItemOTO.getProtocolCarModelId().equals(aProtocolCarModelId1))
							.findFirst()
							.orElse(null);

					if (protocolCarModelItemOTO == null) {
						return null;
					}

					protocolDiscountFacade.commitProtocolCarModelVersionAssignmentTransaction(
							aProtocolCarModelId1,
							aTransactionId,
							aCarModelVersionAssignmentTransactionId,
							protocolCarModelItemOTO.getChangeTimestamp(),
							BCsFilterUtils.createFilter(), true);

					protocolDiscountFacade.commitProtocolCarModelTransaction(
							aProtocolId,
							aTransactionId);
					return null;
				});
	}

	private <T> Pair<BCiProtocolCarModelStartTransactionResultOTO, T> testCarModelVersionWithRollback(
			BCcDataId aProtocolId,
			Function<BCcDataId, BCcDataId> aProtocolCarModelIdFunction,
			BCiTriIdFunction<T> aTestFunction) {

		return testCarModelVersion(
				aProtocolId,
				aProtocolCarModelIdFunction,
				aTestFunction,
				(aProtocolCarModelId, aTransactionId, aCarModelVersionAssignmentTransactionId) -> {
					protocolDiscountFacade.rollbackProtocolCarModelVersionAssignmentTransaction(
							aProtocolCarModelId,
							aTransactionId,
							aCarModelVersionAssignmentTransactionId);
					protocolDiscountFacade.rollbackProtocolCarModelTransaction(
							aProtocolId,
							aTransactionId);
					return null;
				});
	}

	private <T> Pair<BCiProtocolCarModelStartTransactionResultOTO, T> testCarModelVersion(
			BCcDataId aProtocolId,
			Function<BCcDataId, BCcDataId> aProtocolCarModelIdFunction,
			BCiTriIdFunction<T> aTestFunction,
			BCiTriIdFunction<T> aCommitRollbackFunction) {

		return testCarModelAssignment(
				aProtocolId,
				aProtocolCarModelIdFunction,
				(aProtocolCarModelId, aTransactionId) -> {
					BCiCarModelVersionAssignmentDetailOTO carModelVersionAssignmentDetailOTO = getProtocolCarModelVersionAssignmentDetail(
							aProtocolCarModelId,
							aTransactionId);

					if (carModelVersionAssignmentDetailOTO == null) {
						return null;
					}

					return carModelVersionAssignmentDetailOTO.getCarModelVersionAssignmentTransactionId();
				},
				aTestFunction,
				aCommitRollbackFunction);
	}

	/**
	 * Tests more transactions in parallel
	 */
	@Test
	public void testMoreParallelTransactions() {

		BCiProtocolCarModelTestParameter protocolCarModelTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelTestParameter();

		BCiProtocolCarModelStartTransactionResultOTO protocolCarModelStartTransactionResultOTO = startProtocolCarModelTransaction(
				protocolCarModelTestParameter.getProtocolId());
		if (protocolCarModelStartTransactionResultOTO == null) {
			return;
		}

		BCiMethodCallResult<BCiProtocolCarModelModificationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolDiscountFacade.addCarModel(
						protocolCarModelTestParameter.getProtocolId(),
						protocolCarModelTestParameter.getProtocolBaseConditionCarModelId(),
						protocolCarModelStartTransactionResultOTO.getTransactionId()),
				protocolCarModelTestParameter.getExpectedExceptions().getExpectedCarModelAddingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolCarModelModificationResultOTO addCarModelResult = methodCallResult.getResult();
		Assert.assertNotNull(addCarModelResult);

		testBrowseViewMethod(
				e -> protocolDiscountFacade.getProtocolCarModelBrowseView(
						protocolCarModelTestParameter.getProtocolId(),
						null,
						protocolCarModelStartTransactionResultOTO.getTransactionId(),
						e),
				protocolCarModelTestParameter.getProtocolCarModelFilterCondition(),
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.VALID_SINCE,
				protocolCarModelTestParameter.getExpectedProtocolCarModelCount() + 1,
				protocolCarModelTestParameter.getExpectedExceptions());

		BCiProtocolCarModelStartTransactionResultOTO startTransactionResultOTO = startProtocolCarModelTransaction(protocolCarModelTestParameter.getProtocolId());
		if (startTransactionResultOTO == null) {
			return;
		}

		testBrowseViewMethod(
				e -> protocolDiscountFacade.getProtocolCarModelBrowseView(
						protocolCarModelTestParameter.getProtocolId(),
						null,
						startTransactionResultOTO.getTransactionId(),
						e),
				protocolCarModelTestParameter.getProtocolCarModelFilterCondition(),
				BCcgTOMetadata.PROTOCOL_DISCOUNT_PROTOCOL_CAR_MODEL_ITEM_OTO.VALID_SINCE,
				protocolCarModelTestParameter.getExpectedProtocolCarModelCount(),
				protocolCarModelTestParameter.getExpectedExceptions());

	}

	private BCiProtocolCarModelStartTransactionResultOTO startProtocolCarModelTransaction(BCcDataId aProtocolId) {
		BCiProtocolCarModelTestParameter protocolCarModelTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelTestParameter();

		BCiMethodCallResult<BCiProtocolCarModelStartTransactionResultOTO> startTransactionCallResult = BCsAssert.assertMethodCall(
				() -> protocolDiscountFacade.startProtocolCarModelTransaction(aProtocolId),
				protocolCarModelTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (startTransactionCallResult.isTestSkipped()) {
			return null;
		}
		BCiProtocolCarModelStartTransactionResultOTO startTransactionResultOTO = startTransactionCallResult.getResult();
		Assert.assertNotNull(startTransactionResultOTO);
		return startTransactionResultOTO;
	}

	private BCiCarModelOptionAssignmentDetailOTO getProtocolCarModelOptionAssignmentDetail(
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId) {

		BCiProtocolCarModelOptionTestParameter protocolCarModelOptionTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelOptionTestParameter();

		BCiMethodCallResult<BCiCarModelOptionAssignmentDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolDiscountFacade.getProtocolCarModelOptionAssignmentDetail(
						aProtocolCarModelId,
						aTransactionId),
				protocolCarModelOptionTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return null;
		}

		BCiCarModelOptionAssignmentDetailOTO carModelOptionAssignmentDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(carModelOptionAssignmentDetailOTO);
		return carModelOptionAssignmentDetailOTO;
	}

	private BCiCarModelOptionAssignmentBrowseViewOTO getProtocolCarModelOptionBrowseView(
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId,
			BCcDataId aCarModelOptionAssignmentTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiProtocolCarModelOptionTestParameter protocolCarModelOptionTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelOptionTestParameter();

		BCiMethodCallResult<BCiCarModelOptionAssignmentBrowseViewOTO> carModelOptionBrowseViewCallResult = BCsAssert.assertMethodCall(
				() -> protocolDiscountFacade.getProtocolCarModelOptionBrowseView(
						aProtocolCarModelId,
						aTransactionId,
						aCarModelOptionAssignmentTransactionId,
						aDataFilter),
				protocolCarModelOptionTestParameter.getExpectedExceptions().getExpectedBrowseViewException());

		if (carModelOptionBrowseViewCallResult.isTestSkipped()) {
			return null;
		}

		BCiCarModelOptionAssignmentBrowseViewOTO carModelOptionAssignmentBrowseViewOTO = carModelOptionBrowseViewCallResult.getResult();

		return carModelOptionAssignmentBrowseViewOTO;
	}

	private BCiCarModelVersionAssignmentDetailOTO getProtocolCarModelVersionAssignmentDetail(
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId) {

		BCiProtocolCarModelVersionTestParameter protocolCarModelVersionTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelVersionTestParameter();

		BCiMethodCallResult<BCiCarModelVersionAssignmentDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolDiscountFacade.getProtocolCarModelVersionAssignmentDetail(
						aProtocolCarModelId,
						aTransactionId),
				protocolCarModelVersionTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return null;
		}

		BCiCarModelVersionAssignmentDetailOTO carModelVersionAssignmentDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(carModelVersionAssignmentDetailOTO);
		return carModelVersionAssignmentDetailOTO;
	}

	private BCiCarModelVersionAssignmentBrowseViewOTO getProtocolCarModelVersionBrowseView(
			BCcDataId aProtocolCarModelId,
			BCcDataId aTransactionId,
			BCcDataId aCarModelVersionAssignmentTransactionId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiProtocolCarModelVersionTestParameter protocolCarModelVersionTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelVersionTestParameter();

		BCiMethodCallResult<BCiCarModelVersionAssignmentBrowseViewOTO> carModelVersionBrowseViewCallResult = BCsAssert.assertMethodCall(
				() -> protocolDiscountFacade.getProtocolCarModelVersionBrowseView(
						aProtocolCarModelId,
						aTransactionId,
						aCarModelVersionAssignmentTransactionId,
						aDataFilter),
				protocolCarModelVersionTestParameter.getExpectedExceptions().getExpectedBrowseViewException());

		if (carModelVersionBrowseViewCallResult.isTestSkipped()) {
			return null;
		}

		BCiCarModelVersionAssignmentBrowseViewOTO carModelVersionAssignmentBrowseViewOTO = carModelVersionBrowseViewCallResult.getResult();

		return carModelVersionAssignmentBrowseViewOTO;
	}

	private BCiProtocolCarModelModificationResultOTO addCarModel(
			BCcDataId aProtocolId,
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aTransactionId) {

		BCiProtocolCarModelTestParameter protocolCarModelTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelTestParameter();

		BCiMethodCallResult<BCiProtocolCarModelModificationResultOTO> addCarModelCallResult = BCsAssert.assertMethodCall(
				() -> protocolDiscountFacade.addCarModel(aProtocolId, aProtocolBaseConditionCarModelId, aTransactionId),
				protocolCarModelTestParameter.getExpectedExceptions().getExpectedCarModelAddingException());

		if (addCarModelCallResult.isTestSkipped()) {
			return null;
		}
		BCiProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO = addCarModelCallResult.getResult();

		Assert.assertNotNull(protocolCarModelModificationResultOTO);
		return protocolCarModelModificationResultOTO;
	}

	/**
	 * Tests profitability study car model detail
	 */
	@Test
	public void testGetProfitabilityStudyCarModelDetail() {

		BCiProtocolCarModelTestParameter protocolCarModelTestParameter = protocolDiscountFacadeTestParameter.getProtocolCarModelTestParameter();

		BCcDataId protocolCarModelId = protocolCarModelTestParameter.getProtocolCarModelId();
		if (protocolCarModelId == null) {
			return;
		}

		BCiMethodCallResult<BCiProfitabilityStudyCarModelDetailOTO> profitabilityStudyCarModelDetailResult = BCsAssert.assertMethodCall(
				() -> protocolDiscountFacade.getProfitabilityStudyCarModelDetail(protocolCarModelId),
				protocolCarModelTestParameter.getExpectedExceptions().getExpectedProfitabilityStudyCarModelDetailException());

		if (profitabilityStudyCarModelDetailResult.isTestSkipped()) {
			return;
		}
		BCiProfitabilityStudyCarModelDetailOTO profitabilityStudyCarModelDetailOTO = profitabilityStudyCarModelDetailResult.getResult();

		Assert.assertNotNull(profitabilityStudyCarModelDetailOTO);
	}
}
