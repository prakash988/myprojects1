package com.bcpraha.prj.sdbp.bl.core.session;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.security.authentication.BCiRefreshAuthentication;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.lib.customer.vwg.sso.common.BCiSsoUser;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;
import com.bcpraha.prj.sdbp.bl.common.system.BCnMandant;
import com.bcpraha.prj.sdbp.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdbp.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.sdbp.bl.core.extsys.sso.BCiAudiSsoService;
import com.bcpraha.prj.sdbp.bl.core.extsys.sso.BCiSeatdebpSsoUser;
import com.bcpraha.prj.sdbp.bl.core.security.BCcAuthentication;
import com.bcpraha.prj.sdbp.bl.core.security.BCcOidcAuthentication;
import com.bcpraha.prj.sdbp.bl.core.security.BCcSeatLoginAuthenticationToken;
import com.bcpraha.prj.sdbp.bl.core.system.BCcSecurityManager;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserRoleDefinitionEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserRoleEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserSessionEO;

/**
 * <p>
 * Title: {@link BCcSessionCoreService}
 * </p>
 * <p>
 * Description: Session Core Service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 16.03.2022 11:14
 */
@Service
public class BCcSessionCoreService extends BCcCommonCoreService implements BCiSessionCoreService {

	@Autowired
	private BCiAudiSsoService audiSsoService;

	@Override
	public BCcDataId updateUserData() {

		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		BCcDataId userId;

		if (authentication instanceof BCcOidcAuthentication) {
			userId = ((BCcOidcAuthentication) authentication).getPrincipal().getUserId();
		}
		else if (authentication instanceof BCcAuthentication) {
			userId = ((BCcAuthentication) authentication).getPrincipal().getUserId();
		}
		else if (authentication instanceof BCiRefreshAuthentication) {
			userId = updateUserData(((BCiRefreshAuthentication) authentication).getNewPrincipal());
		}
		else if (authentication instanceof BCcSeatLoginAuthenticationToken) {
			userId = updateUserData(((BCcSeatLoginAuthenticationToken) authentication).getPrincipal());
		}
		else if (authentication instanceof OAuth2AuthenticationToken) {
			Object principal = authentication.getPrincipal();
			if (!(principal instanceof OidcUser)) {
				throw new IllegalStateException("Invalid authentication!");
			}

			userId = updateUserData((OidcUser) principal);
		}
		else {
			String authenticationClass = authentication != null ? authentication.getClass().getName() : null;
			throw new IllegalStateException("Unsupported authentication ! [" + authenticationClass + "]");
		}

		return userId;
	}

	@Override
	public void login(
			BCcDataId aUserId,
			BCnUserRole aUserRole,
			BCnMandant aMandant,
			Locale aLocale,
			TimeZone aTimeZone,
			boolean aForceLogout) {

		if (aUserId == null) {
			throw new IllegalArgumentException("The user identifier has to be specified [null]!");
		}
		if (aUserRole == null) {
			throw new IllegalArgumentException("The user role has to be specified [null]!");
		}
		if (aMandant == null) {
			throw new IllegalArgumentException("The mandant has to be specified [null]!");
		}
		if (aLocale == null) {
			throw new IllegalArgumentException("The locale has to be specified [null]!");
		}
		if (aTimeZone == null) {
			throw new IllegalArgumentException("The time zone has to be specified [null]!");
		}

		if (aForceLogout) {
			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
			if (authentication instanceof BCcAuthentication) {
				SecurityContextHolder.getContext().setAuthentication(null);
			}
			else if (authentication instanceof OAuth2AuthenticationToken) {
				OAuth2AuthenticationToken oAuth2Authentication = (OAuth2AuthenticationToken) SecurityContextHolder.getContext().getAuthentication();
				OidcUser principal = (OidcUser) oAuth2Authentication.getPrincipal();

				DefaultOidcUser newPrincipal = new DefaultOidcUser(principal.getAuthorities(), principal.getIdToken(), principal.getUserInfo());
				OAuth2AuthenticationToken newToken = new OAuth2AuthenticationToken(
						newPrincipal,
						oAuth2Authentication.getAuthorities(),
						oAuth2Authentication.getAuthorizedClientRegistrationId());
				SecurityContextHolder.getContext().setAuthentication(newToken);
			}
		}

		BCiSessionUser sessionUser = createSessionUser(
				aUserId,
				aUserRole,
				aMandant,
				aLocale,
				aTimeZone);

		updateAuthentication(sessionUser);
	}

