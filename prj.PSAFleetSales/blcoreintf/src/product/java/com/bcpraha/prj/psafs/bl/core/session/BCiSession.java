package com.bcpraha.prj.psafs.bl.core.session;

import java.util.Locale;
import java.util.TimeZone;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;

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
 * @date 21.3.2013 12:03:39
 * @version $Rev:$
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
	BCiSessionUser getSessionUser();

	/**
	 * Logs user in
	 * 
	 * @param aUserId Identifier of the user
	 * @param aUserRole User role
	 * @param aMandant Mandant
	 * @param aDealerId Identifier of the dealer. Required for the "dealer" user roles
	 * @param aCustomerId Identifier of the customer. Required for the "customer" user roles
	 * @param aLocale User context locale
	 * @param aTimeZone User context time zone
	 */
	void login(
			BCcDataId aUserId,
			BCnUserRole aUserRole,
			BCnMandant aMandant,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			Locale aLocale,
			TimeZone aTimeZone);

	/**
	 * Logs user in
	 * 
	 * @param aUserId Identifier of the user
	 * @param aUserRole User role
	 * @param aMandant Mandant
	 * @param aDealerId Identifier of the dealer. Required for the "dealer" user roles
	 * @param aCustomerId Identifier of the customer. Required for the "customer" user roles
	 * @param aLocale User context locale
	 * @param aTimeZone User context time zone
	 * @param aForceLogout Indicates whether the logout will occur before starting of login process
	 */
	void login(
			BCcDataId aUserId,
			BCnUserRole aUserRole,
			BCnMandant aMandant,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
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
