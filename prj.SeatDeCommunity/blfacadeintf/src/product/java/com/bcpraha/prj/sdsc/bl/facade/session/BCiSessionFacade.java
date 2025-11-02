package com.bcpraha.prj.sdsc.bl.facade.session;

import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;
import com.bcpraha.prj.sdsc.bl.common.system.BCnMandant;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.session.BCiPortletInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.session.BCiUserLoginPossibilityOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.session.BCiUserSessionInfoOTO;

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
	 * Authenticates an user again the SSO portal. Returns identifier of the user.
	 *
	 * @param aSsoSessionId SSO session identifier
	 * @param aSsoTicketId SSO ticket identifier
	 * @return the user's identifier
	 */
	@NotNull
	BCcDataId authenticateUser(String aSsoSessionId, String aSsoTicketId);

	/**
	 * Gets array of all user login possibilities
	 *
	 * @param aUserId Identifier of the user
	 * @param aDepartment the department
	 * @param aApplicationModule the application module
	 * @param aMandant the required context of the mandant or <code>null</code> if context of the mandant is independent
	 * @return array of all user login possibilities
	 */
	@NotNull
	@Valid
	@ValidTO
	List<BCiUserLoginPossibilityOTO> getUserLoginPossibilities(
			@NotNull BCcDataId aUserId,
			@NotNull BCnDepartment aDepartment,
			BCnApplicationModule aApplicationModule,
			BCnMandant aMandant);

	/**
	 * Logs user in
	 *
	 * @param aUserId Identifier of the user
	 * @param aUserRole User role
	 * @param aDepartment the department
	 * @param aMandant the mandant
	 * @param aModule the application module
	 * @param aUserLocale Locale for the user
	 * @param aUserTimeZone Time zone of the user
	 * @param aForceLogout Indicates whether the current logged user will be logged out
	 */
	void login(
			@NotNull BCcDataId aUserId,
			@NotNull BCnUserRole aUserRole,
			@NotNull BCnDepartment aDepartment,
			@NotNull BCnMandant aMandant,
			@NotNull BCnApplicationModule aModule,
			@NotNull Locale aUserLocale,
			@NotNull TimeZone aUserTimeZone,
			boolean aForceLogout);

	/**
	 * Reload logged user context
	 */
	void reloadLoggedUser();

	/**
	 * Logs out the user
	 */
	void logout();

	/**
	 * Changes the user context
	 *
	 * @param aUserContextCode User context code
	 */
	void changeUserContext(String aUserContextCode);

	/**
	 * Changes the user context
	 *
	 * @param aDepartment the department
	 * @param aApplicationModule the application module
	 */
	void changeUserContext(BCnDepartment aDepartment, BCnApplicationModule aApplicationModule);

	/**
	 * @return user context
	 */
	String getUserContext();

	/**
	 * Changes the emulated salesman context
	 *
	 * @param aSalesmanId identifier of the salesman
	 */
	void changeEmulatedSalesmanContext(BCcDataId aSalesmanId);

	/**
	 * Checks whether user is authorized in the required context
	 *
	 * @param aDepartment the department
	 * @param aApplicationModule the application module
	 * @return <code>true</code> if user is authorized in the required user context; otherwise
	 * 		* 		<code>false</code>
	 */
	boolean checkUserAuthorization(BCnDepartment aDepartment, BCnApplicationModule aApplicationModule);

	/**
	 * Gets session info of the currently logged user
	 *
	 * @return session info
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiUserSessionInfoOTO getUserSessionInfo();

	/**
	 * Gets portlet layout
	 *
	 * @return portlet layout
	 */
	@NotNull
	@Valid
	@ValidTO
	List<List<BCiPortletInfoOTO>> getPortletLayout();

	/**
	 * Modifies the home view configuration
	 *
	 * @param aViewConfigurationOTO view configuration
	 * @return modified view configuration
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiViewConfigurationOTO modifyHomeViewConfiguration(@NotNull @Valid @ValidTO BCiViewConfigurationOTO aViewConfigurationOTO);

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
