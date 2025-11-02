package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCiPromoteActionVersionItemOTO;

/**
 * <p>
 * Title: {@link BCiPromoteActionVersionBrowseViewOTO}
 * </p>
 * <p>
 * Description: Promote action browse planning version view OTO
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
public interface BCiPromoteActionVersionBrowseViewOTO extends BCiBaseDataListOTO<BCiPromoteActionVersionItemOTO> {


	/* Activity permissions */

	/**
	 * @return permission level for exporting promote action list
	 */
	BCnPermissionLevel getPromoteActionVersionExportListPermissionLevel();

}
