package com.bcpraha.prj.psafs.bl.facade.protocol.request;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelTestParameter}
 * </p>
 * <p>
 * Description: protocol request car model test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/20/2020 6:01 PM
 */
public class BCcProtocolRequestCarModelTestParameter implements BCiProtocolRequestCarModelTestParameter {

	private final BCcDataId protocolRequestId;
	private final BCcDataId protocolRequestCarModelId;
	private final BCcDataId protocolBaseConditionCarModelId;
	private final BCcFilterBinaryCondition<?> protocolRequestCarModelFilterCondition;
	private final Integer expectedProtocolRequestCarModelCount;
	private final Boolean onlyOpenCarModels;
	private final Boolean onlySignificantCarModels;
	private final BCiProtocolRequestCarModelExpectedExceptions expectedExceptions;

	/**
	 * @param aProtocolRequestId protocol request id
	 * @param aProtocolRequestCarModelId protocol request car model id
	 * @param aProtocolBaseConditionCarModelId protocol base condition car model id
	 * @param aProtocolRequestCarModelFilterCondition protocol request car model filter condition
	 * @param aExpectedProtocolRequestCarModelCount expected protocol request car model count
	 * @param aOnlyOpenCarModels only open car models
	 * @param aOnlySignificantCarModels only significant car models
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcProtocolRequestCarModelTestParameter(
			BCcDataId aProtocolRequestId,
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcFilterBinaryCondition<?> aProtocolRequestCarModelFilterCondition,
			Integer aExpectedProtocolRequestCarModelCount,
			Boolean aOnlyOpenCarModels,
			Boolean aOnlySignificantCarModels,
			BCiProtocolRequestCarModelExpectedExceptions aExpectedExceptions) {
		protocolRequestId = aProtocolRequestId;
		protocolRequestCarModelId = aProtocolRequestCarModelId;
		protocolBaseConditionCarModelId = aProtocolBaseConditionCarModelId;
		protocolRequestCarModelFilterCondition = aProtocolRequestCarModelFilterCondition;
		expectedProtocolRequestCarModelCount = aExpectedProtocolRequestCarModelCount;
		onlyOpenCarModels = aOnlyOpenCarModels;
		onlySignificantCarModels = aOnlySignificantCarModels;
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

	@Override
	public BCcDataId getProtocolBaseConditionCarModelId() {
		return protocolBaseConditionCarModelId;
	}

	@Override
	public BCcFilterBinaryCondition<?> getProtocolRequestCarModelFilterCondition() {
		return protocolRequestCarModelFilterCondition;
	}

	@Override
	public Integer getExpectedProtocolRequestCarModelCount() {
		return expectedProtocolRequestCarModelCount;
	}

	@Override
	public Boolean isOnlyOpenCarModels() {
		return onlyOpenCarModels;
	}

	@Override
	public Boolean isOnlySignificantCarModels() {
		return onlySignificantCarModels;
	}

	@Override
	public BCiProtocolRequestCarModelExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
