package com.bcpraha.prj.hdsm.bl.common.sso;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.lib.customers.hyundaide.sso.BCcHyundaideSsoSoapServiceClient;
import com.bcpraha.lib.customers.hyundaide.sso.BCxHyundaideSsoServiceConnectionException;
import com.bcpraha.lib.customers.hyundaide.sso.user.BCiHyundaideSsoUserProfile;

/**
 * <p>
 * Title: {@link BCcSsoBenutzerSoapServiceResolver}
 * </p>
 * <p>
 * Description: SSO benutzer default resolver. Do not return map of tickets
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 3/14/2019 10:31 AM
 */
public class BCcSsoBenutzerSoapServiceResolver extends BCcHyundaideSsoSoapServiceClient implements BCiSsoBenutzerResolver {

	private String urlLoginPage;

	public BCcSsoBenutzerSoapServiceResolver() throws BCxHyundaideSsoServiceConnectionException {
	}

	@Override
	public Map<String, BCiHyundaideSsoUserProfile> getUserMap() {
		return new HashMap<>();
	}

	@Override
	public String getUrlLoginPage() {
		return this.urlLoginPage;
	}

	/**
	 * @param aUrlLoginPage the urlLoginPage to set
	 */
	public void setUrlLoginPage(String aUrlLoginPage) {
		urlLoginPage = aUrlLoginPage;
	}

	@Override
	public boolean isHyundaiSso() {
		return true;
	}

}
