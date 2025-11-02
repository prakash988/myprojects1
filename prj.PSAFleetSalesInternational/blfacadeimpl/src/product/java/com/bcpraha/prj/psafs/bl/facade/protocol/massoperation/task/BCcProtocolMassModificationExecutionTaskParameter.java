package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.task;

import java.io.Serializable;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcProtocolMassModificationExecutionTaskParameter}
 * </p>
 * <p>
 * Description: Protocol mass modification execution task parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 13.06.2024 11:17
 */
public class BCcProtocolMassModificationExecutionTaskParameter implements Serializable {

	private static final long serialVersionUID = -2709946448738771350L;
	private final BCcDataId protocolModificationDescriptorId;

	/**
	 * @param aProtocolModificationDescriptorId protocol modification descriptor id
	 */
	public BCcProtocolMassModificationExecutionTaskParameter(
			BCcDataId aProtocolModificationDescriptorId) {
		protocolModificationDescriptorId = aProtocolModificationDescriptorId;
	}

	/**
	 * @return protocol modification descriptor id
	 */
	public BCcDataId getProtocolModificationDescriptorId() {
		return protocolModificationDescriptorId;
	}

	@Override
	public String toString() {
		return "BCcProtocolMassModificationExecutionTaskParameter{" +
				"protocolModificationDescriptorId=" + protocolModificationDescriptorId +
				'}';
	}
}