	private BCcDataId updateUserData(OidcUser aOidcUser) {
		BCiSsoUser<BCcUserRoleDefinitionEO> audiSsoUser = audiSsoService.resolveSsoUser(aOidcUser);
		return updateUserData(audiSsoUser);
	}

	private BCcDataId updateUserData(BCiSeatdebpSsoUser aSeatSsoUser) {
		if (!aSeatSsoUser.isSeatUser()) {
			throw BCsExceptionFactory.localizableException(
					BCsLocalizator.getText(BCrgSDBPBundle.SESSION_FACADE_INVALIDAUTHENTICATION),
					BCnMessageType.ERROR);
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		String portalUserIdent = aSeatSsoUser.getPortalUserId().toString();
		BCcUserEO userEO = systemDAO.findUser(portalUserIdent, null, false);

		if (userEO == null) {
			userEO = new BCcUserEO();
			userEO.setPortalUserIdent(portalUserIdent);
		}

		userEO.setLoginName(aSeatSsoUser.getLoginName());
		userEO.setFirstName(aSeatSsoUser.getFirstName());
		userEO.setLastName(aSeatSsoUser.getLastName());
		userEO.setEmail(aSeatSsoUser.getEmail());

		if (userEO.getUserId() == null) {
			userEO = systemDAO.insertUser(userEO);
		}

		// USER ROLES
		Set<BCnUserRole> userRoleSet = new HashSet<>(Arrays.asList(aSeatSsoUser.getUserRoles()));
		List<BCcUserRoleEO> userRoleCollection = new ArrayList<>(userEO.getUserRoleCollection());
		for (BCcUserRoleEO userRoleEO : userRoleCollection) {
			if (!userRoleSet.remove(userRoleEO.getUserRoleDefinition().getUserRole())) {
				systemDAO.deleteUserRole(userRoleEO);
			}
		}

		for (BCnUserRole userRole : userRoleSet) {
			BCcUserRoleDefinitionEO userRoleDefinitionEO = systemDAO.getUserRoleDefinition(userRole);
			BCcUserRoleEO userRoleEO = new BCcUserRoleEO();
			userRoleEO.setUser(userEO);
			userRoleEO.setUserRoleDefinition(userRoleDefinitionEO);
			systemDAO.insertUserRole(userRoleEO);
		}

		return userEO.getUserId();
	}

	private BCcDataId updateUserData(BCiSsoUser<BCcUserRoleDefinitionEO> aAudiSsoUser) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO userEO = systemDAO.findUser(aAudiSsoUser.getUserIdent(), null, false);
		if (userEO == null) {

			userEO = new BCcUserEO();
			userEO.setPortalUserIdent(aAudiSsoUser.getUserIdent());

			getLog().debug("Created a new user: " + BCsCommonUtils.resolveDisplayName(aAudiSsoUser.getFirstName(), aAudiSsoUser.getLastName()));
		}
		else {
			userEO = systemDAO.getUser(userEO.getUserId(), LockMode.PESSIMISTIC_WRITE);
		}

		userEO.setLoginName(aAudiSsoUser.getUserIdent());
		userEO.setFirstName(aAudiSsoUser.getFirstName());
		userEO.setLastName(aAudiSsoUser.getLastName());
		userEO.setEmail(aAudiSsoUser.getEmail());

		if (userEO.getUserId() == null) {
			userEO = systemDAO.insertUser(userEO);
		}

		// USER ROLES
		Set<BCcUserRoleDefinitionEO> userRoleSet = new HashSet<>(aAudiSsoUser.getUserRoleList());
		List<BCcUserRoleEO> userRoleCollection = new ArrayList<>(userEO.getUserRoleCollection());
		for (BCcUserRoleEO userRoleEO : userRoleCollection) {
			if (!userRoleSet.remove(userRoleEO.getUserRoleDefinition())) {
				systemDAO.deleteUserRole(userRoleEO);
			}
		}

		for (BCcUserRoleDefinitionEO userRoleDefinitionEO : userRoleSet) {
			BCcUserRoleEO userRoleEO = new BCcUserRoleEO();
			userRoleEO.setUser(userEO);
			userRoleEO.setUserRoleDefinition(userRoleDefinitionEO);
			systemDAO.insertUserRole(userRoleEO);
		}

		return userEO.getUserId();
	}

