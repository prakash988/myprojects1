package com.bcpraha.prj.sdsc.dal.common.sale;

import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcCarTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for car type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 16.12.2010 16:41:39
 * @version $Rev: 2301 $
 */
public class BCcCarTypeEnumUserType extends BCcCommonEnumUserType<BCnCarType> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.sale.BCcCarTypeEnumUserType";

	/**
	 * Constructs {@link BCcCarTypeEnumUserType}
	 */
	public BCcCarTypeEnumUserType() {
		super(BCnCarType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
