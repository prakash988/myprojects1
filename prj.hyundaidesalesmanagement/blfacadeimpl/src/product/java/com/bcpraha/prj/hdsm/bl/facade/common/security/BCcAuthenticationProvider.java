package com.bcpraha.prj.hdsm.bl.facade.common.security;

import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;

import com.bcpraha.common.util.exception.BCxUserNotLoggedInException;


/**
 * <p>Title: {@link BCcAuthenticationProvider}</p>
 * <p>Description: Authentication provider</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 11.10.2013 15:44:03
 * @version $Rev: 183 $
 *
 */
public class BCcAuthenticationProvider implements AuthenticationProvider {

	@Override
	public Authentication authenticate(Authentication aAuthentication) throws AuthenticationException {
		if (!aAuthentication.isAuthenticated()) {
			throw new BCxUserNotLoggedInException();
		}
		
		return aAuthentication;
	}

	@Override
	public boolean supports(Class<?> aAuthentication) {
		return BCcAuthentication.class.isAssignableFrom(aAuthentication);
	}

}
