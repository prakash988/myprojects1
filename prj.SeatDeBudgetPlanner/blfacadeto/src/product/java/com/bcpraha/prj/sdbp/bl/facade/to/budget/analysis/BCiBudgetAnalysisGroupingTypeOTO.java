package com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis;

import com.bcpraha.common.common.BCiLocalizedEnumOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiBudgetAnalysisGroupingTypeOTO}
 * </p>
 * <p>
 * Description: Budget analysis grouping type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.05.2021 10:22
 */
@PlTO
public interface BCiBudgetAnalysisGroupingTypeOTO extends BCiLocalizedEnumOTO {

	/**
	 * @return baseline budget field permission level
	 */
	BCnPermissionLevel getCarModelFieldPermissionLevel();

	/**
	 * @return customer category field permission level
	 */
	BCnPermissionLevel getCustomerCategoryPermissionLevel();

}
