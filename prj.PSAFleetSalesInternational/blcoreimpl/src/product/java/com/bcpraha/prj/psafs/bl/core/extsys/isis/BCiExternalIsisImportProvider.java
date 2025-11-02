package com.bcpraha.prj.psafs.bl.core.extsys.isis;

import java.io.InputStream;

import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportInitConfiguration;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportLogCommand;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalIsisImportProvider}
 * </p>
 * <p>
 * Description: External isis import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/30/2022 3:18 PM
 */
public interface BCiExternalIsisImportProvider {

	/**
	 * Creates isis import init configuration
	 *
	 * @return init configuration
	 */
	BCiExternalImportInitConfiguration<BCiExternalIsisImportResult> resolveImportInitConfiguration();

	/**
	 * Imports data
	 *
	 * @param aSessionUser session user
	 * @param aExternalSystemConfigurationResolver system configuration resolver
	 * @param aInputStream input stream
	 * @param aProgressHolder progress holder
	 * @param aExternalSystemLogCommand log command
	 * @param aImportResult import result
	 * @throws Exception the exception
	 */
	void importData(
			BCiSessionUser aSessionUser,
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			InputStream aInputStream,
			BCiProgressHolder aProgressHolder,
			BCiExternalImportLogCommand<BCiExternalIsisImportResult> aExternalSystemLogCommand,
			BCiExternalIsisImportResult aImportResult)
			throws Exception;

	/**
	 * Executes after import operations
	 *
	 * @param aSessionUser the session user
	 * @param aIsisImportResult import result
	 */
	void afterImport(BCiSessionUser aSessionUser, BCiExternalIsisImportResult aIsisImportResult);
}
