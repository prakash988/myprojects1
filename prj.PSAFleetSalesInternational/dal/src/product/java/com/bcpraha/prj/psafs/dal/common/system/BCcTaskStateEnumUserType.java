package com.bcpraha.prj.psafs.dal.common.system;

import com.bcpraha.prj.psafs.bl.common.task.BCnTaskState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcTaskStateEnumUserType}
 * </p>
 * <p>
 * Description: task state enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 08.02.2024 15:20
 */
public class BCcTaskStateEnumUserType extends BCcCommonEnumUserType<BCnTaskState> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.system.BCcTaskStateEnumUserType";

	/**
	 * Constructs {@link BCcTaskStateEnumUserType}
	 */
	public BCcTaskStateEnumUserType() {
		super(BCnTaskState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
