package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBaseConditionCcbType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionCcbTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for protocol base condition CCB  type enum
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
public class BCcProtocolBaseConditionCcbTypeEnumUserType extends BCcCommonEnumUserType<BCnProtocolBaseConditionCcbType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolBaseConditionCcbTypeEnumUserType";

	/**
	 * Constructs {@link BCcProtocolBaseConditionCcbTypeEnumUserType}
	 */
	public BCcProtocolBaseConditionCcbTypeEnumUserType() {
		super(BCnProtocolBaseConditionCcbType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
