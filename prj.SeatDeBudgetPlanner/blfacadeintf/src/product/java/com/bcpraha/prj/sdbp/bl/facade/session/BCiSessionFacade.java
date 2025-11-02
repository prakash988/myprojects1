package com.bcpraha.prj.sdbp.bl.facade.session;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.sdbp.bl.common.system.BCnMandant;
import com.bcpraha.prj.sdbp.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCiPortletInfoOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCiUserLoginDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCiUserLoginPossibilityOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCiUserSessionInfoOTO;
import com.bcpraha.prj.sdbp.bl.common.system.BCnLanguage;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCnLogoutType;

/**
 * <p>
 * Title: {@link BCiSessionFacade}
 * </p>
 * <p>
 * Description: Session facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1464 $
 * @date 4.2.2013 11:14:50
 */
@Validated
public interface BCiSessionFacade {

	/**
	 * Gets list of all user login possibilities
	 *
	 * @return list of all user login possibilities
	 */
	@Valid
	@ValidTO
	List<BCiUserLoginPossibilityOTO> getUserLoginPossibilities();

	/**
	 * @return login data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiUserLoginDataOTO getUserLoginData();

	/**
	 * Logs in the user currently logged with a security filter
	 */
	void login();

	/**
	 * Updates logged user
	 *
	 * @param aUserRole User role
	 * @param aLanguage language
	 * @param aForceLogout whether the logout should be forced before updating the user
	 */
	void updateLoggedUser(
			@NotNull BCnUserRole aUserRole,
			BCnLanguage aLanguage,
			boolean aForceLogout);

	/**
	 * Reload logged user context
	 *
	 * @return whether there have been changes in the user session context
	 */
	boolean reloadLoggedUser();

	/**
	 * Logs out the user
	 * @param aLogoutType the type of the logout
	 */
	void logout(@NotNull BCnLogoutType aLogoutType);

	/**
	 * Changes the user context
	 *
	 * @param aUserContextCode User context code
	 */
	void changeUserContext(String aUserContextCode);

	/**
	 * Checks whether user is authorized in the required context
	 *
	 * @param aMandant mandant
	 * @return <code>true</code> if user is authorized in the required user context; otherwise
	 * 		<code>false</code>
	 */
	boolean checkUserAuthorization(@NotNull BCnMandant aMandant);

	/**
	 * Gets session info of the currently logged user
	 *
	 * @return session info
	 */
	@Valid
	@ValidTO
	BCiUserSessionInfoOTO getUserSessionInfo();

	/**
	 * Gets portlet layout
	 *
	 * @return portlet layout
	 */
	@Valid
	@ValidTO
	List<List<BCiPortletInfoOTO>> getPortletLayout();

	/**
	 * Gets current logged-in user's display name. If no user is logged in, empty string is being
	 * returned.
	 *
	 * @return user display name
	 */
	String getCurrentUserDisplayName();

	/**
	 * Gets current logged-in user's ID. If no user is logged in, null is returned.
	 *
	 * @return user ID
	 */
	BCcDataId getCurrentUserId();
}
