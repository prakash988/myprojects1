package com.bcpraha.prj.psafs.bl.facade.protocol.workflow;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolDiscountFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelModificationResultOTO;

/**
 * <p>
 * Title: {@link BCcProtocolCarModelCreationCommand}
 * </p>
 * <p>
 * Description: Protocol car model creation workflow command implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/18/2020 3:37 PM
 */
public class BCcProtocolCarModelCreationCommand
		extends BCcWorkflowStepCommand<BCiProtocolCreationResultOTO, BCiProtocolCarModelModificationWorkflowResult> {

	/**
	 * Constructs {@link BCcProtocolCarModelCreationCommand}
	 */
	public BCcProtocolCarModelCreationCommand() {
		super();
	}

	@Override
	public BCiProtocolCarModelModificationWorkflowResult execute(BCiProtocolCreationResultOTO aProtocolCreationResultOTO) {

		BCiProtocolDiscountFacade protocolDiscountFacade = BCsProtocolWorkflowHelper.getProtocolDiscountFacade();

		BCcDataId protocolId = aProtocolCreationResultOTO.getProtocolId();
		BCcDataId transactionId = aProtocolCreationResultOTO.getTransactionId();

		BCiCarModelDetailOTO carModelDetailForNewOTO = protocolDiscountFacade.getCarModelDetailForNew(protocolId, transactionId);

		BCiCarModelITO carModelDetailITO = BCsProtocolWorkflowHelper.createCarModelDetail(
				protocolId,
				transactionId,
				BCsFacadeTestUtils.createExternalCarLineId(2L),
				"test car model name",
				"VP",
				carModelDetailForNewOTO);

		BCiProtocolCarModelModificationResultOTO carModel = protocolDiscountFacade.createCarModel(protocolId, transactionId, carModelDetailITO);

		return new BCcProtocolCarModelModificationWorkflowResult(carModel, transactionId);
	}
}
