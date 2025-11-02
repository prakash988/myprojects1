package com.bcpraha.prj.psafs.bl.facade.bonus;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.collections4.CollectionUtils;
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
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusCalculationType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusExclusionType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPaymentScheduleType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPerimeter;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusRecipientType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusState;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnReferenceDateType;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.BCiBonusDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCcgdChangedBonusBaseDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCcgdNewBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCiBonusBaseDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCiBonusCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCiBonusModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCiBonusValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCiChangedBonusBaseDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCiNewBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.base.BCigdNewBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCcgdBonusCarModelItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCcgdBonusLevelITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCcgdChangedBonusConfigurationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiAvailableBonusCarModelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusCarModelAdditionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusCarModelItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusConfigurationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusConfigurationValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiBonusLevelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration.BCiChangedBonusConfigurationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.customer.BCcgdChangedBonusCustomerRecipientDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.customer.BCiBonusCustomerItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.customer.BCiBonusCustomerRecipientDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.customer.BCiBonusProtocolItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.customer.BCiChangedBonusCustomerRecipientDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.customer.BCigdChangedBonusCustomerRecipientDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCcgdBonusExclusionConditionItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCcgdBonusExclusionListConditionITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCcgdCarUtilizationExclusionConditionITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCcgdChangedBonusExclusionsDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiBonusExclusionConditionItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiBonusExclusionsDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiCarModelExclusionConditionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiCarModelExclusionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiCarUtilizationExclusionConditionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiChangedBonusExclusionsDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiCustomerExclusionConditionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiCustomerExclusionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiCustomerSubsidiaryExclusionConditionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiCustomerSubsidiaryExclusionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiLeaserExclusionConditionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiLeaserExclusionItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCigdBonusExclusionConditionItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCigdBonusExclusionListConditionITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCigdCarUtilizationExclusionConditionITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCigdChangedBonusExclusionsDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.payment.BCcgdChangedBonusPaymentDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.payment.BCiBonusPaymentDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.payment.BCiChangedBonusPaymentDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.payment.BCigdChangedBonusPaymentDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.BCiProtocolKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiAreaAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;

/**
 * <p>
 * Title: {@link BCtcBonusFacadeTest}
 * </p>
 * <p>
 * Description: bonus facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/2/2021 10:02 AM
 */
