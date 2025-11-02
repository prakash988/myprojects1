package com.bcpraha.prj.psafs.bl.core.contact;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.core.common.BCiCommonSecurityCondition;

/**
 * <p>Title: {@link BCiContactSecurityCondition}</p>
 * <p>Description: Contact security condition</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 21. 11. 2013 10:41:13
 */
public interface BCiContactSecurityCondition extends BCiCommonSecurityCondition {

	/**
	 * @return market mandant condition
	 */
	BCiMarketMandantCondition getMarketMandantCondition();

	/**
	 * @return list of dealers that the user can see; <code>null</code> stands for all dealers
	 */
	List<BCcDataId> getDealerIdList();

	/**
	 * @return the confidential filter flag
	 */
	Boolean getIsConfidential();

}
