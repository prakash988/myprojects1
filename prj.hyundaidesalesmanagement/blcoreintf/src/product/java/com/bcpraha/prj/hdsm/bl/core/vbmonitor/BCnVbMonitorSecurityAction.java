package com.bcpraha.prj.hdsm.bl.core.vbmonitor;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnVbMonitorSecurityAction}
 * </p>
 * <p>
 * Description: VB-Monitor security action enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/16/2019 8:41 AM
 */
public enum BCnVbMonitorSecurityAction implements BCiSecurityAction {
	VIEW_VB_MONITOR_LIST,
	EXPORT_VB_MONITOR_LIST,
	VIEW_IHRE_EINSTUFUNG,
	MODIFY_JVZ
}
