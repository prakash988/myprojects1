package com.bcpraha.prj.psafs.bl.common.customer;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>Title: {@link BCiCustomerDealerCondition}</p>
 * <p>Description: The definition of customer conditions but only for particular dealers</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @date 16. 4. 2014 18:29:39
 * @version $Rev$
 *
 */
public interface BCiCustomerDealerCondition {

	/**
	 * @return array of dealers  
	 */
	BCcDataId[] getDealerIds();	

	/**
	 * @return array of customer types  
	 */
	BCnCustomerType[] getCustomerTypes();
	
}
