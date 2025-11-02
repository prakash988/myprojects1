package com.bcpraha.prj.psafs.bl.facade.protocol.condition;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCiProtocolBaseConditionCarModelTestParameter}
 * </p>
 * <p>
 * Description: Protocol Base Condition Car Model Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 03.04.2022 23:42
 */
public interface BCiProtocolBaseConditionCarModelTestParameter extends
		BCiExpectedExceptionsProvider<BCiProtocolBaseConditionCarModelExpectedExceptions> {

	/**
	 * @return protocol base condition car model ID
	 */
	BCcDataId getProtocolBaseConditionCarModelId();

	/**
	 * @return protocol base condition id
	 */
	BCcDataId getProtocolBaseConditionId();

	/**
	 * @return car model id
	 */
	BCcDataId getCarModelId();

	/**
	 * @return new car model id
	 */
	BCcDataId getNewCarModelId();

	/**
	 * Gets the protocol car model base condition filtering condition
	 *
	 * @return the protocol car model base condition filtering condition
	 */
	BCcFilterBinaryCondition<?> getProtocolBaseConditionCarModelFilterCondition();

	/**
	 * Gets expected number of found protocol base condition car models
	 *
	 * @return expected number of found protocol base condition car models
	 */
	Integer getExpectedProtocolBaseConditionCarModelCount();
}
