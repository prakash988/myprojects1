package com.bcpraha.prj.psafs.bl.core.extsys.fad;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiExternalFadExportScheduler}
 * </p>
 * <p>
 * Description: FAD export scheduler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.02.2023 13:06
 */
public interface BCiExternalFadExportScheduler {

	/**
	 * Schedules export
	 *
	 * @param aFinancialApprovalId financial approval id
	 */
	void scheduleFinancialApprovalExport(BCcDataId aFinancialApprovalId);

	/**
	 * Schedules export
	 *
	 * @param aFinancialApprovalDocumentId financial approval document id
	 */
	void scheduleFinancialApprovalDocumentExport(BCcDataId aFinancialApprovalDocumentId);

	/**
	 * Schedules export
	 *
	 * @param aFinancialApprovalAuthorizationId financial approval authorization id
	 */
	void scheduleFinancialApprovalAuthorizationExport(BCcDataId aFinancialApprovalAuthorizationId);

}
