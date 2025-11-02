package com.bcpraha.prj.psafs.bl.core.session;

import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.security.BCiSecurityManager;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRoleGroup;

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
	 * Gets the identification of the user (in the SSO)
	 *
	 * @return the identification of the user
	 */
	String getUserIdent();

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
	 * Gets the current user role group
	 *
	 * @return current user role group
	 */
	BCnUserRoleGroup getCurrentUserRoleGroup();

	/**
	 * Gets identifier of the current market
	 *
	 * @return identifier of the current market
	 */
	BCcDataId getCurrentMarketId();

	/**
	 * It indicates whether the current market is international one
	 *
	 * @return indicates whether the current market is international one
	 */
	boolean isCurrentMarketInternational();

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
	 * @return the current map of restrictions from market id to mandant id
	 */
	Map<BCcDataId, Set<BCcDataId>> getCurrentMarketMandantRestrictionMap();

	/**
	 * Gets identifier of the current dealer
	 *
	 * @return identifier of the current dealer
	 */
	BCcDataId getCurrentDealerId();

	/**
	 * Gets list of the current dealers' identifiers (the group of main dealer and its subsidiaries)
	 *
	 * @return array of the current dealers' identifiers
	 */
	List<BCcDataId> getCurrentMainAndSubsidiaryDealerIdList();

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
	 * Gets the information whether the confidential data is accessible
	 *
	 * @return the information whether the confidential data is accessible
	 */
	boolean isCurrentConfidentialDataAccessible();

	/**
	 * @return current locale id
	 */
	BCcDataId getCurrentLocaleId();

	/**
	 * Gets the current locale for the session
	 *
	 * @return the current locale for the session
	 */
	Locale getCurrentLocale();

	/**
	 * @return current formatting locale id
	 */
	BCcDataId getCurrentFormattingLocaleId();

	/**
	 * Gets the current formatting locale for the session
	 *
	 * @return the current formatting locale for the session
	 */
	Locale getCurrentFormattingLocale();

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
	 * Gets user context map (key=marketId)
	 *
	 * @return user context map
	 */
	Map<BCcDataId, BCiSessionUserContext> getUserContextMap();

	/**
	 * @return expires at
	 */
	Date getSessionUserExpiresAt();

	/**
	 * Changes the current user context according to the code
	 *
	 * @param aContextCode The new context code
	 */
	void changeUserContext(String aContextCode);

	/**
	 * Changes the current user context according to the market id
	 *
	 * @param aMarketId The new market id
	 */
	void changeUserContext(BCcDataId aMarketId);

}
