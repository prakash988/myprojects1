package com.bcpraha.prj.psafs.bl.facade.protocol.request.workflow;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCiProtocolRequestCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolRequestFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestDetailOTO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestDetailGettingCommand}
 * </p>
 * <p>
 * Description: Protocol request detail getting command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.01.2021 12:31
 */
public class BCcProtocolRequestDetailGettingCommand extends BCcWorkflowStepCommand<Object, BCcDataId> {

	@Override
	public BCcDataId execute(Object aParam) {

		BCcDataId protocolRequestId;
		if (aParam instanceof BCiProtocolRequestCarModelItemOTO) {
			protocolRequestId = ((BCiProtocolRequestCarModelItemOTO) aParam).getProtocolRequestId();
		}
		else if (aParam instanceof BCcDataId) {
			protocolRequestId = ((BCcDataId) aParam);
		}
		else {
			throw new IllegalArgumentException("Invalid param type");
		}

		BCiProtocolRequestFacade protocolRequestFacade = BCsProtocolRequestWorkflowHelper.getProtocolRequestFacade();
		protocolRequestFacade.initializeProtocolRequest(protocolRequestId);
		BCiProtocolRequestDetailOTO protocolRequestDetailOTO = protocolRequestFacade.getProtocolRequestDetail(protocolRequestId);
		return protocolRequestDetailOTO.getProtocolRequestId();
	}
}
