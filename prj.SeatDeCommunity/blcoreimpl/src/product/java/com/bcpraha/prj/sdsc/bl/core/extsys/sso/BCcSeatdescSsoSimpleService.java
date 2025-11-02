package com.bcpraha.prj.sdsc.bl.core.extsys.sso;

import java.util.Objects;
import java.util.StringTokenizer;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.lib.customer.seatde.sso.BCcSeatdeSsoSimpleService;
import com.bcpraha.prj.sdsc.bl.common.system.BCnSalutationType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCcSeatdescSsoSimpleService}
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
public class BCcSeatdescSsoSimpleService extends BCcSeatdeSsoSimpleService<BCnUserRole, BCiSeatdescSsoUser> implements
		BCiSeatdescSsoService {

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.lib.customers.seatde.sso.BCcSeatdeSsoAbstractService#createUserRoleArray(int)
	 */
	@Override
	protected BCnUserRole[] createUserRoleArray(int aSize) {
		return new BCnUserRole[aSize];
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.lib.customers.seatde.sso.BCcSeatdeSsoAbstractService#findUserRole(java.lang.String)
	 */
	@Override
	protected BCnUserRole findUserRole(String aUserRoleCode) {
		return BCnUserRole.findItem(aUserRoleCode);
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.lib.customers.seatde.sso.BCcSeatdeSsoSimpleService#parseSeatSsoUser(java.util.StringTokenizer)
	 */
	@Override
	protected BCiSeatdescSsoUser parseSeatSsoUser(StringTokenizer aTokenizer) {

		String userIdValue = StringUtils.defaultIfEmpty(aTokenizer.nextToken(), null);
		String dealerCode = StringUtils.defaultIfEmpty(aTokenizer.nextToken(), null);
		String userLoginName = StringUtils.defaultIfEmpty(aTokenizer.nextToken(), null);
		String userFirstName = StringUtils.defaultIfEmpty(aTokenizer.nextToken(), null);
		String userSurname = StringUtils.defaultIfEmpty(aTokenizer.nextToken(), null);
		String userRolesValue = StringUtils.defaultIfEmpty(aTokenizer.nextToken(), null);
		String userSalutationTypeValue = null;
		if (aTokenizer.hasMoreElements()) {
			userSalutationTypeValue = aTokenizer.nextToken();
		}
		String userRegionCodesValue = null;
		if (aTokenizer.hasMoreElements()) {
			userRegionCodesValue = aTokenizer.nextToken();
		}
		String userDistrictCodesValue = null;
		if (aTokenizer.hasMoreElements()) {
			userDistrictCodesValue = aTokenizer.nextToken();
		}

		Integer userId = Integer.valueOf(userIdValue);

		Pattern pattern = Pattern.compile(",");

		BCnUserRole[] userRoles = pattern.splitAsStream(userRolesValue)
				.map(this::findUserRole)
				.filter(Objects::nonNull)
				.toArray(this::createUserRoleArray);

		BCnSalutationType userSalutationType = null;
		if (userSalutationTypeValue != null) {
			userSalutationType = BCnSalutationType.findItem(userSalutationTypeValue);
		}

		String[] userRegionCodes = StringUtils.split(userRegionCodesValue, ",");
		String[] userDistrictCodes = StringUtils.split(userDistrictCodesValue, ",");

		BCcgSeatdescSsoUser ssoUser = new BCcgSeatdescSsoUser();

		ssoUser.setPortalUserId(userId);
		ssoUser.setDealerCode(dealerCode);
		ssoUser.setFirstName(userFirstName);
		ssoUser.setLastName(userSurname);
		ssoUser.setLoginName(userLoginName);
		ssoUser.setUserRoles(userRoles);
		ssoUser.setSeatUser(true);
		ssoUser.setSalutationType(userSalutationType);
		ssoUser.setRegionCodes(userRegionCodes);
		ssoUser.setDistrictCodes(userDistrictCodes);

		return ssoUser;
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.lib.customers.seatde.sso.BCcSeatdeSsoAbstractService#createDefaultSeatSsoUser()
	 */
	@Override
	protected BCiSeatdescSsoUser createDefaultSeatSsoUser() {
		return BCcgSeatdescSsoUser.getDefaultSsoUser();
	}

}
