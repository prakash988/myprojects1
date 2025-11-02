package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolMassOperationStateEnumUserType}
 * </p>
 * <p>
 * Description: User type for protocol mass operation type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 320 $
 * @date 8.2.2023 22:41:39
 */
public class BCcProtocolMassOperationStateEnumUserType extends BCcCommonEnumUserType<BCnProtocolMassOperationState> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolMassOperationStateEnumUserType";

	/**
	 * Constructs {@link BCcProtocolMassOperationStateEnumUserType}
	 */
	public BCcProtocolMassOperationStateEnumUserType() {
		super(BCnProtocolMassOperationState.class);
	}

}
