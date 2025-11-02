package com.bcpraha.prj.psafs.bl.core.extsys;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnExternalSystemSecurityAction}
 * </p>
 * <p>
 * Description: External System Security Action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 04.10.2019 9:41
 */
public enum BCnExternalSystemSecurityAction implements BCiSecurityAction {

	SCHEDULE_EXTERNAL_SYSTEM_DATA_EXPORT,
	SCHEDULE_EXTERNAL_IFDB_INIT_DATA_EXPORT,
	SCHEDULE_EXTERNAL_FAD_INIT_DATA_EXPORT,
	VIEW_EXTERNAL_SYSTEM_LOG_LIST,
	EXPORT_EXTERNAL_SYSTEM_LOG_LIST,
	DOWNLOAD_EXTERNAL_SYSTEM_LOG_DOCUMENT,
	UPDATE_EXTERNAL_ARCAD_DATA,
	IMPORT_EXTERNAL_ARCAD_DATA,
	IMPORT_EXTERNAL_GEOS_DATA,
	IMPORT_EXTERNAL_FPC_DATA,
	IMPORT_EXTERNAL_CRONOS_DATA,
	IMPORT_EXTERNAL_ISIS_DATA,
	EXPORT_EXTERNAL_IFDB_DATA,
	EXPORT_EXTERNAL_RECLID_DATA,
	EXPORT_EXTERNAL_FT_DATA,
	EXPORT_EXTERNAL_FAD_DATA,
	IMPORT_EXTERNAL_FAD_DATA,
	EXPORT_EXTERNAL_DIALOG_DATA,
	EXPORT_EXTERNAL_C1ST_DATA,
	EXPORT_EXTERNAL_C1ST_INIT_DATA

}
