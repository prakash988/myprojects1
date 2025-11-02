package com.bcpraha.prj.psafs.bl.facade.protocol.request.workflow;

import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.common.to.protocol.request.BCiProtocolRequestCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolRequestFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelSystemInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestCarModelITO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelDataModificationCommand}
 * </p>
 * <p>
 * Description: protocol request car model data modification command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 1/4/2021 7:47 AM
 */
public abstract class BCcProtocolRequestCarModelDataModificationCommand extends
		BCcWorkflowStepCommand<BCiProtocolRequestCarModelDetailOTO, BCiProtocolRequestCarModelItemOTO> {

	/**
	 * Constructs {@link BCcProtocolRequestCarModelDataModificationCommand}
	 */
	public BCcProtocolRequestCarModelDataModificationCommand() {
		super();
	}

	abstract void modify(BCigdProtocolRequestCarModelITO aProtocolRequestCarModelITO);

	@Override
	public BCiProtocolRequestCarModelItemOTO execute(BCiProtocolRequestCarModelDetailOTO aProtocolRequestCarModelDetailOTO) {

		BCiProtocolRequestFacade protocolRequestFacade = BCsProtocolRequestWorkflowHelper.getProtocolRequestFacade();
		BCiProtocolRequestCarModelSystemInfoOTO systemInfoOTO = aProtocolRequestCarModelDetailOTO.getSystemInfo();

		BCigdProtocolRequestCarModelITO protocolRequestCarModelITO = new BCcgdProtocolRequestCarModelITO();
		protocolRequestCarModelITO.setProtocolRequestCarModelId(aProtocolRequestCarModelDetailOTO.getProtocolRequestCarModelId());
		protocolRequestCarModelITO.setRequestedCarCount(aProtocolRequestCarModelDetailOTO.getRequestedCarCount());
		protocolRequestCarModelITO.setRequestedDiscount(aProtocolRequestCarModelDetailOTO.getRequestedDiscount());
		protocolRequestCarModelITO.setRequestedDealerRestMargin(aProtocolRequestCarModelDetailOTO.getRequestedDealerRestMargin());
		protocolRequestCarModelITO.setRequestedDiscountType(aProtocolRequestCarModelDetailOTO.getRequestedDiscountType());
		protocolRequestCarModelITO.setRequestedDealerRestMarginAmount(aProtocolRequestCarModelDetailOTO.getRequestedDealerRestMarginAmount());
		protocolRequestCarModelITO.setComment(aProtocolRequestCarModelDetailOTO.getComment());
		protocolRequestCarModelITO.setValidSince(aProtocolRequestCarModelDetailOTO.getValidSince());
		protocolRequestCarModelITO.setValidSinceManual(aProtocolRequestCarModelDetailOTO.isValidSinceManual());
		protocolRequestCarModelITO.setValidUntil(aProtocolRequestCarModelDetailOTO.getValidUntil());
		protocolRequestCarModelITO.setConflictSolutionType(systemInfoOTO != null ? systemInfoOTO.getConflictSolutionType() : null);
		protocolRequestCarModelITO.setState(aProtocolRequestCarModelDetailOTO.getState());
		protocolRequestCarModelITO.setChangeTimestamp(aProtocolRequestCarModelDetailOTO.getChangeTimestamp());

		modify(protocolRequestCarModelITO);

		BCiProtocolRequestCarModelModificationResultOTO protocolRequestCarModelModificationResultOTO = protocolRequestFacade.modifyProtocolRequestCarModelData(
				protocolRequestCarModelITO);

		return protocolRequestCarModelModificationResultOTO.getCurrentProtocolRequestCarModelItem();
	}
}
