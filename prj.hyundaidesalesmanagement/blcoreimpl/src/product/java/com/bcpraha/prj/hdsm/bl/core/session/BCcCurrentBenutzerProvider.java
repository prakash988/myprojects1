package com.bcpraha.prj.hdsm.bl.core.session;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.hdsm.dal.common.BCiCurrentBenutzerProvider;

/**
 * <p>
 * Title: {@link BCcCurrentBenutzerProvider}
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
public class BCcCurrentBenutzerProvider implements BCiCurrentBenutzerProvider {

	@Autowired
	private BCiSession session;

	@Override
	public Long getCurrentIdBenutzer() {
		BCiSessionBenutzer sessionUser = session.getSessionBenutzer();
		if (sessionUser.isLogged()) {
			return sessionUser.getIdBenutzer();
		}

		return null;
	}

}
