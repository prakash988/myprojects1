package com.bcpraha.prj.psafs.bl.facade.protocol.discount;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcProtocolCarModelOptionTestParameter}
 * </p>
 * <p>
 * Description: protocol car model option test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 12/11/2021 3:19 AM
 */
public class BCcProtocolCarModelOptionTestParameter implements BCiProtocolCarModelOptionTestParameter{

	private final BCcDataId protocolId;
	private final BCcDataId protocolCarModelId;
	private final BCcDataId protocolBaseConditionCarModelId;
	private final BCcDataId carModelOptionId;
	private final BigDecimal discount;
	private final BigDecimal discountAmount;
	private final Integer expectedProtocolCarModelOptionCount;

	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * @param aProtocolId protocol id
	 * @param aProtocolCarModelId protocol car model id
	 * @param aProtocolBaseConditionCarModelId protocol base condition car model id
	 * @param aCarModelOptionId car model option id
	 * @param aDiscount discount
	 * @param aDiscountAmount discount amount
	 * @param aExpectedProtocolCarModelOptionCount expected protocol car model option count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcProtocolCarModelOptionTestParameter(
			BCcDataId aProtocolId,
			BCcDataId aProtocolCarModelId,
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aCarModelOptionId,
			BigDecimal aDiscount,
			BigDecimal aDiscountAmount,
			Integer aExpectedProtocolCarModelOptionCount,
			BCiExpectedExceptions aExpectedExceptions) {
		protocolId = aProtocolId;
		protocolCarModelId = aProtocolCarModelId;
		protocolBaseConditionCarModelId = aProtocolBaseConditionCarModelId;
		carModelOptionId = aCarModelOptionId;
		discount = aDiscount;
		discountAmount = aDiscountAmount;
		expectedProtocolCarModelOptionCount = aExpectedProtocolCarModelOptionCount;
		expectedExceptions = aExpectedExceptions;
	}

	/**
	 * @return protocol id
	 */
	public BCcDataId getProtocolId() {
		return protocolId;
	}

	/**
	 * @return protocol car model id
	 */
	public BCcDataId getProtocolCarModelId() {
		return protocolCarModelId;
	}

	/**
	 * @return protocol base condition car model id
	 */
	public BCcDataId getProtocolBaseConditionCarModelId() {
		return protocolBaseConditionCarModelId;
	}

	/**
	 * @return car model option id
	 */
	public BCcDataId getCarModelOptionId() {
		return carModelOptionId;
	}

	/**
	 * @return discount
	 */
	public BigDecimal getDiscount() {
		return discount;
	}

	/**
	 * @return discount amount
	 */
	public BigDecimal getDiscountAmount() {
		return discountAmount;
	}

	/**
	 * @return expected protocol car model option count
	 */
	public Integer getExpectedProtocolCarModelOptionCount() {
		return expectedProtocolCarModelOptionCount;
	}

	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
