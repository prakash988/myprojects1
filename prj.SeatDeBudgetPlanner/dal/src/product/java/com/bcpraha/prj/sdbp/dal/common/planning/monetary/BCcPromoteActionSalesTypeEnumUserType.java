package com.bcpraha.prj.sdbp.dal.common.planning.monetary;

import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSalesType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcPromoteActionSalesTypeEnumUserType}
 * </p>
 * <p>
 * Description: Promote Action Sales Type User Type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 18.02.2020 0:12
 */
public class BCcPromoteActionSalesTypeEnumUserType extends BCcCommonEnumUserType<BCnPromoteActionSalesType> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.planning.monetary.BCcPromoteActionSalesTypeEnumUserType";

	/**
	 * Constructs {@link BCcPromoteActionSalesTypeEnumUserType}
	 */
	public BCcPromoteActionSalesTypeEnumUserType() {
		super(BCnPromoteActionSalesType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
