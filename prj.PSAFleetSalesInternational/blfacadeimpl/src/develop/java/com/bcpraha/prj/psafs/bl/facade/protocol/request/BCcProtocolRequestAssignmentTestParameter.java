package com.bcpraha.prj.psafs.bl.facade.protocol.request;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcProtocolRequestAssignmentTestParameter}
 * </p>
 * <p>
 * Description: Protocol request assignment test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.01.2021 12:58
 */
public class BCcProtocolRequestAssignmentTestParameter implements BCiProtocolRequestAssignmentTestParameter {

	private final BCcDataId protocolRequestId;
	private final BCcDataId protocolTypeId;
	private final List<BCcDataId> promoCodeIdList;
	private final boolean modificationSuccessExpected;
	private final BCiProtocolRequestAssignmentExpectedExceptions expectedExceptions;

	/**
	 * @param aProtocolRequestId protocol request id
	 * @param aProtocolTypeId protocol type id
	 * @param aPromoCodeIdList protocol promo code id list
	 * @param aModificationSuccessExpected the modification success flag
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcProtocolRequestAssignmentTestParameter(
			BCcDataId aProtocolRequestId,
			BCcDataId aProtocolTypeId,
			List<BCcDataId> aPromoCodeIdList,
			boolean aModificationSuccessExpected,
			BCiProtocolRequestAssignmentExpectedExceptions aExpectedExceptions) {
		protocolRequestId = aProtocolRequestId;
		protocolTypeId = aProtocolTypeId;
		promoCodeIdList = aPromoCodeIdList;
		modificationSuccessExpected = aModificationSuccessExpected;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getProtocolRequestId() {
		return protocolRequestId;
	}

	@Override
	public BCcDataId getProtocolTypeId() {
		return protocolTypeId;
	}

	@Override
	public List<BCcDataId> getPromoCodeIdList() {
		return promoCodeIdList;
	}

	@Override
	public boolean isModificationSuccessExpected() {
		return modificationSuccessExpected;
	}

	@Override
	public BCiProtocolRequestAssignmentExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

}
