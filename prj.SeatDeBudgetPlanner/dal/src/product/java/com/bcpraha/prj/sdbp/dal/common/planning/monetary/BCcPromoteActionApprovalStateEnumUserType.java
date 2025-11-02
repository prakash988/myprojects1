package com.bcpraha.prj.sdbp.dal.common.planning.monetary;

import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionApprovalState;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcPromoteActionApprovalStateEnumUserType}
 * </p>
 * <p>
 * Description: Promote Action Approval State User Type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 29.07.2019 9:19
 */
public class BCcPromoteActionApprovalStateEnumUserType extends BCcCommonEnumUserType<BCnPromoteActionApprovalState> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.planning.monetary.BCcPromoteActionApprovalStateEnumUserType";

	/**
	 * Constructs {@link BCcPromoteActionApprovalStateEnumUserType}
	 */
	public BCcPromoteActionApprovalStateEnumUserType() {
		super(BCnPromoteActionApprovalState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}
