package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcDiscountTypeEnumUserType}
 * </p>
 * <p>
 * Description: discount type enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/14/2021 1:00 PM
 */
public class BCcDiscountTypeEnumUserType extends BCcCommonEnumUserType<BCnDiscountType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcDiscountTypeEnumUserType";

	/**
	 * Constructs {@link BCcDiscountTypeEnumUserType}
	 */
	public BCcDiscountTypeEnumUserType() {
		super(BCnDiscountType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}
