package com.bcpraha.prj.psafs.bl.core.session;

import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;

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
	 * Gets the current user role
	 * 
	 * @return current user role
	 */
	BCnUserRole getCurrentUserRole();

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
	 * Gets array of the current dealers' identifiers (the group of main dealer and its subsidiaries) 
	 * 
	 * @return array of the current dealers' identifiers
	 */
	BCcDataId[] getCurrentMainAndSubsidiaryDealerIds();

	/**
	 * Gets identifier of the current customer
	 * 
	 * @return identifier of the current customer
	 */
	BCcDataId getCurrentCustomerId();

	/**
	 * Gets the information whether the consent is given
	 *
	 * @return the information whether the consent is given
	 */
	boolean isCurrentConsentToPersonalDataProcessingGiven();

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
	Map<BCnMandant, BCiSessionUserContext> getUserContextMap();

	/**
	 * Check access to the application
	 */
	void checkAccess();

	/**
	 * Changes the current user context according to the code
	 * 
	 * @param aContextCode The new context code
	 */
	void changeUserContext(String aContextCode);

	/**
	 * Changes the current user context according to the mandant
	 * 
	 * @param aMandant The new mandant
	 */
	void changeUserContext(BCnMandant aMandant);

}
