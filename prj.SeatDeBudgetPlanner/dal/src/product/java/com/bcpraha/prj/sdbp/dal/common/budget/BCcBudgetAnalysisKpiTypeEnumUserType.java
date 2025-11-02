package com.bcpraha.prj.sdbp.dal.common.budget;

import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisKpiType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcBudgetAnalysisKpiTypeEnumUserType}
 * </p>
 * <p>
 * Description: the budget analysis KPI type enum user type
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
public class BCcBudgetAnalysisKpiTypeEnumUserType extends BCcCommonEnumUserType<BCnBudgetAnalysisKpiType> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.budget.BCcBudgetAnalysisKpiTypeEnumUserType";

	/**
	 * Constructs {@link BCcBudgetAnalysisKpiTypeEnumUserType}
	 */
	public BCcBudgetAnalysisKpiTypeEnumUserType() {
		super(BCnBudgetAnalysisKpiType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
