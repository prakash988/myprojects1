package com.bcpraha.prj.hdsm.bl.facade.session;

import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.common.to.session.BCiBenutzerLoginPossibilityOTO;
import com.bcpraha.prj.hdsm.common.to.session.BCiBenutzerSessionInfoOTO;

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
 * @version $Rev: 3664 $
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
	Long authenticateBenutzer(@NotNull String aLoginName, @NotNull String aPassword);

	/**
	 * Authenticates an user. If the user exists, returns the user's identifier. Otherwise an
	 * exception is thrown.
	 *
	 * @param aSsoTicketId Single sign-on authentication ticket ID
	 * @return User's identifier
	 */
	@NotNull
	Long authenticateBenutzer(@NotNull String aSsoTicketId);

	/**
	 * Gets SSO benutzer ticket IDs
	 *
	 * @return set of sso
	 */
	@ValidTO
	@Valid
	List<BCiKeyValueOTO> getSsoTickets();

	/**
	 * @return URL to login page
	 */
	String getUrlLoginPage();

	/**
	 * @return true if SSO is connected to Hyundai SSO service, else return false.
	 */
	boolean isHyundaiSso();

	/**
	 * Gets array of all user login possibilities
	 *
	 * @param aIdBenutzer Identifier of the user
	 * @return array of all user login possibilities
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBenutzerLoginPossibilityOTO[] getBenutzerLoginPossibilities(@NotNull Long aIdBenutzer);

	/**
	 * Logs user in
	 *
	 * @param aIdBenutzer Identifier of the user
	 * @param aBenutzerRolle User role
	 * @param aBenutzerLocale Locale for the user
	 * @param aBenutzerTimeZone Time zone of the user
	 * @param aForceLogout Indicates whether the current logged user will be logged out
	 */
	void login(
			@NotNull Long aIdBenutzer,
			@NotNull BCnBenutzerRolle aBenutzerRolle,
			@NotNull Locale aBenutzerLocale,
			@NotNull TimeZone aBenutzerTimeZone,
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
	 * Update session copy to inheritable thread-local context.
	 *
	 * @param aBenutzerContextCode User context code
	 */
	void updateSession(String aBenutzerContextCode);

	/**
	 * Changes the user context
	 */
	void updateBenutzerActivity();

	/**
	 * Checks whether user is authorized in the required context
	 *
	 * @return true if user is authorized, otherwise false
	 */
	boolean checkBenutzerAuthorization();

	/**
	 * Gets session info of the currently logged user
	 *
	 * @return session info
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiBenutzerSessionInfoOTO getBenutzerSessionInfo();

	/**
	 * Gets current logged-in user's display name. If no user is loggid in, empty string is being
	 * returned.
	 *
	 * @return user display name
	 */
	@NotNull
	String getCurrentBenutzerDisplayName();

	/**
	 * Test if user was already logged. In other words, it checks if session contains created context for logged Benutzer.
	 *
	 * @return {@code true} only if session for logged user was already created (so we said that user is logged in). Otherwise it returns {@code false}.
	 */
	boolean isBenutzerLogged();
}
