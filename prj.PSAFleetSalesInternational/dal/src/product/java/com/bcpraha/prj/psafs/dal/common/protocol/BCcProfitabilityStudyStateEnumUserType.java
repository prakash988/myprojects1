package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProfitabilityStudyState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProfitabilityStudyStateEnumUserType}
 * </p>
 * <p>
 * Description: profitability study state enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/14/2021 12:37 AM
 */
public class BCcProfitabilityStudyStateEnumUserType extends BCcCommonEnumUserType<BCnProfitabilityStudyState> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProfitabilityStudyStateEnumUserType";

	/**
	 * Constructs {@link BCcProfitabilityStudyStateEnumUserType}
	 */
	public BCcProfitabilityStudyStateEnumUserType() {
		super(BCnProfitabilityStudyState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}
