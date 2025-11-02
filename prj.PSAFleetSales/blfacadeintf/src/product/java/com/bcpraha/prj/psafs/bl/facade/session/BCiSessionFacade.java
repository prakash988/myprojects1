package com.bcpraha.prj.psafs.bl.facade.session;

import java.util.Locale;
import java.util.TimeZone;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiUserLoginPossibilityOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiUserSessionInfoOTO;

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
 * @version $Rev$
 * @date 4.2.2013 11:14:50
 */
@Validated
public interface BCiSessionFacade {

	/**
	 * Authenticates an user. If the user exists, returns the user's identifier. Otherwise an
	 * exception is thrown.
	 *
	 * @param aLoginName Login name
	 * @param aPassword Password
	 * @return User's identifier
	 */
	@NotNull
	BCcDataId authenticateUser(@NotNull String aLoginName, @NotNull String aPassword);

	/**
	 * Authenticates a customer user. If the user exists, returns the user's identifier. Otherwise an
	 * exception is thrown.
	 *
	 * @param aBusinessCustomerNumber the business customer number
	 * @param aPassword Password
	 * @param aMandant the mandant
	 * @return User's identifier
	 */
	@NotNull
	BCcDataId authenticateCustomerUser(@NotNull String aBusinessCustomerNumber, @NotNull String aPassword, @NotNull BCnMandant aMandant);

	/**
	 * Gets array of all user login possibilities
	 *
	 * @param aUserId Identifier of the user
	 * @param aMandant the required context of the mandant or <code>null</code> if context of the
	 * 		mandant is independent
	 * @return array of all user login possibilities
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiUserLoginPossibilityOTO[] getUserLoginPossibilities(@NotNull BCcDataId aUserId, BCnMandant aMandant);

	/**
	 * Logs user in
	 *
	 * @param aUserId Identifier of the user
	 * @param aUserRole User role
	 * @param aMandant Mandant
	 * @param aUserLocale Locale for the user
	 * @param aUserTimeZone Time zone of the user
	 * @param aForceLogout Indicates whether the current logged user will be logged out
	 */
	void login(
			@NotNull BCcDataId aUserId,
			@NotNull BCnUserRole aUserRole,
			@NotNull BCnMandant aMandant,
			@NotNull Locale aUserLocale,
			@NotNull TimeZone aUserTimeZone,
			boolean aForceLogout);

	/**
	 * Logs "dealer" user in
	 *
	 * @param aSsoTokenString SSO portal token
	 * @param aMandant Mandant
	 * @param aUserLocale Locale for the user
	 * @param aUserTimeZone Time zone of the user
	 */
	void login(@NotNull String aSsoTokenString, @NotNull BCnMandant aMandant, @NotNull Locale aUserLocale, @NotNull TimeZone aUserTimeZone);

	/**
	 * Logs user in from OPV
	 *
	 * @param aSsoUserIdent identification of the SSO user
	 * @param aDealerNumber dealer number
	 * @param aMandant mandant
	 * @param aUserLocale Locale for the user
	 * @param aUserTimeZone Time zone of the user
	 */
	void login(
			@NotNull String aSsoUserIdent,
			@NotNull String aDealerNumber,
			@NotNull BCnMandant aMandant,
			@NotNull Locale aUserLocale,
			@NotNull TimeZone aUserTimeZone);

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
	@NotNull
	@Valid
	@ValidTO
	BCiUserSessionInfoOTO getUserSessionInfo();

	/**
	 * Gets current logged-in user's display name. If no user is loggid in, empty string is being
	 * returned.
	 *
	 * @return user display name
	 */
	@NotNull
	String getCurrentUserDisplayName();
}
