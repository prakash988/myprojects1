package com.bcpraha.prj.psafs.bl.facade.protocol.condition;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionCarModelTestParameter}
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
 * @date 04.04.2022 1:13
 */
public class BCcProtocolBaseConditionCarModelTestParameter implements BCiProtocolBaseConditionCarModelTestParameter {

	private final BCcDataId protocolBaseConditionCarModelId;
	private final BCcDataId protocolBaseConditionId;
	private final BCcDataId carModelId;
	private final BCcDataId newCarModelId;
	private final BCcFilterBinaryCondition<?> protocolBaseConditionCarModelFilterCondition;
	private final Integer expectedProtocolBaseConditionCarModelCount;
	private final BCiProtocolBaseConditionCarModelExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcProtocolBaseConditionCarModelTestParameter}
	 *
	 * @param aProtocolBaseConditionCarModelId id
	 * @param aProtocolBaseConditionId id
	 * @param aCarModelId id
	 * @param aNewCarModelId id
	 * @param aProtocolBaseConditionCarModelFilterCondition protocol base condition car model filter condition
	 * @param aExpectedProtocolBaseConditionCarModelCount expected protocol base condition car model count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcProtocolBaseConditionCarModelTestParameter(
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aProtocolBaseConditionId,
			BCcDataId aCarModelId,
			BCcDataId aNewCarModelId,
			BCcFilterBinaryCondition<?> aProtocolBaseConditionCarModelFilterCondition,
			Integer aExpectedProtocolBaseConditionCarModelCount,
			BCiProtocolBaseConditionCarModelExpectedExceptions aExpectedExceptions) {
		protocolBaseConditionCarModelId = aProtocolBaseConditionCarModelId;
		protocolBaseConditionId = aProtocolBaseConditionId;
		carModelId = aCarModelId;
		newCarModelId = aNewCarModelId;
		protocolBaseConditionCarModelFilterCondition = aProtocolBaseConditionCarModelFilterCondition;
		expectedProtocolBaseConditionCarModelCount = aExpectedProtocolBaseConditionCarModelCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getProtocolBaseConditionCarModelId() {
		return protocolBaseConditionCarModelId;
	}

	@Override
	public BCcDataId getProtocolBaseConditionId() {
		return protocolBaseConditionId;
	}

	@Override
	public BCcDataId getCarModelId() {
		return carModelId;
	}

	@Override
	public BCcDataId getNewCarModelId() {
		return newCarModelId;
	}

	@Override
	public BCcFilterBinaryCondition<?> getProtocolBaseConditionCarModelFilterCondition() {
		return protocolBaseConditionCarModelFilterCondition;
	}

	@Override
	public Integer getExpectedProtocolBaseConditionCarModelCount() {
		return expectedProtocolBaseConditionCarModelCount;
	}

	@Override
	public BCiProtocolBaseConditionCarModelExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
