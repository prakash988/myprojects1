package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.extsys;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiExternalIncentiveActionTestParameter}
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
 * @date 4/9/2020 10:33 AM
 */
public interface BCiExternalIncentiveActionTestParameter {

	/**
	 * @return promote action id
	 */
	BCcDataId getPromoteActionId();

	/**
	 * @return expected incentive action count
	 */
	Integer getExpectedExternalIncentiveActionCount();

	/**
	 * @return expected external
	 * 		incentive action exceptions
	 */
	BCiExternalIncentiveActionExpectedExceptions getExpectedExceptions();

}
