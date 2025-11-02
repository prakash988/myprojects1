package com.bcpraha.prj.sdsc.bl.core.session;

import java.util.Locale;
import java.util.TimeZone;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;
import com.bcpraha.prj.sdsc.bl.common.system.BCnMandant;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCiSession}
 * </p>
 * <p>
 * Description: The core session
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev:$
 * @date 30.9.2016 14:07:39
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
	 * @param aDepartment department
	 * @param aMandant Mandant
	 * @param aModule Application module
	 * @param aLocale User context locale
	 * @param aTimeZone User context time zone
	 */
	void login(
			BCcDataId aUserId,
			BCnUserRole aUserRole,
			BCnDepartment aDepartment, BCnMandant aMandant,
			BCnApplicationModule aModule,
			Locale aLocale,
			TimeZone aTimeZone);

	/**
	 * Logs user in
	 *
	 * @param aUserId Identifier of the user
	 * @param aUserRole User role
	 * @param aDepartment department
	 * @param aMandant Mandant
	 * @param aEmulatedSalesmanId identifier of the emulated salesman
	 * @param aModule Application module
	 * @param aLocale User context locale
	 * @param aTimeZone User context time zone
	 * @param aForceLogout Indicates whether the logout will occur before starting of login process
	 */
	void login(
			BCcDataId aUserId,
			BCnUserRole aUserRole,
			BCnDepartment aDepartment, BCnMandant aMandant,
			BCcDataId aEmulatedSalesmanId,
			BCnApplicationModule aModule,
			Locale aLocale,
			TimeZone aTimeZone,
			boolean aForceLogout);

	/**
	 * Changes emulated salesman context
	 *
	 * @param aSalesmanId the identifier of the salesman
	 */
	void changeEmulatedSalesmanContext(BCcDataId aSalesmanId);

	/**
	 * Logs the user out
	 */
	void logout();

	/**
	 * Updates user activity
	 */
	void updateUserActivity();

}
