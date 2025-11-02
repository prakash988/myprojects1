package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCiPromoteActionItemOTO;

/**
 * <p>
 * Title: {@link BCiPromoteActionBrowseViewOTO}
 * </p>
 * <p>
 * Description: Promote action browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.07.2019 14:10
 */
@PlTO
public interface BCiPromoteActionBrowseViewOTO extends BCiBaseDataListOTO<BCiPromoteActionItemOTO> {


	/* Activity permissions */

	/**
	 * Indicates whether a new "promote action" can be created or not
	 *
	 * @return permission level for the "promote action" creation
	 */
	BCnPermissionLevel getPromoteActionCreationPermissionLevel();

	/**
	 * @return permission level for the promote action copying
	 */
	BCnPermissionLevel getPromoteActionCopyingPermissionLevel();

	/**
	 * @return permission level for exporting promote action list
	 */
	BCnPermissionLevel getPromoteActionExportListPermissionLevel();

}
