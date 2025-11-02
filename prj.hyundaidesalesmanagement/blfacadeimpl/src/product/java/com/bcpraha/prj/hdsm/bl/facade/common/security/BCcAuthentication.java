package com.bcpraha.prj.hdsm.bl.facade.common.security;

import java.util.Collection;
import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;

import com.bcpraha.prj.hdsm.bl.core.session.BCiSession;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;


/**
 * <p>Title: {@link BCcAuthentication}</p>
 * <p>Description: Authentication</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 4.9.2013 21:55:33
 * @version $Rev: 28 $
 *
 */
@Component
public class BCcAuthentication implements Authentication {

	@Autowired
	private BCiSession session;
	
	@Override
	public String getName() {
		BCiSessionBenutzer sessionUser = getSessionUser();
		if (sessionUser.isLogged()) {
			return sessionUser.getBenutzerDisplayName();
		}
		else {
			return "anonymous user";
		}
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return Collections.emptyList();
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
	public Object getPrincipal() {
		return getSessionUser();
	}

	@Override
	public boolean isAuthenticated() {
		BCiSessionBenutzer sessionUser = getSessionUser();
		return sessionUser.isLogged();
	}

	@Override
	public void setAuthenticated(boolean aIsAuthenticated) throws IllegalArgumentException {
		throw new IllegalStateException("Method setAuthenticated is not supported!");
	}

	/**
	 * Gets session user
	 * @return session user
	 */
	private BCiSessionBenutzer getSessionUser() {
		return session.getSessionBenutzer();
	}
	
	/**
	 * Serial version UID for serialization interoperability.
	 */
	static final long serialVersionUID = 1L;
	
}
