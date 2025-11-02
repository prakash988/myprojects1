package com.bcpraha.prj.psafs.pl.authentication.oidc;

import java.time.Instant;
import java.util.Collections;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientService;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.client.endpoint.OAuth2AccessTokenResponseClient;
import org.springframework.security.oauth2.client.endpoint.OAuth2RefreshTokenGrantRequest;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserRequest;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
import org.springframework.security.oauth2.core.AbstractOAuth2Token;
import org.springframework.security.oauth2.core.OAuth2AccessToken;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.OAuth2AuthorizationException;
import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.core.OAuth2RefreshToken;
import org.springframework.security.oauth2.core.endpoint.OAuth2AccessTokenResponse;
import org.springframework.security.oauth2.core.oidc.OidcIdToken;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.session.hazelcast.config.annotation.SpringSessionHazelcastInstance;

import com.bcpraha.common.spring.security.authentication.BCcRefreshAuthentication;
import com.bcpraha.common.spring.security.authentication.BCiRefreshAuthentication;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.facade.session.BCiSessionFacade;
import com.bcpraha.common.spring.web.session.BCiClientSession;
import com.hazelcast.core.HazelcastInstance;
import com.hazelcast.map.IMap;

/**
 * <p>
 * Title: {@link BCcOidcRefreshAuthenticationProvider}
 * </p>
 * <p>
 * Description: Authentication Provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 17.08.2020 9:21
 */
public class BCcOidcRefreshAuthenticationProvider implements AuthenticationProvider {

	private static final String MISSING_REFRESH_TOKEN_ERROR_CODE = "missing_refresh_token";

	@Autowired
	private BCiSessionFacade sessionFacade;

	@Autowired
	private BCiClientSession clientSession;

	private final Logger log = LoggerFactory.getLogger(BCcOidcRefreshAuthenticationProvider.class);

	private OAuth2AuthorizedClientService authorizedClientService;
	private OAuth2AccessTokenResponseClient<OAuth2RefreshTokenGrantRequest> accessTokenResponseClient;
	private OAuth2UserService<OidcUserRequest, OidcUser> userService;
	private IMap<String, String> locks;

