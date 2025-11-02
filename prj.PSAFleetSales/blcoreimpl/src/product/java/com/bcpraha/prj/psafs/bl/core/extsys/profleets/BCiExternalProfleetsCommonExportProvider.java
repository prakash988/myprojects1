package com.bcpraha.prj.psafs.bl.core.extsys.profleets;

import java.io.OutputStream;
import java.util.Collection;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiExternalProfleetsCommonExportProvider}
 * </p>
 * <p>
 * Description: External profleets common data provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.05.2018 12:26
 */
public interface BCiExternalProfleetsCommonExportProvider {

	/**
	 * Exports data to file
	 *
	 * @param aOutputStream output stream
	 * @param aDataIdCollection the collection of data ids
	 * @param aExportContextHolder export data id holder
	 * @param aExternalSystemLogId the identifier of the external system log
	 * @throws Exception e
	 */
	void exportData(
			OutputStream aOutputStream,
			Collection<BCcDataId> aDataIdCollection,
			BCiExportContextHolder aExportContextHolder,
			BCcDataId aExternalSystemLogId)
			throws Exception;

	/**
	 * Perform rollback of exported data
	 *
	 * @param aExternalSystemLogId the identifier of the external system log
	 */
	void performExportRollback(BCcDataId aExternalSystemLogId);

}
