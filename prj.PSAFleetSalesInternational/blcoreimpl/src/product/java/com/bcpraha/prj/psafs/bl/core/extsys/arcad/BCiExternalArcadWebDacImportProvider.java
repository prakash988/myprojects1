package com.bcpraha.prj.psafs.bl.core.extsys.arcad;

import java.io.InputStream;

import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportInitConfiguration;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportLogCommand;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResult;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportResultContext;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalArcadWebDacImportProvider}
 * </p>
 * <p>
 * Description: BCiExternalArcadWebDacImportProvider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 02.02.2023 11:13
 */
public interface BCiExternalArcadWebDacImportProvider {

	/**
	 * Creates geos import init configuration
	 *
	 * @return init configuration
	 */
	BCiExternalImportInitConfiguration<BCiExternalImportResult<BCiExternalImportResultContext>> resolveImportInitConfiguration();

	/**
	 * Imports data
	 *
	 * @param aSessionUser session user
	 * @param aExternalSystemConfigurationResolver system configuration resolver
	 * @param aInputStream input stream
	 * @param aProgressHolder progress holder
	 * @param aExternalSystemLogCommand log command
	 * @param aImportResult import result
	 * @throws Exception e
	 */
	void importData(
			BCiSessionUser aSessionUser,
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			InputStream aInputStream,
			BCiProgressHolder aProgressHolder,
			BCiExternalImportLogCommand<BCiExternalImportResult<BCiExternalImportResultContext>> aExternalSystemLogCommand,
			BCiExternalImportResult<BCiExternalImportResultContext> aImportResult) throws Exception;

	/**
	 * Executes after import operations
	 *
	 * @param aSessionUser the session user
	 * @param aImportResult import result
	 */
	void afterImport(BCiSessionUser aSessionUser, BCiExternalImportResult<BCiExternalImportResultContext> aImportResult);
}
