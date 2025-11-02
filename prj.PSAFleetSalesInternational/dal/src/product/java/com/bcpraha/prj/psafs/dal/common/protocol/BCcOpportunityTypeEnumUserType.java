package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnOpportunityType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcOpportunityTypeEnumUserType}
 * </p>
 * <p>
 * Description: external opportunity type enum user type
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
public class BCcOpportunityTypeEnumUserType extends BCcCommonEnumUserType<BCnOpportunityType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcOpportunityTypeEnumUserType";

	/**
	 * Constructs {@link BCcOpportunityTypeEnumUserType}
	 */
	public BCcOpportunityTypeEnumUserType() {
		super(BCnOpportunityType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}
