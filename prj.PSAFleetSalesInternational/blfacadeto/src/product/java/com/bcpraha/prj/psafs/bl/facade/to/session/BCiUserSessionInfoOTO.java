package com.bcpraha.prj.psafs.bl.facade.to.session;

import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiLanguageKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSystemMessageOTO;

/**
 * <p>
 * Title: {@link BCiUserSessionInfoOTO}
 * </p>
 * <p>
 * Description: User session info OTO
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
 * @date 4.2.2013 18:53:34
 */
@PlTO
public interface BCiUserSessionInfoOTO extends BCiOutputDataObject {

	/**
	 * Gets identifier of the user
	 *
	 * @return identifier of the user
	 */
	BCcDataId getUserId();

	/**
	 * Gets user display name
	 *
	 * @return user display name
	 */
	String getDisplayName();

	/**
	 * Gets user role
	 *
	 * @return user role
	 */
	BCnUserRole getUserRole();

	/**
	 * Indicates whether the user is dealer user according his user role
	 *
	 * @return <code>true</code> if the user is dealer user according his user role; otherwise
	 * 		<code>false</code>
	 */
	boolean getIsDealerUser();

	/**
	 * Gets dealer info
	 *
	 * @return dealer info
	 */
	BCiDealerInfoOTO getDealerInfo();

	/**
	 * Indicates whether the user is customer user according his user role
	 *
	 * @return <code>true</code> if the user is customer user according his user role; otherwise
	 * 		<code>false</code>
	 */
	boolean getIsCustomerUser();

	/**
	 * @return is consent to personal data processing given
	 */
	boolean getIsConsentToPersonalDataProcessingGiven();

	/**
	 * Gets theme
	 *
	 * @return theme
	 */
	BCnTheme getTheme();

	/**
	 * @return the name of current market
	 */
	String getMarketName();

	/**
	 * Gets mandant
	 *
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * @return is login possibilities choice needed
	 */
	boolean isLoginPossibilitiesChoiceNeeded();

	/**
	 * Gets available user login possibilities. This array contains all user login possibilities
	 * except the current login possibility.
	 *
	 * @return Array of user login possibilities.
	 */
	BCiUserLoginPossibilityOTO[] getAvailableUserLoginPossibilities();

	/**
	 * Gets the configuration of the portlet layout for the user
	 *
	 * @return portlet matrix (columns x rows)
	 */
	BCiPortletInfoOTO[][] getPortletLayout();

	/**
	 * @return User manual list
	 */
	List<BCiUserManualInfoOTO> getUserManualList();

	/**
	 * @return language
	 */
	BCiLanguageKeyValueOTO getLanguage();

	/**
	 * @return the locale
	 */
	Locale getLocale();

	/**
	 * @return the locale for formatting
	 */
	Locale getFormattingLocale();

	/**
	 * @return time zone
	 */
	TimeZone getTimeZone();

	/**
	 * Gets the system message if it has to be shown to the user; otherwise <code>null</code>
	 *
	 * @return system message
	 */
	BCiSystemMessageOTO getSystemMessage();

	/* Action securities */

	/**
	 * Indicates whether user can change the user role or mandant(s)
	 *
	 * @return permission level for the change of the user role and mandant(s)
	 */
	BCnPermissionLevel getChangeUserLoginPossibilityPermissionLevel();

	/**
	 * Gets permission levels
	 *
	 * @return permission levels for the actions accessible from the main menu
	 */
	BCiUserActionPermissionsOTO getUserActionPermissions();
}
