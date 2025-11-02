package com.bcpraha.prj.hdsm.bl.core.session;

import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiSessionBenutzer}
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

public interface
BCiSessionBenutzer extends Cloneable {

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
	Long getIdBenutzer();

	/**
	 * Gets the identifier of the user session
	 * 
	 * @return the identifier of the user session
	 */
	Long getBenutzerSessionId();
	
	/**
	 * Gets user's display name
	 * 
	 * @return user's display name
	 */
	String getBenutzerDisplayName();

	/* User context specified data */

	/**
	 * Gets the current user role
	 * 
	 * @return current user role
	 */
	BCnBenutzerRolle getCurrentBenutzerRole();

	/**
	 * Gets identifier of the current mandant
	 * 
	 * @return identifier of the current mandant
	 */
	Long getCurrentMandantId();

	/**
	 * Gets the current mandant
	 * 
	 * @return the current mandant
	 */
	BCnMandant getCurrentMandant();

	/**
	 * Gets identifier of the current haendler
	 * 
	 * @return identifier of the current haendler
	 */
	Long getCurrentIdHaendler();

	/**
	 * Gets array of the current dealers' identifiers (the group of main haendler and its subsidiaries)
	 * 
	 * @return array of the current dealers' identifiers
	 */
	Long[] getCurrentMainAndSubsidiaryHaendlerIds();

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
	BCiSessionBenutzerContext getPrimaryBenutzerContext();

	/**
	 * Gets user context map
	 * 
	 * @return user context map
	 */
	Map<BCnMandant, BCiSessionBenutzerContext> getBenutzerContextMap();

	/**
	 * Check access to the application
	 */
	void checkAccess();

	/**
	 * Changes the current user context according to the code
	 * 
	 * @param aContextCode The new context code
	 */
	void changeBenutzerContext(String aContextCode);

	/**
	 * Changes the current user context according to the mandant
	 * 
	 * @param aMandant The new mandant
	 */
	void changeBenutzerContext(BCnMandant aMandant);

}
