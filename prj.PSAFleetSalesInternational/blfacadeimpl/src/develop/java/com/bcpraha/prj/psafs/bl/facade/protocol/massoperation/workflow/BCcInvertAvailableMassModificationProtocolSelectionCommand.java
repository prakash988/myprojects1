package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.workflow;

import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolMassOperationFacade;

/**
 * <p>
 * Title: {@link BCcInvertAvailableMassModificationProtocolSelectionCommand}
 * </p>
 * <p>
 * Description: Invert Available Mass Modification Protocol Selection Command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 24.06.2024 16:05
 */
public class BCcInvertAvailableMassModificationProtocolSelectionCommand extends
		BCcWorkflowStepCommand<BCiCommonTransactionalProtocolMassOperationCommandResult, BCiCommonTransactionalProtocolMassOperationCommandResult> {

	@Override
	public BCiCommonTransactionalProtocolMassOperationCommandResult execute(
			BCiCommonTransactionalProtocolMassOperationCommandResult aParam) {

		BCiProtocolMassOperationFacade facade = BCsProtocolMassOperationWorkflowHelper.getProtocolMassOperationFacade();
		facade.getInvertAvailableProtocolMassModificationProtocolSelectionAsyncProcess(aParam.getProtocolMassOperationId(),
				aParam.getTransactionId(),
				BCsFilterUtils.createFilter());

		return aParam;
	}
}
