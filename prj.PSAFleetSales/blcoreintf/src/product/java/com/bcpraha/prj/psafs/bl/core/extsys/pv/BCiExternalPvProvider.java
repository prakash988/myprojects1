package com.bcpraha.prj.psafs.bl.core.extsys.pv;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalPvProvider}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 22-11-2023 11:46
 */
public interface BCiExternalPvProvider extends BCiExternalCommonProvider {

	/**
	 * Imports external data
	 * @param aSessionUser session user
	 * @param aProcessTask process task
	 */
	void importExternalData(BCiSessionUser aSessionUser, BCcProcessTask<BCcDataId> aProcessTask);
}
