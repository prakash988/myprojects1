package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCcProtocolMassCreationTestParameter}
 * </p>
 * <p>
 * Description: Protocol mass creation test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.06.2023 12:40
 */
public class BCcProtocolMassCreationTestParameter implements BCiProtocolMassCreationTestParameter {

	private final BCcDataId protocolBaseConditionId;
	private final BCcDataId customerId;
	private final BCcDataId protocolMassOperationId;
	private final BCcDataId mandantId;
	private final BCcDataId protocolTypeId;
	private final String importProtocolMassCreationDataDocumentName;
	private final BCcFilterBinaryCondition<?> protocolMassCreationDescriptorFilterCondition;
	private final Integer expectedProtocolCreationDescriptionCount;
	private final BCiProtocolMassCreationExpectedExceptions expectedExceptions;

	/**
	 * @param aProtocolBaseConditionId protocol base condition id
	 * @param aCustomerId customer id
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aMandantId mandant id
	 * @param aProtocolTypeId protocol type id
	 * @param aImportProtocolMassCreationDataDocumentName aImportProtocolMassCreationDataDocumentName
	 * @param aProtocolMassCreationDescriptorFilterCondition filter condition
	 * @param aExpectedProtocolCreationDescriptionCount expected count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcProtocolMassCreationTestParameter(
			BCcDataId aProtocolBaseConditionId,
			BCcDataId aCustomerId,
			BCcDataId aProtocolMassOperationId,
			BCcDataId aMandantId,
			BCcDataId aProtocolTypeId,
			String aImportProtocolMassCreationDataDocumentName,
			BCcFilterBinaryCondition<?> aProtocolMassCreationDescriptorFilterCondition,
			Integer aExpectedProtocolCreationDescriptionCount,
			BCiProtocolMassCreationExpectedExceptions aExpectedExceptions) {
		protocolBaseConditionId = aProtocolBaseConditionId;
		customerId = aCustomerId;
		protocolMassOperationId = aProtocolMassOperationId;
		mandantId = aMandantId;
		protocolTypeId = aProtocolTypeId;
		importProtocolMassCreationDataDocumentName = aImportProtocolMassCreationDataDocumentName;
		protocolMassCreationDescriptorFilterCondition = aProtocolMassCreationDescriptorFilterCondition;
		expectedProtocolCreationDescriptionCount = aExpectedProtocolCreationDescriptionCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getProtocolBaseConditionId() {
		return protocolBaseConditionId;
	}

	@Override
	public BCcDataId getCustomerId() {
		return customerId;
	}

	@Override
	public BCcDataId getProtocolMassOperationId() {
		return protocolMassOperationId;
	}

	@Override
	public BCcDataId getMandantId() {
		return mandantId;
	}

	@Override
	public BCcDataId getProtocolTypeId() {
		return protocolTypeId;
	}

	@Override
	public String getImportProtocolMassCreationDataDocumentName() {
		return importProtocolMassCreationDataDocumentName;
	}

	@Override
	public BCcFilterBinaryCondition<?> getProtocolMassCreationDescriptorFilterCondition() {
		return protocolMassCreationDescriptorFilterCondition;
	}

	@Override
	public Integer getExpectedProtocolCreationDescriptionCount() {
		return expectedProtocolCreationDescriptionCount;
	}

	@Override
	public BCiProtocolMassCreationExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
