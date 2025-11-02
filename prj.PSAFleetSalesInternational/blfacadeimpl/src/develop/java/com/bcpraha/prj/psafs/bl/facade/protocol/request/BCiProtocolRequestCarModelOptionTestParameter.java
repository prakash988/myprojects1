package com.bcpraha.prj.psafs.bl.facade.protocol.request;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiProtocolRequestCarModelOptionTestParameter}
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
 * @date 12/16/2021 11:10 AM
 */
public interface BCiProtocolRequestCarModelOptionTestParameter extends BCiExpectedExceptionsProvider<BCiExpectedExceptions> {

	/**
	 * @return protocol request id
	 */
	BCcDataId getProtocolRequestId();

	/**
	 * @return protocol request car model id
	 */
	BCcDataId getProtocolRequestCarModelId();

	/**
	 * @return the protocol base condition car model identifier
	 */
	BCcDataId getProtocolBaseConditionCarModelId();

	/**
	 * @return car model option id
	 */
	BCcDataId getCarModelOptionId();

	/**
	 * @return discount
	 */
	BigDecimal getDiscount();

	/**
	 * @return discount amount
	 */
	BigDecimal getDiscountAmount();

	/**
	 * @return expected protocol car model option count
	 */
	Integer getExpectedProtocolRequestCarModelOptionCount();
}
