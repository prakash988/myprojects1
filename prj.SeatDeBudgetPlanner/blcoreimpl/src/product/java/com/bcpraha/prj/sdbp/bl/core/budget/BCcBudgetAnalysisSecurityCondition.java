package com.bcpraha.prj.sdbp.bl.core.budget;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.car.BCiCarBrandCondition;
import com.bcpraha.prj.sdbp.bl.core.common.BCcGeneralCarBrandSecurityCondition;

/**
 * <p>
 * Title: {@link BCcBudgetAnalysisSecurityCondition}
 * </p>
 * <p>
 * Description: Budget analysis security condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.04.2021 14:45
 */
public class BCcBudgetAnalysisSecurityCondition extends BCcGeneralCarBrandSecurityCondition implements BCiBudgetAnalysisSecurityCondition {

	private final BCcDataId privateBudgetAnalysisUserId;

	/**
	 * @param aCarBrandCondition the car brand condition
	 * @param aPrivateBudgetAnalysisUserId private budget analysis user id
	 *
	 */
	public BCcBudgetAnalysisSecurityCondition(BCiCarBrandCondition aCarBrandCondition, BCcDataId aPrivateBudgetAnalysisUserId) {
		super(aCarBrandCondition);
		privateBudgetAnalysisUserId = aPrivateBudgetAnalysisUserId;
	}

	@Override
	public BCcDataId getPrivateBudgetAnalysisUserId() {
		return privateBudgetAnalysisUserId;
	}

}
