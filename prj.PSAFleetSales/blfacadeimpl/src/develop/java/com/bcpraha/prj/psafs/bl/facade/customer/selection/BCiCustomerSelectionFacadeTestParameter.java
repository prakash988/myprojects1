package com.bcpraha.prj.psafs.bl.facade.customer.selection;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiCustomerSelectionFacadeTestParameter}
 * </p>
 * <p>
 * Description: Customer selection facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 15.8.2014 13:12:50
 * @version $Rev$
 */
public interface BCiCustomerSelectionFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return customer selection test parameter
	 */
	BCiCustomerSelectionTestParameter getCustomerSelectionTestParameter();
	
	/**
	 * @return customer selection member test parameter
	 */
	BCiCustomerSelectionMemberTestParameter getCustomerSelectionMemberTestParameter();
	
}
