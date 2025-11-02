package com.bcpraha.prj.hdsm.bl.core.extsys.common;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.hdsm.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.hdsm.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.hdsm.bl.core.extsys.BCiExternalSystemCoreService;

/**
 * <p>
 * Title: {@link BCiExternalExportLogCommand}
 * </p>
 * <p>
 * Description: Export log command
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 4. 4. 2014 10:59:59
 */
public interface BCiExternalExportLogCommand {

	/**
	 * {@inheritDoc}
	 *
	 * @see {@link BCiExternalSystemCoreService#logExternalSystemOperation(BCcDataId, BCcDataId, BCnExternalSystemOperationType, BCnExternalSystemDataExportType, int, BCcDataId)}
	 */
	Long logExport(
			Long aExternalSystemId,
			Long aUserId,
			BCnExternalSystemOperationType aOperationType,
			BCnExternalSystemDataExportType aDataExportType,
			int aRecordCount,
			Long aDocumentId);
}
