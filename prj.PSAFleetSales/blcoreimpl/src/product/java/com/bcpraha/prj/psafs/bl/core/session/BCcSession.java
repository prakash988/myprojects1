package com.bcpraha.prj.psafs.bl.core.session;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.context.i18n.LocaleContextHolder;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.eo.BCsEntityUtils;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.context.BCsApplicationContext;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.core.system.BCcSecurityManager;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerUserEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleDefinitionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserSessionEO;

/**
 * <p>
 * Title: {@link BCcSession}
 * </p>
 * <p>
 * Description: Core session
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 586 $
 * @date 2.2.2013 13:38:00
 */
public class BCcSession implements BCiSession, Serializable {

	private BCiSessionUser sessionUser;
	private Date lastUserSessionUpdateAt;

	/**
	 * Constructs {@link BCcSession}
	 */
	public BCcSession() {
		super();
		logout();
	}

	@Override
	public Object clone() {
		try {
			BCcSession clone = (BCcSession) super.clone();
			clone.sessionUser = (BCiSessionUser) sessionUser.clone();
			return clone;
		}
		catch (CloneNotSupportedException ex) {
			throw new InternalError("Clone has failed!");
		}
	}

	@Override
	public final BCiSessionUser getSessionUser() {
		return this.sessionUser;
	}

	@Override
	public final void login(
			BCcDataId aUserId,
			BCnUserRole aUserRole,
			BCnMandant aMandant,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			Locale aLocale,
			TimeZone aTimeZone) {
		login(aUserId, aUserRole, aMandant, aDealerId, aCustomerId, aLocale, aTimeZone, false);
	}

	@Override
	public final synchronized void login(
			BCcDataId aUserId,
			BCnUserRole aUserRole,
			BCnMandant aMandant,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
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
			logout();
		}

		Map<BCnMandant, BCiSessionUserContext> newUserContextMap = new HashMap<>();
		BCiSessionUserContext primaryUserContext;
		BCcDataId userSessionId;
		if (sessionUser.isLogged()) {
			if (!BCsObjectUtils.objectsEqual(aUserId, sessionUser.getUserId())) {
				throw new IllegalStateException("The session is already connected with different user [" + sessionUser.getUserId()
						+ "]. The user [" + aUserId + "] can't be logged it!");
			}

			Map<BCnMandant, BCiSessionUserContext> userContextMap = sessionUser.getUserContextMap();
			BCiSessionUserContext userContext = userContextMap.get(aMandant);
			if (userContext != null) {
				throw new IllegalStateException("The user is already logged in the context of the mandant [" + aMandant + "]!");
			}

			newUserContextMap.putAll(userContextMap);
			primaryUserContext = sessionUser.getPrimaryUserContext();

			userSessionId = sessionUser.getUserSessionId();
		}
		else {
			primaryUserContext = null;
			userSessionId = null;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO userEO = systemDAO.getUser(aUserId, LockMode.NONE);

		if (!userEO.isActive()) {
			throw new IllegalStateException("The user is no longer active!");
		}

		BCiSessionUserContext userContext = createSessionUserContext(userEO, aUserRole, aMandant, aDealerId, aCustomerId, aLocale, aTimeZone);
		newUserContextMap.put(aMandant, userContext);

		if (primaryUserContext == null) {
			primaryUserContext = userContext;
		}

		if (userSessionId == null) {
			BCcUserSessionEO userSessionEO = createUserSession(userEO, primaryUserContext);
			userSessionId = userSessionEO.getUserSessionId();
		}

		String userDisplayName = BCsCommonUtils.resolveDisplayName(userEO.getFirstName(), userEO.getLastName());

		this.sessionUser = new BCcSessionUser(userEO.getUserId(), userSessionId, userDisplayName, newUserContextMap, primaryUserContext);
	}

	@Override
	public final synchronized void logout() {
		updateUserSessionActivity(true);

		if ((this.sessionUser != null) && (this.sessionUser.isLogged())) {
			Locale currentLocale = sessionUser.getCurrentLocale();
			if (StringUtils.isNotEmpty(currentLocale.getVariant())) {
				/* Remove the Variant from the locale */

				Locale locale = new Locale(currentLocale.getCountry(), currentLocale.getLanguage());
				LocaleContextHolder.setLocale(locale, true);
			}
		}

		// create empty session user object
		this.sessionUser = BCcSessionUser.NOT_LOGGED_USER;
	}

