package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.task;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import com.bcpraha.prj.psafs.bl.common.task.BCnTaskType;
import com.bcpraha.prj.psafs.bl.core.task.BCiTaskDetail;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolMassOperationFacade;

/**
 * <p>
 * Title: {@link BCcProtocolMassCreationDataConsistencyStateCalculationTaskDetail}
 * </p>
 * <p>
 * Description: Protocol mass modification data consistency calculation task detail
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.05.2024 9:21
 */
@Component
public class BCcProtocolMassCreationDataConsistencyStateCalculationTaskDetail
		implements BCiTaskDetail<BCcProtocolMassCreationDataConsistencyStateCalculationTaskParameter> {

	@Autowired
	@Lazy
	private BCiProtocolMassOperationFacade protocolMassOperationFacade;

	@Override
	public BCnTaskType getScheduledTaskType() {
		return BCnTaskType.PROTOCOL_MASS_CREATION_DATA_CONSISTENCY_STATE_CALCULATION;
	}

	@Override
	public void executeTask(BCcProtocolMassCreationDataConsistencyStateCalculationTaskParameter aTaskParameter) {
		protocolMassOperationFacade.calculateProtocolMassCreationDataConsistencyState(
				aTaskParameter.getProtocolMassOperationId(),
				aTaskParameter.getProtocolCreationDescriptorIdList());
	}

	@Override
	public Class<BCcProtocolMassCreationDataConsistencyStateCalculationTaskParameter> getTaskParameterClass() {
		return BCcProtocolMassCreationDataConsistencyStateCalculationTaskParameter.class;
	}

}
