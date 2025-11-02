package com.bcpraha.prj.sdbp.bl.core.planning.monetary.action;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.core.common.BCiGeneralCarBrandSecurityCondition;

/**
 * <p>
 * Title: {@link BCiPromoteActionSecurityCondition}
 * </p>
 * <p>
 * Description: Promote action security condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.09.2019 9:25
 */
public interface BCiPromoteActionSecurityCondition extends BCiGeneralCarBrandSecurityCondition {

	/**
	 * @return array of promote action types that the user can see; <code>null</code> stands for all types
	 */
	BCcDataId[] getPromoteActionTypeIds();

}
