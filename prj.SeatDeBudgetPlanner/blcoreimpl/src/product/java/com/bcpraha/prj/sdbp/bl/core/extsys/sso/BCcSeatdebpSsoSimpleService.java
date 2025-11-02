package com.bcpraha.prj.sdbp.bl.core.extsys.sso;

import java.util.Objects;
import java.util.StringTokenizer;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.lib.customer.seatde.sso.BCcSeatdeSsoSimpleService;
import com.bcpraha.prj.sdbp.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCcSeatdebpSsoSimpleService}
 * </p>
 * <p>
 * Description: Simple SSO service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 16. 2. 2016 16:37:28
 */
public class BCcSeatdebpSsoSimpleService extends BCcSeatdeSsoSimpleService<BCnUserRole, BCiSeatdebpSsoUser> implements
		BCiSeatdebpSsoService {

	@Override
	protected BCnUserRole[] createUserRoleArray(int aSize) {
		return new BCnUserRole[aSize];
	}

	@Override
	protected BCnUserRole findUserRole(String aUserRoleCode) {
		return BCnUserRole.findItem(aUserRoleCode);
	}

	@Override
	protected BCiSeatdebpSsoUser parseSeatSsoUser(StringTokenizer aTokenizer) {

		String userIdValue = StringUtils.defaultIfEmpty(aTokenizer.nextToken(), null);
		String dealerCode = StringUtils.defaultIfEmpty(aTokenizer.nextToken(), null);
		String userLoginName = StringUtils.defaultIfEmpty(aTokenizer.nextToken(), null);
		String userFirstName = StringUtils.defaultIfEmpty(aTokenizer.nextToken(), null);
		String userSurname = StringUtils.defaultIfEmpty(aTokenizer.nextToken(), null);
		String userRolesValue = StringUtils.defaultIfEmpty(aTokenizer.nextToken(), null);

		Integer userId = Integer.valueOf(userIdValue);

		Pattern pattern = Pattern.compile(",");

		BCnUserRole[] userRoles = pattern.splitAsStream(userRolesValue)
				.map(this::findUserRole)
				.filter(Objects::nonNull)
				.toArray(this::createUserRoleArray);

		BCcgSeatdebpSsoUser ssoUser = new BCcgSeatdebpSsoUser();

		ssoUser.setPortalUserId(userId);
		ssoUser.setDealerCode(dealerCode);
		ssoUser.setFirstName(userFirstName);
		ssoUser.setLastName(userSurname);
		ssoUser.setLoginName(userLoginName);
		ssoUser.setEmail(null);
		ssoUser.setUserRoles(userRoles);
		ssoUser.setSeatUser(true);

		return ssoUser;
	}

	@Override
	protected BCiSeatdebpSsoUser createDefaultSeatSsoUser() {
		return BCcgSeatdebpSsoUser.getDefaultSsoUser();
	}

}
