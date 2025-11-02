package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationCarModelType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolAuthorizationCarModelTypeEnumUserType}
 * </p>
 * <p>
 * Description: the protocol authorization car model type enum user type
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
public class BCcProtocolAuthorizationCarModelTypeEnumUserType extends BCcCommonEnumUserType<BCnProtocolAuthorizationCarModelType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolAuthorizationCarModelTypeEnumUserType";

	/**
	 * Constructs {@link BCcProtocolAuthorizationCarModelTypeEnumUserType}
	 */
	public BCcProtocolAuthorizationCarModelTypeEnumUserType() {
		super(BCnProtocolAuthorizationCarModelType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}
