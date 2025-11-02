package com.bcpraha.prj.hdsm.bl.core.reportarchiv;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;

/**
 * <p>
 * Title: {@link BCcReportArchivSecurityResolver}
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
 * @date 7/23/2019 8:41 AM
 */
@Service
public class BCcReportArchivSecurityResolver extends BCcCommonSecurityResolver<BCnReportArchivSecurityAction> implements
		BCiReportArchivSecurityResolver {
	/**
	 * Resolves permission level for the Report Archiv list viewing
	 *
	 * @param aSessionBenutzer Session user
	 * @return permission level for the Report Archiv list viewing
	 */
	@Override
	public BCnPermissionLevel resolveReportArchivListViewingPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnReportArchivSecurityAction.VIEW_REPORT_ARCHIV_LIST);
	}

	/**
	 * Resolves permission level for the Report Archiv list exporting
	 *
	 * @param aSessionBenutzer Session user
	 * @return permission level for the Report Archiv exporting
	 */
	@Override
	public BCnPermissionLevel resolveReportArchivListExportPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnReportArchivSecurityAction.EXPORT_REPORT_ARCHIV);
	}

	@Override
	public BCnPermissionLevel resolveReportArchivPortletPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnReportArchivSecurityAction.VIEW_REPORT_ARCHIV_PORTLET);
	}

	@Override
	public Class<BCnReportArchivSecurityAction> getSecurityActionClass() {
		return BCnReportArchivSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionBenutzer aBCiSessionBenutzer, Long aLong, BCnReportArchivSecurityAction aBCnReportArchivSecurityAction) {
		return null;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionBenutzer aBCiSessionBenutzer, BCnReportArchivSecurityAction aBCnReportArchivSecurityAction) {
		if (BCnReportArchivSecurityAction.VIEW_REPORT_ARCHIV_LIST.equals(aBCnReportArchivSecurityAction)) {
			return resolveReportArchivListExportPermissionLevel(aBCiSessionBenutzer);
		} else if (BCnReportArchivSecurityAction.EXPORT_REPORT_ARCHIV.equals(aBCnReportArchivSecurityAction)) {
			return resolveReportArchivListExportPermissionLevel(aBCiSessionBenutzer);
		} else if (BCnReportArchivSecurityAction.VIEW_REPORT_ARCHIV_PORTLET.equals(aBCnReportArchivSecurityAction)) {
			return resolveReportArchivListExportPermissionLevel(aBCiSessionBenutzer);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aBCnReportArchivSecurityAction + "]!");
		}
	}

}
