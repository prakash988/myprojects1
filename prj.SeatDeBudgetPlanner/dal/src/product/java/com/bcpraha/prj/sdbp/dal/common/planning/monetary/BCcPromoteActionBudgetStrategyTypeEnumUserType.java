package com.bcpraha.prj.sdbp.dal.common.planning.monetary;

import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionBudgetStrategyType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcPromoteActionBudgetStrategyTypeEnumUserType}
 * </p>
 * <p>
 * Description: Promote action budget strategy type enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.02.2020 16:47
 */
public class BCcPromoteActionBudgetStrategyTypeEnumUserType extends BCcCommonEnumUserType<BCnPromoteActionBudgetStrategyType> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.planning.monetary.BCcPromoteActionBudgetStrategyTypeEnumUserType";

	/**
	 * Constructs {@link BCcPromoteActionBudgetStrategyTypeEnumUserType}
	 */
	public BCcPromoteActionBudgetStrategyTypeEnumUserType() {
		super(BCnPromoteActionBudgetStrategyType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
