package com.bcpraha.prj.sdbp.bl.core.security;

import java.util.Collection;

import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;

import com.bcpraha.prj.sdbp.bl.core.extsys.sso.BCiSeatdebpSsoUser;

/**
 * <p>
 * Title: {@link BCcSeatLoginAuthenticationToken}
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
public class BCcSeatLoginAuthenticationToken extends AbstractAuthenticationToken {

	private final BCiSeatdebpSsoUser seatSsoUser;

	/**
	 * Instantiates {@link BCcSeatLoginAuthenticationToken}
	 *
	 * @param aSeatSsoUser principal
	 */
	public BCcSeatLoginAuthenticationToken(BCiSeatdebpSsoUser aSeatSsoUser) {
		this(aSeatSsoUser, null);
	}

	/**
	 * Instantiates {@link BCcSeatLoginAuthenticationToken}
	 *
	 * @param aSeatSsoUser principal
	 * @param aAuthorityCollection authority collection
	 */
	public BCcSeatLoginAuthenticationToken(
			BCiSeatdebpSsoUser aSeatSsoUser,
			Collection<? extends GrantedAuthority> aAuthorityCollection) {
		super(aAuthorityCollection);
		seatSsoUser = aSeatSsoUser;
		this.setAuthenticated(true);
	}

	@Override
	public BCiSeatdebpSsoUser getPrincipal() {
		return seatSsoUser;
	}

	@Override
	public Object getCredentials() {
		return "";
	}

}
