package com.bcpraha.prj.sdbp.bl.facade.common.security;

import org.springframework.security.core.Authentication;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.security.access.BCcAbstractPermissionEvaluator;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcPermissionEvaluator}
 * </p>
 * <p>
 * Description: Permission evaluator
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 4.9.2013 19:17:38
 * @version $Rev: 29 $
 */
public class BCcPermissionEvaluator extends BCcAbstractPermissionEvaluator<BCcDataId, BCiSessionUser> {

	@Override
	protected Class<BCcDataId> getDataIdClass() {
		return BCcDataId.class;
	}

	@Override
	protected BCiSessionUser getSessionUser(Authentication aAuthentication) {
		return (BCiSessionUser) aAuthentication.getPrincipal();
	}

}
