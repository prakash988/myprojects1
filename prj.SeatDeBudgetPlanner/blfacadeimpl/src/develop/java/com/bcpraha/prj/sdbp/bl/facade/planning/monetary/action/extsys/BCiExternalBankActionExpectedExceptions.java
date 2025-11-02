package com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.extsys;

/**
 * <p>
 * Title: {@link BCiExternalBankActionExpectedExceptions}
 * </p>
 * <p>
 * Description: External bank action expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio kriz
 * @date 4/9/2020 2:47 PM
 */
public interface BCiExternalBankActionExpectedExceptions {

	/**
	 * @return expected external bank action browse view exception
	 */
	Class<?> getExpectedExternalBankActionBrowseViewException();

	/**
	 * @return expected bank action browse export exception
	 */
	Class<?> getExpectedExternalBankActionBrowseExportException();

}
