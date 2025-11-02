package com.bcpraha.prj.hdsm.bl.facade.common.security;

import org.springframework.security.core.Authentication;

import com.bcpraha.common.spring.security.access.BCcAbstractPermissionEvaluator;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;


/**
 * <p>Title: {@link BCcPermissionEvaluator}</p>
 * <p>Description: Permission evaluator</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 4.9.2013 19:17:38
 * @version $Rev: 29 $
 *
 */
public class BCcPermissionEvaluator extends BCcAbstractPermissionEvaluator<Long, BCiSessionBenutzer> {

	@Override
	protected Class<Long> getDataIdClass() {
		return Long.class;
	}

	@Override
	protected BCiSessionBenutzer getSessionUser(Authentication aAuthentication) {
		return (BCiSessionBenutzer) aAuthentication.getPrincipal();
	}

}
