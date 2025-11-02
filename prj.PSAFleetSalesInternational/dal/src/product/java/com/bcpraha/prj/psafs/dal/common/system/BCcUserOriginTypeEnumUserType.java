package com.bcpraha.prj.psafs.dal.common.system;

import com.bcpraha.prj.psafs.bl.common.system.BCnUserOriginType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcUserOriginTypeEnumUserType}</p>
 * <p>Description: User type for the user origin type enum</p>
 * <p>Copyright: Copyright (c) 2023 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 10.5.2023 21:14:39
 */
public class BCcUserOriginTypeEnumUserType extends BCcCommonEnumUserType<BCnUserOriginType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.system.BCcUserOriginTypeEnumUserType";

	/**
	 * Constructs {@link BCcUserOriginTypeEnumUserType}
	 */
	public BCcUserOriginTypeEnumUserType() {
		super(BCnUserOriginType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
