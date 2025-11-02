package com.bcpraha.prj.sdsc.bl.facade.community.activity;

/**
 * <p>
 * Title: {@link BCiActivityExpectedExceptions}
 * </p>
 * <p>
 * Description: Activity expected  exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 7. 12. 2016 8:52:13
 */
public interface BCiActivityExpectedExceptions {

	/**
	 * @return expected exception for activity list view
	 */
	Class<?> getExpectedActivityListViewException();

}
