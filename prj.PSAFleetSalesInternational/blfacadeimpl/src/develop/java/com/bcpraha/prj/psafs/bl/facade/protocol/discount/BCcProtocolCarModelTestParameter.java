package com.bcpraha.prj.psafs.bl.facade.protocol.discount;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCnProtocolCarModelRemovalType;

/**
 * <p>
 * Title: {@link BCcProtocolCarModelTestParameter}
 * </p>
 * <p>
 * Description: protocol car model test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 24.10.2020 22:28:00
 */
public class BCcProtocolCarModelTestParameter implements BCiProtocolCarModelTestParameter {

	private final BCcDataId protocolId;
	private final BCcDataId protocolCarModelId;
	private final BCcDataId protocolBaseConditionCarModelId;
	private final BCnProtocolCarModelRemovalType protocolCarModelRemovalType;
	private final Boolean onlyOpenCarModels;
	private final Boolean onlySignificantCarModels;
	private final List<BCcDataId> excludedProtocolBaseConditionCarModelIdList;
	private final BCcFilterBinaryCondition<?> protocolCarModelFilterCondition;
	private final Integer expectedProtocolCarModelCount;

	private final BCiProtocolCarModelExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcProtocolCarModelTestParameter}
	 *
	 * @param aProtocolId the protocol identifier
	 * @param aProtocolCarModelId protocol car model id
	 * @param aProtocolBaseConditionCarModelId the protocol base condition car model identifier
	 * @param aProtocolCarModelRemovalType protocol car model removal type
	 * @param aOnlyOpenCarModels only open car models
	 * @param aOnlySignificantCarModels only significant car models
	 * @param aExcludedProtocolBaseConditionCarModelIdList excluded protocol base condition car model identifiers
	 * @param aProtocolCarModelFilterCondition the filter condition
	 * @param aExpectedProtocolCarModelCount expected protocol car model count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcProtocolCarModelTestParameter(
			BCcDataId aProtocolId,
			BCcDataId aProtocolCarModelId,
			BCcDataId aProtocolBaseConditionCarModelId,
			BCnProtocolCarModelRemovalType aProtocolCarModelRemovalType,
			Boolean aOnlyOpenCarModels,
			Boolean aOnlySignificantCarModels,
			List<BCcDataId> aExcludedProtocolBaseConditionCarModelIdList,
			BCcFilterBinaryCondition<?> aProtocolCarModelFilterCondition,
			Integer aExpectedProtocolCarModelCount,
			BCiProtocolCarModelExpectedExceptions aExpectedExceptions) {
		protocolId = aProtocolId;
		protocolCarModelId = aProtocolCarModelId;
		protocolBaseConditionCarModelId = aProtocolBaseConditionCarModelId;
		protocolCarModelRemovalType = aProtocolCarModelRemovalType;
		onlyOpenCarModels = aOnlyOpenCarModels;
		onlySignificantCarModels = aOnlySignificantCarModels;
		excludedProtocolBaseConditionCarModelIdList = aExcludedProtocolBaseConditionCarModelIdList;
		protocolCarModelFilterCondition = aProtocolCarModelFilterCondition;
		expectedProtocolCarModelCount = aExpectedProtocolCarModelCount;

		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCiProtocolCarModelExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

	@Override
	public BCcDataId getProtocolId() {
		return protocolId;
	}

	@Override
	public BCcDataId getProtocolCarModelId() {
		return protocolCarModelId;
	}

	@Override
	public BCcDataId getProtocolBaseConditionCarModelId() {
		return protocolBaseConditionCarModelId;
	}

	@Override
	public BCnProtocolCarModelRemovalType getProtocolCarModelRemovalType() {
		return protocolCarModelRemovalType;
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
	public List<BCcDataId> getExcludedProtocolBaseConditionCarModelIdList() {
		return excludedProtocolBaseConditionCarModelIdList;
	}

	@Override
	public BCcFilterBinaryCondition<?> getProtocolCarModelFilterCondition() {
		return protocolCarModelFilterCondition;
	}

	@Override
	public Integer getExpectedProtocolCarModelCount() {
		return expectedProtocolCarModelCount;
	}
}
