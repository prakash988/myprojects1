package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionCcbUsageType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionTcoUsageType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionCcbUsageTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for protocol base condition CCB usage type enum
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
public class BCcProtocolBaseConditionCcbUsageTypeEnumUserType extends BCcCommonEnumUserType<BCnProtocolBaseConditionCcbUsageType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolBaseConditionCcbUsageTypeEnumUserType";

	/**
	 * Constructs {@link BCcProtocolBaseConditionCcbUsageTypeEnumUserType}
	 */
	public BCcProtocolBaseConditionCcbUsageTypeEnumUserType() {
		super(BCnProtocolBaseConditionCcbUsageType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
