package com.bcpraha.prj.psafs.bl.facade.protocol.discount;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiProtocolCarModelOptionTestParameter}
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
 * @date 12/11/2021 3:10 AM
 */
public interface BCiProtocolCarModelOptionTestParameter extends BCiExpectedExceptionsProvider<BCiExpectedExceptions> {

	/**
	 * @return the protocol identifier
	 */
	BCcDataId getProtocolId();

	/**
	 * @return protocol car model id
	 */
	BCcDataId getProtocolCarModelId();

	/**
	 * @return the protocol base condition car model identifier
	 */
	BCcDataId getProtocolBaseConditionCarModelId();

	/**
	 * @return car model option id
	 */
	BCcDataId getCarModelOptionId();

	/**
	 * Gets discount
	 *
	 * @return discount
	 */
	BigDecimal getDiscount();

	/**
	 * Gets discount amount
	 *
	 * @return discount amount
	 */
	BigDecimal getDiscountAmount();

	/**
	 * Gets expected number of found protocol car model options
	 *
	 * @return expected number of found protocol car model options
	 */
	Integer getExpectedProtocolCarModelOptionCount();
}
