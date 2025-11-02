package com.bcpraha.prj.sdbp.bl.core.extsys;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnExternalSystemSecurityAction}
 * </p>
 * <p>
 * Description: The external system data security action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/25/2021 9:33 AM
 */
public enum BCnExternalSystemSecurityAction implements BCiSecurityAction {

	IMPORT_DWH_DATA,

	DOWNLOAD_EXTERNAL_SYSTEM_LOG_DOCUMENT
}
