package com.bcpraha.prj.psafs.bl.facade.to.protocol.scoring;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.protocol.scoring.BCiScoringGroupItemOTO;

/**
 * <p>
 * Title: {@link BCiScoringGroupBrowseViewOTO}
 * </p>
 * <p>
 * Description: Scoring group browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 13.07.2023 9:50
 */
@PlTO
public interface BCiScoringGroupBrowseViewOTO extends BCiBaseDataListOTO<BCiScoringGroupItemOTO> {

	/* Action securities */

	/**
	 * @return the permission level for the scoring group creation
	 */
	BCnPermissionLevel getScoringGroupCreationPermissionLevel();

	/**
	 * @return the permission level for the scoring group list exporting
	 */
	BCnPermissionLevel getScoringGroupListExportPermissionLevel();
}