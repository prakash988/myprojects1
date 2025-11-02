package com.bcpraha.prj.psafs.bl.facade.protocol.workflow;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.common.to.protocol.discount.BCiProtocolCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolDiscountFacade;

/**
 * <p>
 * Title: {@link BCcProtocolCarModelTransactionCommitCommand}
 * </p>
 * <p>
 * Description: Protocol car model transaction commit workflow command implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/18/2020 5:30 PM
 */
public class BCcProtocolCarModelTransactionCommitCommand extends
		BCcWorkflowStepCommand<BCiProtocolCarModelModificationWorkflowResult, BCcDataId> {

	/**
	 * Constructs {@link BCcProtocolCarModelModificationCommand}
	 */
	public BCcProtocolCarModelTransactionCommitCommand() {
	}

	@Override
	public BCcDataId execute(BCiProtocolCarModelModificationWorkflowResult aProtocolCarModelModificationWorkflowResult) {

		BCiProtocolDiscountFacade protocolDiscountFacade = BCsProtocolWorkflowHelper.getProtocolDiscountFacade();

		BCcDataId transactionId = aProtocolCarModelModificationWorkflowResult.getTransactionId();
		BCiProtocolCarModelItemOTO currentProtocolCarModelItemOTO = aProtocolCarModelModificationWorkflowResult.getProtocolCarModelModificationResultOTO().getCurrentProtocolCarModelItem();

		BCcDataId protocolId = currentProtocolCarModelItemOTO.getProtocolId();

		protocolDiscountFacade.commitProtocolCarModelTransaction(protocolId, transactionId);

		return protocolId;
	}
}
