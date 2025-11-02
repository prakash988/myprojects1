package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolLevelEnumUserType}
 * </p>
 * <p>
 * Description: User type for protocol level enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 8.20.2020 8:20:39
 * @version $Rev: 320 $
 */
public class BCcProtocolLevelEnumUserType extends BCcCommonEnumUserType<BCnProtocolLevel> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolLevelEnumUserType";

	/**
	 * Constructs {@link BCcProtocolLevelEnumUserType}
	 */
	public BCcProtocolLevelEnumUserType() {
		super(BCnProtocolLevel.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
