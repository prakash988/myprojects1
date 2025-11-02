package com.bcpraha.prj.psafs.bl.facade.protocol.request.workflow;

import org.testng.Assert;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolRequestFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestViewDescriptorOTO;

/**
 * <p>
 * Title: {@link BCcProtocolCancellationRequestCreationCommand}
 * </p>
 * <p>
 * Description: Protocol cancellation request creation workflow command implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 12/1/2020 4:31 PM
 */
public abstract class BCcProtocolCancellationRequestCreationCommand extends BCcWorkflowStepCommand<BCcDataId, BCcDataId> {

	/**
	 * Constructs {@link BCcProtocolCancellationRequestCreationCommand}
	 */
	public BCcProtocolCancellationRequestCreationCommand() {
	}

	/**
	 * @return protocol id
	 */
	abstract BCcDataId getProtocolId();

	@Override
	public BCcDataId execute(BCcDataId aProtocolId) {

		BCiProtocolRequestFacade protocolRequestFacade = BCsProtocolRequestWorkflowHelper.getProtocolRequestFacade();

		BCcDataId protocolId = getProtocolId();
		if (protocolId == null) {
			protocolId = aProtocolId;
		}

		BCiProtocolRequestCreationResultOTO protocolRequestCreationResultOTO = protocolRequestFacade.createProtocolCancellationRequest(
				protocolId);
		BCiProtocolRequestViewDescriptorOTO protocolRequestViewDescriptorOTO = protocolRequestCreationResultOTO.getProtocolRequestViewDescriptor();

		Assert.assertNotNull(protocolRequestViewDescriptorOTO);

		return protocolRequestViewDescriptorOTO.getProtocolRequestId();
	}
}
