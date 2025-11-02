package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.workflow;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolMassOperationFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolModificationDescriptorBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCcProtocolModificationDescriptorBrowseViewCommand}
 * </p>
 * <p>
 * Description: BCcProtocolModificationDescriptorBrowseViewCommand
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 19.06.2024 12:10
 */
public class BCcProtocolModificationDescriptorBrowseViewCommand extends
		BCcWorkflowStepCommand<BCiCommonTransactionalProtocolMassOperationCommandResult, BCiCommonTransactionalProtocolMassOperationCommandResult> {

	private final BCcDataId protocolMassOperationId;

	/**
	 * Constructs {@link BCcProtocolModificationDescriptorBrowseViewCommand}
	 *
	 * @param aNewProtocolMassOperationId ...
	 */
	public BCcProtocolModificationDescriptorBrowseViewCommand(BCcDataId aNewProtocolMassOperationId) {
		protocolMassOperationId = aNewProtocolMassOperationId;
	}

	@Override
	public BCiCommonTransactionalProtocolMassOperationCommandResult execute(BCiCommonTransactionalProtocolMassOperationCommandResult aParam) {
		BCiProtocolMassOperationFacade facade = BCsProtocolMassOperationWorkflowHelper.getProtocolMassOperationFacade();

		BCcDataId protocolMassOperationIdToUse = BCsCommonUtils.coalesce(protocolMassOperationId, aParam.getProtocolMassOperationId());

		BCiProtocolModificationDescriptorBrowseViewOTO browseViewOTO = facade.getProtocolModificationDescriptorBrowseView(
				protocolMassOperationIdToUse,
				aParam.getTransactionId(),
				BCsFilterUtils.createFilter());

		return new BCcCommonTransactionalProtocolMassOperationCommandResult(
				protocolMassOperationIdToUse,
				aParam.getTransactionId());
	}
}
