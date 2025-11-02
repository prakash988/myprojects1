package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.extsys;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiExternalBankActionTestParameter}
 * </p>
 * <p>
 * Description: External bank action test parameter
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
public interface BCiExternalBankActionTestParameter {

	/**
	 * @return promote action id
	 */
	BCcDataId getPromoteActionId();

	/**
	 * @return expected external bank action count
	 */
	Integer getExpectedExternalBankActionCount();

	/**
	 * @return expected external bank actions exceptions
	 */
	BCiExternalBankActionExpectedExceptions getExpectedExceptions();
}
