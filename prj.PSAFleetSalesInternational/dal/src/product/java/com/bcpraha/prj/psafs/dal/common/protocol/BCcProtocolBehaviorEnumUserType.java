package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBehavior;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolBehaviorEnumUserType}
 * </p>
 * <p>
 * Description: protocol behavior enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 6/3/2021 1:24 PM
 */
public class BCcProtocolBehaviorEnumUserType extends BCcCommonEnumUserType<BCnProtocolBehavior> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolBehaviorEnumUserType";

	/**
	 * Constructs {@link BCcProtocolBehaviorEnumUserType}
	 */
	public BCcProtocolBehaviorEnumUserType() {
		super(BCnProtocolBehavior.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}
