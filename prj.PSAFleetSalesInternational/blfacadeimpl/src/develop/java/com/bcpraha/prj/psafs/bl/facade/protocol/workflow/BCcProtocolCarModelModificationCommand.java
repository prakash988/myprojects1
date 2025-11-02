package com.bcpraha.prj.psafs.bl.facade.protocol.workflow;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.to.protocol.discount.BCiProtocolCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolDiscountFacade;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelModificationResultOTO;

/**
 * <p>
 * Title: {@link BCcProtocolCarModelModificationCommand}
 * </p>
 * <p>
 * Description: Protocol car model modification workflow command implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/18/2020 3:48 PM
 */
public class BCcProtocolCarModelModificationCommand
		extends BCcWorkflowStepCommand<BCiProtocolCarModelModificationWorkflowResult, BCiProtocolCarModelModificationWorkflowResult> {

	/**
	 * Constructs {@link BCcProtocolCarModelModificationCommand}
	 */
	public BCcProtocolCarModelModificationCommand() {
	}

	@Override
	public BCiProtocolCarModelModificationWorkflowResult execute(BCiProtocolCarModelModificationWorkflowResult aProtocolCarModelModificationWorkflowResult) {

		BCiProtocolDiscountFacade protocolDiscountFacade = BCsProtocolWorkflowHelper.getProtocolDiscountFacade();

		BCcDataId transactionId = aProtocolCarModelModificationWorkflowResult.getTransactionId();
		BCiProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO = aProtocolCarModelModificationWorkflowResult.getProtocolCarModelModificationResultOTO();

		BCiProtocolCarModelItemOTO protocolCarModelItem = protocolCarModelModificationResultOTO.getCurrentProtocolCarModelItem();

		BCiCarModelDetailOTO carModelDetailOTO = protocolDiscountFacade.getCarModelDetail(
				protocolCarModelItem.getProtocolCarModelId(),
				transactionId);

		BCiCarModelITO carModelITO = BCsProtocolWorkflowHelper.createCarModelDetail(
				protocolCarModelItem.getProtocolId(),
				transactionId,
				BCsFacadeTestUtils.createExternalCarLineId(3L),
				"test car model name",
				"VP",
				carModelDetailOTO);

		BCigdDataFilterITO<?> emptyFilter = BCsFilterUtils.createFilter();

		BCiProtocolCarModelModificationResultOTO newProtocolCarModelModificationResultOTO = protocolDiscountFacade.modifyCarModel(
				protocolCarModelItem.getProtocolCarModelId(),
				transactionId,
				protocolCarModelItem.getCarCount().getChangeTimestamp(),
				carModelITO,
				carModelDetailOTO.getChangeTimestamp(),
				emptyFilter);

		return new BCcProtocolCarModelModificationWorkflowResult(newProtocolCarModelModificationResultOTO, transactionId);
	}

}
