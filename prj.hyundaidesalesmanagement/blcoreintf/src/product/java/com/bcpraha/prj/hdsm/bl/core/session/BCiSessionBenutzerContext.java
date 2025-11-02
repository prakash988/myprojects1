package com.bcpraha.prj.hdsm.bl.core.session;

import java.util.Locale;
import java.util.TimeZone;

import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiSessionBenutzerContext}
 * </p>
 * <p>
 * Description: Core session user context
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 3567 $
 */

public interface BCiSessionBenutzerContext {

	/**
	 * Gets user role
	 *
	 * @return user role
	 */
	BCnBenutzerRolle getBenutzerRolle();

	/**
	 * Gets identifier of the mandant
	 *
	 * @return identifier of the mandant
	 */
	Long getMandantId();

	/**
	 * Gets mandant
	 *
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * Gets identifier of the haendler
	 *
	 * @return identifier of the haendler
	 */
	Long getIdHaendler();

	/**
	 * Gets array of identifiers of the dealers in the group (main haendler and its subsidiaries)
	 *
	 * @return array of haendler identifiers
	 */
	Long[] getMainAndSubsidiaryHaendlerIds();

	/**
	 * Gets locale for the user context
	 *
	 * @return locale for the user context
	 */
	Locale getLocale();

	/**
	 * Gets time zone for the user context
	 *
	 * @return time zone for the user context
	 */
	TimeZone getTimeZone();

	/**
	 * Gets security manager
	 *
	 * @return security manager
	 */
	BCiSecurityManager getSecurityManager();

}
