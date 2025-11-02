package com.bcpraha.prj.psafs.dal.common.common;

import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcMessageTypeEnumUserType}
 * </p>
 * <p>
 * Description: Message Type Enum User Type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 07.09.2021 10:59
 */
public class BCcMessageTypeEnumUserType extends BCcCommonEnumUserType<BCnMessageType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.common.BCcMessageTypeEnumUserType";

	/**
	 * Constructs {@link BCcMessageTypeEnumUserType}
	 */
	public BCcMessageTypeEnumUserType() {
		super(BCnMessageType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}
