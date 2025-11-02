package com.bcpraha.prj.hdsm.common.to.meinefzg;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiMeineFzgBrowseOTO}
 * </p>
 * <p>
 * Description: Meine fahrzeuge browse OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 04.12.2019 09:40:12
 */
@PlTO
public interface BCiMeineFzgBrowseOTO extends BCiBaseDataListOTO<BCiMeineFzgBrowseItemOTO> {

	/**
	 * Indicates whether a list of users can be exported
	 *
	 * @return permission level for the user list exporting
	 */
	BCnPermissionLevel getMeineFzgListExportPermissionLevel();

}
