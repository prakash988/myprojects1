package com.bcpraha.prj.sdbp.bl.core.extsys.dwh;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.sdbp.bl.core.extsys.common.BCiExternalCommonProvider;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalDwhProvider}
 * </p>
 * <p>
 * Description: External DWH provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/24/2021 11:50 AM
 */
public interface BCiExternalDwhProvider extends BCiExternalCommonProvider {

	/**
	 * Imports external data
	 *
	 * @param aSessionUser session user
	 * @param aProcessTask process task
	 */
	void importExternalData(BCiSessionUser aSessionUser, BCcProcessTask<BCcDataId> aProcessTask);
}
