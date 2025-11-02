package com.bcpraha.prj.sdbp.bl.facade.to.budget.analysis;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.to.budget.analysis.BCiBudgetAnalysisItemOTO;

/**
 * <p>
 * Title: {@link BCiBudgetAnalysisBrowseViewOTO}
 * </p>
 * <p>
 * Description: Budget analysis browse view
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @version $Rev$
 * @date 22.3.2021 10:55:00
 */
@PlTO
public interface BCiBudgetAnalysisBrowseViewOTO extends BCiBaseDataListOTO<BCiBudgetAnalysisItemOTO> {

	/* Activity permissions */

	/**
	 * Indicates whether a new "budget analysis" can be created or not
	 *
	 * @return permission level for the "baseline budget" creation
	 */
	BCnPermissionLevel getBudgetAnalysisCreationPermissionLevel();

	/**
	 * @return permission level for exporting budget analysis list
	 */
	BCnPermissionLevel getBudgetAnalysisExportListPermissionLevel();

	/**
	 * @return budget analysis copying permission level
	 */
	BCnPermissionLevel getBudgetAnalysisCopyingPermissionLevel();

}
