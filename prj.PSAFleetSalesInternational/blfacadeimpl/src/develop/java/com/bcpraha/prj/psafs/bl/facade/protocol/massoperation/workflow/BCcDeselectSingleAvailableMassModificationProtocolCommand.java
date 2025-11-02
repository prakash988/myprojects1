package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.workflow;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolMassOperationFacade;

/**
 * <p>
 * Title: {@link BCcDeselectSingleAvailableMassModificationProtocolCommand}
 * </p>
 * <p>
 * Description: Deselect Single Available Mass Modification Protocol Command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 24.06.2024 16:04
 */
public class BCcDeselectSingleAvailableMassModificationProtocolCommand extends
		BCcWorkflowStepCommand<BCiCommonTransactionalProtocolMassOperationCommandResult, BCiCommonTransactionalProtocolMassOperationCommandResult> {

	private final BCcDataId protocolId;

	/**
	 * Constructs {@link BCcDeselectSingleAvailableMassModificationProtocolCommand}
	 *
	 * @param aProtocolId ...
	 */
	public BCcDeselectSingleAvailableMassModificationProtocolCommand(BCcDataId aProtocolId) {
		protocolId = aProtocolId;
	}

	@Override
	public BCiCommonTransactionalProtocolMassOperationCommandResult execute(
			BCiCommonTransactionalProtocolMassOperationCommandResult aParam) {
		BCiProtocolMassOperationFacade facade = BCsProtocolMassOperationWorkflowHelper.getProtocolMassOperationFacade();

		facade.deselectAvailableProtocolMassModificationProtocol(aParam.getProtocolMassOperationId(), protocolId, aParam.getTransactionId());

		return aParam;
	}
}