	@Override
	public Authentication authenticate(Authentication aAuthentication) throws AuthenticationException {

		String lockId = aAuthentication.getName();

		locks.lock(lockId);
		log.debug("Locking refresh authentication provider for : [" + lockId + "]!");
		try {
			log.debug("Processing refresh authentication provider for : [" + lockId + "]!");
			Authentication currentAuthentication = SecurityContextHolder.getContext().getAuthentication();
			if (currentAuthentication != null && currentAuthentication.isAuthenticated()) {
				if (currentAuthentication instanceof BCiRefreshAuthentication) {
					throw new IllegalStateException("Invalid authentication");
				}

				log.warn("The user is already authenticated!");
				return currentAuthentication;
			}

			OAuth2AuthenticationToken authentication =
					(OAuth2AuthenticationToken) aAuthentication;

			OAuth2AuthorizedClient authorizedClient = authorizedClientService.loadAuthorizedClient(
					authentication.getAuthorizedClientRegistrationId(),
					authentication.getName());
			if (authorizedClient == null) {
				OAuth2Error authorizedClientNotFound = new OAuth2Error(
						"missing_authorized_client",
						"Missing Authorized Client Registration: " + authentication.getAuthorizedClientRegistrationId(),
						null);
				throw new OAuth2AuthenticationException(authorizedClientNotFound, authorizedClientNotFound.toString());
			}
			if (authorizedClient.getRefreshToken() == null) {
				OAuth2Error missingRefreshTokenError = new OAuth2Error(
						MISSING_REFRESH_TOKEN_ERROR_CODE,
						"Missing (required) Refresh Token in Authorized Client Registration: " + authentication.getAuthorizedClientRegistrationId(),
						null);
				throw new OAuth2AuthenticationException(missingRefreshTokenError, missingRefreshTokenError.toString());
			}

			OidcUser oldOidcSessionUser = (OidcUser) authentication.getPrincipal();
			OidcIdToken idToken = oldOidcSessionUser.getIdToken();

			OAuth2AccessToken accessToken = authorizedClient.getAccessToken();
			OAuth2RefreshToken refreshToken = authorizedClient.getRefreshToken();
			Map<String, Object> additionalParameters = Collections.emptyMap();
			if (isTokenExpired(accessToken)) {
				OAuth2AccessTokenResponse accessTokenResponse;
				try {
					accessTokenResponse = this.accessTokenResponseClient.getTokenResponse(
							new OAuth2RefreshTokenGrantRequest(
									authorizedClient.getClientRegistration(),
									accessToken,
									refreshToken,
									authorizedClient.getClientRegistration().getScopes()));
				}
				catch (OAuth2AuthorizationException ex) {
					OAuth2Error oauth2Error = ex.getError();
					throw new OAuth2AuthenticationException(oauth2Error, oauth2Error.toString());
				}
				additionalParameters = accessTokenResponse.getAdditionalParameters();
				accessToken = accessTokenResponse.getAccessToken();
				refreshToken = accessTokenResponse.getRefreshToken();
			}

			if (refreshToken != null && refreshToken.getExpiresAt() != null) {
				clientSession.addFlashAttribute(BCsCommonConsts.REFRESH_TOKEN_EXPIRES_AT_PARAM_NAME, refreshToken.getExpiresAt());
			}

			OidcUser oidcUser = this.userService.loadUser(new OidcUserRequest(
					authorizedClient.getClientRegistration(),
					accessToken,
					idToken,
					additionalParameters));

			Authentication refreshAuthentication = new BCcRefreshAuthentication(oidcUser, authentication);

			SecurityContextHolder.getContext().setAuthentication(refreshAuthentication);
			boolean isRefreshNeeded;
			try {
				isRefreshNeeded = sessionFacade.reloadLoggedUser();
			}
			catch (Throwable e) {
				sessionFacade.login(null, null, null);
				isRefreshNeeded = true;
			}
			if (isRefreshNeeded) {
				clientSession.addFlashAttribute(BCsCommonConsts.IS_REFRESH_NEEDED_PARAM_NAME, true);
			}
			Authentication updatedAuthentication = SecurityContextHolder.getContext().getAuthentication();

			OAuth2AuthorizedClient newAuthorizedClient = new OAuth2AuthorizedClient(
					authorizedClient.getClientRegistration(),
					updatedAuthentication.getName(),
					accessToken,
					refreshToken);
			authorizedClientService.saveAuthorizedClient(newAuthorizedClient, updatedAuthentication);

			return updatedAuthentication;
		}
		finally {
			log.debug("Unlocking refresh authentication provider for : [" + lockId + "]!");
			locks.unlock(lockId);
		}

	}

	private boolean isTokenExpired(AbstractOAuth2Token aToken) {
		return aToken == null || (aToken.getExpiresAt() != null && aToken.getExpiresAt().isAfter(Instant.now()));
	}

	@Override
	public boolean supports(Class<?> aClazz) {
		return OAuth2AuthenticationToken.class.isAssignableFrom(aClazz);
	}

	/**
	 * @param aAccessTokenResponseClient access token response client
	 */
	public void setAccessTokenResponseClient(OAuth2AccessTokenResponseClient<OAuth2RefreshTokenGrantRequest> aAccessTokenResponseClient) {
		accessTokenResponseClient = aAccessTokenResponseClient;
	}

	/**
	 * @param aAuthorizedClientService authorized client service
	 */
	public void setAuthorizedClientService(OAuth2AuthorizedClientService aAuthorizedClientService) {
		authorizedClientService = aAuthorizedClientService;
	}

	/**
	 * @param aUserService user service
	 */
	public void setUserService(OAuth2UserService<OidcUserRequest, OidcUser> aUserService) {
		userService = aUserService;
	}

	/**
	 * hazelcast instance
	 *
	 * @param aSpringSessionHazelcastInstance instance
	 * @param aHazelcastInstance instance
	 */
	@Autowired
	public void setHazelcastInstance(
			@SpringSessionHazelcastInstance ObjectProvider<HazelcastInstance> aSpringSessionHazelcastInstance,
			ObjectProvider<HazelcastInstance> aHazelcastInstance) {
		HazelcastInstance hazelcastInstanceToUse = aSpringSessionHazelcastInstance.getIfAvailable();
		if (hazelcastInstanceToUse == null) {
			hazelcastInstanceToUse = aHazelcastInstance.getObject();
		}
		this.locks = hazelcastInstanceToUse.getMap("refreshTokenLocks");
	}
}
