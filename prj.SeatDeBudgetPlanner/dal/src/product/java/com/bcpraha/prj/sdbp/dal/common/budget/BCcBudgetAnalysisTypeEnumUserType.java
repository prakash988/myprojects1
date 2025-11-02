package com.bcpraha.prj.sdbp.dal.common.budget;

import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcBudgetAnalysisTypeEnumUserType}
 * </p>
 * <p>
 * Description: the budget analysis type enum user type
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
public class BCcBudgetAnalysisTypeEnumUserType extends BCcCommonEnumUserType<BCnBudgetAnalysisType> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.budget.BCcBudgetAnalysisTypeEnumUserType";

	/**
	 * Constructs {@link BCcBudgetAnalysisTypeEnumUserType}
	 */
	public BCcBudgetAnalysisTypeEnumUserType() {
		super(BCnBudgetAnalysisType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
