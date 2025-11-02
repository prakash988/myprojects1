package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.extsys;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcExternalActionTestParameter}
 * </p>
 * <p>
 * Description: external action test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 6/19/2020 3:15 PM
 */
public class BCcExternalActionTestParameter implements BCiExternalActionTestParameter {

	private final BCcDataId promoteActionId;
	private final BCiExternalActionExpectedExceptions expectedExceptions;

	/**
	 * @param aPromoteActionId promote action id
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcExternalActionTestParameter(
			BCcDataId aPromoteActionId,
			BCiExternalActionExpectedExceptions aExpectedExceptions) {
		promoteActionId = aPromoteActionId;
		expectedExceptions = aExpectedExceptions;
	}

	/**
	 * @return the promoteActionId
	 */
	@Override
	public BCcDataId getPromoteActionId() {
		return promoteActionId;
	}

	@Override
	public BCiExternalActionExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
