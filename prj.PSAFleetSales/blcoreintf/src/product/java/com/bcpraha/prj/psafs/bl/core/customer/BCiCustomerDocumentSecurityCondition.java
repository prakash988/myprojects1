package com.bcpraha.prj.psafs.bl.core.customer;

import com.bcpraha.prj.psafs.bl.core.common.BCiCommonSecurityCondition;

/**
 * <p>Title: {@link BCiCustomerDocumentSecurityCondition}</p>
 * <p>Description: Customer document security condition</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @date 30. 5. 2014 10:41:13
 * @version $Rev$
 *
 */
public interface BCiCustomerDocumentSecurityCondition extends BCiCommonSecurityCondition {

	/**
	 * @return the internal document filter flag  
	 */
	Boolean getIsInternal();
	
}
