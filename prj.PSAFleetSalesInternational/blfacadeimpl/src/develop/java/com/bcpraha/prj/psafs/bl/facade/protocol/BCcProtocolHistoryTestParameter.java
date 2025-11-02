package com.bcpraha.prj.psafs.bl.facade.protocol;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;

/**
 * <p>
 * Title: {@link BCcProtocolHistoryTestParameter}
 * </p>
 * <p>
 * Description: protocol history test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 5/18/2021 11:44 AM
 */
public class BCcProtocolHistoryTestParameter implements BCiProtocolHistoryTestParameter {

	private final BCcDataId protocolId;
	private final BCcFilterBinaryCondition<?> protocolHistoryFilterCondition;
	private final Integer expectedProtocolHistoryCount;
	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * @param aProtocolId protocol id
	 * @param aProtocolHistoryFilterCondition protocol history filter condition
	 * @param aExpectedProtocolHistoryCount expected protocol history count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcProtocolHistoryTestParameter(
			BCcDataId aProtocolId,
			BCcFilterBinaryCondition<?> aProtocolHistoryFilterCondition,
			Integer aExpectedProtocolHistoryCount,
			BCiExpectedExceptions aExpectedExceptions) {
		protocolId = aProtocolId;
		protocolHistoryFilterCondition = aProtocolHistoryFilterCondition;
		expectedProtocolHistoryCount = aExpectedProtocolHistoryCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getProtocolId() {
		return protocolId;
	}

	@Override
	public BCiAbstractFilterNode getProtocolHistoryFilterCondition() {
		return protocolHistoryFilterCondition;
	}

	@Override
	public Integer getExpectedProtocolHistoryCount() {
		return expectedProtocolHistoryCount;
	}

	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
