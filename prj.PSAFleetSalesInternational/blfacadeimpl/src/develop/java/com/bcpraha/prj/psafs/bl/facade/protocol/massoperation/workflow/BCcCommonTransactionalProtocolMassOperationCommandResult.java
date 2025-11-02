package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.workflow;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcCommonTransactionalProtocolMassOperationCommandResult}
 * </p>
 * <p>
 * Description: BCc Common Transactional Protocol Mass Operation Command Result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 13.06.2024 13:52
 */
public class BCcCommonTransactionalProtocolMassOperationCommandResult implements BCiCommonTransactionalProtocolMassOperationCommandResult{

	private final BCcDataId protocolMassOperationId;
	private final BCcDataId transactionId;

	/**
	 *
	 * @param aProtocolMassOperationId ..
	 * @param aTransactionId ..
	 */
	public BCcCommonTransactionalProtocolMassOperationCommandResult(BCcDataId aProtocolMassOperationId, BCcDataId aTransactionId) {
		protocolMassOperationId = aProtocolMassOperationId;
		transactionId = aTransactionId;
	}

	@Override
	public BCcDataId getProtocolMassOperationId() {
		return protocolMassOperationId;
	}

	@Override
	public BCcDataId getTransactionId() {
		return transactionId;
	}
}
