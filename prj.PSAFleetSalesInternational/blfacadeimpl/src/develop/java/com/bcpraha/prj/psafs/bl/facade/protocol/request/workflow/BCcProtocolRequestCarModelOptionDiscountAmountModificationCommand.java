package com.bcpraha.prj.psafs.bl.facade.protocol.request.workflow;

import java.math.BigDecimal;

import org.testng.Assert;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.carmodel.BCiCarModelOptionAssignmentModificationResultOTO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelOptionDiscountAmountModificationCommand}
 * </p>
 * <p>
 * Description: protocol request car model option discount amount modification command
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
public abstract class BCcProtocolRequestCarModelOptionDiscountAmountModificationCommand extends
		BCcWorkflowStepCommand<BCiProtocolRequestCarModelOptionWorkflowResult, BCiProtocolRequestCarModelOptionWorkflowResult> {

	abstract BigDecimal getDiscountAmount();

	@Override
	public BCiProtocolRequestCarModelOptionWorkflowResult execute(BCiProtocolRequestCarModelOptionWorkflowResult aProtocolRequestCarModelOptionWorkflowResult) {

		BCcDataId protocolRequestCarModelId = aProtocolRequestCarModelOptionWorkflowResult.getProtocolRequestCarModelId();
		BCcDataId carModelOptionId = aProtocolRequestCarModelOptionWorkflowResult.getCarModelOptionId();
		BCcDataId transactionId = aProtocolRequestCarModelOptionWorkflowResult.getTransactionId();
		Long changeTimestamp = aProtocolRequestCarModelOptionWorkflowResult.getChangeTimestamp();

		BCiCarModelOptionAssignmentModificationResultOTO carModelOptionAssignmentModificationResultOTO =
				BCsProtocolRequestWorkflowHelper.getProtocolRequestFacade().modifyProtocolRequestCarModelOptionDiscountAmount(
						protocolRequestCarModelId,
						carModelOptionId,
						transactionId,
						getDiscountAmount(),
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