package com.bcpraha.prj.hdsm.bl.core.vbmonitor;

import org.springframework.stereotype.Service;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;

/**
 * <p>
 * Title: {@link BCcVbMonitorSecurityResolver}
 * </p>
 * <p>
 * Description: VB-Monitor security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/16/2019 8:47 AM
 */
@Service
public class BCcVbMonitorSecurityResolver extends BCcCommonSecurityResolver<BCnVbMonitorSecurityAction> implements BCiVbMonitorSecurityResolver {

	@Override
	public Class<BCnVbMonitorSecurityAction> getSecurityActionClass() {
		return BCnVbMonitorSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionBenutzer aSessionUser, Long aLong, BCnVbMonitorSecurityAction aBCnVbMonitorSecurityAction) {
		return null;
	}

	@Override
	public BCnPermissionLevel resolveVbMonitorListViewingPermissionLevel(BCiSessionBenutzer aBCiSessionBenutzer) {
		return resolveBasicPermissionLevel(aBCiSessionBenutzer, BCnVbMonitorSecurityAction.VIEW_VB_MONITOR_LIST);
	}

	@Override
	public BCnPermissionLevel resolveVbMonitorBrowseListExportPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnVbMonitorSecurityAction.EXPORT_VB_MONITOR_LIST);
	}

	@Override
	public BCnPermissionLevel resolveVbMonitorViewIhreEinstufungPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnVbMonitorSecurityAction.VIEW_IHRE_EINSTUFUNG);
	}

	/**
	 * Resolve VB monitor modify JVZ permission Level
	 *
	 * @param aSessionBenutzer Session user
	 * @return permission level for modify JVZ permission level
	 */
	@Override
	public BCnPermissionLevel resolveVbMonitorModifyJvzPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
		return resolveBasicPermissionLevel(aSessionBenutzer, BCnVbMonitorSecurityAction.MODIFY_JVZ);
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionBenutzer aBCiSessionBenutzer, BCnVbMonitorSecurityAction aBCnVbMonitorSecurityAction) {
		if (BCnVbMonitorSecurityAction.VIEW_VB_MONITOR_LIST.equals(aBCnVbMonitorSecurityAction)) {
			return resolveVbMonitorListViewingPermissionLevel(aBCiSessionBenutzer);
		} else if (BCnVbMonitorSecurityAction.EXPORT_VB_MONITOR_LIST.equals(aBCnVbMonitorSecurityAction)) {
			return resolveVbMonitorBrowseListExportPermissionLevel(aBCiSessionBenutzer);
		} else if (BCnVbMonitorSecurityAction.VIEW_IHRE_EINSTUFUNG.equals(aBCnVbMonitorSecurityAction)) {
			return resolveVbMonitorViewIhreEinstufungPermissionLevel(aBCiSessionBenutzer);
		} else if (BCnVbMonitorSecurityAction.MODIFY_JVZ.equals(aBCnVbMonitorSecurityAction)) {
			return resolveVbMonitorViewIhreEinstufungPermissionLevel(aBCiSessionBenutzer);
		} else {
			throw new IllegalArgumentException("Unknown security action [" + aBCnVbMonitorSecurityAction + "]!");
		}
	}
}
