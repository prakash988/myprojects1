package com.bcpraha.prj.psafs.bl.core.extsys.cronos;

import java.io.InputStream;
import java.util.Collection;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportInitConfiguration;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportLogCommand;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalCronosImportProvider}
 * </p>
 * <p>
 * Description: External cronos C39 import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.02.2021 14:00
 */
public interface BCiExternalCronosImportProvider {

	/**
	 * Creates cronos import init configuration
	 *
	 * @return init configuration
	 */
	BCiExternalImportInitConfiguration<BCiExternalCronosImportResult> resolveImportInitConfiguration();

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
			BCiExternalImportLogCommand<BCiExternalCronosImportResult> aExternalSystemLogCommand,
			BCiExternalCronosImportResult aImportResult)
			throws Exception;

	/**
	 * Executes after import operations
	 *
	 * @param aSessionUser the session user
	 * @param aMarketMandantId the market mandant id
	 * @param aExternalSystemLogIdCollection import result
	 */
	void afterImport(
			BCiSessionUser aSessionUser,
			BCcDataId aMarketMandantId,
			Collection<BCcDataId> aExternalSystemLogIdCollection);

}
