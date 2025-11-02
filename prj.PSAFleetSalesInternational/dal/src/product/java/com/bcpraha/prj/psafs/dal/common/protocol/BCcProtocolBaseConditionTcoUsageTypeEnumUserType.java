package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionTcoUsageType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionTcoUsageTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for protocol base condition TCO usage type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 15.5.2023 22:36:39
 * @version $Rev: 320 $
 */
public class BCcProtocolBaseConditionTcoUsageTypeEnumUserType extends BCcCommonEnumUserType<BCnProtocolBaseConditionTcoUsageType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolBaseConditionTcoUsageTypeEnumUserType";

	/**
	 * Constructs {@link BCcProtocolBaseConditionTcoUsageTypeEnumUserType}
	 */
	public BCcProtocolBaseConditionTcoUsageTypeEnumUserType() {
		super(BCnProtocolBaseConditionTcoUsageType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