	private void updateAuthentication(BCiSessionUser aSessionUser) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		if (authentication instanceof OAuth2AuthenticationToken) {
			OAuth2AuthenticationToken oAuth2Authentication = (OAuth2AuthenticationToken) authentication;
			OidcUser oidcUser;
			if (authentication instanceof BCiRefreshAuthentication) {
				oidcUser = ((BCiRefreshAuthentication) authentication).getNewPrincipal();
			}
			else {
				oidcUser = (OidcUser) oAuth2Authentication.getPrincipal();
			}
			BCcOidcSessionUser sessionUser = new BCcOidcSessionUser(oidcUser, aSessionUser);

			authentication = new BCcOidcAuthentication(
					sessionUser,
					oAuth2Authentication.getAuthorities(),
					oAuth2Authentication.getAuthorizedClientRegistrationId());

		}
		else {
			authentication = new BCcAuthentication(aSessionUser);
		}

		SecurityContextHolder.getContext().setAuthentication(authentication);
	}

	private BCiSessionUser createSessionUser(
			BCcDataId aUserId,
			BCnUserRole aUserRole,
			BCnMandant aMandant,
			Locale aLocale,
			TimeZone aTimeZone) {

		BCiSessionUser sessionUser = getSessionUser();

		Map<BCnMandant, BCiSessionUserContext> newUserContextMap = new HashMap<>();
		BCiSessionUserContext primaryUserContext = null;
		BCcDataId userSessionId = null;
		if (sessionUser != null) {

			if (!BCsObjectUtils.objectsEqual(aUserId, sessionUser.getUserId())) {
				throw new IllegalStateException("The session is already connected with different user [" + sessionUser.getUserId()
						+ "]. The user [" + aUserId + "] can't be logged in!");
			}

			Map<BCnMandant, BCiSessionUserContext> userContextMap = sessionUser.getUserContextMap().entrySet().stream()
					.filter(e -> !e.getValue().getUserRole().equals(BCnUserRole.AUTHORIZED_USER))
					.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

			newUserContextMap.putAll(userContextMap);

			if (!sessionUser.getPrimaryUserContext().getUserRole().equals(BCnUserRole.AUTHORIZED_USER)) {
				primaryUserContext = sessionUser.getPrimaryUserContext();
			}

			userSessionId = sessionUser.getUserSessionId();
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO userEO = systemDAO.getUser(aUserId, LockMode.NONE);

		BCiSessionUserContext userContext = createSessionUserContext(
				userEO,
				aUserRole,
				aMandant,
				aLocale,
				aTimeZone);
		newUserContextMap.put(aMandant, userContext);

		if (primaryUserContext == null) {
			primaryUserContext = userContext;
		}

		if (userSessionId == null && !BCnUserRole.AUTHORIZED_USER.equals(aUserRole)) {
			BCcUserSessionEO userSessionEO = createUserSession(userEO, primaryUserContext);
			userSessionId = userSessionEO.getUserSessionId();
		}
		else if (userSessionId != null) {
			updateUserSession(userSessionId, false);
		}

		String userDisplayName = BCsCommonUtils.resolveDisplayName(userEO.getFirstName(), userEO.getLastName());

		BCiSessionUser newSessionUser = new BCcSessionUser(
				userEO.getUserId(),
				userSessionId,
				userDisplayName,
				newUserContextMap,
				primaryUserContext,
				resolveSessionUserExpirationDate());

		return newSessionUser;
	}

	/**
	 * Creates com.bcpraha.prj.sdbp.bl.facade.session user context
	 *
	 * @param aUserEO User data
	 * @param aUserRole User role
	 * @param aMandant Mandant
	 * @param aLocale Locale
	 * @param aTimeZone Time zone
	 * @return com.bcpraha.prj.sdbp.bl.facade.session user context
	 */
	private BCiSessionUserContext createSessionUserContext(
			BCcUserEO aUserEO,
			BCnUserRole aUserRole,
			BCnMandant aMandant,
			Locale aLocale,
			TimeZone aTimeZone) {

		if ((aLocale.getLanguage() == null) || (aLocale.getCountry() == null)) {
			throw new IllegalArgumentException("Invalid locale [" + aLocale + "]. Both language and country has to be filled!");
		}

		Locale userContextLocale = new Locale(aLocale.getLanguage(), aLocale.getCountry(), aMandant.getItemCode());

		boolean userRoleFound = false;
		if (BCnUserRole.AUTHORIZED_USER.equals(aUserRole)) {
			userRoleFound = true;
		}
		else {
			Collection<BCcUserRoleEO> userRoleCollection = aUserEO.getUserRoleCollection();
			for (BCcUserRoleEO userRoleEO : userRoleCollection) {
				BCcUserRoleDefinitionEO locUserRoleDefinitionEO = userRoleEO.getUserRoleDefinition();

				if (BCsObjectUtils.objectsEqual(locUserRoleDefinitionEO.getUserRole(), aUserRole)) {
					userRoleFound = true;
					break;
				}
			}
		}

		BCcDataId userId = aUserEO.getUserId();

		if (!userRoleFound) {
			throw new BCxInvalidDataException("The combination of user role [" + aUserRole + "] and mandant [" + aMandant
					+ "] is not valid for the user [" + userId + "]!");
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration();

		BCcSecurityManager securityManager = new BCcSecurityManager(
				aUserRole,
				aMandant,
				systemConfigurationEO.isVolumeForecastPlanningSupported(),
				systemConfigurationEO.isPotentialVolumePlanningSupported()
		);

		BCcSessionUserContext sessionUserContext = new BCcSessionUserContext(
				aUserRole,
				null,
				aMandant,
				userContextLocale,
				BCsCommonConsts.DEFAULT_FORMATTING_LOCALE,
				aTimeZone,
				securityManager);
		return sessionUserContext;
	}

	/**
	 * Creates user com.bcpraha.prj.sdbp.bl.facade.session
	 *
	 * @param aUserEO User EO
	 * @param aSessionUserContext Session user context
	 * @return user com.bcpraha.prj.sdbp.bl.facade.session
	 */
	private BCcUserSessionEO createUserSession(BCcUserEO aUserEO, BCiSessionUserContext aSessionUserContext) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserRoleDefinitionEO userRoleDefinitionEO = systemDAO.getUserRoleDefinition(aSessionUserContext.getUserRole());

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCcUserSessionEO userSessionEO = new BCcUserSessionEO();
		userSessionEO.setUser(aUserEO);
		userSessionEO.setUserRoleDefinition(userRoleDefinitionEO);
		userSessionEO.setLoginDate(currentDate);
		userSessionEO.setLastActivityAt(currentDate);
		userSessionEO.setLogoutDate(null);

		userSessionEO = systemDAO.insertUserSession(userSessionEO);

		return userSessionEO;
	}

	private void updateUserSession(BCcDataId aUserSessionId, boolean aLogout) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcUserSessionEO userSessionEO = systemDAO.getUserSession(aUserSessionId, LockMode.PESSIMISTIC_WRITE);

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		userSessionEO.setLastActivityAt(currentDate);
		if (aLogout) {
			userSessionEO.setLogoutDate(currentDate);
		}
	}

	@Override
	public BCiSessionUser getSessionUser() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		if (authentication == null) {
			return null;
		}
		Object principal = authentication.getPrincipal();
		if (principal instanceof BCiSessionUser) {
			return (BCiSessionUser) principal;
		}
		return null;
	}

	@Override
	public void logout() {
		BCiSessionUser sessionUser = getSessionUser();
		if (sessionUser != null && sessionUser.getUserSessionId() != null) {
			BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
			BCcUserSessionEO userSessionEO = systemDAO.getUserSession(sessionUser.getUserSessionId(), LockMode.PESSIMISTIC_WRITE);
			if (userSessionEO != null) {
				updateUserSession(sessionUser.getUserSessionId(), true);
			}
		}
		SecurityContextHolder.getContext().setAuthentication(null);
	}

	private Date resolveSessionUserExpirationDate() {
		return BCsDateTimeUtils.add(BCsDateTimeUtils.createCurrentDate(), BCsCommonConsts.USER_SESSION_UPDATE_PERIOD_MILLIS);
	}
}
