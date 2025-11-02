package com.bcpraha.prj.sdbp.bl.core.session;

import java.util.Locale;
import java.util.TimeZone;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.system.BCnMandant;
import com.bcpraha.prj.sdbp.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCiSessionCoreService}
 * </p>
 * <p>
 * Description: Session Core Service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 16.03.2022 11:12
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
	 * @param aMandant mandant
	 * @param aLocale locale
	 * @param aTimeZone timezone
	 * @param aForceLogout whether the current user should be logged out first
	 */
	void login(
			BCcDataId aUserId,
			BCnUserRole aUserRole,
			BCnMandant aMandant,
			Locale aLocale,
			TimeZone aTimeZone,
			boolean aForceLogout);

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
