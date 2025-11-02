package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnScoringGroupCarModelState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcScoringGroupCarModelStateEnumUserType}
 * </p>
 * <p>
 * Description: Car model scoring group state enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 15.11.2023 10:14
 */
public class BCcScoringGroupCarModelStateEnumUserType extends BCcCommonEnumUserType<BCnScoringGroupCarModelState> {
	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcScoringGroupCarModelStateEnumUserType";

	/**
	 * Constructs {@link BCcScoringGroupCarModelStateEnumUserType}
	 */
	public BCcScoringGroupCarModelStateEnumUserType() {
		super(BCnScoringGroupCarModelState.class);
	}

}
