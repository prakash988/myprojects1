package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.task;

import java.io.Serializable;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcProtocolMassModificationDataConsistencyStateCalculationTaskParameter}
 * </p>
 * <p>
 * Description: Protocol mass modification data consistency calculation task parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.05.2024 9:27
 */
public class BCcProtocolMassModificationDataConsistencyStateCalculationTaskParameter implements Serializable {

	private static final long serialVersionUID = -9012715032368197364L;

	private final BCcDataId protocolMassOperationId;
	private final List<BCcDataId> protocolModificationDescriptorIdList;

	/**
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aProtocolModificationDescriptorIdList protocol modification descriptor id list
	 */
	public BCcProtocolMassModificationDataConsistencyStateCalculationTaskParameter(
			BCcDataId aProtocolMassOperationId,
			List<BCcDataId> aProtocolModificationDescriptorIdList) {
		protocolMassOperationId = aProtocolMassOperationId;
		protocolModificationDescriptorIdList = aProtocolModificationDescriptorIdList;
	}

	/**
	 * @return protocol mass operation id
	 */
	public BCcDataId getProtocolMassOperationId() {
		return protocolMassOperationId;
	}

	/**
	 * @return modification descriptor id list
	 */
	public List<BCcDataId> getProtocolModificationDescriptorIdList() {
		return protocolModificationDescriptorIdList;
	}

	@Override
	public String toString() {
		return "BCcProtocolMassModificationDataConsistencyStateCalculationTaskParameter{" +
				"protocolMassOperationId=" + protocolMassOperationId +
				", protocolModificationDescriptorIdList=" + protocolModificationDescriptorIdList +
				'}';
	}
}
