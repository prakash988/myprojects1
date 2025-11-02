package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.workflow;

import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolMassOperationFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCarModelBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCcProtocolMassModificationCarModelBrowseViewCommand}
 * </p>
 * <p>
 * Description: BCc Protocol Mass Modification Car Model Browse View Command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 13.06.2024 14:26
 */
public class BCcProtocolMassModificationCarModelBrowseViewCommand extends
		BCcWorkflowStepCommand<BCiCommonTransactionalProtocolMassOperationCommandResult, BCiCommonTransactionalProtocolMassOperationCommandResult> {

	@Override
	public BCiCommonTransactionalProtocolMassOperationCommandResult execute(
			BCiCommonTransactionalProtocolMassOperationCommandResult aParam) {
		BCiProtocolMassOperationFacade facade = BCsProtocolMassOperationWorkflowHelper.getProtocolMassOperationFacade();

		BCiProtocolMassModificationCarModelBrowseViewOTO result = facade.getProtocolMassModificationCarModelBrowseView(
				aParam.getProtocolMassOperationId(),
				aParam.getTransactionId(),
				BCsFilterUtils.createFilter());

		return new BCcCommonTransactionalProtocolMassOperationCommandResult(
				aParam.getProtocolMassOperationId(),
				aParam.getTransactionId());
	}
}
