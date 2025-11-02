package com.bcpraha.prj.sdbp.bl.core.extsys;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.extsys.BCnExternalSystemOperationType;

/**
 * <p>
 * Title: {@link BCiExternalSystemCoreService}
 * </p>
 * <p>
 * Description: External system core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/25/2021 7:23 AM
 */
public interface BCiExternalSystemCoreService {

	/**
	 * Logs the external import/export operation
	 *
	 * @param aExternalSystemId external system ID
	 * @param aUserId user ID
	 * @param aOperationType type of the operation [import|export]
	 * @param aOperationResult the result of the operation
	 * @param aDocumentId [optional] ID of the document that ought to be linked to this log
	 * @return ID of the external system log
	 */
	BCcDataId logExternalSystemOperation(
			BCcDataId aExternalSystemId,
			BCcDataId aUserId,
			BCnExternalSystemOperationType aOperationType,
			String aOperationResult,
			BCcDataId aDocumentId);

	/**
	 * Updates external system log with the given operation result
	 *
	 * @param aExternalSystemLogId external system log ID
	 * @param aOperationResult operation result
	 * @param aOperationUserFriendlyResult operation user friendly result
	 */
	void updateExternalSystemLog(BCcDataId aExternalSystemLogId, String aOperationResult, String aOperationUserFriendlyResult);

	/**
	 * Counts processed cars.
	 *
	 * @param aExternalSystemLogId external system log ID
	 * @return processed car count
	 */
	Long countProcessedCars(BCcDataId aExternalSystemLogId);
}
