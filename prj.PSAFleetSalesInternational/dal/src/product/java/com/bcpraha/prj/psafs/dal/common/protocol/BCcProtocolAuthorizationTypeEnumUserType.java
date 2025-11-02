package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolAuthorizationTypeEnumUserType}
 * </p>
 * <p>
 * Description: the protocol authorization type enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 27.4.2022 11:14:00
 */
public class BCcProtocolAuthorizationTypeEnumUserType extends BCcCommonEnumUserType<BCnProtocolAuthorizationType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolAuthorizationTypeEnumUserType";

	/**
	 * Constructs {@link BCcProtocolAuthorizationTypeEnumUserType}
	 */
	public BCcProtocolAuthorizationTypeEnumUserType() {
		super(BCnProtocolAuthorizationType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}
