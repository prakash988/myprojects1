package com.bcpraha.prj.psafs.bl.facade.protocol.condition;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCiProtocolBaseConditionOptionTestParameter}
 * </p>
 * <p>
 * Description: Protocol Base Condition Option Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 05.09.2022 10:48
 */
public interface BCiProtocolBaseConditionOptionTestParameter extends
		BCiExpectedExceptionsProvider<BCiProtocolBaseConditionOptionExpectedExceptions> {

	/**
	 * Gets the protocol base condition id
	 *
	 * @return the protocol base condition id
	 */
	BCcDataId getProtocolBaseConditionId();

	/**
	 * Gets the protocol base condition option id
	 *
	 * @return the protocol base condition option id
	 */
	BCcDataId getProtocolBaseConditionOptionId();

	/**
	 * Gets the protocol car model base condition filtering condition
	 *
	 * @return the protocol car model base condition filtering condition
	 */
	BCcFilterBinaryCondition<?> getProtocolBaseConditionOptionFilterCondition();

	/**
	 * Gets expected number of found protocol base condition option
	 *
	 * @return expected number of found protocol base condition option
	 */
	Integer getExpectedProtocolBaseConditionOptionCount();
}
