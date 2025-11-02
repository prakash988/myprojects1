package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.workflow;

import org.testng.Assert;

import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolMassOperationFacade;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationDetailOTO;

/**
 * <p>
 * Title: {@link BCcMarkProtocolMassOperationAsReadyForExecutionCommand}
 * </p>
 * <p>
 * Description: BCc Mark Protocol Mass Operation As Ready Fo rExecution Command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 18.06.2024 12:48
 */
public class BCcMarkProtocolMassOperationAsReadyForExecutionCommand extends BCcWorkflowStepCommand<BCiCommonTransactionalProtocolMassOperationCommandResult, BCiCommonTransactionalProtocolMassOperationCommandResult> {

	@Override
	public BCiCommonTransactionalProtocolMassOperationCommandResult execute(BCiCommonTransactionalProtocolMassOperationCommandResult aParam) {
		BCiProtocolMassOperationFacade facade = BCsProtocolMassOperationWorkflowHelper.getProtocolMassOperationFacade();

		BCiProtocolMassOperationDetailOTO detail = facade.getProtocolMassOperationDetail(aParam.getProtocolMassOperationId());

		BCiModificationResultOTO result = facade.markProtocolMassOperationAsReadyForExecution(
				aParam.getProtocolMassOperationId(),
				detail.getChangeTimestamp());

		Assert.assertTrue(result.isSuccess());

		return new BCcCommonTransactionalProtocolMassOperationCommandResult(
				aParam.getProtocolMassOperationId(),
				null);
	}
}

