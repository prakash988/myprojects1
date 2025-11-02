package com.bcpraha.prj.sdbp.bl.core.planning.monetary.action;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.car.BCiCarBrandCondition;
import com.bcpraha.prj.sdbp.bl.core.common.BCcGeneralCarBrandSecurityCondition;

/**
 * <p>
 * Title: {@link BCcPromoteActionSecurityCondition}
 * </p>
 * <p>
 * Description: Promote Action Security Condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/10/2019 10:43 AM
 */
public class BCcPromoteActionSecurityCondition extends BCcGeneralCarBrandSecurityCondition implements BCiPromoteActionSecurityCondition {

	private final BCcDataId[] promoteActionTypeIds;

	/**
	 * Constructs {@link BCcPromoteActionSecurityCondition}
	 *
	 * @param aCarBrandCondition the car brand condition
	 * @param aPromoteActionTypeIds promote action types
	 */
	public BCcPromoteActionSecurityCondition(BCiCarBrandCondition aCarBrandCondition, BCcDataId[] aPromoteActionTypeIds) {
		super(aCarBrandCondition);
		promoteActionTypeIds = aPromoteActionTypeIds;
	}

	@Override
	public BCcDataId[] getPromoteActionTypeIds() {
		return promoteActionTypeIds;
	}
}
