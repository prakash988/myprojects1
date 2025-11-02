package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiProtocolMassOperationFacadeTestParameter}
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
 * @date 13.06.2023 12:29
 */
public interface BCiProtocolMassOperationFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * Gets protocol mass creation test parameter.
	 *
	 * @return the protocol mass creation test parameter
	 */
	BCiProtocolMassCreationTestParameter getProtocolMassCreationTestParameter();

	/**
	 * Gets protocol mass operation test parameter.
	 *
	 * @return the protocol mass operation test parameter
	 */
	BCiProtocolMassOperationTestParameter getProtocolMassOperationTestParameter();

	/**
	 * Gets protocol mass modification test parameter
	 *
	 * @return the protocol mass modification test parameter
	 */
	BCiProtocolMassModificationTestParameter getProtocolMassModificationTestParameter();

	/**
	 * Gets protocol mass modification car model test parameter
	 *
	 * @return the protocol mass modification car model test parameter
	 */
	BCiProtocolMassModificationCarModelTestParameter getProtocolMassModificationCarModelTestParameter();

	/**
	 * Gets protocol modification descriptor test parameter
	 *
	 * @return protocol modification descriptor test parameter
	 */
	BCiProtocolModificationDescriptorTestParameter getProtocolModificationDescriptorTestParameter();

	/**
	 * Gets available protocol mass modification protocol test parameter
	 *
	 * @return available protocol mass modification protocol test parameter
	 */
	BCiAvailableProtocolMassModificationProtocolTestParameter getAvailableProtocolMassModificationProtocolTestParameter();

}
