package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestCarModelState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelStateEnumUserType}
 * </p>
 * <p>
 * Description: User type for protocol request car model state enum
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
public class BCcProtocolRequestCarModelStateEnumUserType extends BCcCommonEnumUserType<BCnProtocolRequestCarModelState> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolRequestCarModelStateEnumUserType";

	/**
	 * Constructs {@link BCcProtocolRequestCarModelStateEnumUserType}
	 */
	public BCcProtocolRequestCarModelStateEnumUserType() {
		super(BCnProtocolRequestCarModelState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
