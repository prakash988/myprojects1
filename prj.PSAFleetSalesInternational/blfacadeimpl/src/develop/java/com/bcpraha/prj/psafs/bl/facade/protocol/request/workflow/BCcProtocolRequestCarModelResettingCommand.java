package com.bcpraha.prj.psafs.bl.facade.protocol.request.workflow;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCiProtocolRequestCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolRequestFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelModificationResultOTO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelResettingCommand}
 * </p>
 * <p>
 * Description: protocol request car model resetting command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 12/8/2020 5:14 PM
 */
public class BCcProtocolRequestCarModelResettingCommand extends BCcWorkflowStepCommand<BCiProtocolRequestCarModelItemOTO, BCcDataId> {

	/**
	 * Constructs {@link BCcProtocolRequestCarModelResettingCommand}
	 */
	public BCcProtocolRequestCarModelResettingCommand() {
		super();
	}

	@Override
	public BCcDataId execute(BCiProtocolRequestCarModelItemOTO aProtocolRequestCarModelItemOTO) {

		BCiProtocolRequestFacade protocolRequestFacade = BCsProtocolRequestWorkflowHelper.getProtocolRequestFacade();

		BCcDataId protocolRequestCarModelId = aProtocolRequestCarModelItemOTO.getProtocolRequestCarModelId();

		BCiProtocolRequestCarModelDetailOTO protocolRequestCarModelDetailOTO = protocolRequestFacade.getProtocolRequestCarModelDetail(
				protocolRequestCarModelId,
				null);

		BCiProtocolRequestCarModelModificationResultOTO resetResult = protocolRequestFacade.resetProtocolRequestCarModel(
				protocolRequestCarModelId,
				protocolRequestCarModelDetailOTO.getChangeTimestamp());

		return resetResult.getValidSinceData().getProtocolRequestId();
	}
}
