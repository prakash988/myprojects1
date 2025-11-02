package com.bcpraha.prj.sdbp.pl.filter;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AbstractAuthenticationProcessingFilter;
import org.springframework.security.web.util.matcher.RequestMatcher;

import com.bcpraha.prj.sdbp.pl.authentication.BCcSeatSessionAuthenticationToken;

/**
 * <p>
 * Title: {@link BCcSeatLoginAuthenticationFilter}
 * </p>
 * <p>
 * Description: Seat Login Authentication Filter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 15.03.2022 15:25
 */
public class BCcSeatLoginAuthenticationFilter extends AbstractAuthenticationProcessingFilter {

	private static final String PARAM_SSO_SESSION_ID = "SESSIONID";
	private static final String PARAM_SSO_TICKET_ID = "TICKETID";

	protected BCcSeatLoginAuthenticationFilter(RequestMatcher aRequiresAuthenticationRequestMatcher) {
		super(aRequiresAuthenticationRequestMatcher);
	}

	@Override
	public Authentication attemptAuthentication(HttpServletRequest aRequest, HttpServletResponse aResponse)
			throws AuthenticationException, IOException, ServletException {

		String ticketId = aRequest.getParameter(PARAM_SSO_TICKET_ID);
		String sessionId = aRequest.getParameter(PARAM_SSO_SESSION_ID);

		BCcSeatSessionAuthenticationToken seatSessionAuthenticationToken = new BCcSeatSessionAuthenticationToken(ticketId, sessionId);
		Authentication authenticationResult = getAuthenticationManager().authenticate(seatSessionAuthenticationToken);
		return authenticationResult;
	}
}
