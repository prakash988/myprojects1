package com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiBudgetAnalysisOverviewOTO}
 * </p>
 * <p>
 * Description: budget analysis overview
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/12/2021 8:45 AM
 */
@PlTO
public interface BCiBudgetAnalysisOverviewOTO extends BCiOutputDataObject {

	/**
	 * Gets private analyse count
	 *
	 * @return private analyse count
	 */
	Integer getPrivateAnalyseCount();

	/**
	 * Gets shared analyse count
	 *
	 * @return shared analyse count
	 */
	Integer getSharedAnalyseCount();

	/* Action permissions */

	/**
	 * Gets view budget analysis list permission level
	 *
	 * @return view budget analysis list permission level
	 */
	BCnPermissionLevel getViewBudgetAnalysisListPermissionLevel();
}
