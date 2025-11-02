package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.workflow;

import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolMassOperationFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationExecutionDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationExecutionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationExecutionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassOperationExecutionITO;

/**
 * <p>
 * Title: {@link BCcExecuteProtocolMassOperationCommand}
 * </p>
 * <p>
 * Description: BCc Execute Protocol Mass Creation Command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 18.06.2024 12:52
 */
public class BCcExecuteProtocolMassOperationCommand extends BCcWorkflowStepCommand<BCiCommonTransactionalProtocolMassOperationCommandResult, BCiProtocolMassOperationExecutionResultOTO> {

	@Override
	public BCiProtocolMassOperationExecutionResultOTO execute(BCiCommonTransactionalProtocolMassOperationCommandResult aParam) {

		BCiProtocolMassOperationFacade facade = BCsProtocolMassOperationWorkflowHelper.getProtocolMassOperationFacade();

		BCiProtocolMassOperationExecutionDataOTO executionData = facade.getProtocolMassOperationExecutionData(aParam.getProtocolMassOperationId());

		BCiProtocolMassOperationExecutionITO execIto = resolveExecITO(executionData);

		return facade.executeProtocolMassOperation(execIto, null);
	}

	private BCiProtocolMassOperationExecutionITO resolveExecITO (BCiProtocolMassOperationExecutionDataOTO aDataOTO){
		BCcgdProtocolMassOperationExecutionITO resultITO = new BCcgdProtocolMassOperationExecutionITO();

		resultITO.setProtocolMassOperationId(aDataOTO.getProtocolMassOperationId());
		resultITO.setExecutionMode(aDataOTO.getExecutionMode());
		resultITO.setChangeTimestamp(aDataOTO.getChangeTimestamp());
		return resultITO;
	}

}
