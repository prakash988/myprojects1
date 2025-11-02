package com.bcpraha.prj.hdsm.common.to.planer.vfwfillialenplaner.browse;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiVfwFillialenPlanerBrowseViewOTO}
 * </p>
 * <p>
 * Description: Vfw Fillialen Planer Browse View data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 18-02-2022 10:50
 */
@PlTO
public interface BCiVfwFillialenPlanerBrowseViewOTO extends BCiBaseDataListOTO<BCiVfwFillialenPlanerBrowseViewItemOTO> {
	/* Action permissions */

	/**
	 * Indicates whether a list of users can be exported
	 *
	 * @return permission level for the user list exporting
	 */
	BCnPermissionLevel getPlanerListExportPermissionLevel();

	/**
	 * Indicate whether a VFW Fillialen planer report can be started manually
	 *
	 * @return permission level for manual VFW Fillialen planer Report
	 */
	BCnPermissionLevel getVfwFillialenPlanerManualReportPermissionLevel();
}
