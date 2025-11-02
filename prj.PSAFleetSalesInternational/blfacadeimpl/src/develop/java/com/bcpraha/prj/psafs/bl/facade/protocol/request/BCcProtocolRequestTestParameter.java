package com.bcpraha.prj.psafs.bl.facade.protocol.request;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;

/**
 * <p>
 * Title: {@link BCcProtocolRequestTestParameter}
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
 * @date 11/20/2020 10:11 AM
 */
public class BCcProtocolRequestTestParameter implements BCiProtocolRequestTestParameter {

	private final BCcDataId customerId;
	private final BCcDataId protocolId;
	private final BCcDataId protocolRequestId;
	private final BCcDataId userId;
	private final BCnProtocolRequestState protocolRequestState;
	private final BCcFilterBinaryCondition<?> protocolRequestFilterCondition;
	private final Integer expectedProtocolRequestCount;
	private final BCiProtocolRequestExpectedExceptions expectedExceptions;

	/**
	 * @param aCustomerId customer id
	 * @param aProtocolId protocol id
	 * @param aProtocolRequestId protocol request id
	 * @param aUserId user id
	 * @param aProtocolRequestState protocol request state
	 * @param aProtocolRequestFilterCondition protocol request filter condition
	 * @param aExpectedProtocolRequestCount expected protocol request count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcProtocolRequestTestParameter(
			BCcDataId aCustomerId,
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			BCcDataId aUserId,
			BCnProtocolRequestState aProtocolRequestState,
			BCcFilterBinaryCondition<?> aProtocolRequestFilterCondition,
			Integer aExpectedProtocolRequestCount,
			BCiProtocolRequestExpectedExceptions aExpectedExceptions) {
		customerId = aCustomerId;
		protocolId = aProtocolId;
		protocolRequestId = aProtocolRequestId;
		userId = aUserId;
		protocolRequestState = aProtocolRequestState;
		protocolRequestFilterCondition = aProtocolRequestFilterCondition;
		expectedProtocolRequestCount = aExpectedProtocolRequestCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCiProtocolRequestExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

	@Override
	public BCcDataId getCustomerId() {
		return customerId;
	}

	@Override
	public BCcDataId getProtocolId() {
		return protocolId;
	}

	@Override
	public BCcDataId getProtocolRequestId() {
		return protocolRequestId;
	}

	@Override
	public BCcDataId getUserId() {
		return userId;
	}

	@Override
	public BCnProtocolRequestState getProtocolRequestState() {
		return protocolRequestState;
	}

	@Override
	public BCcFilterBinaryCondition<?> getProtocolRequestFilterCondition() {
		return protocolRequestFilterCondition;
	}

	@Override
	public Integer getExpectedProtocolRequestCount() {
		return expectedProtocolRequestCount;
	}
}
