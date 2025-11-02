package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolProfitabilityStudyState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolProfitabilityStudyStateEnumUserType}
 * </p>
 * <p>
 * Description: The protocol profitability study state enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 04.03.2022 18:40
 */
public class BCcProtocolProfitabilityStudyStateEnumUserType extends BCcCommonEnumUserType<BCnProtocolProfitabilityStudyState> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolProfitabilityStudyStateEnumUserType";

	/**
	 * Constructs {@link BCcProtocolProfitabilityStudyStateEnumUserType}
	 */
	public BCcProtocolProfitabilityStudyStateEnumUserType() {
		super(BCnProtocolProfitabilityStudyState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}
