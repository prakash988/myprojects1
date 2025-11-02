package com.bcpraha.prj.sdsc.bl.facade.to.participation;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.participation.BCiUserItemOTO;

/**
 * <p>
 * Title: {@link BCiUserBrowseViewOTO}
 * </p>
 * <p>
 * Description: User browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.02.2019 15:20
 */
@PlTO
public interface BCiUserBrowseViewOTO extends BCiBaseDataListOTO<BCiUserItemOTO> {

	/* Action permissions */

	/**
	 * Indicates whether a user list can be exported
	 *
	 * @return permission level for the user list export
	 */
	BCnPermissionLevel getUserListExportPermissionLevel();

}
