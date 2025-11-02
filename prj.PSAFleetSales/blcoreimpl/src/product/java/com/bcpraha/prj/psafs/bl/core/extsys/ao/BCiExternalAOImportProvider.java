package com.bcpraha.prj.psafs.bl.core.extsys.ao;

import java.util.List;

import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalAOImportProvider}
 * </p>
 * <p>
 * Description: External AO import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.07.2018 9:45
 */
public interface BCiExternalAOImportProvider {

	/**
	 * Imports external data
	 *
	 * @param aMandant mandant
	 * @param aImportResult the import result
	 */
	void importExternalData(BCnMandant aMandant, BCiAOImportResult aImportResult);

	/**
	 * Execute after import operations
	 *
	 * @param aSessionUser the session user
	 * @param aMandant mandant
	 */
	void afterImport(BCiSessionUser aSessionUser, BCnMandant aMandant);

	/**
	 * Download external data
	 *
	 * @return name of imported files
	 */
	List<String> downloadExternalData();

	/**
	 * Execute after download operations
	 */
	void afterDownload();

}
