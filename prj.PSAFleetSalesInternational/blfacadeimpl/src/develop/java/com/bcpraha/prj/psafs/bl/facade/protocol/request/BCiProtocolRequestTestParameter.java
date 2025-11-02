package com.bcpraha.prj.psafs.bl.facade.protocol.request;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;

/**
 * <p>
 * Title: {@link BCiProtocolRequestTestParameter}
 * </p>
 * <p>
 * Description: protocol request test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/20/2020 10:05 AM
 */
public interface BCiProtocolRequestTestParameter extends BCiExpectedExceptionsProvider<BCiProtocolRequestExpectedExceptions> {

	/**
	 * @return the customer identifier
	 */
	BCcDataId getCustomerId();

	/**
	 * @return the protocol identifier
	 */
	BCcDataId getProtocolId();

	/**
	 * @return the protocol request identifier
	 */
	BCcDataId getProtocolRequestId();

	/**
	 * @return the user identifier
	 */
	BCcDataId getUserId();

	/**
	 * @return protocol request state
	 */
	BCnProtocolRequestState getProtocolRequestState();

	/**
	 * Gets the protocol request filtering condition
	 *
	 * @return the protocol request filtering condition
	 */
	BCcFilterBinaryCondition<?> getProtocolRequestFilterCondition();

	/**
	 * Gets expected number of found protocol requests
	 *
	 * @return expected number of found protocol requests
	 */
	Integer getExpectedProtocolRequestCount();
}
