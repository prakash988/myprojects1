package com.bcpraha.prj.psafs.dal.common.system;

import com.bcpraha.prj.psafs.bl.common.system.BCnOwnerAreaType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcOwnerAreaTypeEnumUserType}</p>
 * <p>Description: User type for the owner area type enum</p>
 * <p>Copyright: Copyright (c) 2022 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 9.1.2022 21:42:39
 * @version $Rev$
 *
 */
public class BCcOwnerAreaTypeEnumUserType extends BCcCommonEnumUserType<BCnOwnerAreaType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.system.BCcOwnerAreaTypeEnumUserType";

	/**
	 * Constructs {@link BCcOwnerAreaTypeEnumUserType}
	 */
	public BCcOwnerAreaTypeEnumUserType() {
		super(BCnOwnerAreaType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
