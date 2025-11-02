package com.bcpraha.prj.sdbp.pl.authentication;

import java.util.Collection;

import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;

/**
 * <p>
 * Title: {@link BCcSeatSessionAuthenticationToken}
 * </p>
 * <p>
 * Description: Seat Login Authentication Token
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 16.03.2022 10:53
 */
public class BCcSeatSessionAuthenticationToken extends AbstractAuthenticationToken {

	private final BCcSeatSessionAuthenticationPrincipal principal;

	/**
	 * Instantiates {@link BCcSeatSessionAuthenticationToken}
	 *
	 * @param aSsoTicketId ticket Id
	 * @param aSsoSessionId session Id
	 */
	public BCcSeatSessionAuthenticationToken(String aSsoTicketId, String aSsoSessionId) {
		this(new BCcSeatSessionAuthenticationPrincipal(aSsoTicketId, aSsoSessionId), null);
	}

	/**
	 * Instantiates {@link BCcSeatSessionAuthenticationToken}
	 *
	 * @param aPrincipal principal
	 */
	public BCcSeatSessionAuthenticationToken(BCcSeatSessionAuthenticationPrincipal aPrincipal) {
		this(aPrincipal, null);
	}

	/**
	 * Instantiates {@link BCcSeatSessionAuthenticationToken}
	 *
	 * @param aPrincipal principal
	 * @param aAuthorityCollection authority collection
	 */
	public BCcSeatSessionAuthenticationToken(
			BCcSeatSessionAuthenticationPrincipal aPrincipal,
			Collection<? extends GrantedAuthority> aAuthorityCollection) {
		super(aAuthorityCollection);
		principal = aPrincipal;
		this.setAuthenticated(true);
	}

	@Override
	public BCcSeatSessionAuthenticationPrincipal getPrincipal() {
		return principal;
	}

	@Override
	public Object getCredentials() {
		return "";
	}

	/**
	 * Gets sso ticket id.
	 *
	 * @return the sso ticket id
	 */
	public String getSsoTicketId() {
		return principal.getSsoTicketId();
	}

	/**
	 * Gets sso session id.
	 *
	 * @return the sso session id
	 */
	public String getSsoSessionId() {
		return principal.getSsoSessionId();
	}

}
