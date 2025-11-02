package com.bcpraha.prj.psafs.bl.facade.protocol.request.workflow;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolRequestFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestDataOTO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestValidSinceModificationCommand}
 * </p>
 * <p>
 * Description: protocol request state modification command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 1/4/2021 7:50 AM
 */
public abstract class BCcProtocolRequestValidSinceModificationCommand extends BCcWorkflowStepCommand<BCcDataId, BCcDataId> {

	/**
	 * Constructs {@link BCcProtocolRequestValidSinceModificationCommand}
	 */
	public BCcProtocolRequestValidSinceModificationCommand() {
		super();
	}

	abstract Date getValidSince();

	@Override
	public BCcDataId execute(BCcDataId aProtocolRequestId) {

		BCiProtocolRequestFacade protocolRequestFacade = BCsProtocolRequestWorkflowHelper.getProtocolRequestFacade();

		BCiProtocolRequestDataOTO protocolRequestDataOTO = protocolRequestFacade.getProtocolRequestData(aProtocolRequestId);
		Long changeTimestamp = protocolRequestDataOTO.getChangeTimestamp();

		protocolRequestFacade.modifyProtocolRequestValidSince(aProtocolRequestId, null, getValidSince(), changeTimestamp, true);

		return aProtocolRequestId;
	}
}
