package com.bcpraha.prj.psafs.bl.facade.car;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiCarExpectedExceptions}
 * </p>
 * <p>
 * Description: Car facade expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @date 3. 3. 2014 13:34:40
 * @version $Rev$
 *
 */
public interface BCiCarExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected view portlet exception
	 */
	Class<?> getExpectedViewPortletException();

	/**
	 * @return expected view portlet exception
	 */
	Class<?> getExpectedCarBonusApplicationReportGenerationException();
}
