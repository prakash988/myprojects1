package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcProtocolModificationDescriptorTestParameter}
 * </p>
 * <p>
 * Description: protocol modification descriptor test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 22.04.2024 14:03
 */
public class BCcProtocolModificationDescriptorTestParameter implements BCiProtocolModificationDescriptorTestParameter {

	private final BCcDataId protocolMassOperationId;
	private final BCcDataId protocolModificationDescriptorId;
	private final Integer expectedProtocolModificationDescriptorCount;
	private final Integer expectedProtocolModificationDescriptorCarModelCount;

	private final BCiProtocolModificationDescriptorExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcProtocolModificationDescriptorTestParameter}
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aProtocolModificationDescriptorId protocol modification descriptor id
	 * @param aExpectedProtocolModificationDescriptorCount item count
	 * @param aExpectedProtocolModificationDescriptorCarModelCount  item count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcProtocolModificationDescriptorTestParameter(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aProtocolModificationDescriptorId,
			Integer aExpectedProtocolModificationDescriptorCount,
			Integer aExpectedProtocolModificationDescriptorCarModelCount,
			BCiProtocolModificationDescriptorExpectedExceptions aExpectedExceptions) {
		protocolMassOperationId = aProtocolMassOperationId;
		protocolModificationDescriptorId = aProtocolModificationDescriptorId;
		expectedExceptions = aExpectedExceptions;
		expectedProtocolModificationDescriptorCount = aExpectedProtocolModificationDescriptorCount;
		expectedProtocolModificationDescriptorCarModelCount = aExpectedProtocolModificationDescriptorCarModelCount;
	}

	@Override
	public BCcDataId getProtocolMassOperationId() {
		return protocolMassOperationId;
	}

	@Override
	public BCcDataId getProtocolModificationDescriptorId() {
		return protocolModificationDescriptorId;
	}

	@Override
	public Integer getExpectedProtocolModificationDescriptorCount() {
		return expectedProtocolModificationDescriptorCount;
	}

	@Override
	public Integer getExpectedProtocolModificationDescriptorCarModelCount() {
		return expectedProtocolModificationDescriptorCarModelCount;
	}

	@Override
	public BCiProtocolModificationDescriptorExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
