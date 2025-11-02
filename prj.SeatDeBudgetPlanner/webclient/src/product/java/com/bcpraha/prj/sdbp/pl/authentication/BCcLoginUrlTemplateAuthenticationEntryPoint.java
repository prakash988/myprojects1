package com.bcpraha.prj.sdbp.pl.authentication;

import net.minidev.json.JSONObject;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.oauth2.client.registration.ClientRegistration;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.core.OAuth2ErrorCodes;
import org.springframework.security.web.authentication.LoginUrlAuthenticationEntryPoint;
import org.springframework.util.Assert;
import org.springframework.web.util.UriComponentsBuilder;

import com.bcpraha.common.spring.web.exception.handler.BCiExceptionHandler;
import com.bcpraha.common.spring.web.json.ser.BCsJsonSerializerConstants;
import com.bcpraha.common.util.common.BCsExceptionUtils;
import com.bcpraha.prj.sdbp.pl.session.BCiClientSession;

/**
 * <p>
 * Title: {@link BCcLoginUrlTemplateAuthenticationEntryPoint}
 * </p>
 * <p>
 * Description: Authentication Entry Point
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 07.08.2020 10:08
 */
public class BCcLoginUrlTemplateAuthenticationEntryPoint extends LoginUrlAuthenticationEntryPoint {

	private final ClientRegistration clientRegistration;

	private final String exceptionUrl;

	private final BCiExceptionHandler exceptionHandler;

	@Autowired
	private BCiClientSession clientSession;

	private final Logger log = LoggerFactory.getLogger(BCcLoginUrlTemplateAuthenticationEntryPoint.class);

	/**
	 * @param aLoginFormUrlTemplate URL where the login page can be found. Should either be
	 * 		relative to the web-app context path (include a leading {@code /}) or an absolute
	 * 		URL.
	 * @param aExceptionUrl exception url
	 * @param aExceptionHandler exception handler
	 * @param aClientRegistration client registration
	 */
	public BCcLoginUrlTemplateAuthenticationEntryPoint(
			String aLoginFormUrlTemplate,
			String aExceptionUrl,
			BCiExceptionHandler aExceptionHandler,
			BCcClientRegistration aClientRegistration) {
		super(aLoginFormUrlTemplate);
		clientRegistration = aClientRegistration.getClientRegistration();
		exceptionUrl = aExceptionUrl;

		exceptionHandler = aExceptionHandler;
	}

	@Override
	public void afterPropertiesSet() {
		Assert.notNull(getPortMapper(), "portMapper must be specified");
		Assert.notNull(getPortResolver(), "portResolver must be specified");
	}

	@Override
	protected String determineUrlToUseForThisRequest(
			HttpServletRequest aRequest,
			HttpServletResponse aResponse,
			AuthenticationException aException) {

		Map<String, String> uriVariables = new HashMap<>();
		uriVariables.put("registrationId", clientRegistration.getRegistrationId());

		int length = aRequest.getRequestURL().length() - aRequest.getRequestURI().length();
		String baseUrl = aRequest.getRequestURL().substring(0, length) + aRequest.getContextPath();
		uriVariables.put("baseUrl", baseUrl);

		UriComponentsBuilder uriComponentsBuilder;
		if (toRedirectToExceptionView(aException)) {
			Map<String, Object> map = handleException(aException);

			clientSession.addFlashAttribute(BCsJsonSerializerConstants.RESPONSE_MSG, map.get(BCsJsonSerializerConstants.RESPONSE_MSG));
			clientSession.addFlashAttribute(
					BCsJsonSerializerConstants.RESPONSE_LOG_NUMBER,
					map.get(BCsJsonSerializerConstants.RESPONSE_LOG_NUMBER));
			uriComponentsBuilder = UriComponentsBuilder.fromUriString(exceptionUrl);
		}
		else {
			uriComponentsBuilder = UriComponentsBuilder.fromUriString(getLoginFormUrl());
		}
		return uriComponentsBuilder.buildAndExpand(uriVariables).toUriString();
	}

	@Override
	public void commence(HttpServletRequest aRequest, HttpServletResponse aResponse, AuthenticationException aAuthException)
			throws IOException, ServletException {

		if (aAuthException != null) {
			if (isAjaxRequest(aRequest)) {
				Map<String, Object> map = handleException(aAuthException);

				JSONObject json = new JSONObject();
				json.putAll(map);

				// if necessary we can generate some json for PL
				aResponse.getWriter().append(json.toJSONString());
				aResponse.setStatus(HttpStatus.OK.value());
				return;
			}
			else if (!(aAuthException instanceof InsufficientAuthenticationException)) {
				logException(aAuthException, BCsExceptionUtils.generateExceptionLogNumber());
			}
		}

		super.commence(aRequest, aResponse, aAuthException);
	}

	private boolean toRedirectToExceptionView(AuthenticationException aException) {
		if (aException instanceof InternalAuthenticationServiceException) {
			// exception during login in PSAFSI application using data received from OIDC
			return true;
		}

		if (aException instanceof OAuth2AuthenticationException) {
			// exception during oauth2 authentication
			OAuth2AuthenticationException exception = (OAuth2AuthenticationException) aException;
			OAuth2Error error = exception.getError();
			if (OAuth2ErrorCodes.ACCESS_DENIED.equals(error.getErrorCode())) {
				// access denied exception returned by authorization server
				return true;
			}
		}

		return false;
	}

	private static boolean isAjaxRequest(HttpServletRequest aRequest) {
		return "XMLHttpRequest".equalsIgnoreCase(aRequest.getHeader("X-Requested-With"));
	}

	private Map<String, Object> handleException(Exception aException) {
		String exceptionNumber = BCsExceptionUtils.generateExceptionLogNumber();
		logException(aException, exceptionNumber);

		Map<String, Object> map = exceptionHandler.handleException(
				aException,
				exceptionNumber);

		return map;
	}

	private void logException(Exception aException, String aExceptionLogNumber) {
		String logMsg = "number=" + aExceptionLogNumber + "||message=" + aException.getMessage();
		log.error(logMsg, aException);
	}
}
