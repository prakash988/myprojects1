package com.bcpraha.prj.psafs.bl.core.session;

import java.util.TimeZone;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCiSessionCoreService}
 * </p>
 * <p>
 * Description: Session Core Service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 09.07.2020 15:12
 */
public interface BCiSessionCoreService {

	/**
	 * Updates current user data
	 *
	 * @return user id
	 */
	BCcDataId updateUserData();

	/**
	 * Login.
	 *
	 * @param aUserId user id
	 * @param aUserRole user role
	 * @param aMarketId market
	 * @param aMandant mandant
	 * @param aDealerId dealer id
	 * @param aCustomerId customer id
	 * @param aTimeZone timezone
	 * @param aForceLogout whether the current user should be logged out first
	 */
	void login(
			BCcDataId aUserId,
			BCnUserRole aUserRole,
			BCcDataId aMarketId,
			BCnMandant aMandant,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			TimeZone aTimeZone,
			boolean aForceLogout);

	/**
	 * @param aUserSessionId user session id
	 */
	void login(BCcDataId aUserSessionId);

	/**
	 * Creates session user from stored user session. The session user is not currently logged in!
	 *
	 * @param aUserSessionId user session id
	 * @return session user
	 */
	BCiSessionUser createSessionUser(BCcDataId aUserSessionId);

	/**
	 * Gets session user.
	 *
	 * @return current session user or null
	 */
	BCiSessionUser getSessionUser();

	/**
	 * logs out the user
	 */
	void logout();
}
