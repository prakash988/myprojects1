package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolRequestStateEnumUserType}
 * </p>
 * <p>
 * Description: User type for protocol request state enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/23/2020 11:44 AM
 */
public class BCcProtocolRequestStateEnumUserType extends BCcCommonEnumUserType<BCnProtocolRequestState> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolRequestStateEnumUserType";

	/**
	 * Constructs {@link BCcProtocolRequestStateEnumUserType}
	 */
	public BCcProtocolRequestStateEnumUserType() {
		super(BCnProtocolRequestState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
