package com.bcpraha.prj.psafs.bl.facade.protocol.workflow;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelModificationResultOTO;

/**
 * <p>
 * Title: {@link BCcProtocolCarModelModificationWorkflowResult}
 * </p>
 * <p>
 * Description: protocol car model modification workflow result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/18/2020 4:03 PM
 */
public class BCcProtocolCarModelModificationWorkflowResult implements BCiProtocolCarModelModificationWorkflowResult {

	private final BCiProtocolCarModelModificationResultOTO protocolCarModelModificationResultOTO;
	private final BCcDataId transactionId;

	/**
	 * @param aProtocolCarModelModificationResultOTO ..
	 * @param aTransactionId ..
	 */
	public BCcProtocolCarModelModificationWorkflowResult(
			BCiProtocolCarModelModificationResultOTO aProtocolCarModelModificationResultOTO,
			BCcDataId aTransactionId) {
		protocolCarModelModificationResultOTO = aProtocolCarModelModificationResultOTO;
		transactionId = aTransactionId;
	}

	@Override
	public BCiProtocolCarModelModificationResultOTO getProtocolCarModelModificationResultOTO() {
		return protocolCarModelModificationResultOTO;
	}

	@Override
	public BCcDataId getTransactionId() {
		return transactionId;
	}
}
