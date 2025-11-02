package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationContext;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationState;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCnProtocolMassOperationExecutionMode;

/**
 * <p>
 * Title: {@link BCcProtocolMassOperationTestParameter}
 * </p>
 * <p>
 * Description: Protocol mass operation test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 6/19/2023 2:31 PM
 */
public class BCcProtocolMassOperationTestParameter implements BCiProtocolMassOperationTestParameter {

	private final BCiAbstractFilterNode protocolMassOperationFilterCondition;
	private final BCnProtocolMassOperationContext protocolMassOperationContext;
	private final BCcDataId protocolMassOperationId;
	private final BCcDataId protocolBaseConditionId;
	private final BCcDataId protocolOperationDescriptorId;
	private final BCnProtocolMassOperationExecutionMode executionMode;
	private final List<String> confirmedMessageCodeList;

	private final Integer expectedProtocolCreationDescriptorCount;
	private final Integer expectedProtocolMassOperationCount;
	private final Integer expectedProtocolOperationDescriptorCount;
	private final BCnProtocolMassOperationState expectedProtocolMassOperationState;
	private final List<BCnProtocolMassOperationExecutionMode> expectedProtocolMassOperationExecutionModeList;
	private final Boolean isExpectedExecuteProtocolMassOperationSuccess;
	private final List<String> expectedConfirmedMessageCodeList;
	private final BCiProtocolMassOperationExpectedExceptions expectedExceptions;

	/**
	 * @param aProtocolMassOperationFilterCondition protocol mass operation filter condition
	 * @param aProtocolMassOperationContext protocol mass operation context
	 * @param aExpectedProtocolMassOperationState protocol mass operation state
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aProtocolBaseConditionId protocol base condition id
	 * @param aProtocolOperationDescriptorId protocol operation descriptor id
	 * @param aExecutionMode execution mode
	 * @param aConfirmedMessageCodeList confirmed message code list
	 * @param aExpectedProtocolCreationDescriptorCount expected protocol creation description count
	 * @param aExpectedProtocolMassOperationCount expected protocol mass operation count
	 * @param aExpectedProtocolOperationDescriptorCount expected protocol operation descriptor count
	 * @param aExpectedProtocolMassOperationExecutionModeList expected protocol mass operation execution mode list
	 * @param aIsExpectedExecuteProtocolMassOperationSuccess is expected execute protocol mass operation success
	 * @param aExpectedConfirmedMessageCodeList expected confirmed message code list
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcProtocolMassOperationTestParameter(
			BCiAbstractFilterNode aProtocolMassOperationFilterCondition,
			BCnProtocolMassOperationContext aProtocolMassOperationContext,
			BCcDataId aProtocolMassOperationId,
			BCcDataId aProtocolBaseConditionId,
			BCcDataId aProtocolOperationDescriptorId,
			BCnProtocolMassOperationExecutionMode aExecutionMode,
			List<String> aConfirmedMessageCodeList,
			Integer aExpectedProtocolCreationDescriptorCount,
			Integer aExpectedProtocolMassOperationCount,
			Integer aExpectedProtocolOperationDescriptorCount,
			BCnProtocolMassOperationState aExpectedProtocolMassOperationState,
			List<BCnProtocolMassOperationExecutionMode> aExpectedProtocolMassOperationExecutionModeList,
			Boolean aIsExpectedExecuteProtocolMassOperationSuccess,
			List<String> aExpectedConfirmedMessageCodeList,
			BCiProtocolMassOperationExpectedExceptions aExpectedExceptions) {
		protocolMassOperationFilterCondition = aProtocolMassOperationFilterCondition;
		protocolMassOperationContext = aProtocolMassOperationContext;
		protocolMassOperationId = aProtocolMassOperationId;
		protocolBaseConditionId = aProtocolBaseConditionId;
		protocolOperationDescriptorId = aProtocolOperationDescriptorId;
		executionMode = aExecutionMode;
		confirmedMessageCodeList = aConfirmedMessageCodeList;
		expectedProtocolCreationDescriptorCount = aExpectedProtocolCreationDescriptorCount;
		expectedProtocolMassOperationCount = aExpectedProtocolMassOperationCount;
		expectedProtocolOperationDescriptorCount = aExpectedProtocolOperationDescriptorCount;
		expectedProtocolMassOperationState = aExpectedProtocolMassOperationState;
		isExpectedExecuteProtocolMassOperationSuccess = aIsExpectedExecuteProtocolMassOperationSuccess;
		expectedConfirmedMessageCodeList = aExpectedConfirmedMessageCodeList;
		expectedProtocolMassOperationExecutionModeList = aExpectedProtocolMassOperationExecutionModeList;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCiAbstractFilterNode getProtocolMassOperationFilterCondition() {
		return protocolMassOperationFilterCondition;
	}

	@Override
	public BCnProtocolMassOperationContext getProtocolMassOperationContext() {
		return protocolMassOperationContext;
	}

	@Override
	public BCcDataId getProtocolMassOperationId() {
		return protocolMassOperationId;
	}

	@Override
	public BCcDataId getProtocolBaseConditionId() {
		return protocolBaseConditionId;
	}

	@Override
	public BCcDataId getProtocolOperationDescriptorId() {
		return protocolOperationDescriptorId;
	}

	@Override
	public BCnProtocolMassOperationExecutionMode getExecutionMode() {
		return executionMode;
	}

	@Override
	public List<String> getConfirmedMessageCodeList() {
		return confirmedMessageCodeList;
	}

	@Override
	public Integer getExpectedProtocolCreationDescriptorCount() {
		return expectedProtocolCreationDescriptorCount;
	}

	@Override
	public Integer getExpectedProtocolMassOperationCount() {
		return expectedProtocolMassOperationCount;
	}

	@Override
	public Integer getExpectedProtocolOperationDescriptorCount() {
		return expectedProtocolOperationDescriptorCount;
	}

	@Override
	public BCnProtocolMassOperationState getExpectedProtocolMassOperationState() {
		return expectedProtocolMassOperationState;
	}

	@Override
	public List<BCnProtocolMassOperationExecutionMode> getExpectedProtocolMassOperationExecutionModeList() {
		return expectedProtocolMassOperationExecutionModeList;
	}

	@Override
	public Boolean getIsExpectedExecuteProtocolMassOperationSuccess() {
		return isExpectedExecuteProtocolMassOperationSuccess;
	}

	@Override
	public List<String> getExpectedConfirmedMessageCodeList() {
		return expectedConfirmedMessageCodeList;
	}

	@Override
	public BCiProtocolMassOperationExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
