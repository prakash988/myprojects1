package com.bcpraha.prj.psafs.dal.common.sales;

import com.bcpraha.prj.psafs.bl.common.sales.BCnSalesType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcSalesTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for sales type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 4/7/2021 1:39 PM
 */
public class BCcSalesTypeEnumUserType extends BCcCommonEnumUserType<BCnSalesType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.sales.BCcSalesTypeEnumUserType";

	/**
	 * Constructs {@link BCcSalesTypeEnumUserType}
	 */
	public BCcSalesTypeEnumUserType() {
		super(BCnSalesType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}
