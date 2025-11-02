package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcAvailableProtocolMassModificationProtocolTestParameter}
 * </p>
 * <p>
 * Description: Available Protocol Mass Modification Protocol Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 26.04.2024 15:00
 */
public class BCcAvailableProtocolMassModificationProtocolTestParameter
		implements BCiAvailableProtocolMassModificationProtocolTestParameter {

	private final BCcDataId protocolMassOperationId;
	private final BCcDataId protocolId;
	private final Integer expectedAvailableProtocolCount;
	private final Integer expectedProtocolModificationDescriptorItemCount;
	private final Long expectedInvertedProtocolModificationDescriptorItemCount;

	private final BCcAvailableProtocolMassModificationProtocolExpectedExceptions expectedExceptions;

	/**
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aProtocolId protocol id
	 * @param aExpectedAvailableProtocolCount expected browse view item count
	 * @param aExpectedProtocolModificationDescriptorItemCount expected protocol modification descriptor item count
	 * @param aExpectedInvertedProtocolModificationDescriptorItemCount expected inverted protocol modification descriptor item count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcAvailableProtocolMassModificationProtocolTestParameter(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aProtocolId,
			Integer aExpectedAvailableProtocolCount,
			Integer aExpectedProtocolModificationDescriptorItemCount,
			Long aExpectedInvertedProtocolModificationDescriptorItemCount,
			BCcAvailableProtocolMassModificationProtocolExpectedExceptions aExpectedExceptions) {
		protocolMassOperationId = aProtocolMassOperationId;
		protocolId = aProtocolId;
		expectedAvailableProtocolCount = aExpectedAvailableProtocolCount;
		expectedProtocolModificationDescriptorItemCount = aExpectedProtocolModificationDescriptorItemCount;
		expectedInvertedProtocolModificationDescriptorItemCount = aExpectedInvertedProtocolModificationDescriptorItemCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getProtocolMassOperationId() {
		return protocolMassOperationId;
	}

	@Override
	public BCcDataId getProtocolId() {
		return protocolId;
	}

	@Override
	public Integer getExpectedAvailableProtocolCount() {
		return expectedAvailableProtocolCount;
	}

	@Override
	public Integer getExpectedProtocolModificationDescriptorItemCount() {
		return expectedProtocolModificationDescriptorItemCount;
	}

	@Override
	public Long getExpectedInvertedProtocolModificationDescriptorItemCount() {
		return expectedInvertedProtocolModificationDescriptorItemCount;
	}

	/**
	 * @return the expectedExceptions
	 */
	@Override
	public BCcAvailableProtocolMassModificationProtocolExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
