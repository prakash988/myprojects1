package com.bcpraha.prj.hdsm.bl.core.reportarchiv;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnReportArchivSecurityAction}
 * </p>
 * <p>
 * Description: Report Archiv security action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/23/2019 8:31 AM
 */
public enum BCnReportArchivSecurityAction implements BCiSecurityAction {
	VIEW_REPORT_ARCHIV_LIST,
	VIEW_REPORT_ARCHIV_PORTLET,
	EXPORT_REPORT_ARCHIV
}
