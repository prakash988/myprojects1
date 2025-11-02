package com.bcpraha.prj.sdbp.pl.authentication;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.authentication.SavedRequestAwareAuthenticationSuccessHandler;

import com.bcpraha.prj.sdbp.bl.facade.session.BCiSessionFacade;

/**
 * <p>
 * Title: {@link BCcOidcAuthenticationSuccessHandler}
 * </p>
 * <p>
 * Description: Authentication listener
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 30.06.2020 13:30
 */
public class BCcOidcAuthenticationSuccessHandler extends SavedRequestAwareAuthenticationSuccessHandler {

	@Autowired
	private BCiSessionFacade sessionFacade;

	private AuthenticationEntryPoint entryPoint;

	@Override
	public void onAuthenticationSuccess(HttpServletRequest aRequest, HttpServletResponse aResponse, Authentication aAuthentication)
			throws IOException, ServletException {
		try {
			sessionFacade.login();
			super.onAuthenticationSuccess(aRequest, aResponse, aAuthentication);
		}
		catch (Throwable e) {
			SecurityContextHolder.clearContext();
			AuthenticationException exception = new InternalAuthenticationServiceException(
					"An internal error occured during logging into the application",
					e);
			entryPoint.commence(aRequest, aResponse, exception);
		}
	}

	/**
	 * @param aEntryPoint entry point
	 */
	public void setEntryPoint(AuthenticationEntryPoint aEntryPoint) {
		entryPoint = aEntryPoint;
	}
}
