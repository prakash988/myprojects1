package com.bcpraha.prj.psafs.bl.core.extsys.common;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;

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
 * @date 4. 4. 2014 10:59:59
 * @version $Rev$
 */
public interface BCiExternalExportLogCommand {

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalSystemCoreService#logExternalSystemOperation(BCcDataId, BCcDataId, BCnExternalSystemOperationType, BCnExternalSystemDataExportType, int, BCcDataId)
	 */
	BCcDataId logExport(
			BCcDataId aExternalSystemId,
			BCcDataId aUserId,
			BCnExternalSystemOperationType aOperationType,
			BCnExternalSystemDataExportType aDataExportType,
			int aRecordCount,
			BCcDataId aDocumentId);
}
