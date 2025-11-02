package com.bcpraha.prj.psafs.bl.facade.admin;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiAdminUserExpectedExceptions}
 * </p>
 * <p>
 * Description: Admin user expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date May 20, 2014 6:13:51 PM
 * @version $Rev$
 */
public interface BCiAdminUserExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected admin user merge exception class
	 */
	Class<?> getExpectedAdminUserMergeExceptionClass();

	/**
	 * @return expected admin user report generation exception class
	 */
	Class<?> getExpectedAdminUserReportGenerationExceptionClass();
}
