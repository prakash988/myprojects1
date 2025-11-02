package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolStateEnumUserType}
 * </p>
 * <p>
 * Description: User type for protocol state enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 22.9.2020 21:45:39
 * @version $Rev: 320 $
 */
public class BCcProtocolStateEnumUserType extends BCcCommonEnumUserType<BCnProtocolState> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolStateEnumUserType";

	/**
	 * Constructs {@link BCcProtocolStateEnumUserType}
	 */
	public BCcProtocolStateEnumUserType() {
		super(BCnProtocolState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
