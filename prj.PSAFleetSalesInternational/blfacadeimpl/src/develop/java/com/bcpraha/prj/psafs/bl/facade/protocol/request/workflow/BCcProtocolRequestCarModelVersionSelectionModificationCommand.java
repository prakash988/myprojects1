package com.bcpraha.prj.psafs.bl.facade.protocol.request.workflow;

import org.testng.Assert;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelVersionAssignmentModificationResultOTO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelVersionSelectionModificationCommand}
 * </p>
 * <p>
 * Description: protocol request car model version selection modification command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10.05.2022 10:58
 */
public abstract class BCcProtocolRequestCarModelVersionSelectionModificationCommand extends
		BCcWorkflowStepCommand<BCiProtocolRequestCarModelVersionWorkflowResult, BCiProtocolRequestCarModelVersionWorkflowResult> {

	abstract boolean isSelected();

	@Override
	public BCiProtocolRequestCarModelVersionWorkflowResult execute(BCiProtocolRequestCarModelVersionWorkflowResult aProtocolRequestCarModelVersionWorkflowResult) {

		BCcDataId protocolRequestCarModelId = aProtocolRequestCarModelVersionWorkflowResult.getProtocolRequestCarModelId();
		BCcDataId carModelVersionId = aProtocolRequestCarModelVersionWorkflowResult.getCarModelVersionId();
		BCcDataId transactionId = aProtocolRequestCarModelVersionWorkflowResult.getTransactionId();
		Long changeTimestamp = aProtocolRequestCarModelVersionWorkflowResult.getChangeTimestamp();

		BCiCarModelVersionAssignmentModificationResultOTO carModelVersionAssignmentModificationResultOTO =
				BCsProtocolRequestWorkflowHelper.getProtocolRequestFacade().modifyProtocolRequestCarModelVersionSelection(
						protocolRequestCarModelId,
						carModelVersionId,
						transactionId,
						isSelected(),
						changeTimestamp);

		Assert.assertNotNull(carModelVersionAssignmentModificationResultOTO);

		BCcProtocolRequestCarModelVersionWorkflowResult protocolRequestCarModelVersionWorkflowResult = new BCcProtocolRequestCarModelVersionWorkflowResult(
				aProtocolRequestCarModelVersionWorkflowResult.getProtocolRequestId(),
				protocolRequestCarModelId,
				carModelVersionId,
				transactionId,
				carModelVersionAssignmentModificationResultOTO.getCurrentCarModelVersionAssignmentItem().getChangeTimestamp(),
				aProtocolRequestCarModelVersionWorkflowResult.getProtocolRequestCarModelChangeTimestamp());
		return protocolRequestCarModelVersionWorkflowResult;
	}
}