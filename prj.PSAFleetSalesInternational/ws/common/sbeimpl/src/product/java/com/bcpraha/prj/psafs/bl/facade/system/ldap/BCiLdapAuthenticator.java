package com.bcpraha.prj.psafs.bl.facade.system.ldap;

import org.springframework.security.core.Authentication;

import com.bcpraha.lib.customer.psa.sso.BCiPsaLdapUser;

/**
 * <p>
 * Title: {@link BCiLdapAuthenticator}
 * </p>
 * <p>
 * Description: LDAP Authenticator
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 25.01.2021 12:47
 */
public interface BCiLdapAuthenticator {

	/**
	 * @param aAuthentication authentication
	 * @return attribute map
	 */
	BCiPsaLdapUser authenticate(Authentication aAuthentication);

}
