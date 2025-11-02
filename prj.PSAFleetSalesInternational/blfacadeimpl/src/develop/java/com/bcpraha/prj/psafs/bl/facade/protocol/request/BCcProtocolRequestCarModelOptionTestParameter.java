package com.bcpraha.prj.psafs.bl.facade.protocol.request;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelOptionTestParameter}
 * </p>
 * <p>
 * Description: protocol request car model option test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 12/16/2021 2:07 PM
 */
public class BCcProtocolRequestCarModelOptionTestParameter implements BCiProtocolRequestCarModelOptionTestParameter{

	private final BCcDataId protocolRequestId;
	private final BCcDataId protocolRequestCarModelId;
	private final BCcDataId protocolBaseConditionCarModelId;
	private final BCcDataId carModelOptionId;
	private final BigDecimal discount;
	private final BigDecimal discountAmount;
	private final Integer expectedProtocolRequestCarModelOptionCount;
	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * @param aProtocolRequestId protocol id
	 * @param aProtocolRequestCarModelId protocol car model id
	 * @param aProtocolBaseConditionCarModelId protocol base condition car model id
	 * @param aCarModelOptionId identifier of the car model option
	 * @param aDiscount discount
	 * @param aDiscountAmount discount amount
	 * @param aExpectedProtocolRequestCarModelOptionCount expected protocol car model count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcProtocolRequestCarModelOptionTestParameter(
			BCcDataId aProtocolRequestId,
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aCarModelOptionId,
			BigDecimal aDiscount,
			BigDecimal aDiscountAmount,
			Integer aExpectedProtocolRequestCarModelOptionCount,
			BCiExpectedExceptions aExpectedExceptions) {
		protocolRequestId = aProtocolRequestId;
		protocolRequestCarModelId = aProtocolRequestCarModelId;
		protocolBaseConditionCarModelId = aProtocolBaseConditionCarModelId;
		carModelOptionId = aCarModelOptionId;
		discount = aDiscount;
		discountAmount = aDiscountAmount;
		expectedProtocolRequestCarModelOptionCount = aExpectedProtocolRequestCarModelOptionCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getProtocolRequestId() {
		return protocolRequestId;
	}

	@Override
	public BCcDataId getProtocolRequestCarModelId() {
		return protocolRequestCarModelId;
	}

	/**
	 * @return protocol base condition car model id
	 */
	public BCcDataId getProtocolBaseConditionCarModelId() {
		return protocolBaseConditionCarModelId;
	}

	@Override
	public BCcDataId getCarModelOptionId() {
		return  carModelOptionId;
	}

	@Override
	public BigDecimal getDiscount() {
		return  discount;
	}

	@Override
	public BigDecimal getDiscountAmount() {
		return  discountAmount;
	}

	@Override
	public Integer getExpectedProtocolRequestCarModelOptionCount() {
		return expectedProtocolRequestCarModelOptionCount;
	}

	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
