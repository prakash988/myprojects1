package com.bcpraha.prj.psafs.bl.core.session;

import java.util.Locale;
import java.util.TimeZone;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCcProxySession}
 * </p>
 * <p>
 * Description: Proxy session.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.zakutny
 * @date 21.3.2013 11:07:11
 * @version $Rev: 297 $
 */
public class BCcProxySession implements BCiSession {

	@Override
	public Object clone() {
		try {
			Object clone = super.clone();
			return clone;
		}
		catch (CloneNotSupportedException ex) {
			throw new InternalError("Clone has failed!");
		}
	}

	@Override
	public BCiSessionUser getSessionUser() {
		BCiSession session = BCsSessionUtils.getSessionFromMDC();
		if (session == null) {
			return BCcSessionUser.NOT_LOGGED_USER;
		}
		return session.getSessionUser();
	}

	@Override
	public void login(BCcDataId aUserId, BCnUserRole aUserRole, BCnMandant aMandant, BCcDataId aDealerId, BCcDataId aCustomerId, Locale aLocale, TimeZone aTimeZone) {
		throw BCsExceptionFactory.illegalStateException("You cannot invoke login from proxy session object!", null);
	}

	@Override
	public void login(
			BCcDataId aUserId,
			BCnUserRole aUserRole,
			BCnMandant aMandant,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			Locale aLocale,
			TimeZone aTimeZone, boolean aForceLogout) {
		throw BCsExceptionFactory.illegalStateException("You cannot invoke login from proxy session object!", null);
	}

	@Override
	public void logout() {
		throw BCsExceptionFactory.illegalStateException("You cannot invoke logout from proxy session object!", null);
	}

	@Override
	public void updateUserActivity() {
		throw BCsExceptionFactory.illegalStateException("You cannot invoke update of user activity from proxy session object!", null);
	}

}
