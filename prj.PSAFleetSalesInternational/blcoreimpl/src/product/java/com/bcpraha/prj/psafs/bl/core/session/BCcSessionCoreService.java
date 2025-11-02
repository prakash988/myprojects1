package com.bcpraha.prj.psafs.bl.core.session;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.security.saml2.provider.service.authentication.Saml2AuthenticatedPrincipal;
import org.springframework.security.saml2.provider.service.authentication.Saml2Authentication;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.security.authentication.BCiRefreshAuthentication;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.lib.customer.psa.sso.BCiPsaLdapUser;
import com.bcpraha.lib.customer.psa.sso.BCiPsaMyPeopleUser;
import com.bcpraha.lib.customer.psa.sso.user.BCiPsaSsoUser;
import com.bcpraha.lib.customer.psa.sso.user.BCiPsaSsoUserContext;
import com.bcpraha.lib.customer.psa.sso.user.BCiPsaSsoUserMandantContext;
import com.bcpraha.lib.customer.psa.sso.user.BCiPsaSsoUserMarketContext;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRoleGroup;
import com.bcpraha.prj.psafs.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.psafs.bl.core.extsys.sso.BCiPsafsSsoService;
import com.bcpraha.prj.psafs.bl.core.security.BCcAuthentication;
import com.bcpraha.prj.psafs.bl.core.security.BCcOidcAuthentication;
import com.bcpraha.prj.psafs.bl.core.system.BCcSecurityManager;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLanguageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLocaleEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalutationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleDefinitionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleMarketMandantRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleMarketRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserSessionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiPsafsSsoMandant;

/**
 * <p>
 * Title: {@link BCcSessionCoreService}
 * </p>
 * <p>
 * Description: Session Core Service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 09.07.2020 14:50
 */
@Service
public class BCcSessionCoreService extends BCcCommonCoreService implements BCiSessionCoreService {

	@Value("${saml.userIdent}")
	private String samlUserIdent;

	@Autowired
	private BCiPsafsSsoService psafsSsoService;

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
		else if (authentication instanceof OAuth2AuthenticationToken) {
			Object principal = authentication.getPrincipal();
			if (!(principal instanceof OidcUser)) {
				throw new IllegalStateException("Invalid authentication!");
			}

			userId = updateUserData((OidcUser) principal);
		}
		else if (authentication instanceof Saml2Authentication) {
			Saml2AuthenticatedPrincipal samlPrincipal = (Saml2AuthenticatedPrincipal) authentication.getPrincipal();

			if (StringUtils.isBlank(samlUserIdent)) {
				List<Object> valueList = samlPrincipal.getAttributes().get(BCsCommonConsts.MY_PEOPLE_DATA_ATTRIBUTE);
				Object myPeopleUser = valueList.get(0);
				if (!(myPeopleUser instanceof BCiPsaMyPeopleUser)) {
					throw new IllegalStateException("MyPeople response in the authentication is of the wrong type");
				}
				getLog().info("Logging in the saml user");
				userId = updateUserData((BCiPsaMyPeopleUser) myPeopleUser);
			}
			else {
				getLog().warn(
						"Signing user: " + samlUserIdent + ". Authentication was: " + samlPrincipal.getName() + "; " + samlPrincipal.getAttributes());
				BCcUserEO userEO = getDaoManager().getSystemDAO().findUser(samlUserIdent, LockMode.NONE);
				userId = userEO.getUserId();
			}

		}
		else if (authentication instanceof UsernamePasswordAuthenticationToken) {
			Object principal = authentication.getPrincipal();
			if (!(principal instanceof BCiPsaLdapUser)) {
				throw new IllegalStateException("Invalid authentication! Only LDAP is supported !");
			}
			userId = updateUserData((BCiPsaLdapUser) principal);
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
			BCcDataId aMarketId,
			BCnMandant aMandant,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			TimeZone aTimeZone,
			boolean aForceLogout) {

		if (aUserId == null) {
			throw new IllegalArgumentException("The user identifier has to be specified [null]!");
		}
		if (aUserRole == null) {
			throw new IllegalArgumentException("The user role has to be specified [null]!");
		}
		if (aMarketId == null) {
			throw new IllegalArgumentException("The market has to be specified [null]!");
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
				null,
				aUserId,
				aUserRole,
				aMarketId,
				aMandant,
				aDealerId,
				aCustomerId,
				aTimeZone);

		updateAuthentication(sessionUser);
	}

	@Override
	public void login(BCcDataId aUserSessionId) {

		SecurityContextHolder.getContext().setAuthentication(null);
		BCiSessionUser sessionUser = createSessionUser(aUserSessionId);
		updateAuthentication(sessionUser);
	}

	@Override
	public BCiSessionUser createSessionUser(BCcDataId aUserSessionId) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcUserSessionEO userSessionEO = systemDAO.getUserSession(aUserSessionId, LockMode.NONE);
		BCcUserEO userEO = userSessionEO.getUser();

		BCcUserRoleDefinitionEO userRoleDefinitionEO = userSessionEO.getUserRoleDefinition();
		BCcMandantEO mandantEO = userSessionEO.getMandant();
		BCcDealerEO dealerEO = userSessionEO.getDealer();

		BCiSessionUser sessionUser = createSessionUser(
				aUserSessionId,
				userEO.getUserId(),
				userRoleDefinitionEO.getUserRole(),
				userSessionEO.getMarketId(),
				mandantEO != null ? mandantEO.getMandant() : null,
				dealerEO != null ? dealerEO.getDealerId() : null,
				null,
				BCsCommonConsts.DEFAULT_TIME_ZONE);

