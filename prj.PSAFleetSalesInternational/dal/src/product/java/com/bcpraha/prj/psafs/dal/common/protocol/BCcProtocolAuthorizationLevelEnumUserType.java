package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationLevel;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolAuthorizationLevelEnumUserType}
 * </p>
 * <p>
 * Description: the protocol authorization level enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 7.10.2021 14:49:00
 */
public class BCcProtocolAuthorizationLevelEnumUserType extends BCcCommonEnumUserType<BCnProtocolAuthorizationLevel> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolAuthorizationLevelEnumUserType";

	/**
	 * Constructs {@link BCcProtocolAuthorizationLevelEnumUserType}
	 */
	public BCcProtocolAuthorizationLevelEnumUserType() {
		super(BCnProtocolAuthorizationLevel.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}
