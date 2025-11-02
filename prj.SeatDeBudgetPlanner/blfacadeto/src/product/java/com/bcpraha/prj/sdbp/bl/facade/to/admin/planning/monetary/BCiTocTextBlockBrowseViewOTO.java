package com.bcpraha.prj.sdbp.bl.facade.to.admin.planning.monetary;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCiTocTextBlockItemOTO;

/**
 * <p>
 * Title: {@link BCiTocTextBlockBrowseViewOTO}
 * </p>
 * <p>
 * Description: TOC text block browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.08.2022 12:27
 */
@PlTO
public interface BCiTocTextBlockBrowseViewOTO extends BCiBaseDataListOTO<BCiTocTextBlockItemOTO> {

	/* Activity permissions */

	/**
	 * Indicates whether a new "toc text block" can be created or not
	 *
	 * @return permission level for the "toc text block" creation
	 */
	BCnPermissionLevel getTocTextBlockCreationPermissionLevel();

	/**
	 * @return permission level for exporting "toc text block" list
	 */
	BCnPermissionLevel getTocTextBlockExportListPermissionLevel();

}
