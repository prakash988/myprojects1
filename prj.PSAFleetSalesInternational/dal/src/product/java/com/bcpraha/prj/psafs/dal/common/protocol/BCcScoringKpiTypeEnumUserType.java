package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringKpiType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcScoringKpiTypeEnumUserType}
 * </p>
 * <p>
 * Description: BCcScoringKpiTypeEnumUserType
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.07.2023 14:59
 */
public class BCcScoringKpiTypeEnumUserType extends BCcCommonEnumUserType<BCnScoringKpiType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcScoringKpiTypeEnumUserType";

	/**
	 * Constructs {@link BCcScoringKpiTypeEnumUserType}
	 */
	public BCcScoringKpiTypeEnumUserType() {
		super(BCnScoringKpiType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}
