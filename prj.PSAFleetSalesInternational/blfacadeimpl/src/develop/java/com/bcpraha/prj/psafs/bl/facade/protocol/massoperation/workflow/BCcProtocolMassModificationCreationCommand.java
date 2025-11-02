package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.workflow;

import org.testng.Assert;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolMassOperationFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCreationDataOTO;

/**
 * <p>
 * Title: {@link BCcProtocolMassModificationCreationCommand}
 * </p>
 * <p>
 * Description: BC cProtocol Mass Modification Creation Command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 12.06.2024 12:37
 */
public class BCcProtocolMassModificationCreationCommand extends BCcWorkflowStepCommand<BCiProtocolMassModificationCreationDataOTO, BCiCommonTransactionalProtocolMassOperationCommandResult> {

	@Override
	public BCiCommonTransactionalProtocolMassOperationCommandResult execute(BCiProtocolMassModificationCreationDataOTO aParam) {
		BCiProtocolMassOperationFacade protocolMassOperationFacade = BCsProtocolMassOperationWorkflowHelper.getProtocolMassOperationFacade();

		Assert.assertNotNull(aParam.getModificationType());

		BCcDataId protocolMassModificationId = protocolMassOperationFacade.createProtocolMassModification(
				aParam.getModificationType().getModificationType(),
				aParam.getProtocolBaseConditionId());

		return new BCcCommonTransactionalProtocolMassOperationCommandResult(
				protocolMassModificationId,
				null);
	}
}
