package com.bcpraha.prj.psafs.bl.core.session;

import java.util.Locale;
import java.util.TimeZone;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCiSessionUserContext}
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
 * @version $Rev$
 */

public interface BCiSessionUserContext {

	/**
	 * Gets user role
	 *
	 * @return user role
	 */
	BCnUserRole getUserRole();

	/**
	 * Gets identifier of the mandant
	 *
	 * @return identifier of the mandant
	 */
	BCcDataId getMandantId();

	/**
	 * Gets mandant
	 *
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * Gets identifier of the dealer
	 *
	 * @return identifier of the dealer
	 */
	BCcDataId getDealerId();

	/**
	 * Gets array of identifiers of the dealers in the group (main dealer and its subsidiaries)
	 *
	 * @return array of dealer identifiers
	 */
	BCcDataId[] getMainAndSubsidiaryDealerIds();

	/**
	 * Gets identifier of the customer
	 *
	 * @return identifier of the customer
	 */
	BCcDataId getCustomerId();

	/**
	 * Gets the information whether the consent is given
	 *
	 * @return the information whether the consent is given
	 */
	boolean isConsentToPersonalDataProcessingGiven();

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
