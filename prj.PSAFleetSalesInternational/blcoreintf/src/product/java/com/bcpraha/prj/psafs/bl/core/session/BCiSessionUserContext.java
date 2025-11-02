package com.bcpraha.prj.psafs.bl.core.session;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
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
	 * Gets identifier of the market
	 *
	 * @return identifier of the market
	 */
	BCcDataId getMarketId();

	/**
	 * It indicates whether the market is international
	 *
	 * @return indicates whether the market is international
	 */
	boolean isInternationalMarket();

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
	 * @return map from market id to mandant id
	 */
	Map<BCcDataId, Set<BCcDataId>> getMarketMandantRestrictionMap();

	/**
	 * Gets identifier of the dealer
	 *
	 * @return identifier of the dealer
	 */
	BCcDataId getDealerId();

	/**
	 * Gets list of identifiers of the dealers in the group (main dealer and its subsidiaries)
	 *
	 * @return array of dealer identifiers
	 */
	List<BCcDataId> getMainAndSubsidiaryDealerIdList();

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
	 * Gets the information whether the confidential data is accessible
	 *
	 * @return the information whether the confidential data is accessible
	 */
	boolean isConfidentialDataAccessible();

	/**
	 * @return locale id
	 */
	BCcDataId getLocaleId();

	/**
	 * Gets locale for the user context
	 *
	 * @return locale for the user context
	 */
	Locale getLocale();

	/**
	 * @return formatting locale id
	 */
	BCcDataId getFormattingLocaleId();

	/**
	 * Gets formatting locale for the user context
	 *
	 * @return formatting locale for the user context
	 */
	Locale getFormattingLocale();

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
