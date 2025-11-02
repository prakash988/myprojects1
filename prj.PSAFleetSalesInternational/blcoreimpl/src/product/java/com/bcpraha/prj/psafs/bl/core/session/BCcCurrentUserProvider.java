package com.bcpraha.prj.psafs.bl.core.session;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.dal.eo.common.BCiCurrentUserProvider;

/**
 * <p>
 * Title: {@link BCcCurrentUserProvider}
 * </p>
 * <p>
 * Description: The current user provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/28/2018 1:24 PM
 */
@Service
public class BCcCurrentUserProvider implements BCiCurrentUserProvider {

	@Autowired
	private BCiSessionCoreService sessionCoreService;

	@Override
	public BCcDataId getCurrentUserId() {

		BCiSessionUser sessionUser = sessionCoreService.getSessionUser();
		if (sessionUser != null) {
			return sessionUser.getUserId();
		}

		return null;
	}

}
