package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiProtocolModificationDescriptorTestParameter}
 * </p>
 * <p>
 * Description: Protocol Modification Descriptor Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 22.04.2024 14:02
 */
public interface BCiProtocolModificationDescriptorTestParameter extends
		BCiExpectedExceptionsProvider<BCiProtocolModificationDescriptorExpectedExceptions> {

	/**
	 * @return protocol mass operation id
	 */
	BCcDataId getProtocolMassOperationId();

	/**
	 * @return protocol modification descriptor id
	 */
	BCcDataId getProtocolModificationDescriptorId();

	/**
	 * @return protocol modification descriptor count
	 */
	Integer getExpectedProtocolModificationDescriptorCount();

	/**
	 * @return protocol modification descriptor car model count
	 */
	Integer getExpectedProtocolModificationDescriptorCarModelCount();

}
