package com.bcpraha.prj.sdbp.dal.common.budget;

import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisPromoteActionVersionSelectionType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcBudgetAnalysisPromoteActionVersionSelectionTypeEnumUserType}
 * </p>
 * <p>
 * Description: the promote action version selection type enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 14.04.2021 13:57
 */
public class BCcBudgetAnalysisPromoteActionVersionSelectionTypeEnumUserType
		extends BCcCommonEnumUserType<BCnBudgetAnalysisPromoteActionVersionSelectionType> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.budget.BCcBudgetAnalysisPromoteActionVersionSelectionTypeEnumUserType";

	/**
	 * Constructs {@link BCcBudgetAnalysisPromoteActionVersionSelectionTypeEnumUserType}
	 */
	public BCcBudgetAnalysisPromoteActionVersionSelectionTypeEnumUserType() {
		super(BCnBudgetAnalysisPromoteActionVersionSelectionType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
