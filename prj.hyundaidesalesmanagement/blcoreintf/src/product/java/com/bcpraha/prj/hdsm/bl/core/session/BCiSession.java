package com.bcpraha.prj.hdsm.bl.core.session;

import java.util.Locale;
import java.util.TimeZone;

import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;

/**
 * <p>
 * Title: {@link BCiSession}
 * </p>
 * <p>
 * Description: Core session
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.zakutny
 * @version $Rev:$
 * @date 21.3.2013 12:03:39
 */
public interface BCiSession extends Cloneable {

	/**
	 * Creates and returns a copy of this object
	 *
	 * @return Clone of this instance
	 * @see Object#clone()
	 */
	Object clone();

	/**
	 * @return session user
	 */
	BCiSessionBenutzer getSessionBenutzer();

	/**
	 * Logs user in
	 *
	 * @param aIdBenutzer Identifier of the user
	 * @param aBenutzerRolle User role
	 * @param aIdHaendler Identifier of the haendler. Required for the "haendler" user roles
	 * @param aLocale User context locale
	 * @param aTimeZone User context time zone
	 */
	void login(
			Long aIdBenutzer,
			BCnBenutzerRolle aBenutzerRolle,
			Long aIdHaendler,
			Locale aLocale,
			TimeZone aTimeZone);

	/**
	 * Logs user in
	 *
	 * @param aIdBenutzer Identifier of the user
	 * @param aBenutzerRolle User role
	 * @param aIdHaendler Identifier of the haendler. Required for the "haendler" user roles
	 * @param aLocale User context locale
	 * @param aTimeZone User context time zone
	 * @param aForceLogout Indicates whether the logout will occur before starting of login process
	 */
	void login(
			Long aIdBenutzer,
			BCnBenutzerRolle aBenutzerRolle,
			Long aIdHaendler,
			Locale aLocale,
			TimeZone aTimeZone,
			boolean aForceLogout);

	/**
	 * Logs the user out
	 */
	void logout();

	/**
	 * Updates user activity
	 */
	void updateUserActivity();

}
