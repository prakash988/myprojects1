package com.bcpraha.prj.psafs.dal.common.common;

import com.bcpraha.prj.psafs.bl.common.common.BCnDataLifecycleState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcDataLifecycleStateEnumUserType}
 * </p>
 * <p>
 * Description: User type for data lifecycle state enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/1/2020 3:04 PM
 */
public class BCcDataLifecycleStateEnumUserType extends BCcCommonEnumUserType<BCnDataLifecycleState> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.common.BCcDataLifecycleStateEnumUserType";

	/**
	 * Constructs {@link BCcDataLifecycleStateEnumUserType}
	 */
	public BCcDataLifecycleStateEnumUserType() {
		super(BCnDataLifecycleState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}
