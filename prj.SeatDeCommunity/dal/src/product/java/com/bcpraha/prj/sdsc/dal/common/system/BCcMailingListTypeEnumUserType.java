package com.bcpraha.prj.sdsc.dal.common.system;

import com.bcpraha.prj.sdsc.bl.common.system.BCnMailingListType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcMailingListTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for mailing list code enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/20/2019 3:52 PM
 */
public class BCcMailingListTypeEnumUserType extends BCcCommonEnumUserType<BCnMailingListType> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.system.BCcMailingListTypeEnumUserType";

	/**
	 * Constructs {@link BCcCommonEnumUserType}
	 */
	public BCcMailingListTypeEnumUserType() {
		super(BCnMailingListType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}
