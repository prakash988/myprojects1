package com.bcpraha.prj.hdsm.common.to.planer.vfwplaner.browse;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiVfwPlanerBrowseViewOTO}
 * </p>
 * <p>
 * Description: Haendler browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Miroslav Valcicak
 * @date 2/1/19 10:40 AM
 */
@PlTO
public interface BCiVfwPlanerBrowseViewOTO extends BCiBaseDataListOTO<BCiVfwPlanerBrowseViewItemOTO> {

	/* Action permissions */

	/**
	 * Indicates whether a list of users can be exported
	 *
	 * @return permission level for the user list exporting
	 */
	BCnPermissionLevel getPlanerListExportPermissionLevel();

	/**
	 * Indicate whether a VFW report can be started manually
	 *
	 * @return permission level for manual VFW planer Report
	 */
	BCnPermissionLevel getVfwPlanerManualReportPermissionLevel();
}
