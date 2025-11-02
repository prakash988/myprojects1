package com.bcpraha.prj.hdsm.common.to.planer.fbcvfwplaner.browse;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiFbcVfwPlanerBrowseViewOTO}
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
 * @author tomas.vinkler
 * @date 14/10/21 11:40
 */
@PlTO
public interface BCiFbcVfwPlanerBrowseViewOTO extends BCiBaseDataListOTO<BCiFbcVfwPlanerBrowseViewItemOTO> {

	/* Action permissions */

	/**
	 * Indicates whether a list of users can be exported
	 *
	 * @return permission level for the user list exporting
	 */
	BCnPermissionLevel getPlanerListExportPermissionLevel();

	/**
	 * Indicate whether a FBC report can be started manually
	 *
	 * @return permission level for manual FBC planer Report
	 */
	BCnPermissionLevel getFbcPlanerManualReportPermissionLevel();
}
