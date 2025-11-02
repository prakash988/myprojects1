package com.bcpraha.prj.psafs.bl.facade.protocol.request.workflow;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelVersionWorkflowResult}
 * </p>
 * <p>
 * Description: protocol request car model version workflow result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10.05.2022 10:58
 */
public class BCcProtocolRequestCarModelVersionWorkflowResult implements BCiProtocolRequestCarModelVersionWorkflowResult {

	private final BCcDataId protocolRequestId;
	private final BCcDataId protocolRequestCarModelId;
	private final BCcDataId carModelVersionId;
	private final BCcDataId transactionId;
	private final Long changeTimestamp;
	private final Long protocolRequestCarModelChangeTimestamp;

	/**
	 * @param aProtocolRequestId identifier of the protocol request
	 * @param aProtocolRequestCarModelId identifier of the protocol request car model
	 * @param aCarModelVersionId identifier of the car model version
	 * @param aTransactionId identifier of the transaction
	 * @param aChangeTimestamp change time stamp
	 * @param aProtocolRequestCarModelChangeTimestamp protocol request car model change time stamp
	 */
	public BCcProtocolRequestCarModelVersionWorkflowResult(
			BCcDataId aProtocolRequestId,
			BCcDataId aProtocolRequestCarModelId,
			BCcDataId aCarModelVersionId,
			BCcDataId aTransactionId,
			Long aChangeTimestamp,
			Long aProtocolRequestCarModelChangeTimestamp) {
		protocolRequestId = aProtocolRequestId;
		protocolRequestCarModelId = aProtocolRequestCarModelId;
		carModelVersionId = aCarModelVersionId;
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
	public BCcDataId getCarModelVersionId() {
		return carModelVersionId;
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