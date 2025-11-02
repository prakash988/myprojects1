package com.bcpraha.prj.sdbp.pl.authentication;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;

import com.bcpraha.prj.sdbp.bl.core.extsys.sso.BCiSeatdebpSsoService;
import com.bcpraha.prj.sdbp.bl.core.extsys.sso.BCiSeatdebpSsoUser;
import com.bcpraha.prj.sdbp.bl.core.security.BCcSeatLoginAuthenticationToken;
import com.bcpraha.prj.sdbp.bl.facade.session.BCiSessionFacade;

/**
 * <p>
 * Title: {@link BCcSeatLoginAuthenticationProvider}
 * </p>
 * <p>
 * Description: Seat Login Authentication Provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 16.03.2022 11:07
 */
public class BCcSeatLoginAuthenticationProvider implements AuthenticationProvider {

	@Autowired
	private BCiSessionFacade sessionFacade;

	@Autowired
	private BCiSeatdebpSsoService seatSsoService;

	@Override
	public Authentication authenticate(Authentication aAuthentication) throws AuthenticationException {

		BCcSeatSessionAuthenticationToken seatSessionAuthenticationToken = (BCcSeatSessionAuthenticationToken) aAuthentication;
		BCcSeatSessionAuthenticationPrincipal seatLoginAuthenticationPrincipal = seatSessionAuthenticationToken.getPrincipal();

		BCiSeatdebpSsoUser ssoUser;
		if (seatLoginAuthenticationPrincipal.getSsoTicketId() != null) {
			ssoUser = seatSsoService.resolveUserByTicketId(seatLoginAuthenticationPrincipal.getSsoTicketId());
		}
		else {
			ssoUser = seatSsoService.resolveUser(seatLoginAuthenticationPrincipal.getSsoSessionId());
		}

		BCcSeatLoginAuthenticationToken seatLoginAuthenticationToken = new BCcSeatLoginAuthenticationToken(ssoUser);
		SecurityContextHolder.getContext().setAuthentication(seatLoginAuthenticationToken);
		sessionFacade.login();
		Authentication updatedAuthentication = SecurityContextHolder.getContext().getAuthentication();
		return updatedAuthentication;
	}

	@Override
	public boolean supports(Class<?> aClazz) {
		return BCcSeatSessionAuthenticationToken.class.isAssignableFrom(aClazz);
	}
}
