package com.bcpraha.prj.sdsc.dal.common.community;

import com.bcpraha.prj.sdsc.bl.common.community.BCnMemberContactState;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcMemberContactStateEnumUserType}
 * </p>
 * <p>
 * Description: User type for the member contact state enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 29.11.2016 15:07:39
 * @version $Rev: 17 $
 */
public class BCcMemberContactStateEnumUserType extends BCcCommonEnumUserType<BCnMemberContactState> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.community.BCcMemberContactStateEnumUserType";

	/**
	 * Constructs {@link BCcMemberContactStateEnumUserType}
	 */
	public BCcMemberContactStateEnumUserType() {
		super(BCnMemberContactState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
