package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcProtocolMassOperationFacadeTestParameter}
 * </p>
 * <p>
 * Description: Protocol mass operation facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.06.2023 12:38
 */
public class BCcProtocolMassOperationFacadeTestParameter extends BCcCommonTestParameter
		implements BCiProtocolMassOperationFacadeTestParameter {

	private final BCiProtocolMassCreationTestParameter protocolMassCreationTestParameter;
	private final BCiProtocolMassOperationTestParameter protocolMassOperationTestParameter;
	private final BCiProtocolMassModificationTestParameter protocolMassModificationTestParameter;
	private final BCiProtocolMassModificationCarModelTestParameter protocolMassModificationCarModelTestParameter;
	private final BCiProtocolModificationDescriptorTestParameter protocolModificationDescriptorTestParameter;
	private final BCiAvailableProtocolMassModificationProtocolTestParameter availableProtocolMassModificationProtocolTestParameter;

	/**
	 * @param aUserTestParameter user test parameter
	 * @param aProtocolMassCreationTestParameter protocol mass creation test parameter
	 * @param aProtocolMassOperationTestParameter protocol mass operation test parameter
	 * @param aProtocolMassModificationTestParameter protocol mass modification test parameter
	 * @param aProtocolMassModificationCarModelTestParameter protocol mass modification car model test parameter
	 * @param aProtocolModificationDescriptorTestParameter protocol modification descriptor test parameter
	 * @param aAvailableProtocolMassModificationProtocolTestParameter available protocol mass modification protocol test parameter
	 */
	public BCcProtocolMassOperationFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiProtocolMassCreationTestParameter aProtocolMassCreationTestParameter,
			BCiProtocolMassOperationTestParameter aProtocolMassOperationTestParameter,
			BCiProtocolMassModificationTestParameter aProtocolMassModificationTestParameter,
			BCiProtocolMassModificationCarModelTestParameter aProtocolMassModificationCarModelTestParameter,
			BCiProtocolModificationDescriptorTestParameter aProtocolModificationDescriptorTestParameter,
			BCiAvailableProtocolMassModificationProtocolTestParameter aAvailableProtocolMassModificationProtocolTestParameter) {
		super(aUserTestParameter);
		protocolMassCreationTestParameter = aProtocolMassCreationTestParameter;
		protocolMassOperationTestParameter = aProtocolMassOperationTestParameter;
		protocolMassModificationTestParameter = aProtocolMassModificationTestParameter;
		protocolMassModificationCarModelTestParameter = aProtocolMassModificationCarModelTestParameter;
		protocolModificationDescriptorTestParameter = aProtocolModificationDescriptorTestParameter;
		availableProtocolMassModificationProtocolTestParameter = aAvailableProtocolMassModificationProtocolTestParameter;
	}

	@Override
	public BCiProtocolMassCreationTestParameter getProtocolMassCreationTestParameter() {
		return protocolMassCreationTestParameter;
	}

	@Override
	public BCiProtocolMassOperationTestParameter getProtocolMassOperationTestParameter() {
		return protocolMassOperationTestParameter;
	}

	@Override
	public BCiProtocolMassModificationTestParameter getProtocolMassModificationTestParameter() {
		return protocolMassModificationTestParameter;
	}

	@Override
	public BCiProtocolMassModificationCarModelTestParameter getProtocolMassModificationCarModelTestParameter() {
		return protocolMassModificationCarModelTestParameter;
	}

	@Override
	public BCiProtocolModificationDescriptorTestParameter getProtocolModificationDescriptorTestParameter() {
		return protocolModificationDescriptorTestParameter;
	}

	@Override
	public BCiAvailableProtocolMassModificationProtocolTestParameter getAvailableProtocolMassModificationProtocolTestParameter() {
		return availableProtocolMassModificationProtocolTestParameter;
	}
}
