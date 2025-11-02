package com.bcpraha.prj.psafs.bl.core.extsys.fpc;

import java.io.InputStream;
import java.util.Collection;
import java.util.function.Supplier;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportInitConfiguration;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportLogCommand;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalFpcImportProvider}
 * </p>
 * <p>
 * Description: FPC import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.01.2023 13:27
 */
public interface BCiExternalFpcImportProvider {

	/**
	 * Creates cronos import init configuration
	 *
	 * @return init configuration
	 */
	BCiExternalImportInitConfiguration<BCiExternalFpcImportResult> resolveImportInitConfiguration();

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
			BCiExternalImportLogCommand<BCiExternalFpcImportResult> aExternalSystemLogCommand,
			BCiExternalFpcImportResult aImportResult)
			throws Exception;

	/**
	 * Executes after import operations
	 *
	 * @param aSessionUser the session user
	 * @param aExternalSystemId external system id
	 * @param aFpcImportResultCollection import result
	 * @param aExternalSystemLogProvider the external system log provider
	 */
	void afterImport(
			BCiSessionUser aSessionUser,
			BCcDataId aExternalSystemId,
			Collection<BCiExternalFpcImportResult> aFpcImportResultCollection,
			Supplier<BCcDataId> aExternalSystemLogProvider);

}
