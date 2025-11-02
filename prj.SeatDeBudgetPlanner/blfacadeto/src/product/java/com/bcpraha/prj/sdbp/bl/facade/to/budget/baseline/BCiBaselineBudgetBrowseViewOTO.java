package com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.to.budget.baseline.BCiBaselineBudgetItemOTO;

/**
 * <p>
 * Title: {@link BCiBaselineBudgetBrowseViewOTO}
 * </p>
 * <p>
 * Description: Baseline budget browse view.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 24.1.2021 17:12:00
 */
@PlTO
public interface BCiBaselineBudgetBrowseViewOTO extends BCiBaseDataListOTO<BCiBaselineBudgetItemOTO> {

	/* Activity permissions */

	/**
	 * Indicates whether a new "baseline budget" can be created or not
	 *
	 * @return permission level for the "baseline budget" creation
	 */
	BCnPermissionLevel getBaselineBudgetCreationPermissionLevel();

	/**
	 * @return permission level for exporting baseline budget list
	 */
	BCnPermissionLevel getBaselineBudgetExportListPermissionLevel();

}
