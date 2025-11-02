package com.bcpraha.prj.psafs.bl.core.extsys.fad;

import java.io.File;
import java.util.function.Consumer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonImportProvider;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalFadFinancialApprovalDocumentImportProvider}
 * </p>
 * <p>
 * Description: external fad import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 29.03.2023 13:07
 */
public interface BCiExternalFadFinancialApprovalDocumentImportProvider extends BCiExternalCommonImportProvider {

	/**
	 * Imports data
	 *
	 * @param aSessionUser session user
	 * @param aRoot root
	 * @param aImportResult import result
	 * @param aUpdateExternalSystemImportLog update external system import log
	 * @param aProcessTask process task
	 */
	void importData(
			BCiSessionUser aSessionUser,
			File aRoot,
			BCiExternalFadImportResult aImportResult,
			Consumer<BCiExternalFadImportResult> aUpdateExternalSystemImportLog,
			BCcProcessTask<BCcDataId> aProcessTask);

	/**
	 * Executes after import operations
	 *
	 * @param aSessionUser the session user
	 * @param aImportResult the import result
	 * @param aProcessTask process task
	 */
	void afterImport(BCiSessionUser aSessionUser, BCiExternalFadImportResult aImportResult, BCcProcessTask<BCcDataId> aProcessTask);
}
