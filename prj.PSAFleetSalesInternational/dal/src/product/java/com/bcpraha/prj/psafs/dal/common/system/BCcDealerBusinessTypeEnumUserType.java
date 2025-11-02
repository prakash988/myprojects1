package com.bcpraha.prj.psafs.dal.common.system;

import com.bcpraha.prj.psafs.bl.common.system.BCnDealerBusinessType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcDealerBusinessTypeEnumUserType}</p>
 * <p>Description: User type for the dealer business type enum</p>
 * <p>Copyright: Copyright (c) 2023 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 20.11.2023 12:28:39
 */
public class BCcDealerBusinessTypeEnumUserType extends BCcCommonEnumUserType<BCnDealerBusinessType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.system.BCcDealerBusinessTypeEnumUserType";

	/**
	 * Constructs {@link BCcDealerBusinessTypeEnumUserType}
	 */
	public BCcDealerBusinessTypeEnumUserType() {
		super(BCnDealerBusinessType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
