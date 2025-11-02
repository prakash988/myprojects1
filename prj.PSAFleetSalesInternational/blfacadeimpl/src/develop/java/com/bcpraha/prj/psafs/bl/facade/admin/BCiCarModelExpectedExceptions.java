package com.bcpraha.prj.psafs.bl.facade.admin;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiCarModelExpectedExceptions}
 * </p>
 * <p>
 * Description: Car model expected exception
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.08.2018 15:10
 */
public interface BCiCarModelExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected report generation exception
	 */
	Class<?> getExpectedAffectedCarModelVersionCodesReportGenerationException();

}
