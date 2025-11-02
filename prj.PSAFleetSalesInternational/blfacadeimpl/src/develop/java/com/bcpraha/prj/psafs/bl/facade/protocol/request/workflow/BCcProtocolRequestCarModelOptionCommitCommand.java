package com.bcpraha.prj.psafs.bl.facade.protocol.request.workflow;

import org.testng.Assert;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCiProtocolRequestCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolRequestFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelModificationResultOTO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelOptionCommitCommand}
 * </p>
 * <p>
 * Description: protocol request car model option commit command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10.05.2022 10:53
 */
public abstract class BCcProtocolRequestCarModelOptionCommitCommand extends
		BCcWorkflowStepCommand<BCiProtocolRequestCarModelOptionWorkflowResult, BCiProtocolRequestCarModelItemOTO> {

	abstract Integer getExpectedProtocolRequestCarModelOptionCount();

	@Override
	public BCiProtocolRequestCarModelItemOTO execute(BCiProtocolRequestCarModelOptionWorkflowResult aProtocolRequestCarModelOptionWorkflowResult) {

		BCiProtocolRequestFacade protocolRequestFacade = BCsProtocolRequestWorkflowHelper.getProtocolRequestFacade();

		BCcDataId protocolRequestCarModelId = aProtocolRequestCarModelOptionWorkflowResult.getProtocolRequestCarModelId();
		BCcDataId transactionId = aProtocolRequestCarModelOptionWorkflowResult.getTransactionId();
		Long protocolRequestCarModelChangeTimestamp = aProtocolRequestCarModelOptionWorkflowResult.getProtocolRequestCarModelChangeTimestamp();

		BCiProtocolRequestCarModelModificationResultOTO protocolRequestCarModelModificationResultOTO = protocolRequestFacade.commitProtocolRequestCarModelOptionAssignmentTransaction(
				protocolRequestCarModelId,
				transactionId,
				protocolRequestCarModelChangeTimestamp);

		BCiProtocolRequestCarModelItemOTO protocolRequestCarModelItemOTO = protocolRequestCarModelModificationResultOTO.getCurrentProtocolRequestCarModelItem();

		Assert.assertNotNull(protocolRequestCarModelItemOTO);
		Assert.assertEquals(
				protocolRequestCarModelItemOTO.getProtocolRequestCarModelOptionCount(),
				getExpectedProtocolRequestCarModelOptionCount());

		return protocolRequestCarModelItemOTO;
	}
}