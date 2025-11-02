package com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring.kpi;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.protocol.scoring.BCiScoringKpiValueItemOTO;

/**
 * <p>
 * Title: {@link BCiScoringKpiValueBrowseViewOTO}
 * </p>
 * <p>
 * Description: scoring kpi value browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 9/1/2020 4:19 PM
 */
@PlTO
public interface BCiScoringKpiValueBrowseViewOTO extends BCiBaseDataListOTO<BCiScoringKpiValueItemOTO> {

	/* Action securities */

	/**
	 * Indicates whether a kpi value can be created or not
	 *
	 * @return permission level for the kpi value creation
	 */
	BCnPermissionLevel getKpiValueCreationPermissionLevel();

	/**
	 * @return the permission level for the kpi value list exporting
	 */
	BCnPermissionLevel getKpiValueListExportPermissionLevel();
}
