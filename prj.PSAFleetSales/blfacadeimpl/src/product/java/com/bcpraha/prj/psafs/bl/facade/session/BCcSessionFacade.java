package com.bcpraha.prj.psafs.bl.facade.session;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.common.util.exception.BCxParsingException;
import com.bcpraha.lib.customers.psade.sso.BCsPsaSsoCodecUtils;
import com.bcpraha.lib.customers.psade.sso.token.BCiPsaSsoToken;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnPasswordEncryptionType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserManualType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.car.BCiCarSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.contact.BCiContactSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSelectionSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.dealer.BCiDealerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.news.BCiNewsSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.security.BCiSecurityCoreService;
import com.bcpraha.prj.psafs.bl.core.security.BCiSecurityCoreService.BCiPasswordInfo;
import com.bcpraha.prj.psafs.bl.core.session.BCiSession;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUserContext;
import com.bcpraha.prj.psafs.bl.core.session.BCsSessionUtils;
import com.bcpraha.prj.psafs.bl.core.system.BCiSystemSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.task.BCiTaskSecurityResolver;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCcgdPortletInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCcgdUserActionPermissionsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCcgdUserLoginPossibilityOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCcgdUserManualInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCcgdUserSessionInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiPortletInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiUserActionPermissionsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiUserLoginPossibilityOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiUserManualInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiUserSessionInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCnPortletType;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSystemMessageOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerUserEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcExternalSsoUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleDefinitionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleEO;

/**
 * <p>
 * Title: {@link BCcSessionFacade}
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
 * @date 4.2.2013 11:15:54
 */

@Service
public class BCcSessionFacade extends BCcCommonFacade implements BCiSessionFacade {

	private static final String SSO_DECODE_KEY = "G87Pea2T";

	@Autowired
	private BCcSessionTOHelper sessionTOHelper;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiNewsSecurityResolver newsSecurityResolver;

	@Autowired
	private BCiDealerSecurityResolver dealerSecurityResolver;

	@Autowired
	private BCiCustomerSecurityResolver customerSecurityResolver;

	@Autowired
	private BCiCustomerSelectionSecurityResolver customerSelectionSecurityResolver;

	@Autowired
	private BCiTaskSecurityResolver taskSecurityResolver;

	@Autowired
	private BCiContactSecurityResolver contactSecurityResolver;

	@Autowired
	private BCiCarSecurityResolver carSecurityResolver;

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCiSystemSecurityResolver systemSecurityResolver;

	@Autowired
	private BCiSecurityCoreService securityCoreService;

	@Autowired
	@Qualifier("fleetSalesSession")
	private BCiSession session;

	@Override
	@Transactional(readOnly = true)
	public BCcDataId authenticateUser(String aLoginName, String aPassword) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO userEO = systemDAO.findUser(aLoginName, true);
		if (userEO == null) {
			throw new BCxLocalizableException(BCsLocalizator.getText(BCrgPSAFSBundle.SESSION_FACADE_INVALIDAUTHENTICATION), null);
		}

		boolean verifyUserPassword = securityCoreService.verifyUserPassword(userEO.getUserId(), aPassword);
		if (!verifyUserPassword) {
			throw new BCxLocalizableException(BCsLocalizator.getText(BCrgPSAFSBundle.SESSION_FACADE_INVALIDAUTHENTICATION), null);
		}

