package com.bcpraha.prj.sdbp.bl.core.extsys.sso;

import de.seat.CentralServices.P2062Services.UserInformationType;
import de.seat.Util.Benutzer;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;

import com.bcpraha.common.spring.common.AutowiredLogger;
import com.bcpraha.lib.customer.seatde.sso.BCcSeatdeSsoSeatService;
import com.bcpraha.prj.sdbp.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCcSeatdebpSsoSeatService}
 * </p>
 * <p>
 * Description: SEAT SSO service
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
 * @date 16. 2. 2016 16:35:57
 */
public class BCcSeatdebpSsoSeatService extends BCcSeatdeSsoSeatService<BCnUserRole, BCiSeatdebpSsoUser> implements BCiSeatdebpSsoService {

	@AutowiredLogger
	private Logger log;

	@Override
	protected int getApplicationId() {
		return 83;
	}

	@Override
	protected BCnUserRole[] createUserRoleArray(int aSize) {
		return new BCnUserRole[aSize];
	}

	@Override
	protected BCnUserRole findUserRole(String aUserRoleCode) {
		return BCnUserRole.findItem(aUserRoleCode);
	}

	@Override
	protected BCiSeatdebpSsoUser createSeatSsoUser(Benutzer aBenutzer, BCnUserRole[] aUserRoles) {

		BCcgSeatdebpSsoUser ssoUser = new BCcgSeatdebpSsoUser();
		ssoUser.setDealerCode(aBenutzer.getOrganisation());
		ssoUser.setFirstName(aBenutzer.getVorname());
		ssoUser.setLastName(aBenutzer.getZuname());
		ssoUser.setLoginName(aBenutzer.getLoginname());
		ssoUser.setPortalUserId(aBenutzer.getUserID());
		ssoUser.setEmail(aBenutzer.getEmail());
		ssoUser.setSeatUser(true);
		ssoUser.setUserRoles(aUserRoles);

		if (log != null) {
			log.debug("UserName: [" + ssoUser.getFirstName() + " " + ssoUser.getLastName() + "], LoginName: [" + ssoUser.getLoginName()
					+ "], PortalUserId: [" + ssoUser.getPortalUserId() + "], userRoles: ["
					+ StringUtils.join(aBenutzer.getApplikationsrollen(this.getApplicationId()), ", ") + "]");
		}

		return ssoUser;
	}

	@Override
	protected BCiSeatdebpSsoUser createSeatSsoUser(UserInformationType aUserInformation) {
		throw new UnsupportedOperationException("Method createSeatSsoUser not yet implemented.");
	}

	@Override
	protected BCiSeatdebpSsoUser createDefaultSeatSsoUser() {
		return BCcgSeatdebpSsoUser.getDefaultSsoUser();
	}

	@Override
	protected boolean isThrowExceptionEnabled() {
		return false;
	}

}
