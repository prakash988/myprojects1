package com.bcpraha.prj.psafs.bl.facade.protocol.request.workflow;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiProtocolRequestCarModelVersionWorkflowResult}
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
 * @date 10.05.2022 10:59
 */
public interface BCiProtocolRequestCarModelVersionWorkflowResult {

	/**
	 * @return the identifier of the protocol request
	 */
	BCcDataId getProtocolRequestId();

	/**
	 * @return the identifier of the protocol request car model
	 */
	BCcDataId getProtocolRequestCarModelId();

	/**
	 * @return the identifier of the car model version
	 */
	BCcDataId getCarModelVersionId();

	/**
	 * @return the identifier of the transaction
	 */
	BCcDataId getTransactionId();

	/**
	 * @return change time stamp
	 */
	Long getChangeTimestamp();

	/**
	 * @return protocol request car model change time stamp
	 */
	Long getProtocolRequestCarModelChangeTimestamp();
}
