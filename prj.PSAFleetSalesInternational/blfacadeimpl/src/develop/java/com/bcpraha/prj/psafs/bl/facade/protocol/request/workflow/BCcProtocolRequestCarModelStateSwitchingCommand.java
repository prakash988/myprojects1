package com.bcpraha.prj.psafs.bl.facade.protocol.request.workflow;

import org.testng.Assert;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestCarModelState;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCiProtocolRequestCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolRequestFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelStateSwitchingResultOTO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelStateSwitchingCommand}
 * </p>
 * <p>
 * Description: Protocol request car model state switching command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.12.2022 16:26
 */
public abstract class BCcProtocolRequestCarModelStateSwitchingCommand
		extends BCcWorkflowStepCommand<BCiProtocolRequestCarModelItemOTO, BCiProtocolRequestCarModelItemOTO> {

	/**
	 * Constructs {@link BCcProtocolRequestCarModelDetailGettingCommand}
	 */
	public BCcProtocolRequestCarModelStateSwitchingCommand() {
		super();
	}

	@Override
	public BCiProtocolRequestCarModelItemOTO execute(BCiProtocolRequestCarModelItemOTO aProtocolRequestCarModelItemOTO) {

		BCiProtocolRequestFacade protocolRequestFacade = BCsProtocolRequestWorkflowHelper.getProtocolRequestFacade();
		BCcDataId protocolRequestCarModelId = aProtocolRequestCarModelItemOTO.getProtocolRequestCarModelId();

		BCiProtocolRequestCarModelStateSwitchingResultOTO protocolRequestCarModelStateSwitchingResultOTO = protocolRequestFacade.switchProtocolRequestCarModelState(
				protocolRequestCarModelId,
				aProtocolRequestCarModelItemOTO.getChangeTimestamp());

		Assert.assertTrue(protocolRequestCarModelStateSwitchingResultOTO.isSuccess());
		Assert.assertNotNull(protocolRequestCarModelStateSwitchingResultOTO.getModificationResult());

		BCiProtocolRequestCarModelItemOTO currentProtocolRequestCarModelItemOTO = protocolRequestCarModelStateSwitchingResultOTO.getModificationResult().getCurrentProtocolRequestCarModelItem();

		Assert.assertEquals(currentProtocolRequestCarModelItemOTO.getState(), getExpectedState());

		return currentProtocolRequestCarModelItemOTO;
	}

	/**
	 * @return the expected state
	 */
	public abstract BCnProtocolRequestCarModelState getExpectedState();

}
