package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProfitabilityStudyType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProfitabilityStudyTypeEnumUserType}
 * </p>
 * <p>
 * Description: profitability study type enum user type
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
public class BCcProfitabilityStudyTypeEnumUserType extends BCcCommonEnumUserType<BCnProfitabilityStudyType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProfitabilityStudyTypeEnumUserType";

	/**
	 * Constructs {@link BCcProfitabilityStudyTypeEnumUserType}
	 */
	public BCcProfitabilityStudyTypeEnumUserType() {
		super(BCnProfitabilityStudyType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}
