package com.bcpraha.prj.psafs.bl.facade.protocol.request.workflow;

import org.testng.Assert;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCiProtocolRequestCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolRequestFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelVersionAssignmentCommitResultOTO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelVersionCommitCommand}
 * </p>
 * <p>
 * Description: protocol request car model version commit command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10.05.2022 10:57
 */
public abstract class BCcProtocolRequestCarModelVersionCommitCommand extends
		BCcWorkflowStepCommand<BCiProtocolRequestCarModelVersionWorkflowResult, BCiProtocolRequestCarModelItemOTO> {

	abstract Integer getExpectedProtocolRequestCarModelVersionCount();

	@Override
	public BCiProtocolRequestCarModelItemOTO execute(BCiProtocolRequestCarModelVersionWorkflowResult aProtocolRequestCarModelVersionWorkflowResult) {

		BCiProtocolRequestFacade protocolRequestFacade = BCsProtocolRequestWorkflowHelper.getProtocolRequestFacade();

		BCcDataId protocolRequestCarModelId = aProtocolRequestCarModelVersionWorkflowResult.getProtocolRequestCarModelId();
		BCcDataId transactionId = aProtocolRequestCarModelVersionWorkflowResult.getTransactionId();
		Long protocolRequestCarModelChangeTimestamp = aProtocolRequestCarModelVersionWorkflowResult.getProtocolRequestCarModelChangeTimestamp();

		BCiProtocolRequestCarModelVersionAssignmentCommitResultOTO protocolRequestCarModelVersionAssignmentCommitResultOTO = protocolRequestFacade.commitProtocolRequestCarModelVersionAssignmentTransaction(
				protocolRequestCarModelId,
				transactionId,
				protocolRequestCarModelChangeTimestamp,
				false);

		BCiProtocolRequestCarModelModificationResultOTO modificationResult = protocolRequestCarModelVersionAssignmentCommitResultOTO.getModificationResult();

		BCiProtocolRequestCarModelItemOTO protocolRequestCarModelItemOTO = modificationResult.getCurrentProtocolRequestCarModelItem();
		Assert.assertNotNull(protocolRequestCarModelItemOTO);
		Assert.assertEquals(
				protocolRequestCarModelItemOTO.getProtocolRequestCarModelVersionCount(),
				getExpectedProtocolRequestCarModelVersionCount());

		return protocolRequestCarModelItemOTO;
	}
}