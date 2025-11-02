package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.extsys;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcExternalIncentiveActionTestParameter}
 * </p>
 * <p>
 * Description: External incentive action test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio kriz
 * @date 4/9/2020 10:37 AM
 */
public class BCcExternalIncentiveActionTestParameter implements BCiExternalIncentiveActionTestParameter {

	private final BCcDataId promoteActionId;
	private final Integer externalIncentiveActionCount;
	private final BCiExternalIncentiveActionExpectedExceptions externalIncentiveActionExpectedExceptions;

	/**
	 * Constructs {@link BCcExternalIncentiveActionTestParameter}
	 *
	 * @param aPromoteActionId the promote action identifier
	 * @param aExternalIncentiveActionCount incentive action count
	 * @param aExternalIncentiveActionExpectedExceptions expected exceptions
	 */
	public BCcExternalIncentiveActionTestParameter(
			BCcDataId aPromoteActionId,
			Integer aExternalIncentiveActionCount,
			BCiExternalIncentiveActionExpectedExceptions aExternalIncentiveActionExpectedExceptions) {
		promoteActionId = aPromoteActionId;
		externalIncentiveActionCount = aExternalIncentiveActionCount;
		externalIncentiveActionExpectedExceptions = aExternalIncentiveActionExpectedExceptions;
	}

	@Override
	public BCcDataId getPromoteActionId() {
		return promoteActionId;
	}

	@Override
	public Integer getExpectedExternalIncentiveActionCount() {
		return externalIncentiveActionCount;
	}

	@Override
	public BCiExternalIncentiveActionExpectedExceptions getExpectedExceptions() {
		return externalIncentiveActionExpectedExceptions;
	}
}
