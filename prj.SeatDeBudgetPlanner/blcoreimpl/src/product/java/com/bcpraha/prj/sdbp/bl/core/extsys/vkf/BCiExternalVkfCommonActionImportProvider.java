package com.bcpraha.prj.sdbp.bl.core.extsys.vkf;

import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionEO;

/**
 * <p>
 * Title: {@link BCiExternalVkfCommonActionImportProvider}
 * </p>
 * <p>
 * Description: External VKF common action import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.06.2020 11:13
 */
public interface BCiExternalVkfCommonActionImportProvider {

	/**
	 * Execute before import operation
	 *
	 * @param aSessionUser the session user
	 * @param aPromoteActionEO the promote action
	 */
	void beforeExternalActionImport(BCiSessionUser aSessionUser, BCcPromoteActionEO aPromoteActionEO);

	/**
	 * Import external action data
	 *
	 * @param aSessionUser the session user
	 * @param aPromoteActionEO the promote action
	 */
	void importExternalActionData(BCiSessionUser aSessionUser, BCcPromoteActionEO aPromoteActionEO);

	/**
	 * Execute after export operation
	 *
	 * @param aSessionUser the session user
	 * @param aPromoteActionEO the promote action
	 */
	void afterExternalActionImport(BCiSessionUser aSessionUser, BCcPromoteActionEO aPromoteActionEO);

}
