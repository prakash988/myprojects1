package com.bcpraha.prj.psafs.bl.facade.news;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiNewsExpectedExceptions}
 * </p>
 * <p>
 * Description: News expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 30. 11. 2015 22:19:10
 * @version $Rev$
 */
public interface BCiNewsExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected news overview exception
	 */
	Class<?> getExpectedNewsOverviewViewException();
}
