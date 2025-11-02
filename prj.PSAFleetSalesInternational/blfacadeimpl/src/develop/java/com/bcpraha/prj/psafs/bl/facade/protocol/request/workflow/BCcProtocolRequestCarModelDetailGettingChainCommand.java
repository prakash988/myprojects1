package com.bcpraha.prj.psafs.bl.facade.protocol.request.workflow;

import org.testng.Assert;

import com.bcpraha.common.test.workflow.BCcWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolRequestFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelSystemInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestCarModelITO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelDetailGettingChainCommand}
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
public class BCcProtocolRequestCarModelDetailGettingChainCommand
		extends BCcWorkflowStepCommand<BCiProtocolRequestCarModelDetailOTO, BCiProtocolRequestCarModelDetailOTO> {

	/**
	 * Constructs {@link BCcProtocolRequestCarModelDetailGettingChainCommand}
	 */
	public BCcProtocolRequestCarModelDetailGettingChainCommand() {
		super();
	}

	/**
	 * Modify protocol request car model ito.
	 *
	 * @param aProtocolRequestCarModelDetailOTO the protocol request car model detail oto
	 * @param aProtocolRequestCarModelITO the protocol request car model ito
	 */
	public void modifyProtocolRequestCarModelITO(
			BCiProtocolRequestCarModelDetailOTO aProtocolRequestCarModelDetailOTO,
			BCigdProtocolRequestCarModelITO aProtocolRequestCarModelITO) {
	}

	/**
	 * Assert recalculated detail oto.
	 *
	 * @param aProtocolRequestCarModelDetailOTO the protocol request car model detail oto
	 */
	public void assertRecalculatedDetailOTO(BCiProtocolRequestCarModelDetailOTO aProtocolRequestCarModelDetailOTO) {
		Assert.assertNotNull(aProtocolRequestCarModelDetailOTO);
	}

	@Override
	public BCiProtocolRequestCarModelDetailOTO execute(BCiProtocolRequestCarModelDetailOTO aProtocolRequestCarModelDetailOTO) {

		BCiProtocolRequestFacade protocolRequestFacade = BCsProtocolRequestWorkflowHelper.getProtocolRequestFacade();

		BCiProtocolRequestCarModelSystemInfoOTO systemInfoOTO = aProtocolRequestCarModelDetailOTO.getSystemInfo();

		BCigdProtocolRequestCarModelITO protocolRequestCarModelITO = new BCcgdProtocolRequestCarModelITO();
		protocolRequestCarModelITO.setProtocolRequestCarModelId(aProtocolRequestCarModelDetailOTO.getProtocolRequestCarModelId());
		protocolRequestCarModelITO.setRequestedCarCount(aProtocolRequestCarModelDetailOTO.getRequestedCarCount());
		protocolRequestCarModelITO.setRequestedDiscount(aProtocolRequestCarModelDetailOTO.getRequestedDiscount());
		protocolRequestCarModelITO.setRequestedDiscountType(aProtocolRequestCarModelDetailOTO.getRequestedDiscountType());
		protocolRequestCarModelITO.setRequestedDealerRestMargin(aProtocolRequestCarModelDetailOTO.getRequestedDealerRestMargin());
		protocolRequestCarModelITO.setRequestedDealerRestMarginAmount(aProtocolRequestCarModelDetailOTO.getRequestedDealerRestMarginAmount());
		protocolRequestCarModelITO.setComment(aProtocolRequestCarModelDetailOTO.getComment());
		protocolRequestCarModelITO.setValidSince(aProtocolRequestCarModelDetailOTO.getValidSince());
		protocolRequestCarModelITO.setValidSinceManual(aProtocolRequestCarModelDetailOTO.isValidSinceManual());
		protocolRequestCarModelITO.setValidUntil(aProtocolRequestCarModelDetailOTO.getValidUntil());
		protocolRequestCarModelITO.setConflictSolutionType(systemInfoOTO != null ? systemInfoOTO.getConflictSolutionType() : null);
		protocolRequestCarModelITO.setState(aProtocolRequestCarModelDetailOTO.getState());
		protocolRequestCarModelITO.setChangeTimestamp(aProtocolRequestCarModelDetailOTO.getChangeTimestamp());

		modifyProtocolRequestCarModelITO(aProtocolRequestCarModelDetailOTO, protocolRequestCarModelITO);

		BCiProtocolRequestCarModelDetailOTO updatedProtocolRequestCarModelDetailOTO = protocolRequestFacade.getProtocolRequestCarModelDetail(
				aProtocolRequestCarModelDetailOTO.getProtocolRequestCarModelId(),
				protocolRequestCarModelITO);

		assertRecalculatedDetailOTO(updatedProtocolRequestCarModelDetailOTO);

		return updatedProtocolRequestCarModelDetailOTO;
	}
}
