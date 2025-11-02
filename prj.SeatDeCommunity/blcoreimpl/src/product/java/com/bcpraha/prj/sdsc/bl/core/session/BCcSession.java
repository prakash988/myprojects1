package com.bcpraha.prj.sdsc.bl.core.session;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.stream.Collectors;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.context.BCsApplicationContext;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionGroupType;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;
import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;
import com.bcpraha.prj.sdsc.bl.common.system.BCnMandant;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.bl.core.system.BCcSecurityManager;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.sdsc.dal.dao.participation.BCiParticipationDAO;
import com.bcpraha.prj.sdsc.dal.dao.salesman.BCiSalesmanDAO;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdsc.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.sdsc.dal.eo.participation.BCcDealerAgreementEO;
import com.bcpraha.prj.sdsc.dal.eo.participation.BCcUserAgreementEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDepartmentEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserRoleDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserRoleEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserSessionEO;

/**
 * <p>
 * Title: {@link BCcSession}
 * </p>
 * <p>
 * Description: Core session
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 586 $
 * @date 2.6.2016 22:03:00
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
			BCnDepartment aDepartment,
			BCnMandant aMandant,
			BCnApplicationModule aModule,
			Locale aLocale,
			TimeZone aTimeZone) {
		login(aUserId, aUserRole, aDepartment, aMandant, null, aModule, aLocale, aTimeZone, false);
	}

	@Override
	public final synchronized void login(
			BCcDataId aUserId,
			BCnUserRole aUserRole,
			BCnDepartment aDepartment,
			BCnMandant aMandant,
			BCcDataId aEmulatedSalesmanId,
			BCnApplicationModule aModule,
			Locale aLocale,
			TimeZone aTimeZone,
			boolean aForceLogout) {

		if (aUserId == null) {
			throw new IllegalArgumentException("The user identifier has to be specified [null]!");
		}
		if (aDepartment == null) {
			throw new IllegalArgumentException("The department has to be specified [null]!");
		}
		if (aUserRole == null) {
			throw new IllegalArgumentException("The user role has to be specified [null]!");
		}
		if (aMandant == null) {
			throw new IllegalArgumentException("The mandant has to be specified [null]!");
		}
		if (aModule == null) {
			throw new IllegalArgumentException("The module has to be specified [null]!");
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

		BCcSessionUserContextKey userContextKey = new BCcSessionUserContextKey(aDepartment, aModule);
		Map<BCiSessionUserContextKey, BCiSessionUserContext> newUserContextMap = new HashMap<>();

		BCiSessionUserContext primaryUserContext;
		BCcDataId userSessionId;
		if (sessionUser.isLogged()) {
			if (!BCsObjectUtils.objectsEqual(aUserId, sessionUser.getUserId())) {
				throw new IllegalStateException("The session is already connected with different user [" + sessionUser.getUserId()
						+ "]. The user [" + aUserId + "] can't be logged it!");
			}

			Map<BCiSessionUserContextKey, BCiSessionUserContext> userContextMap = sessionUser.getUserContextMap();
			BCiSessionUserContext userContext = userContextMap.get(userContextKey);
			if (userContext != null) {
				throw new IllegalStateException("The user is already logged in the context of the application module [" + userContextKey + "]!");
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

		String userDisplayName = BCsCommonUtils.resolveDisplayName(
				userEO.getFirstName(),
				userEO.getLastName(),
				BCnUserState.WITHDRAWN.equals(userEO.getState()),
				false);

		if (!userEO.isActive()) {
			String msg = BCsLocalizator.getText(BCrgSDSCBundle.SESSION_EXCEPTION_USERISNOTACTIVE);
			throw new BCxLocalizableException(msg);
		}

		BCcDepartmentEO departmentEO = systemDAO.getDepartment(aDepartment);

		BCcSalesmanEO salesmanEO = null;
		if (aEmulatedSalesmanId != null) {
			BCiSalesmanDAO salesmanDAO = getDaoManager().getSalesmanDAO();
			salesmanEO = salesmanDAO.getSalesman(aEmulatedSalesmanId, LockMode.NONE);
		}

		BCiSessionUserContext userContext = createSessionUserContext(
				userEO,
				aUserRole,
				departmentEO,
				aMandant,
				salesmanEO,
				aModule,
				aLocale,
				aTimeZone);
		newUserContextMap.put(userContextKey, userContext);

		if (primaryUserContext == null || BCsObjectUtils.objectsEqual(
				new BCcSessionUserContextKey(primaryUserContext.getDepartment(), primaryUserContext.getModule()), userContextKey)) {
			primaryUserContext = userContext;
		}

		if (userSessionId == null) {
			BCcUserSessionEO userSessionEO = createUserSession(userEO, primaryUserContext);
			userSessionId = userSessionEO.getUserSessionId();
		}

		this.sessionUser = new BCcSessionUser(userEO.getUserId(), userSessionId, userDisplayName, newUserContextMap, primaryUserContext);
	}

	@Override
	public void changeEmulatedSalesmanContext(BCcDataId aSalesmanId) {
		this.sessionUser.checkAccess();

		login(
				this.sessionUser.getUserId(),
				this.sessionUser.getCurrentUserRole(),
				this.sessionUser.getCurrentDepartment(),
				this.sessionUser.getCurrentMandant(),
				aSalesmanId,
				this.sessionUser.getCurrentApplicationModule(),
				this.sessionUser.getCurrentLocale(),
				this.sessionUser.getCurrentTimeZone(), true);
	}

	@Override
	public final synchronized void logout() {
		updateUserSessionActivity(true);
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
	 * @param aDepartmentEO Department
	 * @param aMandant Mandant
	 * @param aEmulatedSalesmanEO emulated salesman
	 * @param aApplicationModule Module
	 * @param aLocale Locale
	 * @param aTimeZone Time zone
	 * @return session user context
	 */
	private BCiSessionUserContext createSessionUserContext(
			BCcUserEO aUserEO,
			BCnUserRole aUserRole,
			BCcDepartmentEO aDepartmentEO,
			BCnMandant aMandant,
			BCcSalesmanEO aEmulatedSalesmanEO,
			BCnApplicationModule aApplicationModule,
			Locale aLocale,
			TimeZone aTimeZone) {

		if ((aLocale.getLanguage() == null) || (aLocale.getCountry() == null)) {
			throw new IllegalArgumentException("Invalid locale [" + aLocale + "]. Both language and country has to be filled!");
		}

		if (!aUserRole.isDepartmentSupported(aDepartmentEO.getDepartment())) {
			throw new BCxInvalidDataException("The combination of user role [" + aUserRole + "] and department [" + aDepartmentEO.getDepartment()
					+ "] is not valid!");
		}

		Locale userContextLocale = BCsCommonUtils.resolveLocale(aLocale, aDepartmentEO.getDepartment());

		boolean userRoleFound = false;

		Collection<BCcUserRoleEO> locUserRoleCollection = aUserEO.getUserRoleCollection();
		for (BCcUserRoleEO locUserRoleEO : locUserRoleCollection) {
			BCcUserRoleDefinitionEO locUserRoleDefinitionEO = locUserRoleEO.getUserRoleDefinition();

			if (BCsObjectUtils.objectsEqual(locUserRoleDefinitionEO.getUserRole(), aUserRole)) {
				userRoleFound = true;
				break;
			}
		}

		BCcDataId userId = aUserEO.getUserId();

		if (!userRoleFound) {
			throw new BCxInvalidDataException("The combination of user role [" + aUserRole + "] and mandant [" + aMandant
					+ "] is not valid for the user [" + userId + "]!");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiParticipationDAO participationDAO = daoManager.getParticipationDAO();

		BCcDataId dealerId = null;
		BCcDataId salesmanId = null;
		boolean lastAgreementAccepted = false;

		if (BCnApplicationModule.SALESMAN.equals(aApplicationModule) || BCnApplicationModule.COMMUNITY.equals(aApplicationModule)) {
			BCcUserAgreementEO userAgreementEO = participationDAO.findUserActiveAgreement(
					aDepartmentEO.getDepartmentId(),
					BCnCompetitionGroupType.SALESMAN_COMPETITION,
					userId);
			lastAgreementAccepted = userAgreementEO != null;
		}

		if (aUserRole.isDealerUserRole()) {
			String dealerNumber = aUserEO.getDealerNumber();
			if (dealerNumber == null) {
				throw new BCxInvalidDataException("The dealer number must be defined for the user role [" + aUserRole + "]!");
			}

			BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

			BCcDealerEO dealerEO = dealerDAO.findDealer(dealerNumber);
			if (dealerEO == null) {
				throw new BCxInvalidDataException("The dealer with the number [" + dealerNumber + "] was not found!");
			}

			dealerId = dealerEO.getDealerId();

			if (BCnApplicationModule.DEALER.equals(aApplicationModule)) {
				BCcDealerAgreementEO dealerAgreementEO = participationDAO.findDealerActiveAgreement(
						aDepartmentEO.getDepartmentId(),
						BCnCompetitionGroupType.DEALER_COMPETITION,
						dealerId);
				lastAgreementAccepted = dealerAgreementEO != null;
			}
		}
		if (aUserRole.isSalesmanUserRole()) {
			BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();

			BCcSalesmanEO salesmanEO = salesmanDAO.findSalesman(userId);
			salesmanId = salesmanEO != null ? salesmanEO.getSalesmanId() : null;
		}

		Set<BCcDataId> managedRegionIdSet = aUserEO.getUserRegionCollection().stream()
				.map(aUserRegionEO -> aUserRegionEO.getRegion().getRegionId())
				.collect(Collectors.toSet());

		Set<BCcDataId> managedDistrictIdSet = aUserEO.getUserDistrictCollection().stream()
				.map(aUserDistrictEO -> aUserDistrictEO.getDistrict().getDistrictId())
				.collect(Collectors.toSet());

		BCcSecurityManager securityManager = new BCcSecurityManager(aUserRole, aDepartmentEO.getDepartment(), aApplicationModule);

		BCcSessionUserContext sessionUserContext = new BCcSessionUserContext(
				aApplicationModule,
				aUserRole,
				aDepartmentEO.getDepartmentId(),
				aDepartmentEO.getDepartment(),
				null,
				aMandant,
				aApplicationModule,
				dealerId,
				salesmanId,
				aEmulatedSalesmanEO != null ? aEmulatedSalesmanEO.getSalesmanId() : null,
				managedRegionIdSet,
				managedDistrictIdSet,
				lastAgreementAccepted,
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

		BCcUserRoleDefinitionEO userRoleDefinitionEO = systemDAO.getUserRoleDefinition(aSessionUserContext.getUserRole());
		BCcDepartmentEO departmentEO = systemDAO.getDepartment(aSessionUserContext.getDepartmentId());

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCcUserSessionEO userSessionEO = new BCcUserSessionEO();
		userSessionEO.setUser(aUserEO);
		userSessionEO.setUserRoleDefinition(userRoleDefinitionEO);
		userSessionEO.setDepartment(departmentEO);
		userSessionEO.setApplicationModule(aSessionUserContext.getModule());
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

				BCcUserSessionEO userSessionEO = systemDAO.getUserSession(sessionUser.getUserSessionId(), LockMode.PESSIMISTIC_WRITE);
				userSessionEO.setLastActivityAt(currentDate);
				if (aLogout) {
					userSessionEO.setLogoutDate(currentDate);
				}

				lastUserSessionUpdateAt = currentDate;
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
