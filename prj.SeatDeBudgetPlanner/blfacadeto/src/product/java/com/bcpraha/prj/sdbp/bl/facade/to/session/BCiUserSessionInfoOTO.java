package com.bcpraha.prj.sdbp.bl.facade.to.session;

import java.util.Locale;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.system.BCnMandant;
import com.bcpraha.prj.sdbp.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCiUserSessionInfoOTO}
 * </p>
 * <p>
 * Description: User com.bcpraha.prj.sdbp.bl.facade.session info OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1237 $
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
	 * Gets mandant
	 *
	 * @return mandant
	 */
	BCnMandant getMandant();

	/**
	 * Gets theme
	 *
	 * @return theme
	 */
	BCnTheme getTheme();

	/**
	 * Gets the configuration of the portlet layout for the user
	 *
	 * @return portlet matrix (columns x rows)
	 */
	BCiPortletInfoOTO[][] getPortletLayout();

	/**
	 * @return is login possibilities choice needed
	 */
	boolean isLoginPossibilitiesChoiceNeeded();

	/**
	 * @return the locale
	 */
	Locale getLocale();

	/**
	 * @return the locale for formatting
	 */
	Locale getFormattingLocale();

	/* Action securities */

	/**
	 * Gets permission levels
	 *
	 * @return permission levels for the actions accessible from the main menu
	 */
	BCiUserActionPermissionsOTO getUserActionPermissions();

}
