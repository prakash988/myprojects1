package com.bcpraha.prj.psafs.bl.facade.to.admin;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelHistoryItemOTO;

/**
 * <p>
 * Title: {@link BCiCarModelHistoryBrowseViewOTO}
 * </p>
 * <p>
 * Description: car model history browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 5/24/2021 9:19 AM
 */
@PlTO
public interface BCiCarModelHistoryBrowseViewOTO extends BCiBaseDataListOTO<BCiCarModelHistoryItemOTO> {

	/**
	 * Indicates whether a list of car model history can be exported
	 *
	 * @return permission level for the car model history list exporting
	 */
	BCnPermissionLevel getCarModelHistoryListExportPermissionLevel();

}
