package com.bcpraha.prj.psafs.bl.facade.protocol.request.workflow;

import java.util.List;

import org.testng.Assert;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCiProtocolRequestCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolRequestFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelBrowseViewOTO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelOptionRollbackCommand}
 * </p>
 * <p>
 * Description: protocol request car model option rollback command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10.05.2022 10:55
 */
public abstract class BCcProtocolRequestCarModelOptionRollbackCommand extends
		BCcWorkflowStepCommand<BCiProtocolRequestCarModelOptionWorkflowResult, BCiProtocolRequestCarModelItemOTO> {

	abstract Integer getExpectedProtocolRequestCarModelOptionCount();

	@Override
	public BCiProtocolRequestCarModelItemOTO execute(BCiProtocolRequestCarModelOptionWorkflowResult aProtocolRequestCarModelOptionWorkflowResult) {

		BCiProtocolRequestFacade protocolRequestFacade = BCsProtocolRequestWorkflowHelper.getProtocolRequestFacade();

		BCcDataId protocolRequestCarModelId = aProtocolRequestCarModelOptionWorkflowResult.getProtocolRequestCarModelId();
		BCcDataId transactionId = aProtocolRequestCarModelOptionWorkflowResult.getTransactionId();

		protocolRequestFacade.rollbackProtocolRequestCarModelOptionAssignmentTransaction(
				protocolRequestCarModelId,
				transactionId);

		BCiProtocolRequestCarModelBrowseViewOTO protocolRequestCarModelBrowseViewOTO = protocolRequestFacade.getProtocolRequestCarModelBrowseView(
				aProtocolRequestCarModelOptionWorkflowResult.getProtocolRequestId(),
				BCsFilterUtils.createFilter());

		List<BCiProtocolRequestCarModelItemOTO> protocolRequestCarModelList = protocolRequestCarModelBrowseViewOTO.getData();

		BCiProtocolRequestCarModelItemOTO protocolRequestCarModelItemOTO = protocolRequestCarModelList.stream()
				.filter(e -> BCsObjectUtils.objectsEqual(
						e.getProtocolRequestCarModelId(),
						aProtocolRequestCarModelOptionWorkflowResult.getProtocolRequestCarModelId()))
				.findFirst()
				.orElse(null);

		Assert.assertNotNull(protocolRequestCarModelItemOTO);

		Assert.assertEquals(
				protocolRequestCarModelItemOTO.getProtocolRequestCarModelOptionCount(),
				getExpectedProtocolRequestCarModelOptionCount());

		return protocolRequestCarModelItemOTO;
	}
}