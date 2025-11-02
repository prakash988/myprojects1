package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnOpportunityState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcOpportunityStateEnumUserType}
 * </p>
 * <p>
 * Description: Opportunity state enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 02.20.2022 15:06
 */
public class BCcOpportunityStateEnumUserType extends BCcCommonEnumUserType<BCnOpportunityState> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcOpportunityStateEnumUserType";

	/**
	 * Constructs {@link BCcOpportunityStateEnumUserType}
	 */
	public BCcOpportunityStateEnumUserType() {
		super(BCnOpportunityState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}
