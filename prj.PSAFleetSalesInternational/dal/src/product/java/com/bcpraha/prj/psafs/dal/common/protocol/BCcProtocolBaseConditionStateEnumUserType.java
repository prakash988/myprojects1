package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionStateEnumUserType}
 * </p>
 * <p>
 * Description: User type for protocol base condition state enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 8.2.2023 22:41:39
 * @version $Rev: 320 $
 */
public class BCcProtocolBaseConditionStateEnumUserType extends BCcCommonEnumUserType<BCnProtocolBaseConditionState> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolBaseConditionStateEnumUserType";

	/**
	 * Constructs {@link BCcProtocolBaseConditionStateEnumUserType}
	 */
	public BCcProtocolBaseConditionStateEnumUserType() {
		super(BCnProtocolBaseConditionState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
