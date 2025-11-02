package com.bcpraha.prj.psafs.bl.facade.protocol.request.workflow;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCiProtocolRequestCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolRequestFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelDetailOTO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelDetailGettingCommand}
 * </p>
 * <p>
 * Description: protocol request car model detail getting command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 1/4/2021 7:14 AM
 */
public class BCcProtocolRequestCarModelDetailGettingCommand
		extends BCcWorkflowStepCommand<BCiProtocolRequestCarModelItemOTO, BCiProtocolRequestCarModelDetailOTO> {

	/**
	 * Constructs {@link BCcProtocolRequestCarModelDetailGettingCommand}
	 */
	public BCcProtocolRequestCarModelDetailGettingCommand() {
		super();
	}

	@Override
	public BCiProtocolRequestCarModelDetailOTO execute(BCiProtocolRequestCarModelItemOTO aProtocolRequestCarModelItemOTO) {

		BCiProtocolRequestFacade protocolRequestFacade = BCsProtocolRequestWorkflowHelper.getProtocolRequestFacade();
		BCcDataId protocolRequestCarModelId = aProtocolRequestCarModelItemOTO.getProtocolRequestCarModelId();

		BCiProtocolRequestCarModelDetailOTO protocolRequestCarModelDetailOTO = protocolRequestFacade.getProtocolRequestCarModelDetail(
				protocolRequestCarModelId,
				null);

		return protocolRequestCarModelDetailOTO;
	}
}
