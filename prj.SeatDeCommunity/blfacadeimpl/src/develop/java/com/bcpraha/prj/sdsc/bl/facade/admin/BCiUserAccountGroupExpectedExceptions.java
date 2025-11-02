package com.bcpraha.prj.sdsc.bl.facade.admin;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiUserAccountGroupExpectedExceptions}
 * </p>
 * <p>
 * Description: user account group expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 12/4/2019 6:01 PM
 */

public interface BCiUserAccountGroupExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected exception for user account group creation available salesman list
	 */
	Class<?> getExpectedUserAccountGroupCreationAvailableSalesmanListException();

}
