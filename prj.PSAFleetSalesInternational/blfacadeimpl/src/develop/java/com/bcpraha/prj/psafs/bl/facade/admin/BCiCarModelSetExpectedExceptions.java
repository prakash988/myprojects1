package com.bcpraha.prj.psafs.bl.facade.admin;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiCarModelSetExpectedExceptions}
 * </p>
 * <p>
 * Description: Car model set expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.06.2018 16:14
 */
public interface BCiCarModelSetExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected exception for view detail for new
	 */
	Class<?> getExpectedViewDetailForNewException();

	/**
	 * @return expected generation exception
	 */
	Class<?> getExpectedCarModelSetConditionTemplateGenerationException();

	/**
	 * @return expected car model set publishing exception
	 */
	Class<?> getExpectedCarModelSetPublishingException();
}
