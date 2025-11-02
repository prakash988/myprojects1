package com.bcpraha.prj.sdbp.bl.core.extsys.sso;

import com.bcpraha.common.common.BCcHashCodeBuilder;
import com.bcpraha.lib.customer.seatde.sso.user.BCcgSeatdeSsoUser;
import com.bcpraha.prj.sdbp.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCcgSeatdebpSsoUser}
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2009 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Revision:1.1$
 */

public class BCcgSeatdebpSsoUser extends BCcgSeatdeSsoUser<BCnUserRole> implements BCiSeatdebpSsoUser {

	private static BCiSeatdebpSsoUser defaultSsoUser;

	/**
	 * Gets default user
	 *
	 * @return default user
	 */
	public static BCiSeatdebpSsoUser getDefaultSsoUser() {
		if (defaultSsoUser != null) {
			return defaultSsoUser;
		}

		synchronized (BCcgSeatdebpSsoUser.class) {
			if (defaultSsoUser != null) {
				return defaultSsoUser;
			}

			BCcgSeatdebpSsoUser ssoUser = new BCcgSeatdebpSsoUser();
			ssoUser.setDealerCode(null);
			ssoUser.setFirstName(null);
			ssoUser.setLastName(null);
			ssoUser.setLoginName(null);
			ssoUser.setPortalUserId(null);
			ssoUser.setEmail(null);
			ssoUser.setSeatUser(false);
			ssoUser.setUserRoles(new BCnUserRole[0]);

			defaultSsoUser = ssoUser;
			return defaultSsoUser;
		}
	}

	@Override
	public boolean equals(Object aObject) {
		if (this == aObject) {
			return true;
		}
		if (!(aObject instanceof BCcgSeatdebpSsoUser)) {
			return false;
		}
		if (!super.equals(aObject)) {
			return false;
		}
		return true;
	}

	@Override
	public int hashCode() {
		BCcHashCodeBuilder builder = new BCcHashCodeBuilder(super.hashCode(), 37);
		return builder.toHashCode();
	}

	@Override
	public String toString() {
		String sb = "<class type=\"" + this.getClass().getName() + "\">\n" + super.toString() + "</class>\n";
		return sb;
	}

	/**
	 * Serial version UID for serialization interoperability.
	 */
	public static final long serialVersionUID = 1L;

}
