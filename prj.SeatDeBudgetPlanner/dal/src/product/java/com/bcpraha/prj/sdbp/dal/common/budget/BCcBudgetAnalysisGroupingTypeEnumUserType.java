package com.bcpraha.prj.sdbp.dal.common.budget;

import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisGroupingType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcBudgetAnalysisGroupingTypeEnumUserType}
 * </p>
 * <p>
 * Description: the budget analysis grouping type enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 29.04.2021 23:39
 */
public class BCcBudgetAnalysisGroupingTypeEnumUserType extends BCcCommonEnumUserType<BCnBudgetAnalysisGroupingType> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.budget.BCcBudgetAnalysisGroupingTypeEnumUserType";

	/**
	 * Constructs {@link BCcBudgetAnalysisGroupingTypeEnumUserType}
	 */
	public BCcBudgetAnalysisGroupingTypeEnumUserType() {
		super(BCnBudgetAnalysisGroupingType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
