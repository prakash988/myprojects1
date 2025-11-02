package com.bcpraha.prj.psafs.pl.wsfs.filter;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

/**
 * <p>
 * Title: {@link BCcBasicAuthenticationFilter}
 * </p>
 * <p>
 * Description: Basic Authentication Filter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 24.02.2023 09:30
 */
public class BCcBasicAuthenticationFilter extends BasicAuthenticationFilter {

	private AuthenticationSuccessHandler authenticationSuccessHandler = null;
	private AuthenticationFailureHandler authenticationFailureHandler = null;

	/**
	 * Constructs {@link BCcBasicAuthenticationFilter}
	 *
	 * @param aAuthenticationManager authentication manager
	 * @param aAuthenticationEntryPoint authentication entry point
	 */
	public BCcBasicAuthenticationFilter(
			AuthenticationManager aAuthenticationManager,
			AuthenticationEntryPoint aAuthenticationEntryPoint) {
		super(aAuthenticationManager, aAuthenticationEntryPoint);
	}

	@Override
	protected void onSuccessfulAuthentication(
			HttpServletRequest aRequest, HttpServletResponse aResponse, Authentication aAuthentication) throws IOException {
		if (authenticationSuccessHandler != null) {
			try {
				authenticationSuccessHandler.onAuthenticationSuccess(aRequest, aResponse, aAuthentication);
			}
			catch (ServletException e) {
				throw new InternalAuthenticationServiceException("An unexpected exception occurred during successful authentication handling", e);
			}
		}
	}

	@Override
	protected void onUnsuccessfulAuthentication(
			HttpServletRequest aRequest, HttpServletResponse aResponse, AuthenticationException aAuthenticationException) throws IOException {
		try {
			authenticationFailureHandler.onAuthenticationFailure(aRequest, aResponse, aAuthenticationException);
		}
		catch (ServletException e) {
			throw new InternalAuthenticationServiceException("An unexpected exception occurred during unsuccessful authentication handling", e);
		}
	}

	/**
	 * @param aAuthenticationSuccessHandler the authenticationSuccessHandler
	 */
	public void setAuthenticationSuccessHandler(AuthenticationSuccessHandler aAuthenticationSuccessHandler) {
		authenticationSuccessHandler = aAuthenticationSuccessHandler;
	}

	/**
	 * @param aAuthenticationFailureHandler the authenticationFailureHandler
	 */
	public void setAuthenticationFailureHandler(AuthenticationFailureHandler aAuthenticationFailureHandler) {
		authenticationFailureHandler = aAuthenticationFailureHandler;
	}
}
