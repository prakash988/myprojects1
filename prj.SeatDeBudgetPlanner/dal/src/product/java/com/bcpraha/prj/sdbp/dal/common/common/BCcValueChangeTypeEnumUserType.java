package com.bcpraha.prj.sdbp.dal.common.common;

import com.bcpraha.prj.sdbp.bl.common.common.BCnValueChangeType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcValueChangeTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for the car value type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 17 $
 * @date 15.10.2014 16:09:39
 */
public class BCcValueChangeTypeEnumUserType extends BCcCommonEnumUserType<BCnValueChangeType> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.common.BCcValueChangeTypeEnumUserType";

	/**
	 * Constructs {@link BCcValueChangeTypeEnumUserType}
	 */
	public BCcValueChangeTypeEnumUserType() {
		super(BCnValueChangeType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
