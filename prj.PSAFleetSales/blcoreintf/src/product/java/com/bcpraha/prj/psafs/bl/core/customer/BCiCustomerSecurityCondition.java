package com.bcpraha.prj.psafs.bl.core.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.common.BCiCommonSecurityCondition;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerDealerCondition;

/**
 * <p>Title: {@link BCiCustomerSecurityCondition}</p>
 * <p>Description: Customer security condition</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @date 21. 11. 2013 10:41:13
 * @version $Rev$
 *
 */
public interface BCiCustomerSecurityCondition extends BCiCommonSecurityCondition {

	/**
	 * @return array of dealers that the user can see; <code>null</code> stands for all dealers  
	 */
	BCcDataId[] getDealerIds();
	
	/**
	 * @return the filter for the "dealer broker" flag
	 */
	Boolean getIsDealerBroker();
	
	/**
	 * @return array of customers that are hidden for the user; <code>null</code> stands for no limitation  
	 */
	BCcDataId[] getExcludedCustomerIds();
	
	/**
	 * @return array of special conditions for the particular dealers  
	 */
	BCiCustomerDealerCondition[] getCustomerDealerConditions();
	
}
