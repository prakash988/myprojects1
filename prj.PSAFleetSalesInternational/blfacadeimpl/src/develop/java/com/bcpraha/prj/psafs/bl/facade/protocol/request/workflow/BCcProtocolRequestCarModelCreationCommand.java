package com.bcpraha.prj.psafs.bl.facade.protocol.request.workflow;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCiProtocolRequestCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolRequestFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelModificationResultOTO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelCreationCommand}
 * </p>
 * <p>
 * Description: Protocol request car model creation workflow command implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 12/1/2020 5:13 PM
 */
public class BCcProtocolRequestCarModelCreationCommand
		extends BCcWorkflowStepCommand<BCcDataId, BCiProtocolRequestCarModelItemOTO> {

	/**
	 * Constructs {@link BCcProtocolRequestCarModelCreationCommand}
	 */
	public BCcProtocolRequestCarModelCreationCommand() {
		super();
	}

	@Override
	public BCiProtocolRequestCarModelItemOTO execute(BCcDataId aProtocolRequestId) {

		BCiProtocolRequestFacade protocolRequestFacade = BCsProtocolRequestWorkflowHelper.getProtocolRequestFacade();

		BCiCarModelDetailOTO carModelDetailForNewOTO = protocolRequestFacade.getCarModelDetailForNew(aProtocolRequestId);

		BCiCarModelITO carModelITO = BCsProtocolRequestWorkflowHelper.createCarModelITO(
				carModelDetailForNewOTO,
				BCsFacadeTestUtils.createExternalCarLineId(3L),
				"test car model name",
				"VP");

		BCiProtocolRequestCarModelModificationResultOTO carModel = protocolRequestFacade.createCarModel(aProtocolRequestId, carModelITO);
		BCiProtocolRequestCarModelItemOTO carModelItemOTO = carModel.getCurrentProtocolRequestCarModelItem();

		return carModelItemOTO;
	}
}
