package com.bcpraha.prj.psafs.bl.core.extsys;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;

/**
 * <p>
 * Title: {@link BCiExternalSystemCoreService}
 * </p>
 * <p>
 * Description: External system core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 2. 4. 2014 11:31:40
 * @version $Rev$
 */
public interface BCiExternalSystemCoreService {

	/**
	 * Logs the external import/export operation
	 * 
	 * @param aExternalSystemId external system ID
	 * @param aUserId user ID
	 * @param aOperationType type of the operation [import|export]
	 * @param aDataExportType [optional] type of data export (if the operation is an export operation,
	 *        that is)
	 * @param aRecordCount number of processed records
	 * @param aDocumentId [optional] ID of the document that ought to be linked to this log
	 * @return ID of the external system log
	 */
	BCcDataId logExternalSystemOperation(
			BCcDataId aExternalSystemId,
			BCcDataId aUserId,
			BCnExternalSystemOperationType aOperationType,
			BCnExternalSystemDataExportType aDataExportType,
			int aRecordCount,
			BCcDataId aDocumentId);

}