	@Override
	public final synchronized void updateUserActivity() {
		updateUserSessionActivity(false);
	}

	/**
	 * Creates session user context
	 *
	 * @param aUserEO User data
	 * @param aUserRole User role
	 * @param aMandant Mandant
	 * @param aDealerId Identifier of the dealer
	 * @param aCustomerId Identifier of the customer
	 * @param aLocale Locale
	 * @param aTimeZone Time zone
	 * @return session user context
	 */
	private BCiSessionUserContext createSessionUserContext(
			BCcUserEO aUserEO,
			BCnUserRole aUserRole,
			BCnMandant aMandant,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			Locale aLocale,
			TimeZone aTimeZone) {

		if ((aLocale.getLanguage() == null) || (aLocale.getCountry() == null)) {
			throw new IllegalArgumentException("Invalid locale [" + aLocale + "]. Both language and country has to be filled!");
		}

		Locale userContextLocale = BCsCommonUtils.resolveLocale(aLocale, aMandant);

		boolean userRoleFound = false;
		BCcMandantEO mandantEO = null;

		Collection<BCcUserRoleEO> locUserRoleCollection = aUserEO.getUserRoleCollection();
		for (BCcUserRoleEO locUserRoleEO : locUserRoleCollection) {
			BCcUserRoleDefinitionEO locUserRoleDefinitionEO = locUserRoleEO.getUserRoleDefinition();
			mandantEO = locUserRoleEO.getMandant();

			if (BCsObjectUtils.objectsEqual(locUserRoleDefinitionEO.getUserRole(), aUserRole)
					&& BCsObjectUtils.objectsEqual(mandantEO.getMandant(), aMandant)) {
				userRoleFound = true;
				break;
			}
		}

		BCcDataId userId = aUserEO.getUserId();

		if (!userRoleFound) {
			throw new BCxInvalidDataException("The combination of user role [" + aUserRole + "] and mandant [" + aMandant
					+ "] is not valid for the user [" + userId + "]!");
		}

		BCcDataId dealerId;
		BCcDataId[] mainAndSubsidiaryDealerIds;
		BCcDataId customerId;
		boolean consentToPersonalDataProcessingGiven;

		if (aUserRole.isDealerUserRole()) {
			if (aCustomerId != null) {
				throw new IllegalArgumentException("The customer has to be specified only for a customer user role!");
			}

			BCiDealerDAO dealerDAO = getDaoManager().getDealerDAO();

			BCcDealerEO dealerEO;
			if (aDealerId != null) {
				BCcDealerPersonEO dealerPersonEO = dealerDAO.findDealerPerson(aDealerId, userId);
				if (dealerPersonEO == null) {
					throw new IllegalArgumentException("No connection between the dealer [" + aDealerId + "] and the user [" + userId
							+ "] has been found!");
				}
				dealerEO = dealerPersonEO.getDealer();
			}
			else {
				List<BCcDealerPersonEO> dealerPersonList = dealerDAO.resolveDealerPersonList(mandantEO.getMandantId(), userId);
				if (dealerPersonList.size() == 1) {
					BCcDealerPersonEO dealerPersonEO = dealerPersonList.get(0);
					dealerEO = dealerPersonEO.getDealer();
				}
				else {
					throw new IllegalArgumentException("No unique dealer person has been found for the user [" + userId + "]!");
				}
			}

			if (dealerEO.getBrokerForDealer() != null) {
				throw new BCxLocalizableException(
						BCsLocalizator.getText(BCrgPSAFSBundle.SESSION_BROKERDEALERUSERACCESSERROR, userContextLocale),
						null);
			}

			dealerId = dealerEO.getDealerId();

			List<BCcDealerEO> dealerList = BCsCommonDaoUtils.resolveMainAndSubsidiaryDealerList(dealerEO);
			mainAndSubsidiaryDealerIds = BCsEntityUtils.resolveBusinessKeyValues(dealerList, BCcDataId.class);
			customerId = null;
			consentToPersonalDataProcessingGiven = true;
		}
		else if (aUserRole.isCustomerUserRole()) {
			if (aDealerId != null) {
				throw new IllegalArgumentException("The dealer has to be specified only for a dealer user role!");
			}

			BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

			BCcCustomerUserEO customerUserEO;
			if (aCustomerId != null) {
				customerUserEO = customerDAO.findCustomerUser(aCustomerId, userId);
				if (customerUserEO == null) {
					throw new IllegalArgumentException("No connection between the customer [" + aCustomerId + "] and the user [" + userId
							+ "] has been found!");
				}
			}
			else {
				List<BCcCustomerUserEO> customerUserList = customerDAO.resolveCustomerUserList(mandantEO.getMandantId(), userId);
				if (customerUserList.size() == 1) {
					customerUserEO = customerUserList.get(0);
				}
				else {
					throw new IllegalArgumentException("No unique customer user has been found for the user [" + userId + "]!");
				}
			}

			if (customerUserEO.getFirstLoginDate() == null) {
				customerUserEO.setFirstLoginDate(BCsDateTimeUtils.createCurrentDate());
			}

			BCcCustomerEO customerEO = customerUserEO.getCustomer();
			customerId = customerEO.getCustomerId();
			consentToPersonalDataProcessingGiven = customerUserEO.isConsentToPersonDataProcessingGiven();

			dealerId = null;
			mainAndSubsidiaryDealerIds = null;
		}
		else {
			if (aDealerId != null) {
				throw new IllegalArgumentException("The dealer has to be specified only for a dealer user role!");
			}
			if (aCustomerId != null) {
				throw new IllegalArgumentException("The customer has to be specified only for a customer user role!");
			}
			dealerId = null;
			mainAndSubsidiaryDealerIds = null;
			customerId = null;
			consentToPersonalDataProcessingGiven = true;
		}

		BCcSecurityManager securityManager = new BCcSecurityManager(
				aUserRole,
				aMandant,
				consentToPersonalDataProcessingGiven);

		BCcSessionUserContext sessionUserContext = new BCcSessionUserContext(
				aUserRole,
				mandantEO.getMandantId(),
				aMandant,
				dealerId,
				mainAndSubsidiaryDealerIds,
				customerId,
				consentToPersonalDataProcessingGiven,
				userContextLocale,
				aTimeZone,
				securityManager);
		return sessionUserContext;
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

		BCcMandantEO mandantEO = systemDAO.getMandant(aSessionUserContext.getMandantId());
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
		userSessionEO.setMandant(mandantEO);
		userSessionEO.setUserRoleDefinition(userRoleDefinitionEO);
		userSessionEO.setDealer(dealerEO);
		userSessionEO.setLoginDate(currentDate);
		userSessionEO.setLastActivityAt(currentDate);
		userSessionEO.setLogoutDate(null);

		userSessionEO = systemDAO.insertUserSession(userSessionEO);

		lastUserSessionUpdateAt = currentDate;

		return userSessionEO;
	}

