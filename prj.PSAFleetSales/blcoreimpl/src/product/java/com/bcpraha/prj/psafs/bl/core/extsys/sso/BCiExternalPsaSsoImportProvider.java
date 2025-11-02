package com.bcpraha.prj.psafs.bl.core.extsys.sso;

import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonImportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.sso.user.BCiPsaSsoUser;

/**
 * <p>
 * Title: {@link BCiExternalPsaSsoImportProvider}
 * </p>
 * <p>
 * Description: External PSA SSO import provider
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
 * @date 12. 12. 2013 10:43:42
 */
public interface BCiExternalPsaSsoImportProvider extends BCiExternalCommonImportProvider {

	/**
	 * @param aMandant the mandant of the dealer
	 * @param aUser the dealer data to import
	 * @param aViolationCollector The violation collector
	 * @return true if the import was successful
	 */
	BCcDataId importData(BCnMandant aMandant, BCiPsaSsoUser aUser, StringBuilder aViolationCollector);

	/**
	 * @param aMandant the mandant
	 * @param aImportedExternalSsoUserIdSet a set of all successfully imported SSO users
	 * @param aPermanentSsoUserIdentSet permanent SSO user ident set
	 * @param aProgressHolder progress holder
	 */
	void afterImport(
			BCnMandant aMandant,
			Set<BCcDataId> aImportedExternalSsoUserIdSet,
			Set<String> aPermanentSsoUserIdentSet,
			BCiProgressHolder aProgressHolder);
}
