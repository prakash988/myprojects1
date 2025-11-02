package com.bcpraha.prj.psafs.bl.facade.protocol.condition;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionOptionTestParameter}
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
 * @date 05.09.2022 10:53
 */
public class BCcProtocolBaseConditionOptionTestParameter implements BCiProtocolBaseConditionOptionTestParameter {

	private final BCcDataId protocolBaseConditionId;
	private final BCcDataId protocolBaseConditionOptionId;
	private final BCcFilterBinaryCondition<?> protocolBaseConditionOptionFilterCondition;
	private final Integer expectedProtocolBaseConditionOptionCount;
	private final BCiProtocolBaseConditionOptionExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcProtocolBaseConditionOptionTestParameter}
	 *
	 * @param aProtocolBaseConditionId identifier of the protocol base condition
	 * @param aProtocolBaseConditionOptionId identifier of the protocol base condition option
	 * @param aProtocolBaseConditionOptionFilterCondition protocol base condition Option filter condition
	 * @param aExpectedProtocolBaseConditionOptionCount expected protocol base condition Option count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcProtocolBaseConditionOptionTestParameter(
			BCcDataId aProtocolBaseConditionId,
			BCcDataId aProtocolBaseConditionOptionId,
			BCcFilterBinaryCondition<?> aProtocolBaseConditionOptionFilterCondition,
			Integer aExpectedProtocolBaseConditionOptionCount,
			BCiProtocolBaseConditionOptionExpectedExceptions aExpectedExceptions) {
		protocolBaseConditionId = aProtocolBaseConditionId;
		protocolBaseConditionOptionId = aProtocolBaseConditionOptionId;
		protocolBaseConditionOptionFilterCondition = aProtocolBaseConditionOptionFilterCondition;
		expectedProtocolBaseConditionOptionCount = aExpectedProtocolBaseConditionOptionCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getProtocolBaseConditionId() {
		return protocolBaseConditionId;
	}

	@Override
	public BCcDataId getProtocolBaseConditionOptionId() {
		return protocolBaseConditionOptionId;
	}

	@Override
	public BCcFilterBinaryCondition<?> getProtocolBaseConditionOptionFilterCondition() {
		return protocolBaseConditionOptionFilterCondition;
	}

	@Override
	public Integer getExpectedProtocolBaseConditionOptionCount() {
		return expectedProtocolBaseConditionOptionCount;
	}

	@Override
	public BCiProtocolBaseConditionOptionExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
