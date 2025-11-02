package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.task;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import com.bcpraha.prj.psafs.bl.common.task.BCnTaskType;
import com.bcpraha.prj.psafs.bl.core.task.BCiTaskDetail;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolMassOperationFacade;

/**
 * <p>
 * Title: {@link BCcProtocolMassCreationExecutionTaskDetail}
 * </p>
 * <p>
 * Description: Protocol mass creation execution task detail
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
public class BCcProtocolMassCreationExecutionTaskDetail
		implements BCiTaskDetail<BCcProtocolMassCreationExecutionTaskParameter> {

	@Autowired
	@Lazy
	private BCiProtocolMassOperationFacade protocolMassOperationFacade;

	@Override
	public BCnTaskType getScheduledTaskType() {
		return BCnTaskType.PROTOCOL_MASS_CREATION_EXECUTION;
	}

	@Override
	public void executeTask(BCcProtocolMassCreationExecutionTaskParameter aTaskParameter) {
		protocolMassOperationFacade.executeProtocolMassCreation(
				aTaskParameter.getProtocolMassOperationId(),
				aTaskParameter.getProtocolCreationDescriptorIdList());
	}

	@Override
	public Class<BCcProtocolMassCreationExecutionTaskParameter> getTaskParameterClass() {
		return BCcProtocolMassCreationExecutionTaskParameter.class;
	}
}
