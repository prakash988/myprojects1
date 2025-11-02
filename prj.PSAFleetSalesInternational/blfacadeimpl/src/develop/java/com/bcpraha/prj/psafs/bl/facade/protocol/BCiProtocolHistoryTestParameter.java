package com.bcpraha.prj.psafs.bl.facade.protocol;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiProtocolHistoryTestParameter}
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
 * @date 5/18/2021 11:38 AM
 */
public interface BCiProtocolHistoryTestParameter extends BCiExpectedExceptionsProvider<BCiExpectedExceptions> {

	/**
	 * @return protocol id
	 */
	BCcDataId getProtocolId();

	/**
	 * Gets the protocol history filtering condition
	 *
	 * @return the protocol history filtering condition
	 */
	BCiAbstractFilterNode getProtocolHistoryFilterCondition();

	/**
	 * Gets expected number of found protocol histories
	 *
	 * @return expected number of found protocol histories
	 */
	Integer getExpectedProtocolHistoryCount();
}
