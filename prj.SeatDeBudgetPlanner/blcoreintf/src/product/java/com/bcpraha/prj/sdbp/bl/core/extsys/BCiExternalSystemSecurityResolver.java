package com.bcpraha.prj.sdbp.bl.core.extsys;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdbp.bl.core.common.BCiCommonSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalSystemSecurityResolver}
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
 * @date 8/25/2021 9:46 AM
 */
public interface BCiExternalSystemSecurityResolver extends BCiCommonSecurityResolver<BCnExternalSystemSecurityAction> {

	/**
	 * Resolves permission level for DWH data import running
	 *
	 * @param aSessionUser Session user
	 * @return permission level for DWH data import running
	 */
	BCnPermissionLevel resolveDwhDataImportPermissionLevel(BCiSessionUser aSessionUser);

	/**
	 * Resolves permission level for baseline budget document downloading
	 *
	 * @param aSessionUser Session user
	 * @param aExternalSystemLogId identifier of the external system log
	 * @return permission level for baseline budget document downloading
	 */
	BCnPermissionLevel resolveExternalSystemLogDocumentDownloadingPermissionLevel(BCiSessionUser aSessionUser, BCcDataId aExternalSystemLogId);

}
