package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolValidityChangeType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolValidityChangeTypeEnumUserType}
 * </p>
 * <p>
 * Description: BCcProtocolValidityChangeTypeEnumUserType
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 13.05.2024 16:46
 */
public class BCcProtocolValidityChangeTypeEnumUserType extends BCcCommonEnumUserType<BCnProtocolValidityChangeType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolValidityChangeTypeEnumUserType";

	/**
	 * Constructs {@link BCcProtocolValidityChangeTypeEnumUserType}
	 */
	public BCcProtocolValidityChangeTypeEnumUserType() {
		super(BCnProtocolValidityChangeType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}
