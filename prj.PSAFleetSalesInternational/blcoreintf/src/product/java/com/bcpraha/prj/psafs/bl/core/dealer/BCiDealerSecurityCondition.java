package com.bcpraha.prj.psafs.bl.core.dealer;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.core.common.BCiCommonSecurityCondition;

/**
 * <p>Title: {@link BCiDealerSecurityCondition}</p>
 * <p>Description: Dealer security condition</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 21. 11. 2013 10:41:13
 */
public interface BCiDealerSecurityCondition extends BCiCommonSecurityCondition {

	/**
	 * @return market mandant condition
	 */
	BCiMarketMandantCondition getMarketMandantCondition();

	/**
	 * @return array of dealers that the user can see; <code>null</code> stands for all dealers
	 */
	List<BCcDataId> getDealerIdList();

}
