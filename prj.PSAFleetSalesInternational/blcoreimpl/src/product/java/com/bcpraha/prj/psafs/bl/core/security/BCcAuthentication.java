package com.bcpraha.prj.psafs.bl.core.security;

import java.util.Collection;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;

import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcAuthentication}
 * </p>
 * <p>
 * Description: Authentication
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 13.07.2020 8:48
 */
public class BCcAuthentication implements Authentication {

	private final BCiSessionUser sessionUser;

	/**
	 * @param aSessionUser session user
	 */
	public BCcAuthentication(BCiSessionUser aSessionUser) {
		sessionUser = aSessionUser;
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return null;
	}

	@Override
	public Object getCredentials() {
		return null;
	}

	@Override
	public Object getDetails() {
		return null;
	}

	@Override
	public BCiSessionUser getPrincipal() {
		return sessionUser;
	}

	@Override
	public boolean isAuthenticated() {
		return sessionUser != null;
	}

	@Override
	public void setAuthenticated(boolean aIsAuthenticated) throws IllegalArgumentException {
		throw new UnsupportedOperationException();
	}

	@Override
	public String getName() {
		return sessionUser.getUserDisplayName();
	}
}
