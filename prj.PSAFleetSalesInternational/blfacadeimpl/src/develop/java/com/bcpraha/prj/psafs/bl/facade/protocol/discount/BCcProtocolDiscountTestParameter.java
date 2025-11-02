package com.bcpraha.prj.psafs.bl.facade.protocol.discount;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcProtocolDiscountTestParameter}
 * </p>
 * <p>
 * Description: protocol discount test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/19/2020 3:14 AM
 */
public class BCcProtocolDiscountTestParameter implements BCiProtocolDiscountTestParameter {

	private final BCcDataId protocolId;

	private final BCiProtocolDiscountExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcProtocolDiscountTestParameter}
	 *
	 * @param aProtocolId the protocol identifier
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcProtocolDiscountTestParameter(
			BCcDataId aProtocolId,
			BCiProtocolDiscountExpectedExceptions aExpectedExceptions) {
		protocolId = aProtocolId;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCiProtocolDiscountExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

	@Override
	public BCcDataId getProtocolId() {
		return protocolId;
	}
}
