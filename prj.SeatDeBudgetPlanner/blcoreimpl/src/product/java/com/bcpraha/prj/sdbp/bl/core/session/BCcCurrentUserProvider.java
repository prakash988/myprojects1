package com.bcpraha.prj.sdbp.bl.core.session;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.dal.eo.common.BCiCurrentUserProvider;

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
 * @author roman.kunovsky
 * @date 26.11.2018 22:02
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
