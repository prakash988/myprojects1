package com.bcpraha.prj.sdsc.dal.common.competition;

import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeState;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcPrizeStateEnumUserType}
 * </p>
 * <p>
 * Description: User type for the prize state enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1494 $
 * @date 15.5.2019 22:47:39
 */
public class BCcPrizeStateEnumUserType extends BCcCommonEnumUserType<BCnPrizeState> {

	public static final String PATH = "com.bcpraha.prj.sdsc.dal.common.competition.BCcPrizeStateEnumUserType";

	/**
	 * Constructs {@link BCcPrizeStateEnumUserType}
	 */
	public BCcPrizeStateEnumUserType() {
		super(BCnPrizeState.class);
	}

}
