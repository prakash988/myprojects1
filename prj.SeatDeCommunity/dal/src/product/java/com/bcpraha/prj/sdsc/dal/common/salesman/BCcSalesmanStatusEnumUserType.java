package com.bcpraha.prj.sdsc.dal.common.salesman;

import com.bcpraha.prj.sdsc.bl.common.salesman.BCnSalesmanStatus;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcSalesmanStatusEnumUserType}
 * </p>
 * <p>
 * Description: User type for salesman status enum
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
public class BCcSalesmanStatusEnumUserType extends BCcCommonEnumUserType<BCnSalesmanStatus> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.salesman.BCcSalesmanStatusEnumUserType";

	/**
	 * Constructs {@link BCcSalesmanStatusEnumUserType}
	 */
	public BCcSalesmanStatusEnumUserType() {
		super(BCnSalesmanStatus.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
