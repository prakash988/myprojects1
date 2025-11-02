package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.workflow;

import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolMassOperationFacade;

/**
 * <p>
 * Title: {@link BCcProtocolMassModificationDescriptorCreationCommand}
 * </p>
 * <p>
 * Description: BCcProtocolMassModificationDescriptorCreationCommand
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 13.06.2024 14:03
 */
public class BCcProtocolMassModificationDescriptorCreationCommand extends BCcWorkflowStepCommand<BCiCommonTransactionalProtocolMassOperationCommandResult, BCiCommonTransactionalProtocolMassOperationCommandResult> {

	@Override
	public BCiCommonTransactionalProtocolMassOperationCommandResult execute(BCiCommonTransactionalProtocolMassOperationCommandResult aParam) {

		BCiProtocolMassOperationFacade facade = BCsProtocolMassOperationWorkflowHelper.getProtocolMassOperationFacade();

		facade.getCreateProtocolModificationDescriptorsAsyncProcess(
				aParam.getProtocolMassOperationId(),
				aParam.getTransactionId());

		return new BCcCommonTransactionalProtocolMassOperationCommandResult(
				aParam.getProtocolMassOperationId(),
				null);
	}
}
