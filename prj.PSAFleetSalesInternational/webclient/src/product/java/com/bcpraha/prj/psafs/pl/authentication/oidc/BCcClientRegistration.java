package com.bcpraha.prj.psafs.pl.authentication.oidc;

import org.springframework.security.oauth2.client.registration.ClientRegistration;
import org.springframework.security.oauth2.core.AuthenticationMethod;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.core.ClientAuthenticationMethod;

/**
 * <p>
 * Title: {@link BCcClientRegistration}
 * </p>
 * <p>
 * Description: Client registration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 04.08.2020 11:39
 */
public class BCcClientRegistration {

	private final ClientRegistration clientRegistration;

	/**
	 * @param aRegistrationId registration id
	 * @param aClientId client id
	 * @param aClientSecret client secret
	 * @param aClientName client name
	 * @param aScopes scopes
	 * @param aClientAuthenticationMethod client authentication method
	 * @param aAuthorizationGrantType authorization grant type
	 * @param aRedirectUriTemplate redirect uri template
	 * @param aTokenUri token uri
	 * @param aAuthorizationUri authorization uri
	 * @param aJwkSetUri jwk set uri
	 * @param aUserInfoUri user info uri
	 * @param aUserNameAttributeName user name attribute name
	 * @param aUserInfoAuthenticationMethod user info authentication method
	 */
	public BCcClientRegistration(
			String aRegistrationId,
			String aClientId,
			String aClientSecret,
			String aClientName,
			String aScopes,
			ClientAuthenticationMethod aClientAuthenticationMethod,
			AuthorizationGrantType aAuthorizationGrantType,
			String aRedirectUriTemplate,
			String aTokenUri,
			String aAuthorizationUri,
			String aJwkSetUri,
			String aUserInfoUri,
			String aUserNameAttributeName,
			AuthenticationMethod aUserInfoAuthenticationMethod) {

		clientRegistration = ClientRegistration.withRegistrationId(aRegistrationId)
				.clientId(aClientId)
				.clientSecret(aClientSecret)
				.clientName(aClientName)
				.scope(aScopes.split(","))
				.clientAuthenticationMethod(aClientAuthenticationMethod)
				.authorizationGrantType(aAuthorizationGrantType)
				.redirectUriTemplate(aRedirectUriTemplate)
				.tokenUri(aTokenUri)
				.authorizationUri(aAuthorizationUri)
				.jwkSetUri(aJwkSetUri)
				.userInfoUri(aUserInfoUri)
				.userNameAttributeName(aUserNameAttributeName)
				.userInfoAuthenticationMethod(aUserInfoAuthenticationMethod)
				.build();
	}

	/**
	 * @return client registration
	 */
	public ClientRegistration getClientRegistration() {
		return clientRegistration;
	}
}
