package com.bcpraha.prj.sdbp.pl.authentication;

import static org.springframework.http.MediaType.APPLICATION_FORM_URLENCODED_VALUE;

import java.util.Collections;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.security.oauth2.client.registration.ClientRegistration;
import org.springframework.security.oauth2.core.ClientAuthenticationMethod;

/**
 * <p>
 * Title: {@link BCsOidcAuthorizationGrantRequestEntityUtils}
 * </p>
 * <p>
 * Description: Oidc Authorization Grant Request Entity Utils
 * @see OAuth2AuthorizationGrantRequestEntityUtils
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 11.04.2022 13:32
 */
public final class BCsOidcAuthorizationGrantRequestEntityUtils {

	private BCsOidcAuthorizationGrantRequestEntityUtils() {
	}

	/**
	 * @param aClientRegistration client registration
	 * @return http headers
	 * @see OAuth2AuthorizationGrantRequestEntityUtils#getTokenRequestHeaders(ClientRegistration)
	 */
	public static HttpHeaders getTokenRequestHeaders(ClientRegistration aClientRegistration) {
		HttpHeaders headers = new HttpHeaders();
		headers.addAll(getDefaultTokenRequestHeaders());
		if (ClientAuthenticationMethod.BASIC.equals(aClientRegistration.getClientAuthenticationMethod())) {
			headers.setBasicAuth(aClientRegistration.getClientId(), aClientRegistration.getClientSecret());
		}
		return headers;
	}

	/**
	 * @return default token request http headers
	 * @see OAuth2AuthorizationGrantRequestEntityUtils#getDefaultTokenRequestHeaders()
	 */
	public static HttpHeaders getDefaultTokenRequestHeaders() {
		HttpHeaders headers = new HttpHeaders();
		headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON_UTF8));
		final MediaType contentType = MediaType.valueOf(APPLICATION_FORM_URLENCODED_VALUE + ";charset=UTF-8");
		headers.setContentType(contentType);
		return headers;
	}
}
