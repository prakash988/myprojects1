package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationDataConsistencyState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolOperationDataConsistencyStateEnumUserType}
 * </p>
 * <p>
 * Description: User type for protocol operation data consistency state  enum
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
public class BCcProtocolOperationDataConsistencyStateEnumUserType extends BCcCommonEnumUserType<BCnProtocolOperationDataConsistencyState> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolOperationDataConsistencyStateEnumUserType";

	/**
	 * Constructs {@link BCcProtocolOperationDataConsistencyStateEnumUserType}
	 */
	public BCcProtocolOperationDataConsistencyStateEnumUserType() {
		super(BCnProtocolOperationDataConsistencyState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}
