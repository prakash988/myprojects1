package com.bcpraha.prj.sdsc.bl.facade.to.competition.ranking;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.competition.ranking.BCiDistrictRankingItemOTO;

/**
 * <p>
 * Title: {@link BCiDistrictRankingBrowseViewOTO}
 * </p>
 * <p>
 * Description: District ranking browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.12.2018 11:35
 */
@PlTO
public interface BCiDistrictRankingBrowseViewOTO extends BCiBaseDataListOTO<BCiDistrictRankingItemOTO> {

	/* Action permissions */

	/**
	 * Indicates whether a district ranking list can be exported
	 *
	 * @return permission level for the district list export
	 */
	BCnPermissionLevel getDistrictRankingListExportPermissionLevel();

}
