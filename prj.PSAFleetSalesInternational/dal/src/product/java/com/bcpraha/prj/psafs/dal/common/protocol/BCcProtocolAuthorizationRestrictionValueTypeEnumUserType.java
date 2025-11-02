package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationRestrictionValueType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolAuthorizationRestrictionValueTypeEnumUserType}
 * </p>
 * <p>
 * Description: the discount value type enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 7.10.2021 15:07:00
 */
public class BCcProtocolAuthorizationRestrictionValueTypeEnumUserType extends BCcCommonEnumUserType<BCnProtocolAuthorizationRestrictionValueType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolAuthorizationRestrictionValueTypeEnumUserType";

	/**
	 * Constructs {@link BCcProtocolAuthorizationRestrictionValueTypeEnumUserType}
	 */
	public BCcProtocolAuthorizationRestrictionValueTypeEnumUserType() {
		super(BCnProtocolAuthorizationRestrictionValueType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}
