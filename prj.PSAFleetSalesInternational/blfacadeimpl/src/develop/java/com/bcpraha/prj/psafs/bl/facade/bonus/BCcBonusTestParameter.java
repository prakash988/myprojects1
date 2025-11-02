package com.bcpraha.prj.psafs.bl.facade.bonus;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPerimeter;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusState;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions.BCiBonusExclusionConditionItemITO;

/**
 * <p>
 * Title: {@link BCcBonusTestParameter}
 * </p>
 * <p>
 * Description: bonus test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/2/2021 10:07 AM
 */
public class BCcBonusTestParameter implements BCiBonusTestParameter {

	private final BCcDataId bonusId;
	private final BCcDataId customerId;
	private final BCcDataId newCustomerId;
	private final BCcDataId newMarketId;
	private final BCcDataId newMandantId;
	private final BCnBonusType newBonusType;
	private final BCcDataId newBonusOwnerAreaId;
	private final BCnBonusPerimeter newBonusPerimeter;
	private final Date newValidSince;
	private final Date newValidUntil;
	private final BCnBonusState newBonusState;
	private final Date newPaymentDate;
	private final BigDecimal newTotalAmount;
	private final BCnCarUtilizationType carUtilizationType;
	private final List<BCcDataId> customerIdList;
	private final List<BCcDataId> protocolIdList;
	private final BCcDataId carModelId;
	private final List<BCiBonusExclusionConditionItemITO> excludedCustomerItemList;
	private final List<BCiBonusExclusionConditionItemITO> excludedCustomerSubsidiaryItemList;
	private final List<BCiBonusExclusionConditionItemITO> excludedLeaserItemList;
	private final List<BCiBonusExclusionConditionItemITO> excludedCarModelItemList;
	private final Integer expectedBonusCount;
	private final BCiBonusExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcBonusTestParameter}.
	 *
	 * @param aBonusId bonus id
	 * @param aCustomerId customer id
	 * @param aNewCustomerId new customer id
	 * @param aNewMarketId new market id
	 * @param aNewMandantId new mandant id
	 * @param aNewBonusType new bonus type
	 * @param aNewBonusOwnerAreaId new bonus owner area id
	 * @param aNewBonusPerimeter new bonus perimeter
	 * @param aNewValidSince new valid since
	 * @param aNewValidUntil new valid until
	 * @param aNewBonusState new bonus state
	 * @param aNewPaymentDate new payment date
	 * @param aNewTotalAmount new total amount
	 * @param aCarUtilizationType car utilization type
	 * @param aCustomerIdList customer id list
	 * @param aProtocolIdList protocol id list
	 * @param aCarModelId car model id
	 * @param aExcludedCustomerItemList Excluded Customer Item List
	 * @param aExcludedCustomerSubsidiaryItemList Excluded Customer Item List
	 * @param aExcludedLeaserItemList Excluded Customer Item List
	 * @param aExcludedCarModelItemList Excluded Car Model Item List
	 * @param aExpectedBonusCount expected bonus count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcBonusTestParameter(
			BCcDataId aBonusId,
			BCcDataId aCustomerId,
			BCcDataId aNewCustomerId,
			BCcDataId aNewMarketId,
			BCcDataId aNewMandantId,
			BCnBonusType aNewBonusType,
			BCcDataId aNewBonusOwnerAreaId,
			BCnBonusPerimeter aNewBonusPerimeter,
			Date aNewValidSince,
			Date aNewValidUntil,
			BCnBonusState aNewBonusState,
			Date aNewPaymentDate,
			BigDecimal aNewTotalAmount,
			BCnCarUtilizationType aCarUtilizationType,
			List<BCcDataId> aCustomerIdList,
			List<BCcDataId> aProtocolIdList,
			BCcDataId aCarModelId,
			List<BCiBonusExclusionConditionItemITO> aExcludedCustomerItemList,
			List<BCiBonusExclusionConditionItemITO> aExcludedCustomerSubsidiaryItemList,
			List<BCiBonusExclusionConditionItemITO> aExcludedLeaserItemList,
			List<BCiBonusExclusionConditionItemITO> aExcludedCarModelItemList,
			int aExpectedBonusCount,
			BCiBonusExpectedExceptions aExpectedExceptions) {
		bonusId = aBonusId;
		customerId = aCustomerId;
		newCustomerId = aNewCustomerId;
		newMarketId = aNewMarketId;
		newMandantId = aNewMandantId;
		newBonusType = aNewBonusType;
		newBonusOwnerAreaId = aNewBonusOwnerAreaId;
		newBonusPerimeter = aNewBonusPerimeter;
		newValidSince = aNewValidSince;
		newValidUntil = aNewValidUntil;
		newBonusState = aNewBonusState;
		newPaymentDate = aNewPaymentDate;
		newTotalAmount = aNewTotalAmount;
		carUtilizationType = aCarUtilizationType;
		customerIdList = aCustomerIdList;
		protocolIdList = aProtocolIdList;
		carModelId = aCarModelId;
		excludedCustomerItemList = aExcludedCustomerItemList;
		excludedCustomerSubsidiaryItemList = aExcludedCustomerSubsidiaryItemList;
		excludedLeaserItemList = aExcludedLeaserItemList;
		excludedCarModelItemList = aExcludedCarModelItemList;
		expectedBonusCount = aExpectedBonusCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getBonusId() {
		return bonusId;
	}

	@Override
	public BCcDataId getCustomerId() {
		return customerId;
	}

	@Override
	public BCcDataId getNewCustomerId() {
		return newCustomerId;
	}

	@Override
	public BCcDataId getNewMarketId() {
		return newMarketId;
	}

	@Override
	public BCcDataId getNewMandantId() {
		return newMandantId;
	}

	@Override
	public BCnBonusType getNewBonusType() {
		return newBonusType;
	}

	@Override
	public BCcDataId getNewBonusOwnerAreaId() {
		return newBonusOwnerAreaId;
	}

	@Override
	public BCnBonusPerimeter getNewBonusPerimeter() {
		return newBonusPerimeter;
	}

	@Override
	public Date getNewValidSince() {
		return newValidSince;
	}

	@Override
	public Date getNewValidUntil() {
		return newValidUntil;
	}

	@Override
	public BCnBonusState getNewBonusState() {
		return newBonusState;
	}

	@Override
	public Date getNewPaymentDate() {
		return newPaymentDate;
	}

	@Override
	public BigDecimal getNewTotalAmount() {
		return newTotalAmount;
	}

	@Override
	public BCnCarUtilizationType getCarUtilizationType() {
		return carUtilizationType;
	}

	@Override
	public List<BCcDataId> getCustomerIdList() {
		return customerIdList;
	}

	@Override
	public List<BCcDataId> getProtocolIdList() {
		return protocolIdList;
	}

	@Override
	public BCcDataId getCarModelId() {
		return carModelId;
	}

	@Override
	public List<BCiBonusExclusionConditionItemITO> getExcludedCustomerItemList() {
		return excludedCustomerItemList;
	}

	@Override
	public List<BCiBonusExclusionConditionItemITO> getExcludedCustomerSubsidiaryItemList() {
		return excludedCustomerSubsidiaryItemList;
	}

	@Override
	public List<BCiBonusExclusionConditionItemITO> getExcludedLeaserItemList() {
		return excludedLeaserItemList;
	}

	@Override
	public List<BCiBonusExclusionConditionItemITO> getExcludedCarModelItemList() {
		return excludedCarModelItemList;
	}

	@Override
	public int getExpectedBonusCount() {
		return expectedBonusCount;
	}

	@Override
	public BCiBonusExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
