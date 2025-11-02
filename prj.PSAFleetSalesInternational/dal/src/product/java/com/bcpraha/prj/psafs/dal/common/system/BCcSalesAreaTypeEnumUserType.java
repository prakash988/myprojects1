package com.bcpraha.prj.psafs.dal.common.system;

import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcSalesAreaTypeEnumUserType}</p>
 * <p>Description: User type for the sales area type enum</p>
 * <p>Copyright: Copyright (c) 2021 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 4.11.2021 20:39:39
 * @version $Rev$
 *
 */
public class BCcSalesAreaTypeEnumUserType extends BCcCommonEnumUserType<BCnSalesAreaType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.system.BCcSalesAreaTypeEnumUserType";

	/**
	 * Constructs {@link BCcSalesAreaTypeEnumUserType}
	 */
	public BCcSalesAreaTypeEnumUserType() {
		super(BCnSalesAreaType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
