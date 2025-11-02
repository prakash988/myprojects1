package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.workflow;

import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolMassOperationFacade;

/**
 * <p>
 * Title: {@link BCcCommitProtocolMassModificationCarModelTransactionCommand}
 * </p>
 * <p>
 * Description: BCc Commit Protocol Mass Modification Car Model Transaction Command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 18.06.2024 12:11
 */
public class BCcCommitProtocolMassModificationCarModelTransactionCommand extends BCcWorkflowStepCommand<BCiCommonTransactionalProtocolMassOperationCommandResult, BCiCommonTransactionalProtocolMassOperationCommandResult> {

	@Override
	public BCiCommonTransactionalProtocolMassOperationCommandResult execute(BCiCommonTransactionalProtocolMassOperationCommandResult aParam) {

		 BCiProtocolMassOperationFacade facade = BCsProtocolMassOperationWorkflowHelper.getProtocolMassOperationFacade();

		 facade.commitProtocolMassModificationCarModelTransaction(
				 aParam.getProtocolMassOperationId(),
				 aParam.getTransactionId());

		 return new BCcCommonTransactionalProtocolMassOperationCommandResult(
				 aParam.getProtocolMassOperationId(),
				 null);
	}
}
