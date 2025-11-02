package com.bcpraha.prj.sdbp.bl.core.security;

import java.util.Collection;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;

import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdbp.bl.core.session.BCcOidcSessionUser;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;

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
 * @date 17.03.2022 11:48
 */
public class BCcOidcAuthentication extends OAuth2AuthenticationToken {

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
		return super.isAuthenticated() && userSession.getSessionUserExpiresAt().after(BCsDateTimeUtils.createCurrentDate());
	}
}
