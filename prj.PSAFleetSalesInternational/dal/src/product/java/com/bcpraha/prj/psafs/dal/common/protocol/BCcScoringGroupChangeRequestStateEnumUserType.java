package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupChangeRequestState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcScoringGroupChangeRequestStateEnumUserType}
 * </p>
 * <p>
 * Description: Scoring group change request state enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.11.2023 9:33
 */
public class BCcScoringGroupChangeRequestStateEnumUserType extends BCcCommonEnumUserType<BCnScoringGroupChangeRequestState> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcScoringGroupChangeRequestStateEnumUserType";

	/**
	 * Constructs {@link BCcScoringGroupStateEnumUserType}
	 */
	public BCcScoringGroupChangeRequestStateEnumUserType() {
		super(BCnScoringGroupChangeRequestState.class);
	}

}