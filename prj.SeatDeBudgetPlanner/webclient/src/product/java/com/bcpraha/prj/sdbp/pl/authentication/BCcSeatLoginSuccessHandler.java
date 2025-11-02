package com.bcpraha.prj.sdbp.pl.authentication;

import java.io.IOException;
import java.util.Arrays;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.security.core.Authentication;
import org.springframework.security.web.RedirectStrategy;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.web.util.UriComponentsBuilder;

/**
 * <p>
 * Title: {@link BCcSeatLoginSuccessHandler}
 * </p>
 * <p>
 * Description: Seat Login Success Handler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 24.03.2022 14:24
 */
public class BCcSeatLoginSuccessHandler implements AuthenticationSuccessHandler {

	private static final String PARAM_SSO_SESSION_ID = "SESSIONID";
	private static final String PARAM_SSO_TICKET_ID = "TICKETID";

	private final RedirectStrategy redirectStrategy;

	/**
	 * @param aRedirectStrategy redirect strategy
	 */
	public BCcSeatLoginSuccessHandler(RedirectStrategy aRedirectStrategy) {
		redirectStrategy = aRedirectStrategy;
	}

	@Override
	public void onAuthenticationSuccess(HttpServletRequest aRequest, HttpServletResponse aResponse, Authentication aAuthentication)
			throws IOException, ServletException {
		redirectStrategy.sendRedirect(aRequest, aResponse, resolveRedirectUrl(aRequest));
	}

	private String resolveRedirectUrl(HttpServletRequest aRequest) {
		UriComponentsBuilder u=  UriComponentsBuilder.fromHttpUrl(aRequest.getRequestURL().toString());

		aRequest.getParameterMap().forEach((a, b) -> {
			if (!a.equals(PARAM_SSO_TICKET_ID) && !a.equals(PARAM_SSO_SESSION_ID)) {
				u.queryParam(a, Arrays.asList(b));
			}
		});
		return u.toUriString();
	}
}
