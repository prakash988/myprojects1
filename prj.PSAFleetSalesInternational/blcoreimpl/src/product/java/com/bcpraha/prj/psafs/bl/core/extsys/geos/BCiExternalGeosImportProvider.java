package com.bcpraha.prj.psafs.bl.core.extsys.geos;

import java.io.InputStream;
import java.util.Collection;

import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportInitConfiguration;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportLogCommand;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalGeosImportProvider}
 * </p>
 * <p>
 * Description: External geos import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.10.2020 16:58
 */
public interface BCiExternalGeosImportProvider {

	/**
	 * Creates geos import init configuration
	 *
	 * @param aSessionUser the session user
	 * @return init configuration
	 */
	BCiExternalImportInitConfiguration<BCiExternalGeosImportResult> resolveImportInitConfiguration(BCiSessionUser aSessionUser);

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
			InputStream aInputStream, BCiProgressHolder aProgressHolder,
			BCiExternalImportLogCommand<BCiExternalGeosImportResult> aExternalSystemLogCommand,
			BCiExternalGeosImportResult aImportResult)
			throws Exception;

	/**
	 * Executes after import operations
	 *
	 * @param aSessionUser the session user
	 * @param aGeosImportResult import result
	 */
	void afterImport(BCiSessionUser aSessionUser, Collection<BCiExternalGeosImportResult> aGeosImportResult);

}
