package com.bcpraha.prj.sdsc.dal.common.salesman;

import com.bcpraha.prj.sdsc.bl.common.salesman.BCnSalesmanType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcSalesmanTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for salesman type enum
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
public class BCcSalesmanTypeEnumUserType extends BCcCommonEnumUserType<BCnSalesmanType> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.salesman.BCcSalesmanTypeEnumUserType";

	/**
	 * Constructs {@link BCcSalesmanTypeEnumUserType}
	 */
	public BCcSalesmanTypeEnumUserType() {
		super(BCnSalesmanType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
