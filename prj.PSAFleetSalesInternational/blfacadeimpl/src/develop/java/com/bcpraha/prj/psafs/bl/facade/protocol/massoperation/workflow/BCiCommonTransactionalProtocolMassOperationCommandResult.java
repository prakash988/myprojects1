package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.workflow;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiCommonTransactionalProtocolMassOperationCommandResult}
 * </p>
 * <p>
 * Description: BCiCommonTransactionalProtocolMassOperationCommandResult
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 13.06.2024 13:47
 */
public interface BCiCommonTransactionalProtocolMassOperationCommandResult {

	/**
	 * @return protocol mass operation id
	 */
	BCcDataId getProtocolMassOperationId();

	/**
	 * @return transaction id
	 */
	BCcDataId getTransactionId();

}
