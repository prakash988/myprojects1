package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelDiscountBasisType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelUpdateRule;

/**
 * <p>
 * Title: {@link BCcProtocolMassModificationCarModelTestParameter}
 * </p>
 * <p>
 * Description: protocol mass modification car model test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.hruska
 * @date 6/5/2024 10:23 AM
 */
public class BCcProtocolMassModificationCarModelTestParameter implements BCiProtocolMassModificationCarModelTestParameter {

	private final BCcDataId protocolMassOperationId;
	private final BCcDataId protocolMassModificationCarModelId;
	private final BCnProtocolMassModificationCarModelUpdateRule carModelUpdateRule;
	private final BCnProtocolMassModificationCarModelDiscountBasisType discountBasisType;
	private final BigDecimal discount;
	private final Integer expectedProtocolMassModificationCarModelCount;
	private final BCiProtocolMassModificationCarModelExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcProtocolMassModificationCarModelTestParameter}
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aExpectedProtocolMassModificationCarModelCount expected protocol mass modification car model count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcProtocolMassModificationCarModelTestParameter(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aProtocolMassModificationCarModelId,
			BCnProtocolMassModificationCarModelUpdateRule aCarModelUpdateRule,
			BCnProtocolMassModificationCarModelDiscountBasisType aDiscountBasisType,
			BigDecimal aDiscount,
			Integer aExpectedProtocolMassModificationCarModelCount,
			BCiProtocolMassModificationCarModelExpectedExceptions aExpectedExceptions) {

		protocolMassOperationId = aProtocolMassOperationId;
		protocolMassModificationCarModelId = aProtocolMassModificationCarModelId;
		carModelUpdateRule = aCarModelUpdateRule;
		discountBasisType = aDiscountBasisType;
		discount = aDiscount;
		expectedProtocolMassModificationCarModelCount = aExpectedProtocolMassModificationCarModelCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getProtocolMassOperationId() {
		return protocolMassOperationId;
	}

	@Override
	public BCcDataId getProtocolMassModificationCarModelId() {
		return protocolMassModificationCarModelId;
	}

	@Override
	public BCnProtocolMassModificationCarModelUpdateRule getCarModelUpdateRule() {
		return carModelUpdateRule;
	}

	@Override
	public BCnProtocolMassModificationCarModelDiscountBasisType getDiscountBasisType() {
		return discountBasisType;
	}

	@Override
	public BigDecimal getDiscount() {
		return discount;
	}

	@Override
	public Integer getExpectedProtocolMassModificationCarModelCount() {
		return expectedProtocolMassModificationCarModelCount;
	}

	@Override
	public BCiProtocolMassModificationCarModelExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

}
