package com.bcpraha.prj.psafs.bl.core.extsys.arcad;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalArcadProvider}
 * </p>
 * <p>
 * Description: External Arcad provider marker interface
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
 * @date 5. 12. 2013 9:58:05
 */
public interface BCiExternalArcadProvider extends BCiExternalCommonProvider {

	/**
	 * Imports external actor data
	 *
	 * @param aSessionUser session user
	 * @param aProcessTask process task
	 */
	void importExternalActorData(BCiSessionUser aSessionUser, BCcProcessTask<BCcDataId> aProcessTask);

	/**
	 * Imports external actor assignemtn data
	 *
	 * @param aSessionUser session user
	 * @param aProcessTask process task
	 */
	void importExternalActorAssignmentData(BCiSessionUser aSessionUser, BCcProcessTask<BCcDataId> aProcessTask);

	/**
	 * Updates external data
	 *
	 * @param aSessionUser session user
	 * @param aProcessTask process task
	 */
	void updateExternalArcadData(BCiSessionUser aSessionUser, BCcProcessTask<BCcDataId> aProcessTask);

}
