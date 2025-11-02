package com.bcpraha.prj.sdsc.bl.facade.admin;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;

/**
 * <p>
 * Title: {@link BCiUserAccountGroupTestParameter}
 * </p>
 * <p>
 * Description: user account group test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 12/4/2019 6:18 PM
 */
public interface BCiUserAccountGroupTestParameter extends BCiExpectedExceptionsProvider<BCiUserAccountGroupExpectedExceptions> {

	/**
	 * @return user account group id
	 */
	BCcDataId getUserAccountGroupId();

	/**
	 * @return master user id
	 */
	BCcDataId getMasterUserId();

	/**
	 * @return slave user id
	 */
	BCcDataId getSlaveUserId();

	/**
	 * @return expected user account group count
	 */
	Integer getExpectedUserAccountGroupCount();

}
