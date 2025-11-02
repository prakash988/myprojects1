package com.bcpraha.prj.psafs.bl.facade.protocol.request.workflow;

import org.testng.Assert;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentModificationResultOTO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelOptionSelectionModificationCommand}
 * </p>
 * <p>
 * Description: protocol request car model option discount selection modification command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.10.2022 10:53
 */
public abstract class BCcProtocolRequestCarModelOptionSelectionModificationCommand extends
		BCcWorkflowStepCommand<BCiProtocolRequestCarModelOptionWorkflowResult, BCiProtocolRequestCarModelOptionWorkflowResult> {

	abstract boolean getIsSelected();

	@Override
	public BCiProtocolRequestCarModelOptionWorkflowResult execute(BCiProtocolRequestCarModelOptionWorkflowResult aProtocolRequestCarModelOptionWorkflowResult) {

		BCcDataId protocolRequestCarModelId = aProtocolRequestCarModelOptionWorkflowResult.getProtocolRequestCarModelId();
		BCcDataId carModelOptionId = aProtocolRequestCarModelOptionWorkflowResult.getCarModelOptionId();
		BCcDataId transactionId = aProtocolRequestCarModelOptionWorkflowResult.getTransactionId();
		Long changeTimestamp = aProtocolRequestCarModelOptionWorkflowResult.getChangeTimestamp();

		BCiCarModelOptionAssignmentModificationResultOTO carModelOptionAssignmentModificationResultOTO =
				BCsProtocolRequestWorkflowHelper.getProtocolRequestFacade().modifyProtocolRequestCarModelOptionSelection(
						protocolRequestCarModelId,
						carModelOptionId,
						transactionId,
						getIsSelected(),
						changeTimestamp);

		Assert.assertNotNull(carModelOptionAssignmentModificationResultOTO);

		BCcProtocolRequestCarModelOptionWorkflowResult protocolRequestCarModelOptionWorkflowResult = new BCcProtocolRequestCarModelOptionWorkflowResult(
				aProtocolRequestCarModelOptionWorkflowResult.getProtocolRequestId(),
				protocolRequestCarModelId,
				carModelOptionId,
				transactionId,
				carModelOptionAssignmentModificationResultOTO.getCurrentCarModelOptionAssignmentItem().getChangeTimestamp(),
				aProtocolRequestCarModelOptionWorkflowResult.getProtocolRequestCarModelChangeTimestamp());
		return protocolRequestCarModelOptionWorkflowResult;
	}
}