public class BCtcBonusFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiBonusFacade bonusFacade;

	private final BCiBonusFacadeTestParameter bonusFacadeTestParameter;

	/**
	 * Constructs {@link BCtcBonusFacadeTest}.
	 *
	 * @param aBonusFacadeTestParameter bonus test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsBonusFacadeTestParameterProvider.class)
	public BCtcBonusFacadeTest(BCiBonusFacadeTestParameter aBonusFacadeTestParameter) {
		bonusFacadeTestParameter = aBonusFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return bonusFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiBonusFacade#getBonusBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetBonusBrowseView() {

		BCiBonusTestParameter bonusTestParameter = this.bonusFacadeTestParameter.getBonusTestParameter();

		testBrowseViewMethod(
				a -> bonusFacade.getBonusBrowseView(null, a), null,
				BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.BONUS_ID, bonusTestParameter.getExpectedBonusCount(),
				bonusTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiBonusFacade#getBonusBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetBonusBrowseExportAsyncProcess() {

		BCiBonusTestParameter bonusTestParameter = this.bonusFacadeTestParameter.getBonusTestParameter();

		testBrowseExportAsyncMethod(
				filter -> bonusFacade.getBonusBrowseExportAsyncProcess(null, filter), null,
				BCcgTOMetadata.BONUS_BONUS_ITEM_OTO.class, bonusTestParameter.getExpectedExceptions()
		);
	}

	/**
	 * Tests {@link BCiBonusFacade#getBonusDetail(BCcDataId)}
	 */
	@Test
	public void testGetBonusDetail() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();

		testViewDetailMethod(
				bonusTestParameter.getBonusId(),
				bonusFacade::getBonusDetail,
				bonusTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiBonusFacade#getBonusDetailForNew(BCcDataId)}
	 */
	@Test
	public void testGetBonusDetailForNew() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();

		BCiMethodCallResult<BCiBonusDetailOTO> result = BCsAssert.assertMethodCall(
				() -> bonusFacade.getBonusDetailForNew(bonusTestParameter.getCustomerId()),
				bonusTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiBonusDetailOTO bonusDetailOTO = result.getResult();
		Assert.assertNotNull(bonusDetailOTO);
	}

	/**
	 * Tests {@link BCiBonusFacade#createBonus(BCiNewBonusITO)}
	 */
	@Test
	public void testCreateBonus() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();

		BCigdNewBonusITO newBonusITO = new BCcgdNewBonusITO();
		newBonusITO.setCustomerId(bonusTestParameter.getNewCustomerId());
		newBonusITO.setMarketId(bonusTestParameter.getNewMarketId());
		newBonusITO.setMandantId(bonusTestParameter.getNewMandantId());
		newBonusITO.setBonusType(bonusTestParameter.getNewBonusType());
		newBonusITO.setBonusRecipientType(BCnBonusRecipientType.CUSTOMER);
		newBonusITO.setBonusName("bonus_name");
		newBonusITO.setBonusShortName("bn");
		newBonusITO.setBonusOwnerAreaId(bonusTestParameter.getNewBonusOwnerAreaId());
		newBonusITO.setBonusPerimeter(bonusTestParameter.getNewBonusPerimeter());
		newBonusITO.setValidSince(bonusTestParameter.getNewValidSince());
		newBonusITO.setValidUntil(bonusTestParameter.getNewValidUntil());
		newBonusITO.setBonusState(bonusTestParameter.getNewBonusState());
		newBonusITO.setReferenceDateType(BCnReferenceDateType.DELIVERY);
		newBonusITO.setPaymentDate(bonusTestParameter.getNewPaymentDate());
		newBonusITO.setTotalAmount(bonusTestParameter.getNewTotalAmount());
		newBonusITO.setComment("comment");
		newBonusITO.setInternalComment("internal_comment");

		BCiMethodCallResult<BCiBonusCreationResultOTO> createBonusResult = BCsAssert.assertMethodCall(
				() -> bonusFacade.createBonus(newBonusITO),
				bonusTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (createBonusResult.isTestSkipped()) {
			return;
		}

		BCiBonusCreationResultOTO bonusCreationResultOTO = createBonusResult.getResult();
		BCcDataId bonusId = bonusCreationResultOTO.getBonusId();

		BCiBonusDetailOTO bonusDetailOTO = bonusFacade.getBonusDetail(bonusId);
		Assert.assertNotNull(bonusDetailOTO);

		BCiBonusBaseDataOTO bonusBaseDataOTO = bonusFacade.getBonusBaseData(bonusId);
		Assert.assertNotNull(bonusBaseDataOTO);
	}

	/**
	 * Tests {@link BCiBonusFacade#deleteBonus(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteBonus() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();

		testDeleteMethod(
				bonusTestParameter.getBonusId(),
				bonusFacade::deleteBonus,
				bonusFacade::getBonusDetail,
				bonusTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiBonusFacade#getBonusBaseData(BCcDataId)}
	 */
	@Test
	public void testGetBonusBaseData() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();

		BCiMethodCallResult<BCiBonusBaseDataOTO> result = BCsAssert.assertMethodCall(
				() -> bonusFacade.getBonusBaseData(bonusTestParameter.getBonusId()),
				bonusTestParameter.getExpectedExceptions().getExpectedBonusBaseDataViewingException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiBonusBaseDataOTO bonusBaseDataOTO = result.getResult();
		Assert.assertNotNull(bonusBaseDataOTO);
	}

	/**
	 * Tests {@link BCiBonusFacade#getBonusBaseDataForNew(BCcDataId)}
	 */
	@Test
	public void testGetBonusBaseDataForNew() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();

		BCiMethodCallResult<BCiBonusBaseDataOTO> result = BCsAssert.assertMethodCall(
				() -> bonusFacade.getBonusBaseDataForNew(bonusTestParameter.getCustomerId()),
				bonusTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiBonusBaseDataOTO bonusBaseDataOTO = result.getResult();
		Assert.assertNotNull(bonusBaseDataOTO);
	}

	/**
	 * Tests {@link BCiBonusFacade#modifyBonusBaseData(BCiChangedBonusBaseDataITO)}
	 */
	@Test
	public void testModifyBonusBaseData() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();

		final BCcDataId bonusId = bonusTestParameter.getBonusId();

		if (bonusId == null) {
			return;
		}

		BCiMethodCallResult<BCiBonusBaseDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> bonusFacade.getBonusBaseData(bonusId),
				bonusTestParameter.getExpectedExceptions().getExpectedBonusBaseDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		String newBonusShortName = "new_bonus_short_name";

		BCiBonusBaseDataOTO bonusBaseDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(bonusBaseDataOTO);

		BCiAreaAssigmentOTO bonusOwnerAreaOTO = bonusBaseDataOTO.getBonusOwnerArea();

		BCcgdChangedBonusBaseDataITO changedBonusBaseDataITO = new BCcgdChangedBonusBaseDataITO();
		changedBonusBaseDataITO.setChangeTimestamp(bonusBaseDataOTO.getChangeTimestamp());
		changedBonusBaseDataITO.setBonusId(bonusId);

		changedBonusBaseDataITO.setBonusName(bonusBaseDataOTO.getBonusName());
		changedBonusBaseDataITO.setBonusShortName(newBonusShortName);
		changedBonusBaseDataITO.setBonusOwnerAreaId(bonusOwnerAreaOTO == null ? null : bonusOwnerAreaOTO.getId());
		changedBonusBaseDataITO.setBonusPerimeter(bonusBaseDataOTO.getBonusPerimeter());
		changedBonusBaseDataITO.setValidSince(bonusBaseDataOTO.getValidSince());
		changedBonusBaseDataITO.setValidUntil(bonusBaseDataOTO.getValidUntil());
		changedBonusBaseDataITO.setBonusRecipientType(bonusBaseDataOTO.getBonusRecipientType());
		changedBonusBaseDataITO.setBonusState(bonusBaseDataOTO.getBonusState());
		changedBonusBaseDataITO.setReferenceDateType(bonusBaseDataOTO.getReferenceDateType());
		changedBonusBaseDataITO.setPaymentDate(bonusBaseDataOTO.getPaymentDate());
		changedBonusBaseDataITO.setTotalAmount(bonusBaseDataOTO.getTotalAmount());
		changedBonusBaseDataITO.setComment(bonusBaseDataOTO.getComment());
		changedBonusBaseDataITO.setInternalComment(bonusBaseDataOTO.getInternalComment());

		BCiMethodCallResult<BCiBonusModificationResultOTO> modificationMethodCallResult = BCsAssert.assertMethodCall(
				() -> bonusFacade.modifyBonusBaseData(changedBonusBaseDataITO),
				bonusTestParameter.getExpectedExceptions().getExpectedBonusBaseDataModificationException());

		if (modificationMethodCallResult.isTestSkipped()) {
			return;
		}

		methodCallResult = BCsAssert.assertMethodCall(
				() -> bonusFacade.getBonusBaseData(bonusId),
				bonusTestParameter.getExpectedExceptions().getExpectedBonusBaseDataViewingException());

		BCiBonusBaseDataOTO newBonusBaseDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(bonusBaseDataOTO);
		Assert.assertEquals(newBonusBaseDataOTO.getBonusShortName(), newBonusShortName);
	}

	/**
	 * Tests {@link BCiBonusFacade#validateBonusAttributes(BCcDataId, BCcDataId, BCcDataId, BCcDataId, BCnBonusType, BCnBonusState)}
	 */
	@Test
	public void testValidateBonusAttributes() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();

		BCiBonusValidationResultOTO bonusValidationResultOTO = bonusFacade.validateBonusAttributes(
				bonusTestParameter.getNewMarketId(),
				bonusTestParameter.getNewMandantId(),
				null,
				bonusTestParameter.getNewBonusOwnerAreaId(),
				bonusTestParameter.getNewBonusType(),
				bonusTestParameter.getNewBonusState());

		Assert.assertNotNull(bonusValidationResultOTO);
		Assert.assertTrue(bonusValidationResultOTO.isSuccess());
	}

	/**
	 * Tests {@link BCiBonusFacade#getAvailableMandantList(BCcDataId)}
	 */
	@Test
	public void testGetAvailableFilterMandantList() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();

		if (bonusTestParameter.getNewMarketId() == null) {
			return;
		}

		List<BCiMandantKeyValueOTO> availableMandantList = bonusFacade.getAvailableMandantList(bonusTestParameter.getNewMarketId());

		Assert.assertNotNull(availableMandantList);
		Assert.assertFalse(availableMandantList.isEmpty());

	}

	/**
	 * Tests {@link BCiBonusFacade#getAvailableBonusOwnerAreaList(BCcDataId, BCcDataId, BCnBonusPerimeter, BCcDataId, String)}
	 */
	@Test
	public void testGetAvailableBonusOwnerAreaList() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();

		if (bonusTestParameter.getNewMarketId() == null
				|| bonusTestParameter.getNewMandantId() == null
				|| bonusTestParameter.getNewBonusPerimeter() == null) {
			return;
		}

		List<BCiAreaAssigmentOTO> bonusOwnerAreaList = bonusFacade.getAvailableBonusOwnerAreaList(
				bonusTestParameter.getNewMarketId(),
				bonusTestParameter.getNewMandantId(),
				bonusTestParameter.getNewBonusPerimeter(),
				null,
				null);

		Assert.assertNotNull(bonusOwnerAreaList);
		Assert.assertFalse(bonusOwnerAreaList.isEmpty());
	}

	/**
	 * Tests {@link BCiBonusFacade#getAvailableBonusStateList(BCcDataId, BCcDataId, BCnBonusType)}
	 */
	@Test
	public void testGetAvailableBonusStateList() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();

		List<BCnBonusState> bonusStateList = bonusFacade.getAvailableBonusStateList(
				bonusTestParameter.getBonusId(),
				bonusTestParameter.getNewBonusOwnerAreaId(),
				bonusTestParameter.getNewBonusType());

		Assert.assertNotNull(bonusStateList);
		Assert.assertFalse(bonusStateList.isEmpty());
	}

	/**
	 * Tests {@link BCiBonusFacade#getBonusCustomerRecipientData(BCcDataId)}
	 */
	@Test
	public void testGetBonusCustomerRecipientData() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();

		BCiMethodCallResult<BCiBonusCustomerRecipientDataOTO> result = BCsAssert.assertMethodCall(
				() -> bonusFacade.getBonusCustomerRecipientData(bonusTestParameter.getBonusId()),
				bonusTestParameter.getExpectedExceptions().getExpectedBonusCustomerRecipientDataViewingException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiBonusCustomerRecipientDataOTO bonusCustomerRecipientDataOTO = result.getResult();
		Assert.assertNotNull(bonusCustomerRecipientDataOTO);
		Assert.assertNotNull(bonusCustomerRecipientDataOTO.getBonusCustomerList());
		Assert.assertNotNull(bonusCustomerRecipientDataOTO.getBonusProtocolList());
	}

	/**
	 * Tests {@link BCiBonusFacade#modifyBonusCustomerRecipientData(BCiChangedBonusCustomerRecipientDataITO)}
	 */
	@Test
	public void testModifyBonusCustomerRecipientData() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();

		BCiMethodCallResult<BCiBonusCustomerRecipientDataOTO> getBonusCustomerRecipientDataResult = BCsAssert.assertMethodCall(
				() -> bonusFacade.getBonusCustomerRecipientData(bonusTestParameter.getBonusId()),
				bonusTestParameter.getExpectedExceptions().getExpectedBonusCustomerRecipientDataViewingException());
		if (getBonusCustomerRecipientDataResult.isTestSkipped()) {
			return;
		}

		BCiBonusCustomerRecipientDataOTO bonusCustomerRecipientDataOTO = getBonusCustomerRecipientDataResult.getResult();
		Assert.assertNotNull(bonusCustomerRecipientDataOTO);

		List<BCcDataId> customerIdList = bonusTestParameter.getCustomerIdList();
		List<BCcDataId> protocolIdList = bonusTestParameter.getProtocolIdList();

		if (customerIdList == null) {  // leave the list unmodified
			customerIdList = bonusCustomerRecipientDataOTO.getBonusCustomerList().stream()
					.map(BCiBonusCustomerItemOTO::getCustomerId)
					.collect(Collectors.toList());
		}
		if (protocolIdList == null) {
			protocolIdList = bonusCustomerRecipientDataOTO.getBonusProtocolList().stream()
					.map(BCiBonusProtocolItemOTO::getProtocolId)
					.collect(Collectors.toList());
		}

		BCigdChangedBonusCustomerRecipientDataITO changedBonusCustomerRecipientDataITO = new BCcgdChangedBonusCustomerRecipientDataITO();
		changedBonusCustomerRecipientDataITO.setBonusId(bonusCustomerRecipientDataOTO.getBonusId());
		changedBonusCustomerRecipientDataITO.setCustomerIdList(customerIdList);
		changedBonusCustomerRecipientDataITO.setProtocolIdList(protocolIdList);
		changedBonusCustomerRecipientDataITO.setTripartiteSalesInclusionType(bonusCustomerRecipientDataOTO.getTripartiteSalesInclusionType());
		changedBonusCustomerRecipientDataITO.setChangeTimestamp(bonusCustomerRecipientDataOTO.getChangeTimestamp());

		BCiMethodCallResult<BCiBonusModificationResultOTO> modifyBonusCustomerRecipientDataResult = BCsAssert.assertMethodCall(
				() -> bonusFacade.modifyBonusCustomerRecipientData(changedBonusCustomerRecipientDataITO),
				bonusTestParameter.getExpectedExceptions().getExpectedBonusCustomerRecipientDataModificationException());
		if (modifyBonusCustomerRecipientDataResult.isTestSkipped()) {
			return;
		}

		BCiBonusCustomerRecipientDataOTO modifiedBonusCustomerRecipientDataOTO = bonusFacade.getBonusCustomerRecipientData(
				bonusTestParameter.getBonusId());
		Assert.assertNotNull(modifiedBonusCustomerRecipientDataOTO);

		List<BCcDataId> modifiedCustomerIdList = modifiedBonusCustomerRecipientDataOTO.getBonusCustomerList().stream()
				.map(BCiBonusCustomerItemOTO::getCustomerId)
				.collect(Collectors.toList());
		List<BCcDataId> modifiedProtocolIdList = modifiedBonusCustomerRecipientDataOTO.getBonusProtocolList().stream()
				.map(BCiBonusProtocolItemOTO::getProtocolId)
				.collect(Collectors.toList());
		Assert.assertTrue(CollectionUtils.isEqualCollection(modifiedCustomerIdList, changedBonusCustomerRecipientDataITO.getCustomerIdList()));
		Assert.assertTrue(CollectionUtils.isEqualCollection(modifiedProtocolIdList, changedBonusCustomerRecipientDataITO.getProtocolIdList()));
	}

	/**
	 * Tests {@link BCiBonusFacade#getBonusProtocolItemForNewProtocol(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetBonusProtocolItemForNewProtocol() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();

		List<BCcDataId> protocolIdList = bonusTestParameter.getProtocolIdList();
		if (protocolIdList == null || protocolIdList.isEmpty()) {
			return;
		}
		BCcDataId protocolId = protocolIdList.get(0);

		BCiMethodCallResult<BCiBonusProtocolItemOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> bonusFacade.getBonusProtocolItemForNewProtocol(
						bonusTestParameter.getBonusId(),
						protocolId),
				bonusTestParameter.getExpectedExceptions().getExpectedBonusCustomerRecipientDataModificationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiBonusProtocolItemOTO bonusProtocolItemOTO = methodCallResult.getResult();

		Assert.assertEquals(bonusProtocolItemOTO.getProtocolId(), protocolId);
	}

	/**
	 * Tests {@link BCiBonusFacade#getBonusCustomerItemForNewCustomer(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetBonusCustomerItemForNewCustomer() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();

		List<BCcDataId> customerIdList = bonusTestParameter.getCustomerIdList();
		if (customerIdList == null || customerIdList.isEmpty()) {
			return;
		}
		BCcDataId customerId = customerIdList.get(0);

		BCiMethodCallResult<BCiBonusCustomerItemOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> bonusFacade.getBonusCustomerItemForNewCustomer(
						bonusTestParameter.getBonusId(),
						customerId),
				bonusTestParameter.getExpectedExceptions().getExpectedBonusCustomerRecipientDataModificationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiBonusCustomerItemOTO bonusCustomerItemOTO = methodCallResult.getResult();

		Assert.assertEquals(bonusCustomerItemOTO.getCustomerId(), customerId);
	}

	/**
	 * Tests {@link BCiBonusFacade#getBonusConfigurationData(BCcDataId)}
	 */
	@Test
	public void testGetBonusConfigurationData() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();

		BCiMethodCallResult<BCiBonusConfigurationDataOTO> result = BCsAssert.assertMethodCall(
				() -> bonusFacade.getBonusConfigurationData(bonusTestParameter.getBonusId()),
				bonusTestParameter.getExpectedExceptions().getExpectedBonusConfigurationDataViewingException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiBonusConfigurationDataOTO bonusConfigurationDataOTO = result.getResult();
		Assert.assertNotNull(bonusConfigurationDataOTO);
		Assert.assertNotNull(bonusConfigurationDataOTO.getBonusId());
		Assert.assertNotNull(bonusConfigurationDataOTO.getBonusType());
		Assert.assertNotNull(bonusConfigurationDataOTO.getBonusCalculationType());
	}

	/**
	 * Tests {@link BCiBonusFacade#modifyBonusConfigurationData(BCiChangedBonusConfigurationDataITO)}
	 */
	@Test
	public void testModifyBonusConfigurationData() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();

		final BCcDataId bonusId = bonusTestParameter.getBonusId();

		if (bonusId == null) {
			return;
		}

		BCiMethodCallResult<BCiBonusConfigurationDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> bonusFacade.getBonusConfigurationData(bonusId),
				bonusTestParameter.getExpectedExceptions().getExpectedBonusBaseDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiBonusConfigurationDataOTO bonusConfigurationDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(bonusConfigurationDataOTO);

		BCcgdBonusLevelITO bonusLevelITO = new BCcgdBonusLevelITO();
		bonusLevelITO.setBonusLevelId(null);
		bonusLevelITO.setBonusLevelIdent("level1");
		bonusLevelITO.setVolumeFrom(1);
		bonusLevelITO.setVolumeTo(5);
		bonusLevelITO.setBonusValue(BigDecimal.TEN);

		BCcgdBonusLevelITO bonusLevelITO2 = new BCcgdBonusLevelITO();
		bonusLevelITO2.setBonusLevelId(null);
		bonusLevelITO2.setBonusLevelIdent("level1");
		bonusLevelITO2.setVolumeFrom(6);
		bonusLevelITO2.setVolumeTo(null);
		bonusLevelITO2.setBonusValue(BigDecimal.TEN);

		List<BCiBonusCarModelItemITO> carModelList = new ArrayList<>();
		BCcDataId carModelId = bonusTestParameter.getCarModelId();
		if (carModelId != null) {
			BCcgdBonusCarModelItemITO bonusCarModelItemITO = new BCcgdBonusCarModelItemITO();
			bonusCarModelItemITO.setTargetVolume(5);
			bonusCarModelItemITO.setCarModelId(carModelId);
			carModelList.add(bonusCarModelItemITO);
		}

		BCnBonusCalculationType calculationType = bonusConfigurationDataOTO.getBonusCalculationType() != null
				? bonusConfigurationDataOTO.getBonusCalculationType()
				: BCnBonusCalculationType.PRICE_PERCENTAGE;

		BCcgdChangedBonusConfigurationDataITO changedBonusConfigurationDataITO = new BCcgdChangedBonusConfigurationDataITO();
		changedBonusConfigurationDataITO.setBonusId(bonusTestParameter.getBonusId());
		changedBonusConfigurationDataITO.setBonusCalculationType(calculationType);
		changedBonusConfigurationDataITO.setPricePerCar(null);
		changedBonusConfigurationDataITO.setTotalTargetVolume(1);
		changedBonusConfigurationDataITO.setChangeTimestamp(bonusConfigurationDataOTO.getChangeTimestamp());
		changedBonusConfigurationDataITO.setBonusCarModelList(carModelList);
		changedBonusConfigurationDataITO.setBonusLevelList(List.of(bonusLevelITO, bonusLevelITO2));

		BCsAssert.assertMethodCall(
				() -> bonusFacade.modifyBonusConfigurationData(changedBonusConfigurationDataITO),
				bonusTestParameter.getExpectedExceptions().getExpectedBonusConfigurationDataModificationException());

	}

	/**
	 * Tests {@link BCiBonusFacade#validateBonusConfigurationAttributes(BCcDataId, BCnBonusCalculationType)}
	 */
	@Test
	public void testValidateBonusConfigurationAttributes() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();

		BCiMethodCallResult<BCiBonusConfigurationValidationResultOTO> result = BCsAssert.assertMethodCall(
				() -> bonusFacade.validateBonusConfigurationAttributes(bonusTestParameter.getBonusId(), BCnBonusCalculationType.AMOUNT_PER_CAR),
				bonusTestParameter.getExpectedExceptions().getExpectedBonusConfigurationDataModificationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiBonusConfigurationValidationResultOTO bonusConfigurationValidationResultOTO = result.getResult();
		Assert.assertNotNull(bonusConfigurationValidationResultOTO);
	}

	/**
	 * Tests {@link BCiBonusFacade#getBonusLevelForNew(BCcDataId, Integer)}
	 */
	@Test
	public void testGetBonusLevelForNew() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();

		BCiMethodCallResult<BCiBonusLevelOTO> result = BCsAssert.assertMethodCall(
				() -> bonusFacade.getBonusLevelForNew(bonusTestParameter.getBonusId(), 0),
				bonusTestParameter.getExpectedExceptions().getExpectedBonusConfigurationDataModificationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiBonusLevelOTO bonusLevelOTO = result.getResult();
		Assert.assertNotNull(bonusLevelOTO);
	}

	/**
	 * Tests {@link BCiBonusFacade#getBonusCarModelItemForNewCarModel(BCcDataId, BCcDataId, List, List)}
	 */
	@Test
	public void testGetBonusCarModelItemForNewCarModel() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();

		BCcDataId carModelId = bonusTestParameter.getCarModelId();
		if (carModelId == null) {
			return;
		}

		BCiMethodCallResult<BCiBonusCarModelAdditionResultOTO> result = BCsAssert.assertMethodCall(
				() -> bonusFacade.getBonusCarModelItemForNewCarModel(
						bonusTestParameter.getBonusId(),
						carModelId,
						Collections.emptyList(),
						Collections.emptyList()),
				bonusTestParameter.getExpectedExceptions().getExpectedBonusConfigurationDataModificationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiBonusCarModelAdditionResultOTO bonusCarModelAdditionResultOTO = result.getResult();
		Assert.assertNotNull(bonusCarModelAdditionResultOTO);
	}

	/**
	 * Tests {@link BCiBonusFacade#getAvailableBonusCarModelList(BCcDataId, String, List)}
	 */
	@Test
	public void testGetAvailableBonusCarModelList() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();

		BCiMethodCallResult<List<BCiAvailableBonusCarModelOTO>> result = BCsAssert.assertMethodCall(
				() -> bonusFacade.getAvailableBonusCarModelList(bonusTestParameter.getBonusId(), null, Collections.emptyList()),
				bonusTestParameter.getExpectedExceptions().getExpectedBonusConfigurationDataModificationException());

		if (result.isTestSkipped()) {
			return;
		}

		List<BCiAvailableBonusCarModelOTO> availableBonusCarModelList = result.getResult();
		Assert.assertNotNull(availableBonusCarModelList);
	}

	/**
	 * Tests {@link BCiBonusFacade#getBonusExclusionsData(BCcDataId)}
	 */
	@Test
	public void testGetBonusExclusionsData() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();

		BCiMethodCallResult<BCiBonusExclusionsDataOTO> result = BCsAssert.assertMethodCall(
				() -> bonusFacade.getBonusExclusionsData(bonusTestParameter.getBonusId()),
				bonusTestParameter.getExpectedExceptions().getExpectedBonusExclusionsDataViewingException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiBonusExclusionsDataOTO bonusExclusionsDataOTO = result.getResult();
		Assert.assertNotNull(bonusExclusionsDataOTO);
		Assert.assertNotNull(bonusExclusionsDataOTO.getBonusId());
	}

	/**
	 * Tests {@link BCiBonusFacade#modifyBonusExclusionsData(BCiChangedBonusExclusionsDataITO)}
	 */
	@Test
	public void testModifyBonusExclusionsData() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();

		BCiMethodCallResult<BCiBonusExclusionsDataOTO> getBonusExclusionsDataResult = BCsAssert.assertMethodCall(
				() -> bonusFacade.getBonusExclusionsData(bonusTestParameter.getBonusId()),
				bonusTestParameter.getExpectedExceptions().getExpectedBonusExclusionsDataViewingException());
		if (getBonusExclusionsDataResult.isTestSkipped()) {
			return;
		}

		BCiBonusExclusionsDataOTO bonusExclusionsDataOTO = getBonusExclusionsDataResult.getResult();
		Assert.assertNotNull(bonusExclusionsDataOTO);

		BCiCarUtilizationExclusionConditionOTO carUtilizationExclusionConditionOTO = bonusExclusionsDataOTO.getCarUtilizationExclusionCondition();
		BCiCustomerExclusionConditionOTO customerExclusionConditionOTO = bonusExclusionsDataOTO.getCustomerExclusionCondition();
		BCiCustomerSubsidiaryExclusionConditionOTO customerSubsidiaryExclusionConditionOTO
				= bonusExclusionsDataOTO.getCustomerSubsidiaryExclusionCondition();
		BCiLeaserExclusionConditionOTO leaserExclusionConditionOTO = bonusExclusionsDataOTO.getLeaserExclusionCondition();
		BCiCarModelExclusionConditionOTO carModelExclusionConditionOTO = bonusExclusionsDataOTO.getCarModelExclusionCondition();

		List<BCiBonusExclusionConditionItemITO> excludedCustomerList = bonusTestParameter.getExcludedCustomerItemList();
		List<BCiBonusExclusionConditionItemITO> excludedCustomerSubsidiaryList = bonusTestParameter.getExcludedCustomerSubsidiaryItemList();
		List<BCiBonusExclusionConditionItemITO> excludedLeaserItemList = bonusTestParameter.getExcludedLeaserItemList();
		List<BCiBonusExclusionConditionItemITO> excludedCarModelList = bonusTestParameter.getExcludedCarModelItemList();

		if (excludedCustomerList == null) {  // leave the list unmodified
			excludedCustomerList = customerExclusionConditionOTO.getItemList().stream()
					.map(e -> {
						BCigdBonusExclusionConditionItemITO bonusExclusionConditionItemITO = new BCcgdBonusExclusionConditionItemITO();
						bonusExclusionConditionItemITO.setItemId(e.getCustomerId());
						bonusExclusionConditionItemITO.setExclusionDescription(e.getExclusionDescription());
						return bonusExclusionConditionItemITO;
					})
					.collect(Collectors.toList());
		}
		if (excludedCustomerSubsidiaryList == null) {  // leave the list unmodified
			excludedCustomerSubsidiaryList = bonusExclusionsDataOTO.getCustomerSubsidiaryExclusionCondition().getItemList().stream()
					.map(e -> {
						BCigdBonusExclusionConditionItemITO bonusExclusionConditionItemITO = new BCcgdBonusExclusionConditionItemITO();
						bonusExclusionConditionItemITO.setItemId(e.getCustomerId());
						bonusExclusionConditionItemITO.setExclusionDescription(e.getExclusionDescription());
						return bonusExclusionConditionItemITO;
					})
					.collect(Collectors.toList());
		}
		if (excludedLeaserItemList == null) {  // leave the list unmodified
			excludedLeaserItemList = bonusExclusionsDataOTO.getLeaserExclusionCondition().getItemList().stream()
					.map(e -> {
						BCigdBonusExclusionConditionItemITO bonusExclusionConditionItemITO = new BCcgdBonusExclusionConditionItemITO();
						bonusExclusionConditionItemITO.setItemId(e.getLeaserId());
						bonusExclusionConditionItemITO.setExclusionDescription(e.getExclusionDescription());
						return bonusExclusionConditionItemITO;
					})
					.collect(Collectors.toList());
		}
		if (excludedCarModelList == null) {
			excludedCarModelList = bonusExclusionsDataOTO.getCarModelExclusionCondition().getItemList().stream()
					.map(e -> {
						BCigdBonusExclusionConditionItemITO bonusExclusionConditionItemITO = new BCcgdBonusExclusionConditionItemITO();
						bonusExclusionConditionItemITO.setItemId(e.getCarModelId());
						bonusExclusionConditionItemITO.setExclusionDescription(e.getExclusionDescription());
						return bonusExclusionConditionItemITO;
					})
					.collect(Collectors.toList());
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCigdCarUtilizationExclusionConditionITO carUtilizationExclusionConditionITO;
		if (BCnPermissionLevel.ENABLED.equals(carUtilizationExclusionConditionOTO.getBonusExclusionConditionPermissionLevel())) {

			carUtilizationExclusionConditionITO = new BCcgdCarUtilizationExclusionConditionITO();
			carUtilizationExclusionConditionITO.setCarUtilizationType(bonusTestParameter.getCarUtilizationType());
			carUtilizationExclusionConditionITO.setExclusionType(
					carUtilizationExclusionConditionOTO.getExclusionType() == null
							? BCnBonusExclusionType.NOT_PAID
							: carUtilizationExclusionConditionOTO.getExclusionType());
			carUtilizationExclusionConditionITO.setValidSince(
					carUtilizationExclusionConditionOTO.getValidSince() == null ? currentDate : carUtilizationExclusionConditionOTO.getValidSince());
			carUtilizationExclusionConditionITO.setValidUntil(
					carUtilizationExclusionConditionOTO.getValidUntil() == null ? currentDate : carUtilizationExclusionConditionOTO.getValidUntil());
		}
		else {
			carUtilizationExclusionConditionITO = null;
		}

		BCigdBonusExclusionListConditionITO customerExclusionConditionITO;
		if (BCnPermissionLevel.ENABLED.equals(customerExclusionConditionOTO.getBonusExclusionConditionPermissionLevel())) {

			customerExclusionConditionITO = new BCcgdBonusExclusionListConditionITO();
			customerExclusionConditionITO.setItemList(excludedCustomerList);
			customerExclusionConditionITO.setExclusionType(customerExclusionConditionOTO.getExclusionType() == null
					? BCnBonusExclusionType.NOT_COUNTED
					: customerExclusionConditionOTO.getExclusionType());
			customerExclusionConditionITO.setValidSince(
					customerExclusionConditionOTO.getValidSince() == null
							? currentDate
							: customerExclusionConditionOTO.getValidSince());
			customerExclusionConditionITO.setValidUntil(
					customerExclusionConditionOTO.getValidUntil() == null
							? currentDate
							: customerExclusionConditionOTO.getValidUntil());
		}
		else {
			customerExclusionConditionITO = null;
		}

		BCigdBonusExclusionListConditionITO customerSubsidiaryExclusionConditionITO;
		if (BCnPermissionLevel.ENABLED.equals(customerSubsidiaryExclusionConditionOTO.getBonusExclusionConditionPermissionLevel())) {

			customerSubsidiaryExclusionConditionITO = new BCcgdBonusExclusionListConditionITO();
			customerSubsidiaryExclusionConditionITO.setItemList(excludedCustomerSubsidiaryList);
			customerSubsidiaryExclusionConditionITO.setExclusionType(customerSubsidiaryExclusionConditionOTO.getExclusionType() == null
					? BCnBonusExclusionType.NOT_COUNTED
					: customerSubsidiaryExclusionConditionOTO.getExclusionType());
			customerSubsidiaryExclusionConditionITO.setValidSince(
					customerSubsidiaryExclusionConditionOTO.getValidSince() == null
							? currentDate
							: customerSubsidiaryExclusionConditionOTO.getValidSince());
			customerSubsidiaryExclusionConditionITO.setValidUntil(
					customerSubsidiaryExclusionConditionOTO.getValidUntil() == null
							? currentDate
							: customerSubsidiaryExclusionConditionOTO.getValidUntil());
		}
		else {
			customerSubsidiaryExclusionConditionITO = null;
		}

		BCigdBonusExclusionListConditionITO leaserExclusionConditionITO;
		if (BCnPermissionLevel.ENABLED.equals(leaserExclusionConditionOTO.getBonusExclusionConditionPermissionLevel())) {

			leaserExclusionConditionITO = new BCcgdBonusExclusionListConditionITO();
			leaserExclusionConditionITO.setItemList(excludedLeaserItemList);
			leaserExclusionConditionITO.setExclusionType(
					leaserExclusionConditionOTO.getExclusionType() == null
							? BCnBonusExclusionType.NOT_PAID
							: leaserExclusionConditionOTO.getExclusionType());
			leaserExclusionConditionITO.setValidSince(
					leaserExclusionConditionOTO.getValidSince() == null ? currentDate : leaserExclusionConditionOTO.getValidSince());
			leaserExclusionConditionITO.setValidUntil(
					leaserExclusionConditionOTO.getValidUntil() == null ? currentDate : leaserExclusionConditionOTO.getValidUntil());
		}
		else {
			leaserExclusionConditionITO = null;
		}

		BCigdBonusExclusionListConditionITO carModelExclusionConditionITO;
		if (BCnPermissionLevel.ENABLED.equals(carModelExclusionConditionOTO.getBonusExclusionConditionPermissionLevel())) {

			carModelExclusionConditionITO = new BCcgdBonusExclusionListConditionITO();
			carModelExclusionConditionITO.setItemList(excludedCarModelList);
			carModelExclusionConditionITO.setExclusionType(
					carModelExclusionConditionOTO.getExclusionType() == null
							? BCnBonusExclusionType.NOT_PAID
							: carModelExclusionConditionOTO.getExclusionType());
			carModelExclusionConditionITO.setValidSince(
					carModelExclusionConditionOTO.getValidSince() == null ? currentDate : carModelExclusionConditionOTO.getValidSince());
			carModelExclusionConditionITO.setValidUntil(
					carModelExclusionConditionOTO.getValidUntil() == null ? currentDate : carModelExclusionConditionOTO.getValidUntil());
		}
		else {
			carModelExclusionConditionITO = null;
		}

		BCigdChangedBonusExclusionsDataITO changedBonusExclusionsDataITO = new BCcgdChangedBonusExclusionsDataITO();
		changedBonusExclusionsDataITO.setBonusId(bonusExclusionsDataOTO.getBonusId());
		changedBonusExclusionsDataITO.setCarUtilizationExclusionCondition(carUtilizationExclusionConditionITO);
		changedBonusExclusionsDataITO.setCustomerExclusionCondition(customerExclusionConditionITO);
		changedBonusExclusionsDataITO.setCustomerSubsidiaryExclusionCondition(customerSubsidiaryExclusionConditionITO);
		changedBonusExclusionsDataITO.setLeaserExclusionCondition(leaserExclusionConditionITO);
		changedBonusExclusionsDataITO.setCarModelExclusionCondition(carModelExclusionConditionITO);
		changedBonusExclusionsDataITO.setChangeTimestamp(bonusExclusionsDataOTO.getChangeTimestamp());

		BCiMethodCallResult<BCiBonusModificationResultOTO> modifyBonusExclusionsDataResult = BCsAssert.assertMethodCall(
				() -> bonusFacade.modifyBonusExclusionsData(changedBonusExclusionsDataITO),
				bonusTestParameter.getExpectedExceptions().getExpectedBonusExclusionsDataModificationException());
		if (modifyBonusExclusionsDataResult.isTestSkipped()) {
			return;
		}

		BCiBonusExclusionsDataOTO modifiedBonusExclusionsDataOTO = bonusFacade.getBonusExclusionsData(bonusTestParameter.getBonusId());
		Assert.assertNotNull(modifiedBonusExclusionsDataOTO);

		List<BCcDataId> modifiedCustomerIdList = modifiedBonusExclusionsDataOTO.getCustomerExclusionCondition().getItemList().stream()
				.map(BCiCustomerExclusionItemOTO::getCustomerId)
				.collect(Collectors.toList());
		List<BCcDataId> modifiedCustomerSubsidiaryIdList = modifiedBonusExclusionsDataOTO.getCustomerSubsidiaryExclusionCondition().getItemList().stream()
				.map(BCiCustomerSubsidiaryExclusionItemOTO::getCustomerId)
				.collect(Collectors.toList());
		List<BCcDataId> modifiedCarModelIdList = modifiedBonusExclusionsDataOTO.getCarModelExclusionCondition().getItemList().stream()
				.map(BCiCarModelExclusionItemOTO::getCarModelId)
				.collect(Collectors.toList());

		List<BCcDataId> changedCustomerIdList = customerExclusionConditionITO == null
				? Collections.emptyList()
				: customerExclusionConditionITO.getItemList().stream()
						.map(BCiBonusExclusionConditionItemITO::getItemId)
						.collect(Collectors.toList());
		List<BCcDataId> changedCustomerSubsidiaryIdList = customerSubsidiaryExclusionConditionITO == null
				? Collections.emptyList()
				: customerSubsidiaryExclusionConditionITO.getItemList().stream()
						.map(BCiBonusExclusionConditionItemITO::getItemId)
						.collect(Collectors.toList());
		List<BCcDataId> changedCarModelIdList =
				carModelExclusionConditionITO == null ? Collections.emptyList() : carModelExclusionConditionITO.getItemList().stream()
						.map(BCiBonusExclusionConditionItemITO::getItemId)
						.collect(Collectors.toList());

		Assert.assertTrue(CollectionUtils.isEqualCollection(modifiedCustomerIdList, changedCustomerIdList));
		Assert.assertTrue(CollectionUtils.isEqualCollection(modifiedCustomerSubsidiaryIdList, changedCustomerSubsidiaryIdList));
		Assert.assertTrue(CollectionUtils.isEqualCollection(modifiedCarModelIdList, changedCarModelIdList));
	}

	/**
	 * Tests {@link BCiBonusFacade#getCustomerExclusionItemForNewExclusion(BCcDataId, BCcDataId, String)}
	 */
	@Test
	public void testGetCustomerExclusionItemForNewExclusion() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();

		List<BCiBonusExclusionConditionItemITO> customerItemList = bonusTestParameter.getExcludedCustomerSubsidiaryItemList();
		if (customerItemList == null || customerItemList.isEmpty()) {
			return;
		}
		BCiBonusExclusionConditionItemITO exclusionItem = customerItemList.get(0);

		BCiMethodCallResult<BCiCustomerExclusionItemOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> bonusFacade.getCustomerExclusionItemForNewExclusion(
						bonusTestParameter.getBonusId(),
						exclusionItem.getItemId(),
						exclusionItem.getExclusionDescription()),
				bonusTestParameter.getExpectedExceptions().getExpectedBonusExclusionsDataModificationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiCustomerExclusionItemOTO customerExclusionItemOTO = methodCallResult.getResult();

		Assert.assertEquals(customerExclusionItemOTO.getCustomerId(), exclusionItem.getItemId());
		Assert.assertEquals(customerExclusionItemOTO.getExclusionDescription(), exclusionItem.getExclusionDescription());
	}

	/**
	 * Tests {@link BCiBonusFacade#getCustomerSubsidiaryExclusionItemForNewExclusion(BCcDataId, BCcDataId, String)}
	 */
	@Test
	public void testGetCustomerSubsidiaryExclusionItemForNewExclusion() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();
		List<BCiBonusExclusionConditionItemITO> customerItemList = bonusTestParameter.getExcludedCustomerSubsidiaryItemList();
		if (customerItemList == null || customerItemList.isEmpty()) {
			return;
		}
		BCiBonusExclusionConditionItemITO exclusionItem = customerItemList.get(0);

		BCiMethodCallResult<BCiCustomerSubsidiaryExclusionItemOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> bonusFacade.getCustomerSubsidiaryExclusionItemForNewExclusion(
						bonusTestParameter.getBonusId(),
						exclusionItem.getItemId(),
						exclusionItem.getExclusionDescription()),
				bonusTestParameter.getExpectedExceptions().getExpectedBonusExclusionsDataModificationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiCustomerSubsidiaryExclusionItemOTO customerSubsidiaryExclusionItemOTO = methodCallResult.getResult();

		Assert.assertEquals(customerSubsidiaryExclusionItemOTO.getCustomerId(), exclusionItem.getItemId());
		Assert.assertEquals(customerSubsidiaryExclusionItemOTO.getExclusionDescription(), exclusionItem.getExclusionDescription());
	}

	/**
	 * Tests {@link BCiBonusFacade#getLeaserExclusionItemForNewExclusion(BCcDataId, BCcDataId, String)}
	 */
	@Test
	public void testGetLeaserExclusionItemForNewExclusion() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();
		List<BCiBonusExclusionConditionItemITO> leaserItemList = bonusTestParameter.getExcludedCustomerSubsidiaryItemList();
		if (leaserItemList == null || leaserItemList.isEmpty()) {
			return;
		}
		BCiBonusExclusionConditionItemITO exclusionItem = leaserItemList.get(0);

		BCiMethodCallResult<BCiLeaserExclusionItemOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> bonusFacade.getLeaserExclusionItemForNewExclusion(
						bonusTestParameter.getBonusId(),
						exclusionItem.getItemId(),
						exclusionItem.getExclusionDescription()),
				bonusTestParameter.getExpectedExceptions().getExpectedBonusExclusionsDataModificationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiLeaserExclusionItemOTO leaserExclusionItemOTO = methodCallResult.getResult();

		Assert.assertEquals(leaserExclusionItemOTO.getLeaserId(), exclusionItem.getItemId());
		Assert.assertEquals(leaserExclusionItemOTO.getExclusionDescription(), exclusionItem.getExclusionDescription());
	}

	/**
	 * Tests {@link BCiBonusFacade#getCarModelExclusionItemForNewExclusion(BCcDataId, BCcDataId, String)}
	 */
	@Test
	public void testGetCarModelExclusionItemForNewExclusion() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();
		List<BCiBonusExclusionConditionItemITO> carModelItemList = bonusTestParameter.getExcludedCarModelItemList();
		if (carModelItemList == null || carModelItemList.isEmpty()) {
			return;
		}
		BCiBonusExclusionConditionItemITO exclusionItem = carModelItemList.get(0);

		BCiMethodCallResult<BCiCarModelExclusionItemOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> bonusFacade.getCarModelExclusionItemForNewExclusion(
						bonusTestParameter.getBonusId(),
						exclusionItem.getItemId(),
						exclusionItem.getExclusionDescription()),
				bonusTestParameter.getExpectedExceptions().getExpectedBonusExclusionsDataModificationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiCarModelExclusionItemOTO carModelExclusionItemOTO = methodCallResult.getResult();

		Assert.assertEquals(carModelExclusionItemOTO.getCarModelId(), exclusionItem.getItemId());
		Assert.assertEquals(carModelExclusionItemOTO.getExclusionDescription(), exclusionItem.getExclusionDescription());
	}

	/**
	 * Tests {@link BCiBonusFacade#getBonusPaymentData(BCcDataId)}
	 */
	@Test
	public void testGetBonusPaymentData() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();
		if (bonusTestParameter.getBonusId() == null) {
			return;
		}

		BCiMethodCallResult<BCiBonusPaymentDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> bonusFacade.getBonusPaymentData(
						bonusTestParameter.getBonusId()),
				bonusTestParameter.getExpectedExceptions().getExpectedBonusPaymentDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiBonusPaymentDataOTO bonusPaymentDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(bonusPaymentDataOTO);
	}

	/**
	 * Tests {@link BCiBonusFacade#modifyBonusPaymentData(BCiChangedBonusPaymentDataITO)}
	 */
	@Test
	public void testModifyBonusPaymentData() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();
		if (bonusTestParameter.getBonusId() == null) {
			return;
		}

		BCiMethodCallResult<BCiBonusPaymentDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> bonusFacade.getBonusPaymentData(
						bonusTestParameter.getBonusId()),
				bonusTestParameter.getExpectedExceptions().getExpectedBonusPaymentDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiBonusPaymentDataOTO bonusPaymentData = methodCallResult.getResult();

		BCnBonusPaymentScheduleType newBonusPaymentScheduleType = BCnBonusPaymentScheduleType.MONTHLY;

		BCigdChangedBonusPaymentDataITO changedBonusPaymentDataITO = new BCcgdChangedBonusPaymentDataITO();
		changedBonusPaymentDataITO.setChangeTimestamp(bonusPaymentData.getChangeTimestamp());
		changedBonusPaymentDataITO.setBonusId(bonusPaymentData.getBonusId());
		changedBonusPaymentDataITO.setPaymentScheduleType(newBonusPaymentScheduleType);

		BCiMethodCallResult<BCiBonusModificationResultOTO> modifyMethodCallResult = BCsAssert.assertMethodCall(
				() -> bonusFacade.modifyBonusPaymentData(changedBonusPaymentDataITO),
				bonusTestParameter.getExpectedExceptions().getExpectedBonusPaymentDataModificationException());

		if (modifyMethodCallResult.isTestSkipped()) {
			return;
		}

		BCiBonusPaymentDataOTO newBonusPaymentData = bonusFacade.getBonusPaymentData(bonusTestParameter.getBonusId());
		Assert.assertNotNull(newBonusPaymentData);
		Assert.assertEquals(newBonusPaymentData.getPaymentScheduleType(), newBonusPaymentScheduleType);
	}

	/**
	 * Tests {@link BCiBonusFacade#getBonusPaymentBrowseView(BCcDataId, BCcDataId, BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetBonusPaymentBrowseView() {

		BCiBonusPaymentTestParameter bonusPaymentTestParameter = bonusFacadeTestParameter.getBonusPaymentTestParameter();

		testBrowseViewMethod(
				a -> bonusFacade.getBonusPaymentBrowseView(
						bonusPaymentTestParameter.getCustomerId(),
						bonusPaymentTestParameter.getProtocolId(),
						bonusPaymentTestParameter.getBonusId(),
						a), null,
				BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.BONUS_PAYMENT_ID, bonusPaymentTestParameter.getExpectedBonusPaymentCount(),
				bonusPaymentTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiBonusFacade#getBonusBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetBonusPaymentBrowseExportAsyncProcess() {

		BCiBonusPaymentTestParameter bonusPaymentTestParameter = bonusFacadeTestParameter.getBonusPaymentTestParameter();

		testBrowseExportAsyncMethod(
				filter -> bonusFacade.getBonusPaymentBrowseExportAsyncProcess(
						bonusPaymentTestParameter.getCustomerId(),
						bonusPaymentTestParameter.getProtocolId(),
						bonusPaymentTestParameter.getBonusId(),
						filter), null,
				BCcgTOMetadata.BONUS_BONUS_PAYMENT_ITEM_OTO.class, bonusPaymentTestParameter.getExpectedExceptions()
		);
	}

	/**
	 * Tests {@link BCiBonusFacade#getMarkBonusPaymentAsPaidAsyncProcess(BCcDataId, BCcDataId, BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetMarkBonusPaymentAsPaidAsyncProcess() {

		BCiBonusPaymentTestParameter bonusPaymentTestParameter = bonusFacadeTestParameter.getBonusPaymentTestParameter();

		assertAsyncProcessMethodCall(
				() -> bonusFacade.getMarkBonusPaymentAsPaidAsyncProcess(
						bonusPaymentTestParameter.getCustomerId(),
						bonusPaymentTestParameter.getProtocolId(),
						bonusPaymentTestParameter.getBonusId(),
						bonusPaymentTestParameter.getDataFilter()),
				Void.class,
				bonusPaymentTestParameter.getExpectedExceptions().getExpectedBonusPaymentAsPaidMarkException());
	}

	/**
	 * Tests {@link BCiBonusFacade#getMarkBonusPaymentAsUnpaidAsyncProcess(BCcDataId, BCcDataId, BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetMarkBonusPaymentAsUnpaidAsyncProcess() {

		BCiBonusPaymentTestParameter bonusPaymentTestParameter = bonusFacadeTestParameter.getBonusPaymentTestParameter();

		assertAsyncProcessMethodCall(
				() -> bonusFacade.getMarkBonusPaymentAsUnpaidAsyncProcess(
						bonusPaymentTestParameter.getCustomerId(),
						bonusPaymentTestParameter.getProtocolId(),
						bonusPaymentTestParameter.getBonusId(),
						bonusPaymentTestParameter.getDataFilter()),
				Void.class,
				bonusPaymentTestParameter.getExpectedExceptions().getExpectedBonusPaymentAsUnpaidMarkException());
	}

	/**
	 * Tests {@link BCiBonusFacade#getPrepareBonusPaymentExportSelectionAsyncProcess(BCcDataId, BCcDataId, BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetPrepareBonusPaymentExportSelection() {

		BCiBonusPaymentExportSelectionTestParameter bonusPaymentExportSelectionTestParameter = bonusFacadeTestParameter.getBonusPaymentExportSelectionTestParameter();

		assertAsyncProcessMethodCall(
				() -> bonusFacade.getPrepareBonusPaymentExportSelectionAsyncProcess(
						bonusPaymentExportSelectionTestParameter.getCustomerId(),
						bonusPaymentExportSelectionTestParameter.getProtocolId(),
						bonusPaymentExportSelectionTestParameter.getBonusId(),
						bonusPaymentExportSelectionTestParameter.getDataFilter()),
				BCcDataId.class,
				bonusPaymentExportSelectionTestParameter.getExpectedExceptions().getExpectedBonusPaymentsExportedSelectionPreparationException());
	}

	/**
	 * Tests {@link BCiBonusFacade#getBonusPaymentExportSelectionBrowseView(BCcDataId, BCcDataId, BCcDataId, BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetBonusPaymentExportSelectionBrowseView() {

		BCiBonusPaymentExportSelectionTestParameter bonusPaymentExportSelectionTestParameter = bonusFacadeTestParameter.getBonusPaymentExportSelectionTestParameter();

		BCiMethodCallResult<BCcDataId> methodCallResult = assertAsyncProcessMethodCall(
				() -> bonusFacade.getPrepareBonusPaymentExportSelectionAsyncProcess(
						bonusPaymentExportSelectionTestParameter.getCustomerId(),
						bonusPaymentExportSelectionTestParameter.getProtocolId(),
						bonusPaymentExportSelectionTestParameter.getBonusId(),
						bonusPaymentExportSelectionTestParameter.getDataFilter()),
				BCcDataId.class,
				bonusPaymentExportSelectionTestParameter.getExpectedExceptions().getExpectedBonusPaymentsExportedSelectionPreparationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCcDataId transactionId = methodCallResult.getResult();

		testBrowseViewMethod(
				a -> bonusFacade.getBonusPaymentExportSelectionBrowseView(
						bonusPaymentExportSelectionTestParameter.getCustomerId(),
						bonusPaymentExportSelectionTestParameter.getProtocolId(),
						bonusPaymentExportSelectionTestParameter.getBonusId(),
						transactionId,
						a),
				null,
				BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.BONUS_PAYMENT_ID,
				bonusPaymentExportSelectionTestParameter.getExpectedBonusPaymentExportSelectionCount(),
				bonusPaymentExportSelectionTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiBonusFacade#getBonusPaymentExportSelectionBrowseExportAsyncProcess(BCcDataId, BCcDataId, BCcDataId, BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetBonusPaymentExportSelectionBrowseExportAsyncProcess() {

		BCiBonusPaymentExportSelectionTestParameter bonusPaymentExportSelectionTestParameter = bonusFacadeTestParameter.getBonusPaymentExportSelectionTestParameter();

		BCiDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();

		BCiMethodCallResult<BCcDataId> methodCallResult = assertAsyncProcessMethodCall(
				() -> bonusFacade.getPrepareBonusPaymentExportSelectionAsyncProcess(null, null, null, dataFilterITO),
				BCcDataId.class,
				bonusPaymentExportSelectionTestParameter.getExpectedExceptions().getExpectedBonusPaymentsExportedSelectionPreparationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCcDataId transactionId = methodCallResult.getResult();

		testBrowseExportAsyncMethod(
				filter -> bonusFacade.getBonusPaymentExportSelectionBrowseExportAsyncProcess(null, null, null, transactionId, filter),
				null,
				BCcgTOMetadata.BONUS_BONUS_PAYMENT_EXPORT_SELECTION_ITEM_OTO.class,
				bonusPaymentExportSelectionTestParameter.getExpectedExceptions()
		);
	}

	/**
	 * Tests {@link BCiBonusFacade#findCustomers(BCcDataId, String, List)}
	 */
	@Test
	public void testFindCustomers() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();

		List<BCiCustomerKeyValueOTO> customerList = bonusFacade.findCustomers(
				bonusTestParameter.getBonusId(),
				null,
				Collections.emptyList());
		Assert.assertNotNull(customerList);
	}

	/**
	 * Tests {@link BCiBonusFacade#findCustomerForExclusion(BCcDataId, String, List)}
	 */
	@Test
	public void testFindCustomerForExclusion() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();

		List<BCiCustomerKeyValueOTO> customerList = bonusFacade.findCustomerForExclusion(
				bonusTestParameter.getBonusId(),
				null,
				Collections.emptyList());
		Assert.assertNotNull(customerList);
	}

	/**
	 * Tests {@link BCiBonusFacade#findCustomerSubsidiaries(BCcDataId, String, List)}
	 */
	@Test
	public void testFindCustomerSubsidiaries() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();

		List<BCiCustomerKeyValueOTO> customerSubsidiaryList = bonusFacade.findCustomerSubsidiaries(
				bonusTestParameter.getBonusId(),
				null,
				Collections.emptyList());
		Assert.assertNotNull(customerSubsidiaryList);
	}

	/**
	 * Tests {@link BCiBonusFacade#findLeasers(BCcDataId, String, List)}
	 */
	@Test
	public void testFindLeasers() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();

		List<BCiCustomerKeyValueOTO> leaserList = bonusFacade.findLeasers(
				bonusTestParameter.getBonusId(),
				null,
				Collections.emptyList());
		Assert.assertNotNull(leaserList);
	}

	/**
	 * Tests {@link BCiBonusFacade#findCarModels(BCcDataId, String, List)}
	 */
	@Test
	public void testFindCarModels() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();

		List<BCiKeyValueOTO<BCcDataId, String>> carModelList = bonusFacade.findCarModels(
				bonusTestParameter.getBonusId(),
				null,
				Collections.emptyList());
		Assert.assertNotNull(carModelList);
	}

	/**
	 * Tests {@link BCiBonusFacade#findProtocols(BCcDataId, List, List)}
	 */
	@Test
	public void testFindProtocols() {

		BCiBonusTestParameter bonusTestParameter = bonusFacadeTestParameter.getBonusTestParameter();

		List<BCiProtocolKeyValueOTO> protocolList = bonusFacade.findProtocols(
				bonusTestParameter.getBonusId(),
				bonusTestParameter.getCustomerIdList(),
				Collections.emptyList());
		Assert.assertNotNull(protocolList);
	}

	/**
	 * Tests {@link BCiBonusFacade#getAvailableFilterMarketNameListForBonusPayment()}
	 */
	@Test
	public void testGetAvailableFilterMarketNameListForBonusPayment() {

		List<BCiKeyValueOTO<String, String>> marketNameList = bonusFacade.getAvailableFilterMarketNameListForBonusPayment();

		Assert.assertNotNull(marketNameList);
		Assert.assertFalse(marketNameList.isEmpty());
	}

	/**
	 * Tests {@link BCiBonusFacade#getAvailableFilterMandantListForBonusPayment()}
	 */
	@Test
	public void testGetAvailableFilterMandantListForBonusPayment() {

		List<BCnMandant> mandantList = bonusFacade.getAvailableFilterMandantListForBonusPayment();

		Assert.assertNotNull(mandantList);
		Assert.assertFalse(mandantList.isEmpty());

	}

}
