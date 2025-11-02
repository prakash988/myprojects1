package com.bcpraha.prj.hdsm.common.to.haendler;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.common.to.admin.BCiBenutzerBrowseViewItemOTO;

/**
 * <p>
 * Title: {@link BCiHaendlerBrowseViewOTO}
 * </p>
 * <p>
 * Description: BCiHaendlerBrowseViewOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 7/16/2020 2:14 PM
 */
@PlTO
public interface BCiHaendlerBrowseViewOTO  extends BCiBaseDataListOTO<BCiHaendlerBrowseViewItemOTO> {

	/**
	 * Indicates whether a list of haendlers can be exported
	 *
	 * @return permission level for the user list exporting
	 */
	BCnPermissionLevel getHaendlerListExportPermissionLevel();
}
