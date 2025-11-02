package com.bcpraha.prj.sdbp.pl.authentication;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.springframework.security.web.util.matcher.RequestMatcher;

/**
 * <p>
 * Title: {@link BCcSeatLoginRequestMatcher}
 * </p>
 * <p>
 * Description: Seat Lgin Request Matcher
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 24.03.2022 14:12
 */
public class BCcSeatLoginRequestMatcher implements RequestMatcher {

	private static final String PARAM_SSO_SESSION_ID = "SESSIONID";
	private static final String PARAM_SSO_TICKET_ID = "TICKETID";

	private final boolean isUsed;

	/**
	 * @param aIsUsed is used
	 */
	public BCcSeatLoginRequestMatcher(boolean aIsUsed) {
		isUsed = aIsUsed;
	}

	@Override
	public boolean matches(HttpServletRequest aRequest) {

		if (!isUsed) {
			return false;
		}

		String ticketId = aRequest.getParameter(PARAM_SSO_TICKET_ID);
		String sessionId = aRequest.getParameter(PARAM_SSO_SESSION_ID);

		return StringUtils.isNotEmpty(ticketId) || StringUtils.isNotEmpty(sessionId);
	}
}
