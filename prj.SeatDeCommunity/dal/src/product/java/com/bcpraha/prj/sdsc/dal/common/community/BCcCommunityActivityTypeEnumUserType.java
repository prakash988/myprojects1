package com.bcpraha.prj.sdsc.dal.common.community;

import com.bcpraha.prj.sdsc.bl.common.community.BCnCommunityActivityType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcCommunityActivityTypeEnumUserType}
 * </p>
 * <p>
 * Description: User type for the community activity type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 29.11.2016 15:50:39
 * @version $Rev: 17 $
 */
public class BCcCommunityActivityTypeEnumUserType extends BCcCommonEnumUserType<BCnCommunityActivityType> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.community.BCcCommunityActivityTypeEnumUserType";

	/**
	 * Constructs {@link BCcCommunityActivityTypeEnumUserType}
	 */
	public BCcCommunityActivityTypeEnumUserType() {
		super(BCnCommunityActivityType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
