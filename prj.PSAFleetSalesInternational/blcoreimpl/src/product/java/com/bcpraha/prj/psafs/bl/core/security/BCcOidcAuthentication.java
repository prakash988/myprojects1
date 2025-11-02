package com.bcpraha.prj.psafs.bl.core.security;

import java.util.Collection;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;

import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.core.session.BCcOidcSessionUser;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCcOidcAuthentication}
 * </p>
 * <p>
 * Description: OpenID Connect Authentication
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 14.08.2020 15:22
 */
public class BCcOidcAuthentication extends OAuth2AuthenticationToken {

	private final Logger log = LoggerFactory.getLogger(BCcOidcAuthentication.class);

	/**
	 * Constructs an {@code OAuth2AuthenticationToken} using the provided parameters.
	 *
	 * @param aSessionUser session user
	 * @param aAuthorities the authorities granted to the user
	 * @param aAuthorizedClientRegistrationId the registration identifier
	 */
	public BCcOidcAuthentication(
			BCcOidcSessionUser aSessionUser,
			Collection<? extends GrantedAuthority> aAuthorities,
			String aAuthorizedClientRegistrationId) {
		super(aSessionUser, aAuthorities, aAuthorizedClientRegistrationId);
	}

	@Override
	public BCcOidcSessionUser getPrincipal() {
		return (BCcOidcSessionUser) super.getPrincipal();
	}

	@Override
	public boolean isAuthenticated() {
		BCiSessionUser userSession = getPrincipal();
		boolean authenticated = super.isAuthenticated();
		if (!authenticated) {
			return false;
		}
		boolean sessionValid = userSession.getSessionUserExpiresAt().after(BCsDateTimeUtils.createCurrentDate());
		if (!sessionValid) {
			log.debug("Session expired for [" + userSession.getUserIdent() + "]");
		}
		return sessionValid;
	}
}
