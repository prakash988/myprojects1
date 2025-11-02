package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.workflow;

import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolMassOperationFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationDetailOTO;

/**
 * <p>
 * Title: {@link BCcProtocolMassOperationGetDetailCommand}
 * </p>
 * <p>
 * Description: BCcProtocolMassModificationGetDetailCommand
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 12.06.2024 12:42
 */
public class BCcProtocolMassOperationGetDetailCommand
		extends BCcWorkflowStepCommand<BCiCommonTransactionalProtocolMassOperationCommandResult, BCiProtocolMassOperationDetailOTO> {

	@Override
	public BCiProtocolMassOperationDetailOTO execute(BCiCommonTransactionalProtocolMassOperationCommandResult aParam) {
		BCiProtocolMassOperationFacade protocolMassOperationFacade = BCsProtocolMassOperationWorkflowHelper.getProtocolMassOperationFacade();

		return protocolMassOperationFacade.getProtocolMassOperationDetail(aParam.getProtocolMassOperationId());
	}
}
