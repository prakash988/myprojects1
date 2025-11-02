package com.bcpraha.prj.sdsc.bl.core.extsys.sso;

import java.rmi.server.UID;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.lib.customer.seatde.sso.BCcSeatdeSsoAbstractService;
import com.bcpraha.lib.customer.seatde.sso.enums.BCnSeatdeSsoResponsibilityFilterType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcExternalDwhUserEO;

/**
 * <p>
 * Title: {@link BCcSeatdescSsoDatabaseService}
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 5/29/2019 3:27 PM
 */
public class BCcSeatdescSsoDatabaseService extends BCcSeatdeSsoAbstractService<BCnUserRole, BCiSeatdescSsoUser>
		implements BCiSeatdescSsoService {

	@Autowired
	private BCiDaoManager daoManager;

	@Override
	public String generateTicketId(String aSessionId) {
		return new UID().toString();
	}

	@Override
	public List<BCiSeatdescSsoUser> getUsersForRole(BCnUserRole aUserRole) {

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCcExternalDwhUserEO> externalUserList = systemDAO.getExternalUserList(aUserRole);

		List<BCiSeatdescSsoUser> userList = new ArrayList<>(externalUserList.size());
		for (BCcExternalDwhUserEO ssoUserEO : externalUserList) {
			BCiSeatdescSsoUser ssoUser = resolveSsoUser(ssoUserEO);
			userList.add(ssoUser);
		}

		return userList;
	}

	@Override
	public List<BCiSeatdescSsoUser> getDistrictSalesManagers(String aDealerNumber, BCnSeatdeSsoResponsibilityFilterType... aFilter) {
		return Collections.emptyList();
	}

	@Override
	public List<BCiSeatdescSsoUser> getDistrictFleetSalesManagers(String aDealerNumber, BCnSeatdeSsoResponsibilityFilterType... aFilter) {
		return Collections.emptyList();
	}

	@Override
	public List<BCiSeatdescSsoUser> getRegionalSalesManagers(String aDealerNumber, BCnSeatdeSsoResponsibilityFilterType... aFilter) {
		return Collections.emptyList();
	}

	@Override
	protected BCiSeatdescSsoUser resolveSeatSsoUser(String aSessionId, String aTicketId) {

		if (aTicketId != null) {
			throw new IllegalArgumentException("The ticket id is not supported!");
		}

		Integer sessionId;
		try {
			sessionId = Integer.valueOf(aSessionId);
		}
		catch (NumberFormatException ex) {
			return null;
		}

		BCiSystemDAO ssoUserDAO = daoManager.getSystemDAO();

		BCcExternalDwhUserEO externalUser = ssoUserDAO.findExternalUserBySessionId(sessionId);
		if (externalUser == null) {
			return null;
		}

		BCiSeatdescSsoUser ssoUser = resolveSsoUser(externalUser);
		return ssoUser;
	}

	/**
	 * Resolves the SSO user from the database entity
	 *
	 * @param aExternalUserEO SSO user EO
	 * @return the SSO user
	 */
	private BCiSeatdescSsoUser resolveSsoUser(BCcExternalDwhUserEO aExternalUserEO) {

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		List<BCnUserRole> userRoleList = systemDAO.getExternalUserRoleList(aExternalUserEO.getPortalUserIdent());
		BCnUserRole[] userRoles = userRoleList.toArray(new BCnUserRole[0]);
		String[] regionCodes = resolveStringTokenToArray(aExternalUserEO.getRegionCodes(), ",", false);
		String[] districtCodes = resolveStringTokenToArray(aExternalUserEO.getDistrictCodes(), ",", false);

		BCcgSeatdescSsoUser ssoUser = new BCcgSeatdescSsoUser();
		ssoUser.setPortalUserId(aExternalUserEO.getPortalUserIdent());
		ssoUser.setDealerCode(aExternalUserEO.getDealerNumber());
		ssoUser.setFirstName(aExternalUserEO.getFirstName());
		ssoUser.setLastName(aExternalUserEO.getLastName());
		ssoUser.setLoginName(aExternalUserEO.getLoginName());
		ssoUser.setUserRoles(userRoles);
		ssoUser.setSeatUser(true);
		ssoUser.setSalutationType(aExternalUserEO.getSalutationType());
		ssoUser.setRegionCodes(regionCodes);
		ssoUser.setDistrictCodes(districtCodes);

		return ssoUser;
	}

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
	 * @see com.bcpraha.lib.customers.seatde.sso.BCcSeatdeSsoAbstractService#createDefaultSeatSsoUser()
	 */
	@Override
	protected BCiSeatdescSsoUser createDefaultSeatSsoUser() {
		return BCcgSeatdescSsoUser.getDefaultSsoUser();
	}

	private String[] resolveStringTokenToArray(String aStringForToken, String aDelim, boolean aReturnDelims) {

		if (aStringForToken == null) {
			return null;
		}

		List<String> locValueList = new ArrayList<>();

		StringTokenizer locResolveStringTokenizer = new StringTokenizer(aStringForToken, aDelim, aReturnDelims);

		while (locResolveStringTokenizer.hasMoreElements()) {
			String locValue = (String) locResolveStringTokenizer.nextElement();

			if (locValue != null) {
				locValueList.add(locValue.trim());
			}
		}
		String[] locValueArray = locValueList.toArray(new String[0]);
		return locValueArray;
	}
}
