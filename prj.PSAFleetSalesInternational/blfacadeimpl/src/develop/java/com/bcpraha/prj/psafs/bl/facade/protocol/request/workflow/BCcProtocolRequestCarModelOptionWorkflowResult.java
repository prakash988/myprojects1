package com.bcpraha.prj.psafs.bl.facade.protocol.request.workflow;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelOptionWorkflowResult}
 * </p>
 * <p>
 * Description: protocol request car model option workflow result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10.05.2022 10:55
 */
public class BCcProtocolRequestCarModelOptionWorkflowResult implements BCiProtocolRequestCarModelOptionWorkflowResult {

	private final BCcDataId protocolRequestId;
	private final BCcDataId protocolRequestCarModelId;
	private final BCcDataId carModelOptionId;
	private final BCcDataId transactionId;
	private final Long changeTimestamp;
	private final Long protocolRequestCarModelChangeTimestamp;

	/**
	 * @param aProtocolRequestId identifier of the protocol request
	 * @param aProtocolRequestCarModelId identifier of the protocol request car model
	 * @param aCarModelOptionId identifier of the car model option
	 * @param aTransactionId identifier of the transaction
	 * @param aChangeTimestamp change time stamp
	 * @param aProtocolRequestCarModelChangeTimestamp protocol request car model change time stamp
	 */
	public BCcProtocolRequestCarModelOptionWorkflowResult(
			BCcDataId aProtocolRequestId,
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aCarModelOptionId,
			BCcDataId aTransactionId,
			Long aChangeTimestamp,
			Long aProtocolRequestCarModelChangeTimestamp) {
		protocolRequestId = aProtocolRequestId;
		protocolRequestCarModelId = aProtocolRequestCarModelId;
		carModelOptionId = aCarModelOptionId;
		transactionId = aTransactionId;
		changeTimestamp = aChangeTimestamp;
		protocolRequestCarModelChangeTimestamp = aProtocolRequestCarModelChangeTimestamp;
	}

	@Override
	public BCcDataId getProtocolRequestId() {
		return protocolRequestId;
	}

	@Override
	public BCcDataId getProtocolRequestCarModelId() {
		return protocolRequestCarModelId;
	}

	@Override
	public BCcDataId getCarModelOptionId() {
		return carModelOptionId;
	}

	@Override
	public BCcDataId getTransactionId() {
		return transactionId;
	}

	@Override
	public Long getChangeTimestamp() {
		return changeTimestamp;
	}

	@Override
	public Long getProtocolRequestCarModelChangeTimestamp() {
		return protocolRequestCarModelChangeTimestamp;
	}
}