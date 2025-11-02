package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.extsys;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiExternalActionTestParameter}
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
 * @date 6/19/2020 3:06 PM
 */
public interface BCiExternalActionTestParameter {

	/**
	 * @return promote action id
	 */
	BCcDataId getPromoteActionId();

	/**
	 * @return expected exceptions
	 */
	BCiExternalActionExpectedExceptions getExpectedExceptions();
}
