package com.bcpraha.prj.psafs.bl.facade.protocol.condition;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionCarModelVersionTestParameter}
 * </p>
 * <p>
 * Description: Protocol base condition car model version test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 22.04.2022 12:30
 */
public class BCcProtocolBaseConditionCarModelVersionTestParameter implements BCiProtocolBaseConditionCarModelVersionTestParameter {

	private final BCcDataId protocolBaseConditionCarModelId;
	private final BCcDataId carModelVersionId;
	private final Integer expectedCarModelVersionCount;
	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * @param aProtocolBaseConditionCarModelId protocol base condition car model id
	 * @param aCarModelVersionId car model version id
	 * @param aExpectedCarModelVersionCount expected car model version count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcProtocolBaseConditionCarModelVersionTestParameter(
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aCarModelVersionId,
			Integer aExpectedCarModelVersionCount,
			BCiExpectedExceptions aExpectedExceptions) {
		protocolBaseConditionCarModelId = aProtocolBaseConditionCarModelId;
		carModelVersionId = aCarModelVersionId;
		expectedCarModelVersionCount = aExpectedCarModelVersionCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getProtocolBaseConditionCarModelId() {
		return protocolBaseConditionCarModelId;
	}

	@Override
	public BCcDataId getCarModelVersionId() {
		return carModelVersionId;
	}

	@Override
	public Integer getExpectedCarModelVersionCount() {
		return expectedCarModelVersionCount;
	}

	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
