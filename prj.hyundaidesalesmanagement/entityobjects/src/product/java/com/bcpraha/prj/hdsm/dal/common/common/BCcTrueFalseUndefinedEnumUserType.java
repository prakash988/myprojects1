package com.bcpraha.prj.hdsm.dal.common.common;

import com.bcpraha.common.hibernate.type.BCcAbstractEnumStringUserType;
import com.bcpraha.prj.hdsm.bl.common.common.BCnTrueFalseUndefined;

/**
 * <p>
 * Title: {@link BCcTrueFalseUndefinedEnumUserType}
 * </p>
 * <p>
 * Description: True False Undefined Enum User Type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * @author nishanth.valappil
 *
 * @date 27-06-2023 14:37
 *
 */
public class BCcTrueFalseUndefinedEnumUserType extends BCcAbstractEnumStringUserType<BCnTrueFalseUndefined> {

	public static final String PATH = "com.bcpraha.prj.hdsm.dal.common.common.BCcTrueFalseUndefinedEnumUserType";

	/**
	 * Constructor
	 */
	public BCcTrueFalseUndefinedEnumUserType() {
		super(BCnTrueFalseUndefined.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}