		return sessionUser;

	}

	private BCcDataId updateUserData(OidcUser aOidcUser) {
		BCiPsaSsoUser<BCcUserRoleDefinitionEO, BCiPsafsSsoMandant, BCcMarketEO> psaSsoUser = psafsSsoService.resolvePsaSsoUser(aOidcUser);
		return updateUserData(psaSsoUser, null, BCnUserOriginType.PSA);
	}

	private BCcDataId updateUserData(BCiPsaLdapUser aLdapUser) {
		BCiPsaSsoUser<BCcUserRoleDefinitionEO, BCiPsafsSsoMandant, BCcMarketEO> psaSsoUser = psafsSsoService.resolvePsaSsoUser(aLdapUser);

		/* HPTASK roman.kunovsky 18.09.2023 11:32 PSAFSI-2831 temporary solution, the new attribute has to be moved to the library */
		Map<String, List<String>> attributeMap = aLdapUser.getAttributeMap();
		List<String> externalUserIdentAttributeList = attributeMap.get(BCsCommonConsts.EXTERNAL_USER_IDENT_ATTRIBUTE);
		String externalUserIdent;
		if (externalUserIdentAttributeList != null) {
			externalUserIdent = externalUserIdentAttributeList.stream().findFirst().orElse(null);
		}
		else {
			externalUserIdent = null;
		}

		return updateUserData(psaSsoUser, externalUserIdent, BCnUserOriginType.PSA);
	}

	private BCcDataId updateUserData(BCiPsaMyPeopleUser aMyPeopleUser) {
		BCiPsaSsoUser<BCcUserRoleDefinitionEO, BCiPsafsSsoMandant, BCcMarketEO> psaSsoUser = psafsSsoService.resolvePsaSsoUser(aMyPeopleUser);
		return updateUserData(psaSsoUser, null, BCnUserOriginType.FCA);
	}

	private BCcDataId updateUserData(
			BCiPsaSsoUser<BCcUserRoleDefinitionEO, BCiPsafsSsoMandant, BCcMarketEO> aPsaSsoUser,
			String aExternalUserIdent,
			BCnUserOriginType aUserOriginType) {
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		boolean dataChanged = false;

		BCcUserEO tempUserEO = systemDAO.findUser(aPsaSsoUser.getUserIdent(), null);
		BCcUserEO userEO;
		if (tempUserEO == null) {
			dataChanged = true;

			String userCode = getBusinessCodeGeneratorProvider().generateUserCode();

			userEO = new BCcUserEO();
			userEO.setUserCode(userCode);
			userEO.setUserIdent(aPsaSsoUser.getUserIdent());
			userEO.setExternalUserIdent(aExternalUserIdent);
			userEO.setUsername(aPsaSsoUser.getUsername());
			userEO.setFirstName(aPsaSsoUser.getFirstName());
			userEO.setLastName(aPsaSsoUser.getLastName());
			userEO.setUserOriginType(aUserOriginType);
			userEO.setActive(true);
			userEO.setVisible(true);

			systemDAO.insertUser(userEO);
			getLog().debug("Created a new user: " + BCsCommonUtils.resolveDisplayName(aPsaSsoUser.getFirstName(), aPsaSsoUser.getLastName()));
		}
		else {
			userEO = tempUserEO;
		}

		dataChanged = updateValue(aExternalUserIdent, userEO.getExternalUserIdent(), userEO::setExternalUserIdent, dataChanged);
		dataChanged = updateValue(aPsaSsoUser.getUsername(), userEO.getUsername(), userEO::setUsername, dataChanged);
		dataChanged = updateValue(aPsaSsoUser.getFirstName(), userEO.getFirstName(), userEO::setFirstName, dataChanged);
		dataChanged = updateValue(aPsaSsoUser.getLastName(), userEO.getLastName(), userEO::setLastName, dataChanged);
		dataChanged = updateValue(aPsaSsoUser.getEmail(), userEO.getEmail(), userEO::setEmail, dataChanged);
		dataChanged = updateValue(null, userEO.getPhone(), userEO::setPhone, dataChanged);
		dataChanged = updateValue(true, userEO.isActive(), userEO::setActive, dataChanged);
		dataChanged = updateValue(true, userEO.isVisible(), userEO::setVisible, dataChanged);

		if (BCsObjectUtils.objectsEqual(userEO.getPreferredEmail(), userEO.getEmail())) {
			userEO.setPreferredEmail(null);
		}
		if (BCsObjectUtils.objectsEqual(userEO.getPreferredPhone(), userEO.getPhone())) {
			userEO.setPreferredPhone(null);
		}

		String externalCorruptedUserRoles = aPsaSsoUser.getCorruptedUserContextList().isEmpty()
				? null
				: String.join("\n", aPsaSsoUser.getCorruptedUserContextList());
		String externalInvalidUserRoles = aPsaSsoUser.getInvalidUserContextStringList().isEmpty()
				? null
				: String.join("\n", aPsaSsoUser.getInvalidUserContextStringList());

		dataChanged = updateValue(
				externalCorruptedUserRoles,
				userEO.getExternalCorruptedUserRoles(),
				userEO::setExternalCorruptedUserRoles,
				dataChanged);
		dataChanged = updateValue(
				externalInvalidUserRoles,
				userEO.getExternalInvalidUserRoles(),
				userEO::setExternalInvalidUserRoles,
				dataChanged);

		BCcLanguageEO preferredLanguageEO = aPsaSsoUser.getPreferredLanguage() == null
				? null
				: systemDAO.findLanguageByIso2Code(aPsaSsoUser.getPreferredLanguage());

		if (preferredLanguageEO != null && !BCsObjectUtils.objectsEqual(userEO.getPreferredLanguage(), preferredLanguageEO)) {
			dataChanged = true;

			userEO.setPreferredLanguage(preferredLanguageEO);
			userEO.setLastUsedLanguage(null);
		}

		getLog().info("Logged user: " + BCsCommonUtils.resolveDisplayName(aPsaSsoUser.getFirstName(), aPsaSsoUser.getLastName()));
		logUserRolesData(userEO);

		Set<BCcUserRoleEO> allowedUserRoleSet = new HashSet<>();
		Set<BCcDealerPersonEO> allowedDealerPersonSet = new HashSet<>();
		for (BCiPsaSsoUserContext<BCcUserRoleDefinitionEO, BCiPsafsSsoMandant, BCcMarketEO> psaSsoUserContext : aPsaSsoUser.getUserContextList()) {

			BCcUserRoleDefinitionEO userRoleDefinitionEO = psaSsoUserContext.getUserRole();
			BCnUserRole userRole = userRoleDefinitionEO.getUserRole();

			boolean userContextChanged = false;

			if (BCnUserRoleGroup.ADMIN.equals(userRole.getUserRoleGroup())) {
				userContextChanged = updateAdminUserRoles(userEO, psaSsoUserContext, allowedUserRoleSet);
			}
			else if (BCnUserRoleGroup.DEALER.equals(userRole.getUserRoleGroup())) {
				userContextChanged = updateDealerUserRoles(
						userEO,
						psaSsoUserContext,
						aPsaSsoUser.getGender(),
						allowedUserRoleSet,
						allowedDealerPersonSet);
			}
			else if (BCnUserRoleGroup.INTERNATIONAL.equals(userRole.getUserRoleGroup())
					|| BCnUserRoleGroup.WEBSERVICE.equals(userRole.getUserRoleGroup())) {
				userContextChanged = updateInternationalUserRole(userEO, psaSsoUserContext, allowedUserRoleSet);
			}
			else if (BCnUserRoleGroup.NATIONAL.equals(userRole.getUserRoleGroup())) { // is national
				userContextChanged = updateNationalUserRoles(userEO, psaSsoUserContext, allowedUserRoleSet);
			}
			else {
				getLog().error("Unsupported user role group [" + userRole.getUserRoleGroup() + "]. The user role [" + userRole + "] is ignored!");
			}

			dataChanged = dataChanged || userContextChanged;
		}

		logUserRolesData(userEO);
		if (getLog().isDebugEnabled()) {
			List<BCcDataId> allowedUserRoleIdList = allowedUserRoleSet.stream().map(BCcUserRoleEO::getUserRoleId).collect(Collectors.toList());
			getLog().debug("Allowed user role ids [" + allowedUserRoleIdList + "]!");
		}

		List<BCcUserRoleEO> userRoleToDeleteList = userEO.getUserRoleCollection().stream()
				.filter(ur -> !allowedUserRoleSet.contains(ur))
				.collect(Collectors.toList());
		for (BCcUserRoleEO userRoleToDelete : userRoleToDeleteList) {
			dataChanged = true;

			logUserRoleOperation("Deleted the user role", userRoleToDelete);

			systemDAO.deleteUserRole(userRoleToDelete);
		}

		List<BCcDealerPersonEO> dealerPersonList = dealerDAO.resolveDealerPersonList(userEO.getUserId());

		for (BCcDealerPersonEO dealerPersonEO : dealerPersonList) {
			if (allowedDealerPersonSet.contains(dealerPersonEO)) {
				continue;
			}
			dataChanged = true;
			handleDealerPersonDeactivation(dealerPersonEO);
		}

		if (dataChanged) {
			userEO.setForceDirty(true);
		}
		return userEO.getUserId();
	}

	private void logUserRolesData(BCcUserEO aUserEO) {
		if (!getLog().isDebugEnabled()) {
			return;
		}

		Collection<BCcUserRoleEO> userRoleCollection = aUserEO.getUserRoleCollection();
		StringBuilder stringBuilder = new StringBuilder();
		userRoleCollection.forEach(e -> {
			BCcUserRoleDefinitionEO userRoleDefinitionEO = e.getUserRoleDefinition();
			stringBuilder.append("Market: [")
					.append(e.getMarket().getMarketName())
					.append("] User role:")
					.append(e.getUserRoleId())
					.append("/")
					.append(userRoleDefinitionEO.getUserRoleName());
		});
		getLog().debug(
				"Curret user roles for [" + BCsCommonUtils.resolveDisplayName(aUserEO.getFirstName(), aUserEO.getLastName()) + "]" + stringBuilder);
	}

	private boolean updateAdminUserRoles(
			BCcUserEO aUserEO,
			BCiPsaSsoUserContext<BCcUserRoleDefinitionEO, BCiPsafsSsoMandant, BCcMarketEO> aPsaSsoUserContext,
			Set<BCcUserRoleEO> aAllowedUserRoleSet) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcUserRoleDefinitionEO userRoleDefinitionEO = aPsaSsoUserContext.getUserRole();
		List<BCcMarketEO> marketList = systemDAO.getMarketList(null, null, null, null, false);

		boolean dataChanged = false;
		for (BCcMarketEO marketEO : marketList) {

			Pair<BCcUserRoleEO, Boolean> updateResult = updateUserRole(aUserEO, userRoleDefinitionEO, marketEO, null, null);
			BCcUserRoleEO userRoleEO = updateResult.getKey();
			aAllowedUserRoleSet.add(userRoleEO);

			boolean userRoleRestrictionsChanged = false;
			if (marketEO.isInternationalMarket()) {
				List<BCiPsaSsoUserMarketContext<BCiPsafsSsoMandant, BCcMarketEO>> marketContextList = marketList.stream()
						.filter(e -> !e.isInternationalMarket())
						.map(BCcAdminUserMarketMandantContext::new)
						.collect(Collectors.toList());
				userRoleRestrictionsChanged = updateUserRoleRestrictions(userRoleEO, marketContextList);
			}
			else {
				List<BCcUserRoleMarketRestrictionEO> marketRestrictionToDeleteList = new ArrayList<>(userRoleEO.getUserRoleMarketRestrictionCollection());
				for (BCcUserRoleMarketRestrictionEO marketRestrictionEOToDelete : marketRestrictionToDeleteList) {
					userRoleRestrictionsChanged = true;
					systemDAO.deleteUserRoleMarketRestriction(marketRestrictionEOToDelete);
				}
			}
			dataChanged = dataChanged || userRoleRestrictionsChanged || Boolean.TRUE.equals(updateResult.getValue());
		}
		return dataChanged;
	}

	private boolean updateInternationalUserRole(
			BCcUserEO aUserEO,
			BCiPsaSsoUserContext<BCcUserRoleDefinitionEO, BCiPsafsSsoMandant, BCcMarketEO> aPsaSsoUserContext,
			Set<BCcUserRoleEO> aAllowedUserRoleSet) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcUserRoleDefinitionEO userRoleDefinitionEO = aPsaSsoUserContext.getUserRole();
		BCcMarketEO internationalMarketEO = systemDAO.getInternationalMarket();

		Pair<BCcUserRoleEO, Boolean> updateResult = updateUserRole(aUserEO, userRoleDefinitionEO, internationalMarketEO, null, null);
		BCcUserRoleEO userRoleEO = updateResult.getKey();
		aAllowedUserRoleSet.add(userRoleEO);

		boolean userRoleRestrictionChanged = updateUserRoleRestrictions(userRoleEO, aPsaSsoUserContext.getMarketContextList());

		return userRoleRestrictionChanged || Boolean.TRUE.equals(updateResult.getValue());
	}

	private boolean updateNationalUserRoles(
			BCcUserEO aUserEO,
			BCiPsaSsoUserContext<BCcUserRoleDefinitionEO, BCiPsafsSsoMandant, BCcMarketEO> aPsaSsoUserContext,
			Set<BCcUserRoleEO> aAllowedUserRoleSet) {

		BCcUserRoleDefinitionEO userRoleDefinitionEO = aPsaSsoUserContext.getUserRole();
		boolean dataChanged = false;
		for (BCiPsaSsoUserMarketContext<BCiPsafsSsoMandant, BCcMarketEO> marketContext : aPsaSsoUserContext.getMarketContextList()) {
			BCcMarketEO marketEO = marketContext.getMarket();

			Pair<BCcUserRoleEO, Boolean> updateResult = updateUserRole(aUserEO, userRoleDefinitionEO, marketEO, null, null);
			BCcUserRoleEO userRoleEO = updateResult.getKey();
			aAllowedUserRoleSet.add(userRoleEO);

			boolean userRoleRestrictionChanged = updateUserRoleRestrictions(userRoleEO, Collections.singletonList(marketContext));
			dataChanged = dataChanged || userRoleRestrictionChanged || Boolean.TRUE.equals(updateResult.getValue());
		}
		return dataChanged;
	}

	private boolean updateDealerUserRoles(
			BCcUserEO aUserEO,
			BCiPsaSsoUserContext<BCcUserRoleDefinitionEO, BCiPsafsSsoMandant, BCcMarketEO> aPsaSsoUserContext,
			String aGender,
			Set<BCcUserRoleEO> aAllowedUserRoleSet,
			Set<BCcDealerPersonEO> aAllowedDealerPersonSet) {

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserRoleDefinitionEO userRoleDefinitionEO = aPsaSsoUserContext.getUserRole();

		boolean dataChanged = false;
		for (BCiPsaSsoUserMarketContext<BCiPsafsSsoMandant, BCcMarketEO> marketContext : aPsaSsoUserContext.getMarketContextList()) {
			BCcMarketEO marketEO = marketContext.getMarket();
			for (BCiPsaSsoUserMandantContext<BCiPsafsSsoMandant> mandantContext : marketContext.getMandantContextList()) {

				BCiPsafsSsoMandant mandant = mandantContext.getMandant();
				BCcMandantEO mandantEO = mandant.getMandant();

				List<String> rrdiNumberList = mandantContext.getRrdiList();
				if (rrdiNumberList == null || rrdiNumberList.isEmpty()) {
					getLog().warn(
							"The list of RRDI numbers is empty for the user [" + aUserEO.getUsername() + "], market [" + marketEO.getMarketName()
									+ "], mandant [" + mandantEO.getMandantName() + "]");
					continue;
				}
				BCcMarketMandantEO marketMandantEO = systemDAO.findMarketMandant(marketEO.getMarketId(), mandantEO.getMandantId());
				if (marketMandantEO == null) {
					getLog().warn(
							"The combination of market [" + marketEO.getMarketName() + "] and mandant [" + mandantEO.getMandantName()
									+ "] doesn't exist!");
					continue;
				}
				List<BCcDealerEO> dealerList = rrdiNumberList.stream()
						.map(rrdi -> dealerDAO.findDealerByRrdiNumber(marketMandantEO.getMarketMandantId(), rrdi))
						.filter(Objects::nonNull)
						.collect(Collectors.toList());
				if (rrdiNumberList.size() != dealerList.size()) {
					getLog().warn("Some dealers from RRDI numbers [" + StringUtils.join(rrdiNumberList, ", ") + "] were not found for the user ["
							+ aUserEO.getUsername() + "], market [" + marketEO.getMarketName() + "], mandant [" + mandantEO.getMandantName() + "]");
				}

				for (BCcDealerEO dealerEO : dealerList) {

					if (!dealerEO.isActive()) {
						getLog().warn("The dealer with RRDI number [" + dealerEO.getRrdiNumber() + "] is not active  and can't be added for the user ["
								+ aUserEO.getUsername() + "], market [" + marketEO.getMarketName() + "], mandant [" + mandantEO.getMandantName() + "]");
						continue;
					}

					Pair<BCcUserRoleEO, Boolean> updateResult = updateUserRole(aUserEO, userRoleDefinitionEO, marketEO, mandantEO, dealerEO);
					BCcUserRoleEO userRoleEO = updateResult.getKey();
					aAllowedUserRoleSet.add(userRoleEO);

					List<BCcUserRoleMarketRestrictionEO> marketRestrictionToDeleteList = new ArrayList<>(userRoleEO.getUserRoleMarketRestrictionCollection());
					for (BCcUserRoleMarketRestrictionEO marketRestrictionEOToDelete : marketRestrictionToDeleteList) {
						dataChanged = true;
						systemDAO.deleteUserRoleMarketRestriction(marketRestrictionEOToDelete);
					}

					Pair<BCcDealerPersonEO, Boolean> dealerPersonUpdateResult = updateDealerPerson(userRoleEO, aGender);
					BCcDealerPersonEO dealerPersonEO = dealerPersonUpdateResult.getKey();
					aAllowedDealerPersonSet.add(dealerPersonEO);

					dataChanged =
							dataChanged || Boolean.TRUE.equals(updateResult.getValue()) || (Boolean.TRUE.equals(dealerPersonUpdateResult.getValue()));
				}

			}
		}
		return dataChanged;
	}

	private Pair<BCcUserRoleEO, Boolean> updateUserRole(
			BCcUserEO aUserEO,
			BCcUserRoleDefinitionEO aUserRoleDefinitionEO,
			BCcMarketEO aMarketEO,
			BCcMandantEO aMandantEO,
			BCcDealerEO aDealerEO) {

		if (aDealerEO != null) {
			if (!BCsObjectUtils.objectsEqual(aDealerEO.getMarket(), aMarketEO)) {
				throw new IllegalArgumentException(
						"Invalid market context [" + aMarketEO.getMarketName() + "] for the dealer [" + aDealerEO.getRrdiNumber() + "]");
			}
			if (!BCsObjectUtils.objectsEqual(aDealerEO.getMandant(), aMandantEO)) {
				throw new IllegalArgumentException(
						"Invalid mandant context [" + aMandantEO.getMandantName() + "] for the dealer [" + aDealerEO.getRrdiNumber() + "]");
			}
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		AtomicBoolean dataChanged = new AtomicBoolean(false);
		BCcUserRoleEO userRoleEO = aUserEO.getUserRoleCollection().stream()
				.filter(ur -> Objects.equals(ur.getUserRoleDefinition(), aUserRoleDefinitionEO))
				.filter(ur -> Objects.equals(ur.getMarket(), aMarketEO))
				.filter(ur -> Objects.equals(ur.getMandant(), aMandantEO))
				.filter(ur -> Objects.equals(ur.getDealer(), aDealerEO))
				.findAny()
				.orElseGet(() -> {
					dataChanged.set(true);

					BCcUserRoleEO locUserRoleEO = new BCcUserRoleEO();
					locUserRoleEO.setUser(aUserEO);
					locUserRoleEO.setUserRoleDefinition(aUserRoleDefinitionEO);
					locUserRoleEO.setMarket(aMarketEO);
					locUserRoleEO.setMandant(aMandantEO);
					locUserRoleEO.setDealer(aDealerEO);
					locUserRoleEO.setConfidentialDataAccessAllowed(BCnUserRole.SUPERVISOR_CONFIDENTIAL.equals(aUserRoleDefinitionEO.getUserRole()));

					logUserRoleOperation("Inserted the user role", locUserRoleEO);

					return systemDAO.insertUserRole(locUserRoleEO);
				});

		return Pair.of(userRoleEO, dataChanged.get());
	}

	private void logUserRoleOperation(String aUserRoleOperation, BCcUserRoleEO aUserRoleEO) {

		if (getLog().isDebugEnabled()) {
			BCcUserEO userEO = aUserRoleEO.getUser();
			BCcUserRoleDefinitionEO userRoleDefinitionEO = aUserRoleEO.getUserRoleDefinition();
			BCcMarketEO marketEO = aUserRoleEO.getMarket();
			BCcMandantEO mandantEO = aUserRoleEO.getMandant();
			BCcDealerEO dealerEO = aUserRoleEO.getDealer();

			StringBuilder builder = new StringBuilder();
			builder.append(aUserRoleOperation);
			builder.append(" [");
			builder.append(userRoleDefinitionEO.getUserRoleName());
			builder.append("] for the user ");
			builder.append(userEO.getUsername());
			builder.append(" for market [");
			builder.append(marketEO.getMarketName());
			builder.append("]");
			if (mandantEO != null) {
				builder.append(", mandant [");
				builder.append(mandantEO.getMandantName());
				builder.append("]");
			}
			if (dealerEO != null) {
				builder.append(", dealer [");
				builder.append(dealerEO.getRrdiNumber());
				builder.append("]");
			}

			getLog().debug(builder.toString());
		}
	}

	private boolean updateUserRoleRestrictions(
			BCcUserRoleEO aUserRoleEO,
			List<BCiPsaSsoUserMarketContext<BCiPsafsSsoMandant, BCcMarketEO>> aMarketContextList) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		boolean dataChanged = false;

		Set<BCcUserRoleMarketRestrictionEO> allowedMarketRestrictionSet = new HashSet<>();
		for (BCiPsaSsoUserMarketContext<BCiPsafsSsoMandant, BCcMarketEO> psaSsoUserMarketContext : aMarketContextList) {
			Pair<BCcUserRoleMarketRestrictionEO, Boolean> updateResult = createOrUpdateUserRoleMarketRestriction(
					aUserRoleEO,
					psaSsoUserMarketContext.getMarket(),
					psaSsoUserMarketContext.getMandantContextList());
			BCcUserRoleMarketRestrictionEO marketRestrictionEO = updateResult.getKey();

			allowedMarketRestrictionSet.add(marketRestrictionEO);
			dataChanged = dataChanged || Boolean.TRUE.equals(updateResult.getValue());
		}

		List<BCcUserRoleMarketRestrictionEO> marketRestrictionToDeleteList = aUserRoleEO.getUserRoleMarketRestrictionCollection().stream()
				.filter(mr -> !allowedMarketRestrictionSet.contains(mr))
				.collect(Collectors.toList());
		for (BCcUserRoleMarketRestrictionEO marketRestrictionToDelete : marketRestrictionToDeleteList) {
			dataChanged = true;
			systemDAO.deleteUserRoleMarketRestriction(marketRestrictionToDelete);
		}
		return dataChanged;
	}

	private Pair<BCcUserRoleMarketRestrictionEO, Boolean> createOrUpdateUserRoleMarketRestriction(
			BCcUserRoleEO aUserRoleEO,
			BCcMarketEO aMarketEO,
			List<BCiPsaSsoUserMandantContext<BCiPsafsSsoMandant>> aMandantContextList) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		AtomicBoolean dataChanged = new AtomicBoolean(false);
		BCcUserRoleMarketRestrictionEO userRoleMarketRestrictionEO = aUserRoleEO.getUserRoleMarketRestrictionCollection().stream()
				.filter(mr -> mr.getMarket().equals(aMarketEO))
				.findAny()
				.orElseGet(() -> {
					dataChanged.set(true);

					BCcUserRoleMarketRestrictionEO locUserRoleMarketRestrictionEO = new BCcUserRoleMarketRestrictionEO();
					locUserRoleMarketRestrictionEO.setMarket(aMarketEO);
					locUserRoleMarketRestrictionEO.setUserRole(aUserRoleEO);
					systemDAO.insertUserRoleMarketRestriction(locUserRoleMarketRestrictionEO);
					return locUserRoleMarketRestrictionEO;
				});

		boolean marketRestrictionDataChanged = updateUserRoleMarketRestrictionData(userRoleMarketRestrictionEO, aMandantContextList);
		return Pair.of(userRoleMarketRestrictionEO, dataChanged.get() || marketRestrictionDataChanged);
	}

	private boolean updateUserRoleMarketRestrictionData(
			BCcUserRoleMarketRestrictionEO aUserRoleMarketRestrictionEO,
			List<BCiPsaSsoUserMandantContext<BCiPsafsSsoMandant>> aMandantContextList) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		boolean dataChanged = false;
		Set<BCcUserRoleMarketMandantRestrictionEO> allowedMandantRestrictionSet = new HashSet<>();
		for (BCiPsaSsoUserMandantContext<BCiPsafsSsoMandant> mandantContext : aMandantContextList) {
			BCiPsafsSsoMandant mandant = mandantContext.getMandant();
			Pair<BCcUserRoleMarketMandantRestrictionEO, Boolean> updateResult = createOrUpdateUserContextMandant(
					aUserRoleMarketRestrictionEO,
					mandant.getMandant());

			BCcUserRoleMarketMandantRestrictionEO mandantRestrictionEO = updateResult.getKey();
			allowedMandantRestrictionSet.add(mandantRestrictionEO);

			dataChanged = dataChanged || Boolean.TRUE.equals(updateResult.getValue());
		}

		List<BCcUserRoleMarketMandantRestrictionEO> mandantRestrictionToDeleteList = aUserRoleMarketRestrictionEO.getUserRoleMarketMandantRestrictionCollection().stream()
				.filter(mr -> !allowedMandantRestrictionSet.contains(mr))
				.collect(Collectors.toList());
		for (BCcUserRoleMarketMandantRestrictionEO mandantRestrictionToDelete : mandantRestrictionToDeleteList) {
			dataChanged = true;
			systemDAO.deleteUserRoleMarketMandantRestriction(mandantRestrictionToDelete);
		}

		return dataChanged;
	}

	private Pair<BCcUserRoleMarketMandantRestrictionEO, Boolean> createOrUpdateUserContextMandant(
			BCcUserRoleMarketRestrictionEO aUserRoleMarketRestrictionEO,
			BCcMandantEO aMandantEO) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		AtomicBoolean dataChanged = new AtomicBoolean(false);
		BCcUserRoleMarketMandantRestrictionEO userRoleMarketMandantRestrictionEO = aUserRoleMarketRestrictionEO.getUserRoleMarketMandantRestrictionCollection().stream()
				.filter(mr -> mr.getMandant().equals(aMandantEO))
				.findAny()
				.orElseGet(() -> {
					dataChanged.set(true);

					BCcUserRoleMarketMandantRestrictionEO locUserRoleMarketMandantRestrictionEO = new BCcUserRoleMarketMandantRestrictionEO();
					locUserRoleMarketMandantRestrictionEO.setMandant(aMandantEO);
					locUserRoleMarketMandantRestrictionEO.setUserRoleMarketRestriction(aUserRoleMarketRestrictionEO);
					systemDAO.insertUserRoleMarketMandantRestriction(locUserRoleMarketMandantRestrictionEO);
					return locUserRoleMarketMandantRestrictionEO;
				});

		return Pair.of(userRoleMarketMandantRestrictionEO, dataChanged.get());
	}

	private Pair<BCcDealerPersonEO, Boolean> updateDealerPerson(
			BCcUserRoleEO aUserRoleEO,
			String aGender) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcUserEO userEO = aUserRoleEO.getUser();
		BCcDealerEO dealerEO = aUserRoleEO.getDealer();

		BCcDealerPersonEO dealerPersonEO = dealerDAO.findDealerPerson(dealerEO.getDealerId(), userEO.getUserId());

		if (dealerPersonEO == null) {
			dealerPersonEO = new BCcDealerPersonEO();

			dealerPersonEO.setUser(userEO);
			dealerPersonEO.setDealer(dealerEO);
			dealerPersonEO.setJob(null);
			dealerPersonEO.setMobile(null);
			dealerPersonEO.setPhone(null);
		}

		BCcSalutationEO salutationEO = null;
		if (aGender != null) {
			salutationEO = systemDAO.findSalutation(aGender.toUpperCase());
		}

		boolean dataChanged = updateValue(userEO.getFirstName(), dealerPersonEO.getFirstName(), dealerPersonEO::setFirstName, false);
		dataChanged = updateValue(userEO.getLastName(), dealerPersonEO.getLastName(), dealerPersonEO::setLastName, dataChanged);
		dataChanged = updateValue(userEO.getEmail(), dealerPersonEO.getEmail(), dealerPersonEO::setEmail, dataChanged);
		dataChanged = updateValue(salutationEO, dealerPersonEO.getSalutation(), dealerPersonEO::setSalutation, dataChanged);
		dataChanged = updateValue(true, dealerPersonEO.isActive(), dealerPersonEO::setActive, dataChanged);

		if (dealerPersonEO.getDealerPersonId() == null) {
			dataChanged = true;
			dealerDAO.insertDealerPerson(dealerPersonEO);
		}

		return Pair.of(dealerPersonEO, dataChanged);
	}

	private void handleDealerPersonDeactivation(BCcDealerPersonEO aDealerPersonEO) {

		BCiDealerDAO dealerDAO = getDaoManager().getDealerDAO();

		boolean isDealerPersonReferenced = dealerDAO.resolveIsDealerPersonReferenced(aDealerPersonEO.getDealerPersonId());

		if (isDealerPersonReferenced) {
			aDealerPersonEO.setActive(false);
			getLog().debug("Dealer person with id [" + aDealerPersonEO.getDealerPersonId() + "] has been deactivated!");
		}
		else {
			dealerDAO.deleteDealerPerson(aDealerPersonEO);
			getLog().debug(
					"Dealer person with id [" + aDealerPersonEO.getDealerPersonId() + "] has been deleted (no references to this person found)!");
		}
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
			BCcDataId aUserSessionId,
			BCcDataId aUserId,
			BCnUserRole aUserRole,
			BCcDataId aMarketId,
			BCnMandant aMandant,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			TimeZone aTimeZone) {

		Map<BCcDataId, BCiSessionUserContext> newUserContextMap = new HashMap<>();
		BCiSessionUserContext primaryUserContext = null;
		BCcDataId userSessionId = aUserSessionId;
		boolean updateUserSession = false;

		if (userSessionId == null) {
			BCiSessionUser sessionUser = getSessionUser();
			if (sessionUser != null) {
				updateUserSession = true;
				if (!BCsObjectUtils.objectsEqual(aUserId, sessionUser.getUserId())) {
					throw new IllegalStateException("The session is already connected with different user [" + sessionUser.getUserId()
							+ "]. The user [" + aUserId + "] can't be logged in!");
				}

				Map<BCcDataId, BCiSessionUserContext> userContextMap = sessionUser.getUserContextMap().entrySet().stream()
						.filter(e -> !e.getValue().getUserRole().equals(BCnUserRole.AUTHORIZED_USER))
						.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

				newUserContextMap.putAll(userContextMap);

				if (!sessionUser.getPrimaryUserContext().getUserRole().equals(BCnUserRole.AUTHORIZED_USER)) {
					primaryUserContext = sessionUser.getPrimaryUserContext();
				}

				userSessionId = sessionUser.getUserSessionId();
			}
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMarketEO marketEO = systemDAO.getMarket(aMarketId);
		if (!marketEO.isLoginEnabled()) {
			throw new IllegalStateException("Login to the market [" + marketEO.getMarketName() + "] is forbidden!");
		}

		BCcUserEO userEO = systemDAO.getUser(aUserId, LockMode.NONE);

		if (!userEO.isActive()) {
			throw new IllegalStateException("The user is no longer active!");
		}

		BCiSessionUserContext userContext = createSessionUserContext(
				userEO,
				aUserRole,
				marketEO,
				aMandant,
				aDealerId,
				aCustomerId,
				aTimeZone);
		newUserContextMap.put(marketEO.getMarketId(), userContext);

		if (primaryUserContext == null || BCsObjectUtils.objectsEqual(primaryUserContext.getMarketId(), userContext.getMarketId())) {
			primaryUserContext = userContext;
		}

		if (userSessionId == null && !BCnUserRole.AUTHORIZED_USER.equals(aUserRole)) {
			BCcUserSessionEO userSessionEO = createUserSession(userEO, primaryUserContext);
			userSessionId = userSessionEO.getUserSessionId();
		}
		else if (userSessionId != null && updateUserSession) {
			updateUserSession(userSessionId, false);
		}

		String userDisplayName = BCsCommonUtils.resolveDisplayName(userEO.getFirstName(), userEO.getLastName());

		BCiSessionUser newSessionUser = new BCcSessionUser(
				userEO.getUserId(),
				userSessionId,
				userEO.getUserIdent(),
				userDisplayName,
				newUserContextMap,
				primaryUserContext,
				resolveSessionUserExpirationDate());

		return newSessionUser;
	}

	/**
	 * Creates session user context
	 *
	 * @param aUserEO User data
	 * @param aUserRole User role
	 * @param aMarketEO market
	 * @param aMandant Mandant
	 * @param aDealerId Identifier of the dealer
	 * @param aCustomerId Identifier of the customer
	 * @param aTimeZone Time zone
	 * @return session user context
	 */
	private BCcSessionUserContext createSessionUserContext(
			BCcUserEO aUserEO,
			BCnUserRole aUserRole,
			BCcMarketEO aMarketEO,
			BCnMandant aMandant,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			TimeZone aTimeZone) {

		BCiDealerDAO dealerDAO = getDaoManager().getDealerDAO();

		Locale locale = resolveLocale(aUserEO, aMarketEO);

		BCcDataId userId = aUserEO.getUserId();
		BCcMarketEO marketEO;
		BCcMandantEO mandantEO;
		BCcDealerEO dealerEO;
		Map<BCcDataId, Set<BCcDataId>> restrictionMap;
		boolean isConfidentialDataAccessible;

		if (BCnUserRole.AUTHORIZED_USER.equals(aUserRole)) {
			marketEO = aMarketEO;
			mandantEO = null;
			dealerEO = null;
			restrictionMap = Collections.emptyMap();
			isConfidentialDataAccessible = false;
		}
		else {
			List<BCcUserRoleEO> userRoleList = aUserEO.getUserRoleCollection().stream()
					.filter(e ->
							BCsObjectUtils.objectsEqual(e.getUserRoleDefinition().getUserRole(), aUserRole)
									&& BCsObjectUtils.objectsEqual(e.getMarket(), aMarketEO)
									&& BCsObjectUtils.objectsEqual(e.getMandant() == null ? null : e.getMandant().getMandant(), aMandant))
					.collect(Collectors.toList());

			BCcUserRoleEO userRoleEO;
			if (userRoleList.isEmpty()) {
				userRoleEO = null;
			}
			else if (userRoleList.size() == 1) {
				userRoleEO = userRoleList.get(0);
				BCcDealerEO userRoleDealerEO = userRoleEO.getDealer();

				if (userRoleDealerEO != null && aDealerId != null && !BCsObjectUtils.objectsEqual(userRoleDealerEO.getDealerId(), aDealerId)) {
					userRoleEO = null;
				}
			}
			else {
				userRoleEO = userRoleList.stream()
						.filter(e -> e.getDealer() != null && BCsObjectUtils.objectsEqual(e.getDealer().getDealerId(), aDealerId))
						.findFirst()
						.orElse(null);
			}

			if (userRoleEO != null) {
				marketEO = userRoleEO.getMarket();
				mandantEO = userRoleEO.getMandant();
				if (userRoleEO.getDealer() != null) {
					dealerEO = userRoleEO.getDealer();
				}
				else if (aDealerId != null) {
					dealerEO = dealerDAO.getDealer(aDealerId, LockMode.NONE);
				}
				else {
					dealerEO = null;
				}

				restrictionMap = userRoleEO.getUserRoleMarketRestrictionCollection().stream()
						.collect(
								HashMap::new,
								(map, mr) -> {
									Set<BCcDataId> marketMandantRestrictionIdSet = mr.getUserRoleMarketMandantRestrictionCollection().stream()
											.map(BCcUserRoleMarketMandantRestrictionEO::getMandant)
											.map(BCcMandantEO::getMandantId)
											.collect(Collectors.toUnmodifiableSet());
									map.put(
											mr.getMarket().getMarketId(),
											marketMandantRestrictionIdSet.isEmpty() ? null : marketMandantRestrictionIdSet
									);
								},
								HashMap::putAll
						);
				isConfidentialDataAccessible = userRoleEO.isConfidentialDataAccessible();
			}
			else {
				throw new BCxInvalidDataException(
						"The combination of user role [" + aUserRole + "], market [" + (aMarketEO == null ? "null" : aMarketEO.getMarketName())
								+ "],  mandant [" + aMandant + "], dealer [" + (aDealerId == null ? "null" : aDealerId) + "] is not valid for the user ["
								+ aUserEO.getUsername() + "]!");
			}
		}

		BCcDataId dealerId;
		List<BCcDataId> mainAndSubsidiaryDealerIdList;
		BCcDataId customerId;
		boolean consentToPersonalDataProcessingGiven;

		if (aUserRole == null) {
			validateNonDealerUserRole(aDealerId, dealerEO);
			validateNonCustomerUserRole(aCustomerId);

			dealerId = null;
			mainAndSubsidiaryDealerIdList = null;
			customerId = null;
			consentToPersonalDataProcessingGiven = false;
		}
		else if (BCnUserRoleGroup.DEALER.equals(aUserRole.getUserRoleGroup())) {
			validateNonCustomerUserRole(aCustomerId);
			if (mandantEO == null) {
				throw new IllegalArgumentException("Mandant must be specified for the dealer role!");
			}

			if (dealerEO != null) {
				BCcDealerPersonEO dealerPersonEO = dealerDAO.findDealerPerson(dealerEO.getDealerId(), userId);
				if (dealerPersonEO == null) {
					throw new IllegalArgumentException("No connection between the dealer [" + dealerEO.getDealerId() + "] and the user [" + userId
							+ "] has been found!");
				}
			}
			else {
				BCcDealerPersonEO dealerPersonEO = dealerDAO.findDealerPerson(marketEO.getMarketId(), mandantEO.getMandantId(), userId);
				if (dealerPersonEO != null) {
					dealerEO = dealerPersonEO.getDealer();
				}
				else {
					throw new IllegalArgumentException("No unique dealer person has been found for the user [" + userId + "]!");
				}
			}

			if (!dealerEO.isActive()) {
				throw new IllegalStateException(
						"The dealer [" + dealerEO.getRrdiNumber() + "] is not active. The user [" + aUserEO.getUsername() + "] can't be logged in!");
			}

			dealerId = dealerEO.getDealerId();
			List<BCcDealerEO> dealerList = BCsCommonDaoUtils.resolveMainAndSubsidiaryDealerList(dealerEO);
			mainAndSubsidiaryDealerIdList = dealerList.stream().map(BCcDealerEO::getDealerId).collect(Collectors.toList());
			customerId = null;
			consentToPersonalDataProcessingGiven = true;
		}
		else if (BCnUserRoleGroup.CUSTOMER.equals(aUserRole.getUserRoleGroup())) {
			throw new UnsupportedOperationException("Unsupported user role group[" + aUserRole.getUserRoleGroup() + "]!");
		}
		else {
			validateNonDealerUserRole(aDealerId, dealerEO);
			validateNonCustomerUserRole(aCustomerId);

			dealerId = null;
			mainAndSubsidiaryDealerIdList = null;
			customerId = null;
			consentToPersonalDataProcessingGiven = true;
		}
		Locale formattingLocale = BCsCommonConsts.DEFAULT_FORMATTING_LOCALE;

		BCcLocaleEO localeEO = resolveLocale(locale);
		BCcLocaleEO formattingLocaleEO = resolveLocale(formattingLocale);

		BCcSecurityManager securityManager = new BCcSecurityManager(
				aUserRole,
				aMandant,
				consentToPersonalDataProcessingGiven,
				marketEO.isC1stCustomerManagementSupported(),
				marketEO.isProtocolManagementSupported(),
				marketEO.isFinancialApprovalSupported());

		BCcSessionUserContext sessionUserContext = new BCcSessionUserContext(
				aUserRole,
				marketEO.getMarketId(),
				marketEO.isInternationalMarket(),
				mandantEO != null ? mandantEO.getMandantId() : null,
				aMandant,
				restrictionMap,
				dealerId,
				mainAndSubsidiaryDealerIdList,
				customerId,
				consentToPersonalDataProcessingGiven,
				isConfidentialDataAccessible,
				localeEO.getLocaleId(),
				locale,
				formattingLocaleEO.getLocaleId(),
				formattingLocale,
				aTimeZone,
				securityManager);
		return sessionUserContext;
	}

	private void validateNonDealerUserRole(BCcDataId aDealerId, BCcDealerEO aDealerEO) {
		if (aDealerId != null) {
			throw new IllegalArgumentException("The dealer has to be specified only for a dealer user role!");
		}
		if (aDealerEO != null) {
			throw new IllegalStateException("The dealer has to be specified only for a dealer user role!");
		}
	}

	private void validateNonCustomerUserRole(BCcDataId aCustomerId) {
		if (aCustomerId != null) {
			throw new IllegalArgumentException("The customer has to be specified only for a customer user role!");
		}
	}

	/**
	 * Creates user session
	 *
	 * @param aUserEO User EO
	 * @param aSessionUserContext Session user context
	 * @return user session
	 */
	private BCcUserSessionEO createUserSession(BCcUserEO aUserEO, BCiSessionUserContext aSessionUserContext) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcMarketEO marketEO = systemDAO.getMarket(aSessionUserContext.getMarketId());
		BCcMandantEO mandantEO = aSessionUserContext.getMandantId() != null ? systemDAO.getMandant(aSessionUserContext.getMandantId()) : null;
		BCcUserRoleDefinitionEO userRoleDefinitionEO = systemDAO.getUserRoleDefinition(aSessionUserContext.getUserRole());
		BCcDealerEO dealerEO;
		if (aSessionUserContext.getDealerId() == null) {
			dealerEO = null;
		}
		else {
			dealerEO = dealerDAO.getDealer(aSessionUserContext.getDealerId(), LockMode.NONE);
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCcUserSessionEO userSessionEO = new BCcUserSessionEO();
		userSessionEO.setUser(aUserEO);
		userSessionEO.setMarket(marketEO);
		userSessionEO.setMandant(mandantEO);
		userSessionEO.setUserRoleDefinition(userRoleDefinitionEO);
		userSessionEO.setDealer(dealerEO);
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

	private Locale resolveLocale(BCcUserEO aUserEO, BCcMarketEO aMarketEO) {

		Locale ret = null;
		if (aUserEO.getLastUsedLanguage() != null) {
			ret = resolveLocale(aUserEO.getLastUsedLanguage());
		}
		if (ret == null && aUserEO.getPreferredLanguage() != null) {
			ret = resolveLocale(aUserEO.getPreferredLanguage());
		}
		if (ret == null && aMarketEO != null && aMarketEO.getPreferredLanguage() != null) {
			ret = resolveLocale(aMarketEO.getPreferredLanguage());
		}
		if (ret == null) {
			ret = BCsCommonConsts.DEFAULT_LOCALE;
		}

		return ret;
	}

	private Locale resolveLocale(BCcLanguageEO aLanguageEO) {

		if (!BCsCommonConsts.SUPPORTED_LANGUAGE_ISO2_CODE_SET.contains(aLanguageEO.getIso2Code())) {
			getLog().warn("Unsupported language [" + aLanguageEO.getLanguageId() + "," + aLanguageEO.getIso2Code() + "]!");
			return null;
		}

		Locale locale = BCsCommonDaoUtils.resolveLocale(aLanguageEO);
		if (locale == null) {
			getLog().warn("Can not load language [" + aLanguageEO.getLanguageId() + "]!");
		}

		return locale;
	}

	private BCcLocaleEO resolveLocale(Locale aLocale) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcLocaleEO localeEO = systemDAO.getLocale(aLocale);
		return localeEO;
	}

	@Override
	public final BCiSessionUser getSessionUser() {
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
			BCcUserSessionEO userSessionEO = systemDAO.findUserSession(sessionUser.getUserSessionId());
			if (userSessionEO != null) {
				updateUserSession(sessionUser.getUserSessionId(), true);
			}
		}
		SecurityContextHolder.getContext().setAuthentication(null);
	}

	private Date resolveSessionUserExpirationDate() {
		return BCsDateTimeUtils.add(BCsDateTimeUtils.createCurrentDate(), BCsCommonConsts.USER_SESSION_UPDATE_PERIOD_MILLIS);
	}

	private static final class BCcAdminUserMarketMandantContext implements BCiPsaSsoUserMarketContext<BCiPsafsSsoMandant, BCcMarketEO> {

		private final BCcMarketEO marketEO;

		/**
		 * @param aMarketEO market
		 */
		private BCcAdminUserMarketMandantContext(BCcMarketEO aMarketEO) {
			marketEO = aMarketEO;
		}

		@Override
		public BCcMarketEO getMarket() {
			return marketEO;
		}

		@Override
		public List<BCiPsaSsoUserMandantContext<BCiPsafsSsoMandant>> getMandantContextList() {
			return Collections.emptyList();
		}
	}

}
