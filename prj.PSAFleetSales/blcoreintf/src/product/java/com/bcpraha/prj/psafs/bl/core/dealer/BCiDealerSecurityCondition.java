package com.bcpraha.prj.psafs.bl.core.dealer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.common.BCiCommonSecurityCondition;

/**
 * <p>Title: {@link BCiDealerSecurityCondition}</p>
 * <p>Description: Dealer security condition</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @date 21. 11. 2013 10:41:13
 * @version $Rev$
 *
 */
public interface BCiDealerSecurityCondition extends BCiCommonSecurityCondition {

	/**
	 * @return array of dealers that the user can see; <code>null</code> stands for all dealers  
	 */
	BCcDataId[] getDealerIds();
	
	/**
	 * @return the filter for the "dealer broker" flag
	 */
	Boolean getIsDealerBroker();
	
}
