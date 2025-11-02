package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationExecutionState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolOperationExecutionStateEnumUserType}
 * </p>
 * <p>
 * Description: User type for protocol operation execution state enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 320 $
 * @date 24.5.2024 12:41:39
 */
public class BCcProtocolOperationExecutionStateEnumUserType extends BCcCommonEnumUserType<BCnProtocolOperationExecutionState> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolOperationExecutionStateEnumUserType";

	/**
	 * Constructs {@link BCcProtocolOperationExecutionStateEnumUserType}
	 */
	public BCcProtocolOperationExecutionStateEnumUserType() {
		super(BCnProtocolOperationExecutionState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
