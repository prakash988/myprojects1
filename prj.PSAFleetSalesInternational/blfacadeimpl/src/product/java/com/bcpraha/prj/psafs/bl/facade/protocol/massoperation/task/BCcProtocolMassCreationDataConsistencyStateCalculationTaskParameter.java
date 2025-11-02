package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.task;

import java.io.Serializable;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcProtocolMassCreationDataConsistencyStateCalculationTaskParameter}
 * </p>
 * <p>
 * Description: Protocol mass creation data consistency calculation task parameter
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
public class BCcProtocolMassCreationDataConsistencyStateCalculationTaskParameter implements Serializable {

	private static final long serialVersionUID = -9098841175965401320L;
	private final BCcDataId protocolMassOperationId;

	private final List<BCcDataId> protocolCreationDescriptorIdList;

	/**
	 * @param aProtocolMassOperationId protocol mass operation id
	 * @param aProtocolCreationDescriptorIdList protocol creation descriptor id list
	 */
	public BCcProtocolMassCreationDataConsistencyStateCalculationTaskParameter(
			BCcDataId aProtocolMassOperationId,
			List<BCcDataId> aProtocolCreationDescriptorIdList) {
		protocolMassOperationId = aProtocolMassOperationId;

		protocolCreationDescriptorIdList = aProtocolCreationDescriptorIdList;
	}

	/**
	 * @return protocol mass operation id
	 */
	public BCcDataId getProtocolMassOperationId() {
		return protocolMassOperationId;
	}

	/**
	 * @return task creation descriptor id list
	 */
	public List<BCcDataId> getProtocolCreationDescriptorIdList() {
		return protocolCreationDescriptorIdList;
	}

	@Override
	public String toString() {
		return "BCcProtocolMassCreationDataConsistencyStateCalculationTaskParameter{" +
				"protocolMassOperationId=" + protocolMassOperationId +
				", protocolCreationDescriptorIdList=" + protocolCreationDescriptorIdList +
				'}';
	}
}
