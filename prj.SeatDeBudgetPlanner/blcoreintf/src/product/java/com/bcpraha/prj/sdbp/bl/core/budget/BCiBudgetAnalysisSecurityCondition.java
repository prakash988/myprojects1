package com.bcpraha.prj.sdbp.bl.core.budget;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.core.common.BCiGeneralCarBrandSecurityCondition;

/**
 * <p>
 * Title: {@link BCiBudgetAnalysisSecurityCondition}
 * </p>
 * <p>
 * Description: Security condition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.04.2021 13:24
 */
public interface BCiBudgetAnalysisSecurityCondition extends BCiGeneralCarBrandSecurityCondition {

	/**
	 * @return private budget analysis user id
	 */
	BCcDataId getPrivateBudgetAnalysisUserId();
}
