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
 * Title: {@link BCcProtocolRequestCarModelVersionRollbackCommand}
 * </p>
 * <p>
 * Description: protocol request car model version rollback command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 17.05.2022 11:11
 */
public abstract class BCcProtocolRequestCarModelVersionRollbackCommand extends
		BCcWorkflowStepCommand<BCiProtocolRequestCarModelVersionWorkflowResult, BCiProtocolRequestCarModelItemOTO> {

	abstract Integer getExpectedProtocolRequestCarModelVersionCount();

	@Override
	public BCiProtocolRequestCarModelItemOTO execute(BCiProtocolRequestCarModelVersionWorkflowResult aProtocolRequestCarModelVersionWorkflowResult) {

		BCiProtocolRequestFacade protocolRequestFacade = BCsProtocolRequestWorkflowHelper.getProtocolRequestFacade();

		BCcDataId protocolRequestCarModelId = aProtocolRequestCarModelVersionWorkflowResult.getProtocolRequestCarModelId();
		BCcDataId transactionId = aProtocolRequestCarModelVersionWorkflowResult.getTransactionId();

		protocolRequestFacade.rollbackProtocolRequestCarModelOptionAssignmentTransaction(
				protocolRequestCarModelId,
				transactionId);

		BCiProtocolRequestCarModelBrowseViewOTO protocolRequestCarModelBrowseViewOTO = protocolRequestFacade.getProtocolRequestCarModelBrowseView(
				aProtocolRequestCarModelVersionWorkflowResult.getProtocolRequestId(),
				BCsFilterUtils.createFilter());

		List<BCiProtocolRequestCarModelItemOTO> protocolRequestCarModelList = protocolRequestCarModelBrowseViewOTO.getData();

		BCiProtocolRequestCarModelItemOTO protocolRequestCarModelItemOTO = protocolRequestCarModelList.stream()
				.filter(e -> BCsObjectUtils.objectsEqual(
						e.getProtocolRequestCarModelId(),
						aProtocolRequestCarModelVersionWorkflowResult.getProtocolRequestCarModelId()))
				.findFirst()
				.orElse(null);

		Assert.assertNotNull(protocolRequestCarModelItemOTO);

		Assert.assertEquals(
				protocolRequestCarModelItemOTO.getProtocolRequestCarModelVersionCount(),
				getExpectedProtocolRequestCarModelVersionCount());

		return protocolRequestCarModelItemOTO;
	}
}
