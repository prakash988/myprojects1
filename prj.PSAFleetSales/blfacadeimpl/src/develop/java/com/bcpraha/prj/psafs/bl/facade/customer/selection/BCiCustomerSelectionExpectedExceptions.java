package com.bcpraha.prj.psafs.bl.facade.customer.selection;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>Title: {@link BCiCustomerSelectionExpectedExceptions}</p>
 * <p>Description: The customer selection expected exceptions</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @date 26. 8. 2014 22:23:39
 * @version $Rev$
 *
 */
public interface BCiCustomerSelectionExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected exception for modification of customer interests
	 */
	Class<?> getExpectedCustomerInterestsModificationException();
	
}
