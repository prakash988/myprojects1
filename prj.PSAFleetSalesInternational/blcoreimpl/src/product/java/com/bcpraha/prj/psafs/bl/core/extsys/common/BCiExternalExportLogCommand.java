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
 * @version $Rev$
 * @date 4. 4. 2014 10:59:59
 */
@FunctionalInterface
public interface BCiExternalExportLogCommand {

	/**
	 * @param aUserId user id
	 * @param aOperationType operation type
	 * @param aDataExportType export type
	 * @param aRecordCount record count
	 * @param aDocumentId document id
	 * @return log id
	 */
	BCcDataId logExport(
			BCcDataId aUserId,
			BCnExternalSystemOperationType aOperationType,
			BCnExternalSystemDataExportType aDataExportType,
			int aRecordCount,
			BCcDataId aDocumentId);

}
