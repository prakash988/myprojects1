package com.bcpraha.prj.psafs.bl.facade.protocol.request.workflow;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolRequestFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestDataOTO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestStateModificationCommand}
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
public abstract class BCcProtocolRequestStateModificationCommand extends BCcWorkflowStepCommand<BCcDataId, Void> {

	/**
	 * Constructs {@link BCcProtocolRequestStateModificationCommand}
	 */
	public BCcProtocolRequestStateModificationCommand() {
		super();
	}

	abstract BCnProtocolRequestState getState();

	abstract BCcDataId getResponsibleUserId();

	/**
	 * @return responsible user group
	 */
	public BCnProtocolRequestResponsibleUserGroup getRequestResponsibleUserGroup() {
		return BCnProtocolRequestResponsibleUserGroup.OWNER;
	}

	String getComment() {
		return null;
	}

	@Override
	public Void execute(BCcDataId aProtocolRequestId) {

		BCiProtocolRequestFacade protocolRequestFacade = BCsProtocolRequestWorkflowHelper.getProtocolRequestFacade();

		BCiProtocolRequestDataOTO protocolRequestDataOTO = protocolRequestFacade.getProtocolRequestData(aProtocolRequestId);
		Long changeTimestamp = protocolRequestDataOTO.getChangeTimestamp();

		protocolRequestFacade.modifyProtocolRequestState(
				aProtocolRequestId,
				getState(),
				getRequestResponsibleUserGroup(),
				getComment(),
				null,
				changeTimestamp,
				null);

		return null;
	}
}
