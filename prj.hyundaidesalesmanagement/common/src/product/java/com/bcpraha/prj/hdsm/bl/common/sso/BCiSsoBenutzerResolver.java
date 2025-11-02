package com.bcpraha.prj.hdsm.bl.common.sso;

import java.util.Map;

import com.bcpraha.lib.customers.hyundaide.sso.BCiHyundaideSsoServiceClient;
import com.bcpraha.lib.customers.hyundaide.sso.user.BCiHyundaideSsoUserProfile;

/**
 * <p>
 * Title: {@link BCiSsoBenutzerResolver}
 * </p>
 * <p>
 * Description: SSO benutzer resolver interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 3/14/2019 10:23 AM
 */
public interface BCiSsoBenutzerResolver extends BCiHyundaideSsoServiceClient {

	/**
	 * @return User map with sso users from .dat file
	 */
	Map<String, BCiHyundaideSsoUserProfile> getUserMap();

	/**
	 * @return URL to login page
	 */
	String getUrlLoginPage();

	/**
	 * @return true if SSO is connected to Hyundai SSO service, else return false.
	 */
	boolean isHyundaiSso();
}
