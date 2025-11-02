package com.bcpraha.prj.sdbp.pl.authentication;

import java.net.URI;

import org.springframework.core.convert.converter.Converter;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.RequestEntity;
import org.springframework.security.oauth2.client.endpoint.OAuth2RefreshTokenGrantRequest;
import org.springframework.security.oauth2.client.endpoint.OAuth2RefreshTokenGrantRequestEntityConverter;
import org.springframework.security.oauth2.client.registration.ClientRegistration;
import org.springframework.security.oauth2.core.ClientAuthenticationMethod;
import org.springframework.security.oauth2.core.endpoint.OAuth2ParameterNames;
import org.springframework.util.CollectionUtils;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.util.StringUtils;
import org.springframework.web.util.UriComponentsBuilder;

/**
 * <p>
 * Title: {@link BCcOidcRefreshTokenGrantRequestEntityConverter}
 * </p>
 * <p>
 * Description: Oidc Refresh Token Grant Request Entity Converter
 * Adds client id to the token request even if the client authentication method is not POST
 * @see OAuth2RefreshTokenGrantRequestEntityConverter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 07.04.2022 13:01
 */
public class BCcOidcRefreshTokenGrantRequestEntityConverter implements
		Converter<OAuth2RefreshTokenGrantRequest, RequestEntity<?>> {

	public RequestEntity<?> convert(OAuth2RefreshTokenGrantRequest aRefreshTokenGrantRequest) {
		ClientRegistration clientRegistration = aRefreshTokenGrantRequest.getClientRegistration();

		HttpHeaders headers = BCsOidcAuthorizationGrantRequestEntityUtils.getTokenRequestHeaders(clientRegistration);
		MultiValueMap<String, String> formParameters = this.buildFormParameters(aRefreshTokenGrantRequest);
		URI uri = UriComponentsBuilder.fromUriString(clientRegistration.getProviderDetails().getTokenUri())
				.build()
				.toUri();
		return new RequestEntity<>(formParameters, headers, HttpMethod.POST, uri);
	}

	private MultiValueMap<String, String> buildFormParameters(OAuth2RefreshTokenGrantRequest aRefreshTokenGrantRequest) {
		ClientRegistration clientRegistration = aRefreshTokenGrantRequest.getClientRegistration();
		MultiValueMap<String, String> formParameters = new LinkedMultiValueMap<>();
		formParameters.add(OAuth2ParameterNames.GRANT_TYPE, aRefreshTokenGrantRequest.getGrantType().getValue());
		formParameters.add(OAuth2ParameterNames.REFRESH_TOKEN, aRefreshTokenGrantRequest.getRefreshToken().getTokenValue());
		if (!CollectionUtils.isEmpty(aRefreshTokenGrantRequest.getScopes())) {
			formParameters.add(OAuth2ParameterNames.SCOPE, StringUtils.collectionToDelimitedString(aRefreshTokenGrantRequest.getScopes(), " "));
		}

		if (ClientAuthenticationMethod.POST.equals(clientRegistration.getClientAuthenticationMethod())
				|| ClientAuthenticationMethod.NONE.equals(clientRegistration.getClientAuthenticationMethod())) {
			formParameters.add(OAuth2ParameterNames.CLIENT_ID, clientRegistration.getClientId());
			formParameters.add(OAuth2ParameterNames.CLIENT_SECRET, clientRegistration.getClientSecret());
		}

		return formParameters;
	}
}
