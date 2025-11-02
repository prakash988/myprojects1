package com.bcpraha.prj.psafs.bl.facade.contact;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiContactExpectedExceptions}
 * </p>
 * <p>
 * Description: Contact expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @date 28. 11. 2013 15:32:52
 * @version $Rev$
 *
 */
public interface BCiContactExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected contact other mandant linking exception
	 */
	Class<?> getExpectedContactOtherMandantLinkingException();

	/**
	 * @return expected view portlet exception
	 */
	Class<?> getExpectedViewPortletException();

	/**
	 * @return expected report generation exception
	 */
	Class<?> getExpectedReportGenerationException();
	
	/**
	 * @return expected KAm report generation exception
	 */
	Class<?> getExpectedKamReportGenerationException();
}
