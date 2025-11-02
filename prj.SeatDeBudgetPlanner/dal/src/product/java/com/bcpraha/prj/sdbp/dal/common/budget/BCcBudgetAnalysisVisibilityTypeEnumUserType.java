package com.bcpraha.prj.sdbp.dal.common.budget;

import com.bcpraha.prj.sdbp.bl.common.budget.BCnBudgetAnalysisVisibilityType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcBudgetAnalysisVisibilityTypeEnumUserType}
 * </p>
 * <p>
 * Description: the visibility type enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 29.03.2021 9:10
 */
public class BCcBudgetAnalysisVisibilityTypeEnumUserType extends BCcCommonEnumUserType<BCnBudgetAnalysisVisibilityType> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.budget.BCcBudgetAnalysisVisibilityTypeEnumUserType";

	/**
	 * Constructs {@link BCcBudgetAnalysisVisibilityTypeEnumUserType}
	 */
	public BCcBudgetAnalysisVisibilityTypeEnumUserType() {
		super(BCnBudgetAnalysisVisibilityType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
