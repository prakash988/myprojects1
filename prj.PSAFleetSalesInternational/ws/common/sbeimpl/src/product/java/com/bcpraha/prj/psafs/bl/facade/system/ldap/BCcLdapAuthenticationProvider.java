package com.bcpraha.prj.psafs.bl.facade.system.ldap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.util.StringUtils;

import com.bcpraha.lib.customer.psa.sso.BCiPsaLdapUser;

/**
 * <p>
 * Title: {@link BCcLdapAuthenticationProvider}
 * </p>
 * <p>
 * Description: LDAP Authentication provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 04.12.2020 16:07
 */
public class BCcLdapAuthenticationProvider implements AuthenticationProvider {

	private final Logger logger = LoggerFactory.getLogger(BCcLdapAuthenticationProvider.class);

	private final BCiLdapAuthenticator ldapAuthenticator;
	private final BCiLdapAuthenticator fakeLdapAuthenticator;
	private final boolean useFakeLdap;

	/**
	 * @param aLdapAuthenticator ldap authenticator
	 * @param aFakeLdapAuthenticator fake ldap authenticator
	 * @param aUseFakeLdap use fake ldap
	 */
	public BCcLdapAuthenticationProvider(
			BCiLdapAuthenticator aLdapAuthenticator,
			BCiLdapAuthenticator aFakeLdapAuthenticator,
			boolean aUseFakeLdap) {
		ldapAuthenticator = aLdapAuthenticator;
		fakeLdapAuthenticator = aFakeLdapAuthenticator;
		useFakeLdap = aUseFakeLdap;
	}

	@Override
	public Authentication authenticate(Authentication aAuthentication) throws AuthenticationException {
		if (!(aAuthentication instanceof UsernamePasswordAuthenticationToken)) {
			throw new IllegalStateException("Only UsernamePasswordAuthenticationToken is supported");
		}

		final UsernamePasswordAuthenticationToken userToken = (UsernamePasswordAuthenticationToken) aAuthentication;

		String username = userToken.getName();

		if (this.logger.isDebugEnabled()) {
			this.logger.debug("Processing authentication request for user: " + username);
		}

		if (!StringUtils.hasLength(username)) {
			throw new BadCredentialsException("Empty Username");
		}

		BCiPsaLdapUser ldapUser = useFakeLdap
				? fakeLdapAuthenticator.authenticate(userToken)
				: ldapAuthenticator.authenticate(userToken);

		UsernamePasswordAuthenticationToken result = new UsernamePasswordAuthenticationToken(ldapUser, null);
		result.setDetails(userToken.getDetails());

		return result;
	}

	@Override
	public boolean supports(Class<?> aAuthentication) {
		return UsernamePasswordAuthenticationToken.class.isAssignableFrom(aAuthentication);
	}
}
