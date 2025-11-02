package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcScoringGroupStateEnumUserType}
 * </p>
 * <p>
 * Description: Scoring group state enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.07.2023 11:51
 */
public class BCcScoringGroupStateEnumUserType extends BCcCommonEnumUserType<BCnScoringGroupState> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcScoringGroupStateEnumUserType";

	/**
	 * Constructs {@link BCcScoringGroupStateEnumUserType}
	 */
	public BCcScoringGroupStateEnumUserType() {
		super(BCnScoringGroupState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}
