package com.bcpraha.prj.sdbp.bl.core.extsys;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcExternalSystemSecurityResolver}
 * </p>
 * <p>
 * Description: The external system security resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/25/2021 9:49 AM
 */
@Service
public class BCcExternalSystemSecurityResolver extends BCcCommonSecurityResolver<BCnExternalSystemSecurityAction> implements
		BCiExternalSystemSecurityResolver {

	@Override
	public Class<BCnExternalSystemSecurityAction> getSecurityActionClass() {
		return BCnExternalSystemSecurityAction.class;
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aDataId,
			BCnExternalSystemSecurityAction aSecurityAction) {
		throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
	}

	@Override
	public BCnPermissionLevel resolvePermissionLevel(BCiSessionUser aSessionUser, BCnExternalSystemSecurityAction aSecurityAction) {
		if (BCnExternalSystemSecurityAction.IMPORT_DWH_DATA.equals(aSecurityAction)) {
			return resolveDwhDataImportPermissionLevel(aSessionUser);
		}
		else {
			throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
		}
	}

	@Override
	public BCnPermissionLevel resolveDwhDataImportPermissionLevel(BCiSessionUser aSessionUser) {

		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(aSessionUser, BCnExternalSystemSecurityAction.IMPORT_DWH_DATA);
		return permissionLevel;
	}

	@Override
	public BCnPermissionLevel resolveExternalSystemLogDocumentDownloadingPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcDataId aExternalSystemLogId) {
		BCnPermissionLevel permissionLevel = resolveBasicPermissionLevel(
				aSessionUser,
				BCnExternalSystemSecurityAction.DOWNLOAD_EXTERNAL_SYSTEM_LOG_DOCUMENT);
		return permissionLevel;
	}
}
