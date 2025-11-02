package com.bcpraha.prj.psafs.bl.core.extsys.arcad;

import java.io.InputStream;

import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonImportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportInitConfiguration;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalImportLogCommand;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSystemConfigurationResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalArcadActorImportProvider}
 * </p>
 * <p>
 * Description: External arcad import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 9. 12. 2013 10:14:44
 */
public interface BCiExternalArcadActorImportProvider extends BCiExternalCommonImportProvider {

	/**
	 * Creates geos import init configuration
	 *
	 * @return init configuration
	 */
	BCiExternalImportInitConfiguration<BCiExternalArcadActorImportResult> resolveImportInitConfiguration();

	/**
	 * Imports data
	 *
	 * @param aSessionUser session user
	 * @param aExternalSystemConfigurationResolver system configuration resolver
	 * @param aInputStream input stream
	 * @param aProgressHolder progress holder
	 * @param aExternalSystemLogCommand external system log command
	 * @param aImportResult import result
	 */
	void importData(
			BCiSessionUser aSessionUser,
			BCiExternalSystemConfigurationResolver aExternalSystemConfigurationResolver,
			InputStream aInputStream,
			BCiProgressHolder aProgressHolder,
			BCiExternalImportLogCommand<BCiExternalArcadActorImportResult> aExternalSystemLogCommand,
			BCiExternalArcadActorImportResult aImportResult);

	/**
	 * Executes after import operations
	 *
	 * @param aSessionUser the session user
	 * @param aImportResult import result
	 */
	void afterImport(BCiSessionUser aSessionUser, BCiExternalArcadActorImportResult aImportResult);

	/**
	 * @param aSessionUser session user
	 */
	void updateExternalArcadData(BCiSessionUser aSessionUser);

}