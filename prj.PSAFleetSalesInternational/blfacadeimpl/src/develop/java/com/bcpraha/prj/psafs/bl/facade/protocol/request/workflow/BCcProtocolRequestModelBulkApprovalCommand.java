package com.bcpraha.prj.psafs.bl.facade.protocol.request.workflow;

import org.testng.Assert;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolRequestFacade;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestModelBulkApprovalCommand}
 * </p>
 * <p>
 * Description: Protocol request model bulk approval command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.12.2022 16:21
 */
public class BCcProtocolRequestModelBulkApprovalCommand extends BCcWorkflowStepCommand<BCcDataId, BCcDataId> {

	@Override
	public BCcDataId execute(BCcDataId aProtocolRequestId) {

		BCiProtocolRequestFacade protocolRequestFacade = BCsProtocolRequestWorkflowHelper.getProtocolRequestFacade();

		BCiModificationResultOTO modificationResultOTO = protocolRequestFacade.bulkApproveProtocolRequestCarModel(aProtocolRequestId);
		Assert.assertTrue(modificationResultOTO.isSuccess());

		return aProtocolRequestId;
	}

}
