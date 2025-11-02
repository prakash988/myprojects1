package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.workflow;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolMassOperationFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiAvailableProtocolMassModificationProtocolBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCcAvailableProtocolMassModificationProtocolBrowseViewCommand}
 * </p>
 * <p>
 * Description: BCc Available Protocol Mass Modification Protocol Browse View Command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 13.06.2024 12:02
 */
public class BCcAvailableProtocolMassModificationProtocolBrowseViewCommand extends
		BCcWorkflowStepCommand<BCiCommonTransactionalProtocolMassOperationCommandResult, BCiCommonTransactionalProtocolMassOperationCommandResult> {

	private final BCcDataId protocolMassOperationId;

	/**
	 * Constructs {@link BCcAvailableProtocolMassModificationProtocolBrowseViewCommand}
	 * @param aProtocolMassOperationId ...-
	 */
	public BCcAvailableProtocolMassModificationProtocolBrowseViewCommand(BCcDataId aProtocolMassOperationId) {
		protocolMassOperationId = aProtocolMassOperationId;
	}

	@Override
	public BCiCommonTransactionalProtocolMassOperationCommandResult execute(BCiCommonTransactionalProtocolMassOperationCommandResult aParam) {

		BCiProtocolMassOperationFacade protocolMassOperationFacade = BCsProtocolMassOperationWorkflowHelper.getProtocolMassOperationFacade();

		BCcDataId protocolMassModificationId = protocolMassOperationId == null ? aParam.getProtocolMassOperationId() : protocolMassOperationId;

		BCiAvailableProtocolMassModificationProtocolBrowseViewOTO browseViewResult = protocolMassOperationFacade.getAvailableProtocolMassModificationProtocolBrowseView(
				protocolMassModificationId,
				null,
				BCsFilterUtils.createFilter());

		return new BCcCommonTransactionalProtocolMassOperationCommandResult(
				protocolMassModificationId,
				browseViewResult.getTransactionId());
	}
}
