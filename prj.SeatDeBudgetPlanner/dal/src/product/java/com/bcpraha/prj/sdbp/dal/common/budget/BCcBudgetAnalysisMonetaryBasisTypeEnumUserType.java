package com.bcpraha.prj.sdbp.dal.common.budget;

import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisMonetaryBasisType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcBudgetAnalysisMonetaryBasisTypeEnumUserType}
 * </p>
 * <p>
 * Description: the budget analysis monetary basis type enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 14.04.2021 13:57
 */
public class BCcBudgetAnalysisMonetaryBasisTypeEnumUserType extends BCcCommonEnumUserType<BCnBudgetAnalysisMonetaryBasisType> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.budget.BCcBudgetAnalysisMonetaryBasisTypeEnumUserType";

	/**
	 * Constructs {@link BCcBudgetAnalysisMonetaryBasisTypeEnumUserType}
	 */
	public BCcBudgetAnalysisMonetaryBasisTypeEnumUserType() {
		super(BCnBudgetAnalysisMonetaryBasisType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
