package com.bcpraha.prj.hdsm.bl.core.reportarchiv;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;

/**
 * <p>
 * Title: {@link BCiReportArchivSecurityResolver}
 * </p>
 * <p>
 * Description: Report Archiv security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/23/2019 8:32 AM
 */
public interface BCiReportArchivSecurityResolver extends BCiCommonSecurityResolver<BCnReportArchivSecurityAction> {


	/**
	 * Resolves permission level for the Report Archiv list viewing
	 *
	 * @param aSessionUser Session user
	 * @return permission level for the Report Archiv list viewing
	 */
	BCnPermissionLevel resolveReportArchivListViewingPermissionLevel(BCiSessionBenutzer aSessionUser);

	/**
	 * Resolves permission level for the Report Archiv list exporting
	 *
	 * @param aSessionBenutzer Session user
	 * @return permission level for the Report Archiv exporting
	 */
	BCnPermissionLevel resolveReportArchivListExportPermissionLevel(BCiSessionBenutzer aSessionBenutzer);

	/**
	 * Resolves permission level for the Report Archiv portlet viewing
	 *
	 * @param aSessionBenutzer Session user
	 * @return permission level for the Report Archiv portlet viewing
	 */
	BCnPermissionLevel resolveReportArchivPortletPermissionLevel(BCiSessionBenutzer aSessionBenutzer);
}
