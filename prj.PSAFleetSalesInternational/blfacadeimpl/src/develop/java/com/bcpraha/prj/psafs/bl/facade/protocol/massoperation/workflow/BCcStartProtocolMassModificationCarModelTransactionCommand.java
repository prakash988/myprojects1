package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.workflow;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolMassOperationFacade;

/**
 * <p>
 * Title: {@link BCcStartProtocolMassModificationCarModelTransactionCommand}
 * </p>
 * <p>
 * Description: BCcStartProtocolMassModificationCarModelTransactionCommand
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 13.06.2024 15:05
 */
public class BCcStartProtocolMassModificationCarModelTransactionCommand extends
		BCcWorkflowStepCommand<BCiCommonTransactionalProtocolMassOperationCommandResult, BCiCommonTransactionalProtocolMassOperationCommandResult> {

	@Override
	public BCiCommonTransactionalProtocolMassOperationCommandResult execute(BCiCommonTransactionalProtocolMassOperationCommandResult aParam) {
		BCiProtocolMassOperationFacade facade = BCsProtocolMassOperationWorkflowHelper.getProtocolMassOperationFacade();

		BCcDataId transactionId = facade.startProtocolMassModificationCarModelTransaction(aParam.getProtocolMassOperationId());

		return new BCcCommonTransactionalProtocolMassOperationCommandResult(
				aParam.getProtocolMassOperationId(),
				transactionId);
	}
}
