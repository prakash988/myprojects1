package com.bcpraha.prj.psafs.bl.facade.protocol.request;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelVersionTestParameter}
 * </p>
 * <p>
 * Description: protocol request car model version test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 12/16/2021 11:12 AM
 */
public class BCcProtocolRequestCarModelVersionTestParameter implements BCiProtocolRequestCarModelVersionTestParameter {
	private final BCcDataId protocolRequestId;
	private final BCcDataId protocolRequestCarModelId;
	private final BCcDataId protocolBaseConditionCarModelId;
	private final BCcDataId carModelVersionId;
	private final Boolean isSelected;
	private final Integer carCount;
	private final Integer expectedProtocolRequestCarModelVersionCount;

	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * @param aProtocolRequestId protocol id
	 * @param aProtocolRequestCarModelId protocol car model id
	 * @param aProtocolBaseConditionCarModelId protocol base condition car model id
	 * @param aCarModelVersionId identifier of the car model version
	 * @param aIsSelected selected flag
	 * @param aCarCount number of cars
	 * @param aExpectedProtocolRequestCarModelVersionCount expected protocol car model version count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcProtocolRequestCarModelVersionTestParameter(
			BCcDataId aProtocolRequestId,
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aCarModelVersionId,
			Boolean aIsSelected,
			Integer aCarCount,
			Integer aExpectedProtocolRequestCarModelVersionCount,
			BCiExpectedExceptions aExpectedExceptions) {
		protocolRequestId = aProtocolRequestId;
		protocolRequestCarModelId = aProtocolRequestCarModelId;
		protocolBaseConditionCarModelId = aProtocolBaseConditionCarModelId;
		carModelVersionId = aCarModelVersionId;
		isSelected = aIsSelected;
		carCount = aCarCount;
		expectedProtocolRequestCarModelVersionCount = aExpectedProtocolRequestCarModelVersionCount;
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
	public BCcDataId getCarModelVersionId() {
		return carModelVersionId;
	}

	@Override
	public Boolean getIsSelected() {
		return isSelected;
	}

	@Override
	public Integer getCarCount() {
		return carCount;
	}

	@Override
	public Integer getExpectedProtocolRequestCarModelVersionCount() {
		return expectedProtocolRequestCarModelVersionCount;
	}

	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
