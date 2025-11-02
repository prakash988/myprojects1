package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.workflow;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolMassOperationFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCreationDataOTO;

/**
 * <p>
 * Title: {@link BCcProtocolMassModificationGetCreationDataCommand}
 * </p>
 * <p>
 * Description: BCcProtocolMassModificationGetCreationDataCommand
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 12.06.2024 12:24
 */
public class BCcProtocolMassModificationGetCreationDataCommand
		extends BCcWorkflowStepCommand<BCiCommonTransactionalProtocolMassOperationCommandResult, BCiProtocolMassModificationCreationDataOTO> {

	private final BCcDataId baseConditionId;

	/**
	 * Constructs {@link BCcProtocolMassModificationGetCreationDataCommand}
	 * @param aBaseConditionId ...
	 */
	public BCcProtocolMassModificationGetCreationDataCommand(BCcDataId aBaseConditionId) {
		baseConditionId = aBaseConditionId;
	}

	@Override
	public BCiProtocolMassModificationCreationDataOTO execute(BCiCommonTransactionalProtocolMassOperationCommandResult aParam) {

		BCiProtocolMassOperationFacade facade = BCsProtocolMassOperationWorkflowHelper.getProtocolMassOperationFacade();

		BCiProtocolMassModificationCreationDataOTO result = facade.getProtocolMassModificationCreationData(baseConditionId);

		return result;
	}
}
