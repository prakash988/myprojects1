package com.bcpraha.prj.hdsm.common.to.planer.lwplaner.browse;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiLwPlanerBrowseViewOTO}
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
 * @author Richard Lipka
 * @date 6/3/19 14:00 PM
 */
@PlTO
public interface BCiLwPlanerBrowseViewOTO extends BCiBaseDataListOTO<BCiLwPlanerBrowseViewItemOTO> {

	/* Action permissions */

	/**
	 * Indicates whether a LW planer list can be exported
	 *
	 * @return permission level for the LW planer list exporting
	 */
	BCnPermissionLevel getPlanerListExportPermissionLevel();

	/**
	 * Indicate whether a LW report can be started manually
	 *
	 * @return permission level for manual LW planer Report
	 */
	BCnPermissionLevel getLwPlanerManualReportPermissionLevel();
}
