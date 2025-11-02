package com.bcpraha.prj.hdsm.bl.common.sso;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

import com.bcpraha.lib.customers.hyundaide.sso.BCcHyundaideSsoLocalServiceClient;
import com.bcpraha.lib.customers.hyundaide.sso.BCxHyundaideSsoServiceConnectionException;
import com.bcpraha.lib.customers.hyundaide.sso.enums.BCnHyundaideSsoUserRole;
import com.bcpraha.lib.customers.hyundaide.sso.user.BCcgHyundaideSsoUserProfile;
import com.bcpraha.lib.customers.hyundaide.sso.user.BCiHyundaideSsoUserProfile;

/**
 * <p>
 * Title: {@link BCcSsoBenutzerLocalResolver}
 * </p>
 * <p>
 * Description: SSO benutzer default resolver. Implement method getUserMap which return sso tickets map.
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
public class BCcSsoBenutzerLocalResolver extends BCcHyundaideSsoLocalServiceClient implements BCiSsoBenutzerResolver {

	private static final Date DEFAULT_DATE = new Date(1546297201000L); //2019-01-01T00:00:01

	private String urlLoginPage;

	/**
	 * Constructor
	 */
	public BCcSsoBenutzerLocalResolver() {
		setServiceInitializationFileEncoding("UTF-8");
		setServiceInitializationFileName("hyundaiSsoLocalUser.dat");
	}

	public String getIsAliveResponseMessage() throws BCxHyundaideSsoServiceConnectionException {
		return resolveHyundaiSsoIsAliveResponse();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see BCcHyundaideSsoLocalServiceClient#parseHyundaiSsoUser(java.util.StringTokenizer)
	 */
	@Override
	protected BCiHyundaideSsoUserProfile parseHyundaiSsoUser(StringTokenizer aTokenizer) {

		BCcgHyundaideSsoUserProfile user = new BCcgHyundaideSsoUserProfile();

		user.setPortalAuthenticationMessage(OK_AUTHENTICATION_MESSAGE);
		user.setPortalUserCreateDate(DEFAULT_DATE);
		user.setPortalUserChangeDate(null);

		user.setPortalUserAccountId(aTokenizer.nextToken());
		user.setPortalUserId(aTokenizer.nextToken());
		user.setDealerCode(Integer.parseInt(aTokenizer.nextToken()));
		user.setEmail(aTokenizer.nextToken());
		user.setFirstName(aTokenizer.nextToken());
		user.setLastName(aTokenizer.nextToken());
		user.setTelefon(aTokenizer.nextToken());
		user.setUserPositionId(Integer.parseInt(aTokenizer.nextToken()));
		user.setUserPositionName(aTokenizer.nextToken());


		List<BCnHyundaideSsoUserRole> userRoleList = new ArrayList<>();

		try {
			StringTokenizer userRolesTokenizer = new StringTokenizer(aTokenizer.nextToken(), ",", false);

			while (userRolesTokenizer.hasMoreElements()) {
				String userRoletextNameValue = userRolesTokenizer.nextToken();

				BCnHyundaideSsoUserRole userRole = BCnHyundaideSsoUserRole.findByTextName(userRoletextNameValue);

				if (userRole != null) {
					userRoleList.add(userRole);
				}
			}
		} catch (java.util.NoSuchElementException e) {
			/* no roles defined, this is OK especially for internal workers */
		}

		BCnHyundaideSsoUserRole[] userRoles = userRoleList.toArray(new BCnHyundaideSsoUserRole[userRoleList.size()]);
		user.setUserRoles(userRoles);

		return user;
	}

	@Override
	public Map<String, BCiHyundaideSsoUserProfile> getUserMap() {
		Map<String, BCiHyundaideSsoUserProfile> result = new HashMap<>();
		try {
			result = super.getUserMap();
		}
		catch (BCxHyundaideSsoServiceConnectionException aE) {
		}

		return result;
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
		return false;
	}

}
