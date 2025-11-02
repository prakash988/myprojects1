package com.bcpraha.prj.psafs.bl.facade.protocol.discount;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcProtocolCarModelVersionTestParameter}
 * </p>
 * <p>
 * Description: protocol car model version test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 12/11/2021 3:26 AM
 */
public class BCcProtocolCarModelVersionTestParameter implements BCiProtocolCarModelVersionTestParameter {

	private final BCcDataId protocolId;
	private final BCcDataId protocolCarModelId;
	private final BCcDataId protocolBaseConditionCarModelId;
	private final BCcDataId carModelVersionId;
	private final Boolean isSelected;
	private final Integer carCount;
	private final Integer expectedProtocolCarModelVersionCount;

	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * @param aProtocolId protocol id
	 * @param aProtocolCarModelId protocol car model id
	 * @param aProtocolBaseConditionCarModelId protocol base condition car model id
	 * @param aCarModelVersionId car model version id
	 * @param aIsSelected is selected
	 * @param aCarCount car count
	 * @param aExpectedProtocolCarModelVersionCount expected protocol car model version count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcProtocolCarModelVersionTestParameter(
			BCcDataId aProtocolId,
			BCcDataId aProtocolCarModelId,
			BCcDataId aProtocolBaseConditionCarModelId,
			BCcDataId aCarModelVersionId,
			Boolean aIsSelected,
			Integer aCarCount,
			Integer aExpectedProtocolCarModelVersionCount,
			BCiExpectedExceptions aExpectedExceptions) {
		protocolId = aProtocolId;
		protocolCarModelId = aProtocolCarModelId;
		protocolBaseConditionCarModelId = aProtocolBaseConditionCarModelId;
		carModelVersionId = aCarModelVersionId;
		isSelected = aIsSelected;
		carCount = aCarCount;
		expectedProtocolCarModelVersionCount = aExpectedProtocolCarModelVersionCount;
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
	 * @return car model version id
	 */
	public BCcDataId getCarModelVersionId() {
		return carModelVersionId;
	}

	/**
	 * @return is selected
	 */
	public Boolean getIsSelected() {
		return isSelected;
	}

	/**
	 * @return car count
	 */
	public Integer getCarCount() {
		return carCount;
	}

	/**
	 * @return expected protocol car model version count
	 */
	public Integer getExpectedProtocolCarModelVersionCount() {
		return expectedProtocolCarModelVersionCount;
	}

	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
