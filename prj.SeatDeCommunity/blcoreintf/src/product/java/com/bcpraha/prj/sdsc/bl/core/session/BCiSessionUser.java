package com.bcpraha.prj.sdsc.bl.core.session;

import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;
import com.bcpraha.prj.sdsc.bl.common.system.BCnMandant;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCiSessionUser}
 * </p>
 * <p>
 * Description: Core session user
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 295 $
 */

public interface BCiSessionUser extends Cloneable {

	/**
	 * Creates and returns a copy of this object
	 *
	 * @return Clone of this instance
	 * @see Object#clone()
	 */
	Object clone();

	/* General data */

	/**
	 * Indicates whether the user is logged in
	 *
	 * @return <code>true</code> if the user is logged; otherwise <code>false</code>
	 */
	boolean isLogged();

	/**
	 * Gets information about the user Id
	 *
	 * @return information about the user Id
	 */
	BCcDataId getUserId();

	/**
	 * Gets the identifier of the user session
	 *
	 * @return the identifier of the user session
	 */
	BCcDataId getUserSessionId();

	/**
	 * Gets user's display name
	 *
	 * @return user's display name
	 */
	String getUserDisplayName();

	/* User context specified data */

	/**
	 * Gets the application module
	 *
	 * @return the application module
	 */
	BCnApplicationModule getCurrentApplicationModule();

	/**
	 * Gets the current user role
	 *
	 * @return current user role
	 */
	BCnUserRole getCurrentUserRole();

	/**
	 * Gets identifier of the current department
	 *
	 * @return identifier of the current department
	 */
	BCcDataId getCurrentDepartmentId();

	/**
	 * Gets the current department
	 *
	 * @return the current department
	 */
	BCnDepartment getCurrentDepartment();

	/**
	 * Gets identifier of the current mandant
	 *
	 * @return identifier of the current mandant
	 */
	BCcDataId getCurrentMandantId();

	/**
	 * Gets the current mandant
	 *
	 * @return the current mandant
	 */
	BCnMandant getCurrentMandant();

	/**
	 * Gets identifier of the current dealer
	 *
	 * @return identifier of the current dealer
	 */
	BCcDataId getCurrentDealerId();

	/**
	 * Gets identifier of the current salesman
	 *
	 * @return identifier of the current salesman
	 */
	BCcDataId getCurrentSalesmanId();

	/**
	 * Gets identifier of the current emulated salesman id
	 *
	 * @return identifier of the current emulated salesman
	 */
	BCcDataId getCurrentEmulatedSalesmanId();

	/**
	 * Gets set of region identifiers which the user can manage
	 *
	 * @return set of region identifiers; <code>null</code> stands for all regions
	 */
	Set<BCcDataId> getManagedRegionIdSet();

	/**
	 * Gets set of district identifiers which the user can manage
	 *
	 * @return set of district identifiers; <code>null</code> stands for all districts
	 */
	Set<BCcDataId> getManagedDistrictIdSet();

	/**
	 * Indicates whether the last agreement has been accepted or not
	 *
	 * @return <code>true</code> if the last agreement was accepted
	 */
	boolean isCurrentLastAgreementAccepted();

	/**
	 * Gets the current locale for the session
	 *
	 * @return the current locale for the session
	 */
	Locale getCurrentLocale();

	/**
	 * Gets the current time zone for the session
	 *
	 * @return the current time zone for the session
	 */
	TimeZone getCurrentTimeZone();

	/**
	 * Gets security manager
	 *
	 * @return security manager
	 */
	BCiSecurityManager getCurrentSecurityManager();

	/**
	 * @return current user context code
	 */
	String getCurrentUserContextCode();

	/**
	 * Gets primary user context
	 *
	 * @return primary user context
	 */
	BCiSessionUserContext getPrimaryUserContext();

	/**
	 * Gets user context map
	 *
	 * @return user context map
	 */
	Map<BCiSessionUserContextKey, BCiSessionUserContext> getUserContextMap();

	/**
	 * Check access to the application
	 */
	void checkAccess();

	/**
	 * Checks user authorization for department/application module
	 *
	 * @param aDepartment the department
	 * @param aApplicationModule the application module
	 * @return true if the context is authorize otherwise return false
	 */
	boolean checkUserContextAuthorization(BCnDepartment aDepartment, BCnApplicationModule aApplicationModule);

	/**
	 * Changes the current user context according to the code
	 *
	 * @param aContextCode The new context code
	 */
	void changeUserContext(String aContextCode);

	/**
	 * Changes the current user context according to the context data
	 *
	 * @param aDepartment the department
	 * @param aApplicationModule the application module
	 */
	void changeUserContext(BCnDepartment aDepartment, BCnApplicationModule aApplicationModule);

}