		return userEO.getUserId();
	}

	@Override
	@Transactional(readOnly = true)
	public BCcDataId authenticateCustomerUser(String aBusinessCustomerNumber, String aPassword, BCnMandant aMandant) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);

		BCcCustomerEO customerEO = customerDAO.findCustomer(mandantEO.getMandantId(), aBusinessCustomerNumber);
		if (customerEO == null) {
			throw new BCxLocalizableException(BCsLocalizator.getText(BCrgPSAFSBundle.SESSION_FACADE_INVALIDAUTHENTICATION), null);
		}

		BCcCustomerUserEO customerUserEO = Arrays.stream(BCnPasswordEncryptionType.values())
				.filter(BCnPasswordEncryptionType::isCustomerUserSupported)
				.map(aPasswordEncryptionType -> {
					BCiPasswordInfo passwordInfo = securityCoreService.encryptPassword(aPasswordEncryptionType, aPassword);
					return customerDAO.findCustomerUser(
							customerEO.getCustomerId(),
							aPasswordEncryptionType,
							passwordInfo.getEncryptedPassword());
				})
				.filter(Objects::nonNull)
				.reduce((aElement, aOtherElement) -> {
					throw new IllegalStateException("There can not be multiple section of the same type!");
				})
				.orElse(null);

		if (customerUserEO == null) {
			throw new BCxLocalizableException(BCsLocalizator.getText(BCrgPSAFSBundle.SESSION_FACADE_INVALIDAUTHENTICATION), null);
		}

		BCcUserEO userEO = customerUserEO.getUser();
		return userEO.getUserId();
	}

	@Override
	@Transactional(readOnly = true)
	public BCiUserLoginPossibilityOTO[] getUserLoginPossibilities(BCcDataId aUserId, BCnMandant aMandant) {

		List<BCiUserLoginPossibilityOTO> locUserLoginPossibilityList = resolveUserLoginPossibilitiesList(aUserId, aMandant);

		return locUserLoginPossibilityList.toArray(new BCiUserLoginPossibilityOTO[0]);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void login(
			BCcDataId aUserId,
			BCnUserRole aUserRole,
			BCnMandant aMandant,
			Locale aUserLocale,
			TimeZone aUserTimeZone,
			boolean aForceLogout) {

		session.login(aUserId, aUserRole, aMandant, null, null, aUserLocale, aUserTimeZone, aForceLogout);

		/* put session copy to inheritable thread-local context */
		BCsSessionUtils.putSessionCopy2MDC(session);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void login(String aSsoTokenString, BCnMandant aMandant, Locale aUserLocale, TimeZone aUserTimeZone) {

		BCiDealerDAO dealerDAO = getDaoManager().getDealerDAO();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);
		BCcDataId mandantId = mandantEO.getMandantId();

		Locale locale = BCsCommonUtils.resolveLocale(aUserLocale, aMandant);

		BCiPsaSsoToken token;
		try {
			token = BCsPsaSsoCodecUtils.parseToken(aSsoTokenString, SSO_DECODE_KEY);
			if (token == null) {
				throw new BCxParsingException(null, null);
			}
		}
		catch (Exception e) {
			getLog().warn("The SSO token could not have been parsed! TokenString: [" + aSsoTokenString + "], key: [" + SSO_DECODE_KEY + "]");
			String errorText = BCsLocalizator.getText(BCrgPSAFSBundle.SESSION_FACADE_SSOTOKENPARSEERROR, locale);
			throw new BCxLocalizableException(errorText, e);
		}

		boolean isTokenValid = BCsPsaSsoCodecUtils.validatePsaSsoTokenTimeStamp(token);
		String rrdiNumber = token.getRrdiNumber();

		if (rrdiNumber == null || !isTokenValid) {
			getLog().warn("The parsed token is not valid! SSOToken: [" + token.toString() + "]");

			String errorText = rrdiNumber != null
					? BCsLocalizator.getText(BCrgPSAFSBundle.SESSION_FACADE_SSOTOKENINVALIDTIMESTAMP, locale)
					: BCsLocalizator.getText(BCrgPSAFSBundle.SESSION_FACADE_SSOTOKENINVALID, locale);

			throw new BCxLocalizableException(errorText, null);
		}

		String ssoUserIdent = token.getUserId();
		BCcDealerEO dealerEO = dealerDAO.findDealerByRrdiNumber(mandantId, rrdiNumber);
		BCcExternalSsoUserEO ssoUserEO = systemDAO.findExternalSsoUser(mandantId, ssoUserIdent);

		if (ssoUserEO == null) {
			getLog().warn("No internal user found for this SSO token! SSOToken: [" + token.toString() + "]");
			String errorText = BCsLocalizator.getText(BCrgPSAFSBundle.SESSION_FACADE_SSOUSERMISSING, locale);
			throw new BCxLocalizableException(errorText, null);
		}

		if (dealerEO == null || !rrdiNumber.equals(ssoUserEO.getRrdiNumber())) {
			getLog().warn(
					"RRDI number of provided SSO token is either illegal or does not match the RRDI number of found SSO user record! SSOToken: ["
							+ token.toString() + "], dealerRRDI: [" + rrdiNumber + "]");
			String errorText = BCsLocalizator.getText(BCrgPSAFSBundle.SESSION_FACADE_RRDIMISHMASH, locale);
			throw new BCxLocalizableException(errorText, null);
		}

		// Login external user.
		loginExternalUser(ssoUserEO, dealerEO, aMandant, locale, aUserTimeZone);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void login(String aSsoUserIdent, String aDealerNumber, BCnMandant aMandant, Locale aUserLocale, TimeZone aUserTimeZone) {

		BCiDealerDAO dealerDAO = getDaoManager().getDealerDAO();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);
		BCcDataId mandantId = mandantEO.getMandantId();

		BCcDealerEO dealerEO = dealerDAO.findDealer(mandantId, aDealerNumber);
		BCcExternalSsoUserEO externalSsoUserEO = systemDAO.findExternalSsoUser(mandantId, aSsoUserIdent);

		if (externalSsoUserEO == null) {
			getLog().warn("No internal user found for this SSO identifier! SSO user identifier: [" + aSsoUserIdent + "]");
			String errorText = BCsLocalizator.getText(BCrgPSAFSBundle.SESSION_FACADE_SSOUSERMISSING);
			throw new BCxLocalizableException(errorText, null);
		}

		if (dealerEO == null) {
			getLog().warn("No dealer found for this dealer number: [" + aDealerNumber + "]");
			String errorText = BCsLocalizator.getText(BCrgPSAFSBundle.SESSION_FACADE_RRDIMISHMASH);
			throw new BCxLocalizableException(errorText, null);
		}

		// Login external user.
		loginExternalUser(externalSsoUserEO, dealerEO, aMandant, aUserLocale, aUserTimeZone);

	}

	/**
	 * Log external user in
	 *
	 * @param aExternalSsoUserEO the external user EO
	 * @param aDealerEO the dealer EO
	 * @param aMandant the mandant
	 * @param aUserLocale the user's locale
	 * @param aUserTimeZone the user's time zone
	 */
	private void loginExternalUser(
			BCcExternalSsoUserEO aExternalSsoUserEO,
			BCcDealerEO aDealerEO,
			BCnMandant aMandant,
			Locale aUserLocale,
			TimeZone aUserTimeZone) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();
		BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);

		if (aExternalSsoUserEO == null) {
			throw new BCxInvalidDataException("External sso user is not specified.");
		}

		if (aDealerEO == null) {
			throw new BCxInvalidDataException("Dealer is not specified.");
		}

		BCcDataId dealerId = aDealerEO.getDealerId();

		BCcDealerPersonEO dealerPersonForExternalSsoUserEO = dealerDAO.findDealerPersonForExternalSsoUser(
				dealerId,
				aExternalSsoUserEO.getExternalSsoUserId());

		if (dealerPersonForExternalSsoUserEO == null) {
			getLog().warn(
					"No dealer person for given the dealer and the external sso user has been found! esy_sso_user.user_ident: ["
							+ aExternalSsoUserEO.getUserIdent() + "] esy_sso_user.rrdi_number: [" + aExternalSsoUserEO.getRrdiNumber() + "]");
			String errorText = BCsLocalizator.getText(
					BCrgPSAFSBundle.SESSION_FACADE_NODEALERPERSONFOREXTERNALSSOUSER,
					aExternalSsoUserEO.getUserIdent(),
					aDealerEO.getDealerNumber());
			throw new BCxLocalizableException(errorText, null);
		}


		BCcUserEO userEO = aExternalSsoUserEO.getUser();
		BCnUserRole userRole;

		if (userEO == null) {

			// Create new internal user

			String loginName = systemTOResolver.generateUniqueLoginName(aMandant.getItemCode() + "_" + aExternalSsoUserEO.getUserIdent());

			BCiPasswordInfo passwordInfo = securityCoreService.encryptPassword(loginName);

			userEO = new BCcUserEO();
			userEO.setFirstName(aExternalSsoUserEO.getFirstName());
			userEO.setLastName(aExternalSsoUserEO.getLastName());
			userEO.setLoginName(loginName);
			userEO.setPassword(passwordInfo.getEncryptedPassword());
			userEO.setPasswordEncryptionType(passwordInfo.getEncryptionType());
			userEO.setActive(true);
			userEO.setVisible(true);

			aExternalSsoUserEO.setUser(userEO);
			userEO = systemDAO.insertUser(userEO);

			// Resolve user role

			userRole = BCnUserRole.MANAGING_CLERK;
			BCcUserRoleDefinitionEO userRoleDefinitionEO = systemDAO.getUserRoleDefinition(userRole);

			BCcUserRoleEO userRoleEO = new BCcUserRoleEO();
			userRoleEO.setUser(userEO);
			userRoleEO.setMandant(mandantEO);
			userRoleEO.setUserRoleDefinition(userRoleDefinitionEO);

			Collection<BCcUserRoleEO> userRoleCollection = userEO.getUserRoleCollection();
			userRoleCollection.add(userRoleEO);
		}
		else {

			// Find the single user role for the given mandant that is also a dealer role
			// If there is more of these, raise an exception
			userRole = null;

			Collection<BCcUserRoleEO> userRoleCollection = userEO.getUserRoleCollection();
			boolean error = false;

			for (BCcUserRoleEO userRoleEO : userRoleCollection) {

				if (!userRoleEO.getMandant().equals(mandantEO)) {
					continue;
				}
				if (!userRoleEO.getUserRoleDefinition().getUserRole().isDealerUserRole()) {
					continue;
				}
				if (userRole == null) {
					userRole = userRoleEO.getUserRoleDefinition().getUserRole();
					continue;
				}

				error = true;
				break;
			}

			if (userRole == null || error) {

				StringBuilder sb = new StringBuilder();
				for (BCcUserRoleEO userRoleEO : userRoleCollection) {
					if (sb.length() > 0) {
						sb.append(", ");
					}
					sb.append(userRoleEO.getUserRoleId());
				}
				getLog().warn(
						"Either none or more than one dealer user role found for provided internal user! userId: [" + userEO.getUserId()
								+ "], roleIds: [" + sb.toString() + "]");
				String errorText = BCsLocalizator.getText(BCrgPSAFSBundle.SESSION_FACADE_BADUSERROLECONFIGURATION);
				throw new BCxLocalizableException(errorText, null);
			}
		}

		BCcDataId userId = userEO.getUserId();

		session.login(userId, userRole, aMandant, dealerId, null, aUserLocale, aUserTimeZone);

		// Put session copy to inheritable thread-local context
		BCsSessionUtils.putSessionCopy2MDC(session);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void reloadLoggedUser() {

		BCiSessionUser sessionUser = getSessionUser();

		session.login(
				sessionUser.getUserId(),
				sessionUser.getCurrentUserRole(),
				sessionUser.getCurrentMandant(),
				sessionUser.getCurrentDealerId(),
				sessionUser.getCurrentCustomerId(),
				sessionUser.getCurrentLocale(),
				sessionUser.getCurrentTimeZone(),
				true);

		/* put session copy to inheritable thread-local context */
		BCsSessionUtils.putSessionCopy2MDC(session);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void logout() {
		session.logout();
		/* put session copy to inheritable thread-local context */
		BCsSessionUtils.putSessionCopy2MDC(session);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void changeUserContext(String aUserContextCode) {
		BCiSessionUser sessionUser = session.getSessionUser();

		if (sessionUser.isLogged()) {
			session.updateUserActivity();
			sessionUser.changeUserContext(aUserContextCode);
		}

		/* put session copy to inheritable thread-local context */
		BCsSessionUtils.putSessionCopy2MDC(session);
	}

	@Override
	public boolean checkUserAuthorization(BCnMandant aMandant) {

		BCiSessionUser sessionUser = this.session.getSessionUser();

		Map<BCnMandant, BCiSessionUserContext> userContextMap = sessionUser.getUserContextMap();

		boolean userIsAuthorized = userContextMap.containsKey(aMandant);
		return userIsAuthorized;
	}

	@Override
	@Transactional(readOnly = true)
	public BCiUserSessionInfoOTO getUserSessionInfo() {
		BCiSessionUser sessionUser = session.getSessionUser();

		BCcDataId userId = sessionUser.getUserId();
		BCnUserRole currentUserRole = sessionUser.getCurrentUserRole();
		BCiSessionUserContext primaryUserContext = sessionUser.getPrimaryUserContext();

		BCnMandant primaryMandant = primaryUserContext.getMandant();
		BCnUserRole primaryUserRole = primaryUserContext.getUserRole();

		List<BCiUserLoginPossibilityOTO> userLoginPossibilityList = resolveUserLoginPossibilitiesList(userId, null);
		List<BCiUserLoginPossibilityOTO> availableUserLoginPossibilityList = new ArrayList<>();

		/* prepare available user login possibilities */
		for (BCiUserLoginPossibilityOTO locUserLoginPossibility : userLoginPossibilityList) {
			if (!(primaryMandant.equals(locUserLoginPossibility.getMandant()) && primaryUserRole.equals(locUserLoginPossibility.getUserRole()))) {
				availableUserLoginPossibilityList.add(locUserLoginPossibility);
			}
		}

		BCiUserLoginPossibilityOTO[] availableUserLoginPossibilities = availableUserLoginPossibilityList.toArray(new BCiUserLoginPossibilityOTO[0]);

		BCnPermissionLevel changeUserLoginPossibilityPermission;

		if (availableUserLoginPossibilities.length > 0) {
			changeUserLoginPossibilityPermission = BCnPermissionLevel.ENABLED;
		}
		else {
			changeUserLoginPossibilityPermission = BCnPermissionLevel.HIDDEN;
		}

		BCiSystemMessageOTO systemMessageOTO = systemTOResolver.resolveSystemMessage(sessionUser);

		BCnPermissionLevel viewCustomerListPermissionLevel = this.customerSecurityResolver.resolveCustomerListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel viewCustomerContractListPermissionLevel = this.customerSecurityResolver.resolveCustomerContractListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewCustomerPerformanceListPermissionLevel = this.customerSecurityResolver.resolveCustomerPerformanceListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewCustomerSelectionListPermissionLevel = this.customerSelectionSecurityResolver.resolveCustomerSelectionListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel customerInterestsModificationPermissionLevel = this.customerSelectionSecurityResolver.resolveCustomerInterestsModificationPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewCarBonusApplicationListPermissionLevel = this.carSecurityResolver.resolveCarBonusApplicationListViewingPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel viewCarBonusApplicationAdvertisingSubsidyListPermissionLevel = this.carSecurityResolver.resolveCarBonusApplicationAdvertisingSubsidyListExportPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel viewContactListPermissionLevel = this.contactSecurityResolver.resolveContactListViewingPermissionLevel(
				sessionUser,
				null,
				null);
		BCnPermissionLevel viewDealerListPermissionLevel = this.dealerSecurityResolver.resolveDealerListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel viewTaskListPermissionLevel = this.taskSecurityResolver.resolveTaskListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel viewNewsListPermissionLevel = this.newsSecurityResolver.resolveNewsListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel viewUserListPermissionLevel = this.adminSecurityResolver.resolveUserListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel viewCustomerInterestListPermissionLevel = this.adminSecurityResolver.resolveCustomerInterestListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewCarModelSetListPermissionLevel = this.adminSecurityResolver.resolveCarModelSetListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewCarModelListPermissionLevel = this.adminSecurityResolver.resolveCarModelListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewExternalCarListPermissionLevel = this.carSecurityResolver.resolveExternalCarListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewExternalBankProductListPermissionLevel = systemSecurityResolver.resolveExternalBankProductListViewingPermissionLevel(
				sessionUser);

		BCnPermissionLevel viewCurrentCustomerContractPermissionLevel = this.customerSecurityResolver.resolveCurrentCustomerContractViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewCustomerContractEmployeeCertificateListPermissionLevel = this.customerSecurityResolver.resolveCustomerContractEmployeeCertificateListViewingPermissionLevel(
				sessionUser);

		BCnPermissionLevel viewCommonCustomerUserListPermissionLevel = this.customerSecurityResolver.resolveCustomerUserListViewingPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel viewCustomerUserListPermissionLevel = currentUserRole.isCustomerUserRole()
				? viewCommonCustomerUserListPermissionLevel
				: BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel viewGlobalCustomerUserListPermissionLevel = currentUserRole.isCustomerUserRole() ? BCnPermissionLevel.HIDDEN
				: viewCommonCustomerUserListPermissionLevel;

		BCnPermissionLevel viewSystemContactPersonListPermissionLevel = this.systemSecurityResolver.resolveSystemContactPersonListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewCustomerUserNotesPermissionLevel = currentUserRole.isCustomerUserRole() ? BCnPermissionLevel.ENABLED
				: BCnPermissionLevel.HIDDEN;

		BCnPermissionLevel importArcadDataPermissionLevel = this.adminSecurityResolver.resolveArcadDataImportPermissionLevel(sessionUser);
		BCnPermissionLevel importSsoDataPermissionLevel = this.adminSecurityResolver.resolveSsoDataImportPermissionLevel(sessionUser);
		BCnPermissionLevel importDialogDataPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel exportBkoDataPermissionLevel = this.adminSecurityResolver.resolveBkoDataExportPermissionLevel(sessionUser);
		BCnPermissionLevel exportEssorDataPermissionLevel = this.adminSecurityResolver.resolveEssorDataExportPermissionLevel(sessionUser);
		BCnPermissionLevel importEssorDataPermissionLevel = this.adminSecurityResolver.resolveEssorDataImportPermissionLevel(sessionUser);
		BCnPermissionLevel viewEssorExportLogListPermissionLevel = this.adminSecurityResolver.resolveEssortExportLogListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel generateUserLoginStatisticsReportPermissionLevel = this.adminSecurityResolver.resolveUserLoginStatisticsReportGenerationPermissionLevel(
				sessionUser);
		BCnPermissionLevel generateCustomerContactReportPermissionLevel = this.contactSecurityResolver.resolveCustomerContactListReportGenerationPermissionLevel(
				sessionUser);
		BCnPermissionLevel generateContactFrequencyReportPermissionLevel = this.contactSecurityResolver.resolveContactFrequencyReportGenerationPermissionLevel(
				sessionUser);
		BCnPermissionLevel generateContactFrequencyPerCustomerReportPermissionLevel = this.contactSecurityResolver.resolveContactFrequencyPerCustomerReportGenerationPermissionLevel(
				sessionUser);
		BCnPermissionLevel customerPerformanceReportGenerationPermissionLevel = this.customerSecurityResolver.resolveCustomerPerformanceReportGenerationPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewCustomerContractConditionsListPermissionLevel = this.adminSecurityResolver.resolveCustomerContractConditionListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel validateCustomerContractConditionsPermissionLevel = this.adminSecurityResolver.resolveCustomerContractConditionValidationPermissionLevel(
				sessionUser);
		BCnPermissionLevel importCustomerContractConditionsPermissionLevel = this.adminSecurityResolver.resolveCustomerContractConditionImportPermissionLevel(
				sessionUser);
		BCnPermissionLevel splitCustomerContractConditionsPermissionLevel = this.adminSecurityResolver.resolveCustomerContractPeriodsSplittingPermissionLevel(
				sessionUser);
		BCnPermissionLevel currentCustomerUserDeletionPermissionLevel = this.customerSecurityResolver.resolveCurrentCustomerUserDeletionPermissionLevel(
				sessionUser
		);

		BCnPermissionLevel changeUserRolePermissionLevel = changeUserLoginPossibilityPermission;
		BCnPermissionLevel changeUserPasswordPermissionLevel = systemSecurityResolver.resolveUserPasswordChangingPermissionLevel(sessionUser);
		BCnPermissionLevel generateKamSalesAreaReportPermissionLevel = systemSecurityResolver.resolveKamSalesAreaReportGenerationPermissionLevel(
				sessionUser);

		BCiUserActionPermissionsOTO userActionPermissionsOTO = sessionTOHelper.fillUserActionPermissionsOTO(
				new BCcgdUserActionPermissionsOTO(),
				viewCustomerListPermissionLevel,
				viewCustomerContractListPermissionLevel,
				viewCustomerPerformanceListPermissionLevel,
				viewCustomerSelectionListPermissionLevel,
				customerInterestsModificationPermissionLevel,
				viewCarBonusApplicationListPermissionLevel,
				viewCarBonusApplicationAdvertisingSubsidyListPermissionLevel,
				viewContactListPermissionLevel,
				viewDealerListPermissionLevel,
				viewTaskListPermissionLevel,
				viewNewsListPermissionLevel,
				viewUserListPermissionLevel,
				viewCustomerInterestListPermissionLevel,
				viewCarModelSetListPermissionLevel,
				viewCarModelListPermissionLevel,
				viewExternalCarListPermissionLevel,
				viewExternalBankProductListPermissionLevel, viewCurrentCustomerContractPermissionLevel,
				viewCustomerContractEmployeeCertificateListPermissionLevel,
				viewCustomerUserListPermissionLevel,
				viewGlobalCustomerUserListPermissionLevel,
				viewCustomerUserNotesPermissionLevel,
				changeUserRolePermissionLevel,
				changeUserPasswordPermissionLevel,
				viewSystemContactPersonListPermissionLevel,
				generateKamSalesAreaReportPermissionLevel,
				importArcadDataPermissionLevel,
				importSsoDataPermissionLevel,
				importDialogDataPermissionLevel,
				exportBkoDataPermissionLevel,
				exportEssorDataPermissionLevel,
				importEssorDataPermissionLevel,
				viewEssorExportLogListPermissionLevel,
				generateUserLoginStatisticsReportPermissionLevel,
				generateCustomerContactReportPermissionLevel,
				generateContactFrequencyReportPermissionLevel,
				generateContactFrequencyPerCustomerReportPermissionLevel,
				customerPerformanceReportGenerationPermissionLevel,
				viewCustomerContractConditionsListPermissionLevel,
				validateCustomerContractConditionsPermissionLevel,
				importCustomerContractConditionsPermissionLevel,
				splitCustomerContractConditionsPermissionLevel,
				currentCustomerUserDeletionPermissionLevel
		);

		BCiPortletInfoOTO[][] portletLayout = resolvePortletLayout(sessionUser);

		List<BCiUserManualInfoOTO> userManualList = resolveUserManualList(sessionUser);

		BCiUserSessionInfoOTO locUserSessionInfoOTO = sessionTOHelper.fillUserSessionInfoOTO(
				new BCcgdUserSessionInfoOTO(),
				userId,
				sessionUser.getUserDisplayName(),
				primaryUserRole,
				sessionUser.isCurrentConsentToPersonalDataProcessingGiven(),
				primaryMandant,
				availableUserLoginPossibilities,
				portletLayout,
				userManualList,
				systemMessageOTO,
				changeUserLoginPossibilityPermission,
				userActionPermissionsOTO);

		return locUserSessionInfoOTO;
	}

	@Override
	@Transactional(readOnly = true)
	public String getCurrentUserDisplayName() {

		BCiSessionUser sessionUser = session.getSessionUser();
		if (sessionUser.isLogged()) {
			return sessionUser.getUserDisplayName();
		}
		else {
			return StringUtils.EMPTY;
		}
	}

	/**
	 * Gets list of the user login possibilities
	 *
	 * @param aUserId the identifier of the user
	 * @param aMandant the required context of the mandant or <code>null</code> if context of the
	 * 		mandant is independent
	 * @return the array of user login possibilities
	 */
	private List<BCiUserLoginPossibilityOTO> resolveUserLoginPossibilitiesList(BCcDataId aUserId, BCnMandant aMandant) {
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO userEO = systemDAO.getUser(aUserId, LockMode.NONE);

		List<BCcUserRoleEO> userRoleList = userEO.getUserRoleCollection().stream()
				.sorted(Comparator.comparing(e -> e.getUserRoleDefinition().getUserRole()))
				.collect(Collectors.toList());

		List<BCiUserLoginPossibilityOTO> userLoginPossibilityList = new ArrayList<>();
		for (BCcUserRoleEO userRoleEO : userRoleList) {

			if (aMandant != null) {
				BCcMandantEO mandantEO = userRoleEO.getMandant();
				if (!aMandant.equals(mandantEO.getMandant())) {
					continue;
				}
			}

			BCiUserLoginPossibilityOTO userLoginPossibilityOTO = sessionTOHelper.fillUserLoginPossibilityOTO(
					new BCcgdUserLoginPossibilityOTO(),
					userRoleEO);

			userLoginPossibilityList.add(userLoginPossibilityOTO);
		}
		return userLoginPossibilityList;

	}

	/**
	 * Resolves layout of the portlets for the user
	 *
	 * @param aSessionUser Session user
	 * @return portlet layout
	 */
	private BCiPortletInfoOTO[][] resolvePortletLayout(BCiSessionUser aSessionUser) {

		BCnUserRole userRole = aSessionUser.getCurrentUserRole();

		final int portletColumnCount = 2;

		BCnPermissionLevel newsOverviewViewingPermissionLevel = this.newsSecurityResolver.resolveNewsOverviewViewingPermissionLevel(aSessionUser);
		BCnPermissionLevel taskOverviewViewingPermissionLevel = this.taskSecurityResolver.resolveTaskOverviewViewingPermissionLevel(aSessionUser);
		BCnPermissionLevel customerOverviewViewingPermissionLevel = this.customerSecurityResolver.resolveCustomerOverviewViewingPermissionLevel(
				aSessionUser);
		BCnPermissionLevel customerContractOverviewViewingPermissionLevel = this.customerSecurityResolver.resolveCustomerContractOverviewViewingPermissionLevel(
				aSessionUser);
		BCnPermissionLevel retailCarOverviewViewingPermissionLevel = this.carSecurityResolver.resolveRetailCarOverviewViewingPermissionLevel(
				aSessionUser);

		BCnPermissionLevel currentCustomerContractViewingPermissionLevel = this.customerSecurityResolver.resolveCurrentCustomerContractViewingPermissionLevel(
				aSessionUser);
		BCnPermissionLevel customerContractEmployeeCertificateListViewingPermissionLevel = this.customerSecurityResolver.resolveCustomerContractEmployeeCertificateListViewingPermissionLevel(
				aSessionUser);
		BCnPermissionLevel customerUserOverviewViewingPermissionLevel = this.customerSecurityResolver.resolveCustomerUserOverviewViewingPermissionLevel(
				aSessionUser);
		BCnPermissionLevel customerPerformanceOverviewPermissionLevel = this.customerSecurityResolver.resolveCustomerPerformanceOverviewPermissionLevel(
				aSessionUser);

		BCnPermissionLevel carBonusApplicationOverviewViewingPermissionLevel = this.carSecurityResolver.resolveCarBonusApplicationOverviewViewingPermissionLevel(
				aSessionUser,
				null);

		BCnPermissionLevel systemContactPersonListViewingPermissionLevel = this.systemSecurityResolver.resolveSystemContactPersonListViewingPermissionLevel(
				aSessionUser);

		List<BCnPortletType> portletTypeList = new ArrayList<>();

		if (BCnPermissionLevel.ENABLED.equals(currentCustomerContractViewingPermissionLevel)) {
			portletTypeList.add(BCnPortletType.CUSTOMER_CURRENT_CONTRACT);
		}
		if (BCnPermissionLevel.ENABLED.equals(customerContractEmployeeCertificateListViewingPermissionLevel)) {
			portletTypeList.add(BCnPortletType.CUSTOMER_CONTRACT_EMPLOYEE_CERTIFICATES);
		}
		if (BCnPermissionLevel.ENABLED.equals(customerUserOverviewViewingPermissionLevel)) {
			portletTypeList.add(BCnPortletType.CUSTOMER_USERS);
		}
		if (BCnPermissionLevel.ENABLED.equals(systemContactPersonListViewingPermissionLevel)) {
			portletTypeList.add(BCnPortletType.SYSTEM_CONTACT_PERSONS);
		}

		if (!userRole.isCustomerUserRole() && BCnPermissionLevel.ENABLED.equals(newsOverviewViewingPermissionLevel)) {
			portletTypeList.add(BCnPortletType.NEWS);
		}
		if (BCnPermissionLevel.ENABLED.equals(taskOverviewViewingPermissionLevel)) {
			portletTypeList.add(BCnPortletType.TASKS);
		}
		if (BCnPermissionLevel.ENABLED.equals(carBonusApplicationOverviewViewingPermissionLevel)) {
			portletTypeList.add(BCnPortletType.CAR_BONUS_APPLICATIONS);
		}
		if (BCnPermissionLevel.ENABLED.equals(customerOverviewViewingPermissionLevel)) {
			portletTypeList.add(BCnPortletType.CUSTOMERS);
		}
		if (BCnPermissionLevel.ENABLED.equals(customerContractOverviewViewingPermissionLevel)) {
			portletTypeList.add(BCnPortletType.CUSTOMER_CONTRACTS);
		}
		if (BCnPermissionLevel.ENABLED.equals(retailCarOverviewViewingPermissionLevel)) {
			portletTypeList.add(BCnPortletType.RETAIL_CARS);
		}

		List<List<BCiPortletInfoOTO>> portletColumnList = new ArrayList<>();

		int currentColumn = 0;
		for (BCnPortletType portletType : portletTypeList) {
			BCiPortletInfoOTO portletInfoOTO = this.sessionTOHelper.fillPortletInfoOTO(new BCcgdPortletInfoOTO(), portletType);

			List<BCiPortletInfoOTO> portletList;
			if (portletColumnList.size() > currentColumn) {
				portletList = portletColumnList.get(currentColumn);
			}
			else {
				portletList = new ArrayList<>();
				portletColumnList.add(portletList);
			}

			portletList.add(portletInfoOTO);

			currentColumn++;
			if (currentColumn >= portletColumnCount) {
				currentColumn = 0;
			}
		}

		if (userRole.isCustomerUserRole()) {
			if (BCnPermissionLevel.ENABLED.equals(newsOverviewViewingPermissionLevel)) {
				ArrayList<BCiPortletInfoOTO> portletList = new ArrayList<>();
				BCiPortletInfoOTO portletInfoOTO = this.sessionTOHelper.fillPortletInfoOTO(new BCcgdPortletInfoOTO(), BCnPortletType.NEWS);
				portletList.add(portletInfoOTO);

				portletColumnList.add(portletList);
			}
		}
		if (BCnPermissionLevel.ENABLED.equals(customerPerformanceOverviewPermissionLevel)) {
			List<BCiPortletInfoOTO> portletList;
			if (portletColumnList.size() == 0) {
				portletList = new ArrayList<>();
				portletColumnList.add(portletList);
			}
			else {
				portletList = portletColumnList.get(0);
			}

			BCiPortletInfoOTO portletInfoOTO = this.sessionTOHelper.fillPortletInfoOTO(
					new BCcgdPortletInfoOTO(),
					BCnPortletType.CUSTOMER_PERFORMANCE);
			portletList.add(portletInfoOTO);
		}

		BCiPortletInfoOTO[][] portletLayout = new BCiPortletInfoOTO[portletColumnList.size()][];
		int i = 0;
		for (List<BCiPortletInfoOTO> portletList : portletColumnList) {
			BCiPortletInfoOTO[] portlets = new BCiPortletInfoOTO[portletList.size()];

			int j = 0;
			for (BCiPortletInfoOTO portletInfoOTO : portletList) {
				portlets[j] = portletInfoOTO;
				j++;
			}

			portletLayout[i] = portlets;

			i++;
		}

		return portletLayout;
	}

	private List<BCiUserManualInfoOTO> resolveUserManualList(BCiSessionUser aSessionUser) {
		BCiSessionUserContext primaryUserContext = aSessionUser.getPrimaryUserContext();

		BCnUserRole userRole = primaryUserContext.getUserRole();

		/* HPTASK simon.kohout 17.10.2018 11:49 */
		if (BCnMandant.DS.equals(aSessionUser.getCurrentMandant()) && !userRole.isCustomerUserRole()) {
			return Collections.emptyList();
		}

		List<BCiUserManualInfoOTO> userManualList = new ArrayList<>();
		for (BCnUserManualType userManualType : BCnUserManualType.values()) {
			if (userManualType.isCustomerContext() == userRole.isCustomerUserRole()) {
				BCiUserManualInfoOTO userManualInfoOTO = sessionTOHelper.fillUserManualInfOTO(new BCcgdUserManualInfoOTO(), userManualType);
				userManualList.add(userManualInfoOTO);
			}
		}

		return userManualList;
	}
}