	/**
	 * Updates user session activity
	 *
	 * @param aLogout Indicates whether the logout is called
	 */
	private void updateUserSessionActivity(boolean aLogout) {
		if ((sessionUser != null) && (sessionUser.isLogged())) {

			Date currentDate = BCsDateTimeUtils.createCurrentDate();

			if (aLogout || (lastUserSessionUpdateAt == null)
					|| (BCsDateTimeUtils.dateDifference(currentDate, lastUserSessionUpdateAt) >= BCsCommonConsts.USER_SESSION_UPDATE_PERIOD_MILLIS)) {

				BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

				BCcUserSessionEO userSessionEO;
				if (aLogout) {
					userSessionEO = systemDAO.findUserSession(sessionUser.getUserSessionId());
				}
				else {
					userSessionEO = systemDAO.getUserSession(sessionUser.getUserSessionId(), LockMode.PESSIMISTIC_WRITE);
				}

				if (userSessionEO != null) {
					userSessionEO.setLastActivityAt(currentDate);
					if (aLogout) {
						userSessionEO.setLogoutDate(currentDate);
					}

					lastUserSessionUpdateAt = currentDate;
				}
			}
		}
	}

	/**
	 * Gets DAO manager
	 *
	 * @return DAO manager
	 */
	private BCiDaoManager getDaoManager() {
		BCiDaoManager locDaoManager = BCsApplicationContext.getApplicationContext().getBean(BCiDaoManager.class);
		return locDaoManager;
	}

	/**
	 * Serial version UID for serialization interoperability.
	 */
	private static final long serialVersionUID = 1L;

}
