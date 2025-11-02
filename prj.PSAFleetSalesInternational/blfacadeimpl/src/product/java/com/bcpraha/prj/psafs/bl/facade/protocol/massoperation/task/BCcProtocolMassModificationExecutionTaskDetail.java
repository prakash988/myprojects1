package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.task;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import com.bcpraha.prj.psafs.bl.common.task.BCnTaskType;
import com.bcpraha.prj.psafs.bl.core.task.BCiTaskDetail;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolMassOperationFacade;

/**
 * <p>
 * Title: {@link BCcProtocolMassModificationExecutionTaskDetail}
 * </p>
 * <p>
 * Description: Protocol mass modification execution task detail
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 13.06.2024 12:41
 */
@Component
public class BCcProtocolMassModificationExecutionTaskDetail implements BCiTaskDetail<BCcProtocolMassModificationExecutionTaskParameter> {

	@Autowired
	@Lazy
	private BCiProtocolMassOperationFacade protocolMassOperationFacade;

	@Override
	public BCnTaskType getScheduledTaskType() {
		return BCnTaskType.PROTOCOL_MASS_MODIFICATION_EXECUTION;
	}

	@Override
	public void executeTask(BCcProtocolMassModificationExecutionTaskParameter aTaskParameter) {
		protocolMassOperationFacade.executeProtocolMassModification(aTaskParameter.getProtocolModificationDescriptorId());
	}

	@Override
	public Class<BCcProtocolMassModificationExecutionTaskParameter> getTaskParameterClass() {
		return BCcProtocolMassModificationExecutionTaskParameter.class;
	}
}
