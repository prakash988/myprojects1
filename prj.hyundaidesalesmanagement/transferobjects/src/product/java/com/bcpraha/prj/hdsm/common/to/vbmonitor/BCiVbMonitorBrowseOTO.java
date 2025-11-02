package com.bcpraha.prj.hdsm.common.to.vbmonitor;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiVbMonitorBrowseOTO}
 * </p>
 * <p>
 * Description: VB-Monitor Browse OTO object responsible for holding all List of VB-Monitor items
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/15/2019 2:53 PM
 */
@PlTO
public interface BCiVbMonitorBrowseOTO extends BCiBaseDataListOTO<BCiVbMonitorBrowseItemOTO> {

	/**
	 * Indicates whether a list of VbMonitor haendler can be exported
	 *
	 * @return permission level for the user list exporting
	 */
	BCnPermissionLevel getVbMonitorListExportPermissionLevel();
}
