package com.bcpraha.prj.hdsm.common.to.session;

import java.util.List;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMandant;
import com.bcpraha.prj.hdsm.common.to.system.BCiRechtItemOTO;
import com.bcpraha.prj.hdsm.common.to.system.BCiSystemMessageOTO;

/**
 * <p>
 * Title: {@link BCiBenutzerSessionInfoOTO}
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
 * @version $Rev: 3568 $
 * @date 4.2.2013 18:53:34
 */
@PlTO
public interface BCiBenutzerSessionInfoOTO extends BCiOutputDataObject {

	/**
	 * Gets identifier of the user
	 *
	 * @return identifier of the user
	 */
	Long getIdBenutzer();

	/**
	 * Gets identifier of the haendler
	 *
	 * @return identifier of the haendler
	 */
	Long getIdHaendler();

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
	BCnBenutzerRolle getBenutzerRolle();

	/**
	 * Indicates whether the user is haendler user according his user role
	 *
	 * @return <code>true</code> if the user is haendler user according his user role; otherwise
	 * 		<code>false</code>
	 */
	boolean getIsHaendlerBenutzer();

	/**
	 * Indicates whether the user is customer user according his user role
	 *
	 * @return <code>true</code> if the user is customer user according his user role; otherwise
	 * 		<code>false</code>
	 */
	boolean getIsCustomerBenutzer();

	/**
	 * @return is consent to personal data processing given
	 */
	boolean getIsConsentToPersonalDataProcessingGiven();

	/**
	 * Gets mandant
	 *
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * Gets available user login possibilities. This array contains all user login possibilities
	 * except the current login possibility.
	 *
	 * @return Array of user login possibilities.
	 */
	BCiBenutzerLoginPossibilityOTO[] getAvailableBenutzerLoginPossibilities();

	/**
	 * Gets the configuration of the portlet layout for the user
	 *
	 * @return portlet matrix (colums x rows)
	 */
	BCiPortletInfoOTO[][] getPortletLayout();

	/**
	 * @return User manual list
	 */
	List<BCiBenutzerManualInfoOTO> getBenutzerManualList();

	/**
	 * Gets the system message if it has to be shown to the user; otherwise <code>null</code>
	 *
	 * @return system message
	 */
	BCiSystemMessageOTO getSystemMessage();

	/* Action securities */

	/**
	 * Indicates whether user can change the user role or mandants
	 *
	 * @return permission level for the change of the user role and mandants
	 */
	BCnPermissionLevel getChangeBenutzerLoginPossibilityPermissionLevel();

	/**
	 * Gets permission levels
	 *
	 * @return permission levels for the actions accessible from the main menu
	 */
	BCiBenutzerActionPermissionsOTO getBenutzerActionPermissions();

	/**
	 * @return the access rights for the current user
	 */
	Map<String, Map<String, BCiRechtItemOTO>> getRights();

}
