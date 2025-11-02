package com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiBaselineBudgetOverviewOTO}
 * </p>
 * <p>
 * Description: baseline budget overview OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 4/6/2021 3:06 PM
 */
@PlTO
public interface BCiBaselineBudgetOverviewOTO extends BCiOutputDataObject {

	/**
	 * Gets total count
	 *
	 * @return total count
	 */
	Integer getTotalCount();

	/**
	 * Gets fixed marketing budget count
	 *
	 * @return fixed marketing budget count
	 */
	Integer getFixedMarketingBudgetCount();

	/**
	 * Gets variable marketing budget count
	 *
	 * @return variable marketing budget count
	 */
	Integer getVariableMarketingBudgetCount();

	/* Action permissions */

	/**
	 * Gets view baseline budget list permission level
	 *
	 * @return view baseline budget list permission level
	 */
	BCnPermissionLevel getViewBaselineBudgetListPermissionLevel();
}
