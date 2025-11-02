package com.bcpraha.prj.psafs.dal.common.system;

import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcDataOriginTypeEnumUserType}
 * </p>
 * <p>
 * Description: Data Origin Type Enum User Type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 14.06.2021 9:28
 */
public class BCcDataOriginTypeEnumUserType extends BCcCommonEnumUserType<BCnDataOriginType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.system.BCcDataOriginTypeEnumUserType";

	/**
	 * Constructs {@link BCcDataOriginTypeEnumUserType}
	 */
	public BCcDataOriginTypeEnumUserType() {
		super(BCnDataOriginType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}
