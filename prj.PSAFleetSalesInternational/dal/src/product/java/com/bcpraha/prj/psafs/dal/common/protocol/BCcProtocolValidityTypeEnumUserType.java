package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolValidityType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolValidityTypeEnumUserType}
 * </p>
 * <p>
 * Description: BCcProtocolValidityTypeEnumUserType
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.07.2023 12:02
 */
public class BCcProtocolValidityTypeEnumUserType extends BCcCommonEnumUserType<BCnProtocolValidityType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolValidityTypeEnumUserType";

	/**
	 * Constructs {@link BCcProtocolValidityTypeEnumUserType}
	 */
	public BCcProtocolValidityTypeEnumUserType() {
		super(BCnProtocolValidityType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}
