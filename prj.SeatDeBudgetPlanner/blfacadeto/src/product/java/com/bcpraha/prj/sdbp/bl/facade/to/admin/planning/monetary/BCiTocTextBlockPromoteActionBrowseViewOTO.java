package com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCiTocTextBlockPromoteActionItemOTO;

/**
 * <p>
 * Title: {@link BCiTocTextBlockPromoteActionBrowseViewOTO}
 * </p>
 * <p>
 * Description: TOC text block promote action browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 09.10.2023 14:07
 */
@PlTO
public interface BCiTocTextBlockPromoteActionBrowseViewOTO extends BCiBaseDataListOTO<BCiTocTextBlockPromoteActionItemOTO> {

	/* Activity permissions */

	/**
	 * @return permission level for exporting "toc text block promote action" list
	 */
	BCnPermissionLevel getTocTextBlockPromoteActionExportListPermissionLevel();

}
