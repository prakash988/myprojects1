package com.bcpraha.prj.psafs.dal.common.system;

import com.bcpraha.prj.psafs.bl.common.task.BCnTaskType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcTaskTypeEnumUserType}
 * </p>
 * <p>
 * Description: Task type enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 09.02.2024 10:30
 */
public class BCcTaskTypeEnumUserType extends BCcCommonEnumUserType<BCnTaskType> {


	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.system.BCcTaskTypeEnumUserType";

	/**
	 * Constructs {@link BCcTaskTypeEnumUserType}
	 */
	public BCcTaskTypeEnumUserType() {
		super(BCnTaskType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}


}
