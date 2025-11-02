package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.task;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import com.bcpraha.prj.psafs.bl.common.task.BCnTaskType;
import com.bcpraha.prj.psafs.bl.core.task.BCiTaskDetail;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolMassOperationFacade;

/**
 * <p>
 * Title: {@link BCcProtocolMassModificationDataConsistencyStateCalculationTaskDetail}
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
public class BCcProtocolMassModificationDataConsistencyStateCalculationTaskDetail
		implements BCiTaskDetail<BCcProtocolMassModificationDataConsistencyStateCalculationTaskParameter> {

	@Autowired
	@Lazy
	private BCiProtocolMassOperationFacade protocolMassOperationFacade;

	@Override
	public BCnTaskType getScheduledTaskType() {
		return BCnTaskType.PROTOCOL_MASS_MODIFICATION_DATA_CONSISTENCY_STATE_CALCULATION;
	}

	@Override
	public void executeTask(BCcProtocolMassModificationDataConsistencyStateCalculationTaskParameter aTaskParameter) {
		protocolMassOperationFacade.calculateProtocolMassModificationDataConsistencyState(
				aTaskParameter.getProtocolMassOperationId(),
				aTaskParameter.getProtocolModificationDescriptorIdList());
	}

	@Override
	public Class<BCcProtocolMassModificationDataConsistencyStateCalculationTaskParameter> getTaskParameterClass() {
		return BCcProtocolMassModificationDataConsistencyStateCalculationTaskParameter.class;
	}

}
