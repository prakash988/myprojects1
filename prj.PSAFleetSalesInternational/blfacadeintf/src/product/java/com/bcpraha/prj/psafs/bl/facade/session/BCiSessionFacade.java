package com.bcpraha.prj.psafs.bl.facade.session;

import java.util.TimeZone;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiUserLoginDataOTO;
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
	 * Gets array of all user login possibilities
	 *
	 * @param aMarketId the required context of the mandant or <code>null</code> if context of the
	 * 		mandant is independent
	 * @return array of all user login possibilities
	 */
	@ValidTO
	BCiUserLoginPossibilityOTO[] getUserLoginPossibilities(BCcDataId aMarketId);

	/**
	 * @return login data
	 * @param aMarketId market Id
	 * @param aMandantId mandant Id
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiUserLoginDataOTO getUserLoginData(BCcDataId aMarketId, BCcDataId aMandantId);

	/**
	 * logs in the user currently logged with OpenId Connect
	 * @param aMarketId market Id
	 * @param aMandantId mandant Id
	 * @param aDealerId dealer id
	 */
	void login(BCcDataId aMarketId, BCcDataId aMandantId, BCcDataId aDealerId);

	/**
	 * Update logged user
	 *  @param aUserRole User role
	 * @param aMarketId the market identifier
	 * @param aMandant Mandant
	 * @param aDealerId the dealer identifier
	 * @param aUserTimeZone Time zone of the user
	 * @param aForceLogout whether the logout should be forced before updating the user
	 */
	void updateLoggedUser(
			@NotNull BCnUserRole aUserRole,
			@NotNull BCcDataId aMarketId,
			BCnMandant aMandant,
			BCcDataId aDealerId,
			@NotNull TimeZone aUserTimeZone,
			boolean aForceLogout);

	/**
	 * Reload logged user context
	 *
	 * @return whether there have been changes in the user session context
	 */
	boolean reloadLoggedUser();

	/**
	 * logs out the user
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
	 * @param aMarketId mandant
	 * @return <code>true</code> if user is authorized in the required user context; otherwise
	 * 		<code>false</code>
	 */
	boolean checkUserAuthorization(@NotNull BCcDataId aMarketId);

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
	 * Gets current logged-in user's display name. If no user is logged in, empty string is being
	 * returned.
	 *
	 * @return user display name
	 */
	@NotNull
	String getCurrentUserDisplayName();
}
