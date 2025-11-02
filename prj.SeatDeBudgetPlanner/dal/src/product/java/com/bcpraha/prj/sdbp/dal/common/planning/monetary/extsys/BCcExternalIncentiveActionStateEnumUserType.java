package com.bcpraha.prj.sdbp.dal.common.planning.monetary.extsys;

import com.bcpraha.prj.sdbp.bl.common.planning.monetary.extsys.BCnExternalIncentiveActionState;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcExternalIncentiveActionStateEnumUserType}
 * </p>
 * <p>
 * Description: External incentive action user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 23.4.2020 22:00
 */
public class BCcExternalIncentiveActionStateEnumUserType extends BCcCommonEnumUserType<BCnExternalIncentiveActionState> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.planning.monetary.extsys.BCcExternalIncentiveActionStateEnumUserType";

	/**
	 * Constructs {@link BCcExternalIncentiveActionStateEnumUserType}
	 */
	public BCcExternalIncentiveActionStateEnumUserType() {
		super(BCnExternalIncentiveActionState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}
