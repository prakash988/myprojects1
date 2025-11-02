package com.bcpraha.prj.sdbp.bl.facade.session;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;
import com.bcpraha.prj.sdbp.bl.common.system.BCnLanguage;
import com.bcpraha.prj.sdbp.bl.common.system.BCnMandant;
import com.bcpraha.prj.sdbp.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdbp.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.admin.BCiQuartzJobSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.budget.BCiBudgetSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.car.BCiCarSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.planning.BCiPlanningSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.planning.monetary.action.BCiPromoteActionSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.planning.volume.BCiPotentialVolumePlanningSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionCoreService;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUserContext;
import com.bcpraha.prj.sdbp.bl.core.system.BCiApplicationConfigurationProvider;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCcgdPortletInfoOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCcgdUserActionPermissionsOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCcgdUserLoginDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCcgdUserLoginPossibilityOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCcgdUserSessionInfoOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCiPortletInfoOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCiUserActionPermissionsOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCiUserLoginDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCiUserLoginPossibilityOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCiUserSessionInfoOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCnLogoutType;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCnPortletType;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCnTheme;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserRoleEO;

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
 * @version $Rev: 1666 $
 * @date 4.2.2013 11:15:54
 */
@Service
public class BCcSessionFacade extends BCcCommonFacade implements BCiSessionFacade, BCiSessionInternalFacade {

	@Autowired
	private BCcSessionTOHelper sessionTOHelper;

	@Autowired
	private BCiPromoteActionSecurityResolver promoteActionSecurityResolver;

	@Autowired
	private BCiBudgetSecurityResolver budgetSecurityResolver;

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCiPlanningSecurityResolver planningSecurityResolver;

	@Autowired
	private BCiCarSecurityResolver carSecurityResolver;

	@Autowired
	private BCiPotentialVolumePlanningSecurityResolver potentialVolumePlanningSecurityResolver;

	@Autowired
	private BCiQuartzJobSecurityResolver quartzJobSecurityResolver;

	@Autowired
	private BCiApplicationConfigurationProvider applicationConfigurationProvider;

	@Autowired
	private BCiSessionCoreService sessionCoreService;

	@Override
	@Transactional(readOnly = true)
	public List<BCiUserLoginPossibilityOTO> getUserLoginPossibilities() {
		BCiSessionUser sessionUser = getSessionUser();
		BCcDataId userId = sessionUser.getUserId();

		List<BCiUserLoginPossibilityOTO> locUserLoginPossibilityList = resolveUserLoginPossibilitiesList(userId);
		return locUserLoginPossibilityList;
	}

	@Override
	@Transactional(readOnly = true)
	public BCiUserLoginDataOTO getUserLoginData() {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcDataId userId = sessionUser.getUserId();

		BCcUserEO userEO = systemDAO.getUser(userId, LockMode.NONE);

		List<BCiUserLoginPossibilityOTO> userLoginPossibilityList = resolveUserLoginPossibilitiesList(userEO.getUserId());
		String disclaimer;

		/* HPTASK simon.kohout 04.08.2022 13:37 store in db? */
		if (BCnMandant.SEAT.equals(sessionUser.getCurrentMandant())) {
			disclaimer = BCsLocalizator.getText(BCrgSDBPBundle.FACADE_SESSION_SEATDISCLAIMER);
		}
		else {
			disclaimer = BCsLocalizator.getText(BCrgSDBPBundle.FACADE_SESSION_AUDIDISCLAIMER);
		}

		BCnLanguage language = BCnLanguage.resolveLanguage(sessionUser.getCurrentLocale());

		BCiUserLoginDataOTO userLoginDataOTO = sessionTOHelper.fillUserLoginDataOTO(
				new BCcgdUserLoginDataOTO(),
				userEO,
				disclaimer,
				language,
				Arrays.asList(BCnLanguage.values()),
				userLoginPossibilityList);
		return userLoginDataOTO;
	}

	@Override
	public void login() {

		updateUserAndLogin(userId -> sessionCoreService.login(
				userId,
				BCnUserRole.AUTHORIZED_USER,
				applicationConfigurationProvider.getDefaultMandant(),
				applicationConfigurationProvider.getDefaultLocale(),
				BCsCommonConsts.DEFAULT_TIME_ZONE,
				false));
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void login(
			String aUsername,
			BCnUserRole aUserRole,
			BCnMandant aMandant,
			Locale aUserLocale,
			TimeZone aUserTimeZone) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcUserEO userEO = systemDAO.findUser(null, aUsername, true);

		if (userEO == null) {
			throw new BCxDataNotFoundException("User [" + aUsername + "] was not found!");
		}

		sessionCoreService.login(userEO.getUserId(), aUserRole, aMandant, aUserLocale, aUserTimeZone, true);
	}

	@Override
	public void updateLoggedUser(
			BCnUserRole aUserRole,
			BCnLanguage aLanguage,
			boolean aForceLogout) {

		BCiSessionUser sessionUser = getSessionUser();
		if (sessionUser == null) {
			throw new IllegalStateException("No user logged in to updated");
		}

		BCcDataId userId = sessionUser.getUserId();
		updateUserAndLogin(aUserId -> {
			if (!BCsObjectUtils.objectsEqual(userId, aUserId)) {
				throw new IllegalStateException("Invalid user!");
			}

			Locale locale = sessionUser.getCurrentLocale();
			if (aLanguage != null) {
				locale = aLanguage.getLocale();
			}

			sessionCoreService.login(
					sessionUser.getUserId(),
					aUserRole,
					sessionUser.getCurrentMandant(),
					locale,
					BCsCommonConsts.DEFAULT_TIME_ZONE,
					aForceLogout);
			getEventLoggingScheduler().scheduleLoginLogEvent();
		});
	}

	@Override
	public boolean reloadLoggedUser() {

		BCiSessionUser originalSessionUser = getSessionUser();
		if (originalSessionUser == null) {
			throw new IllegalStateException("No user logged in to reload");
		}

		updateUserAndLogin(aUserId -> {
			if (!BCsObjectUtils.objectsEqual(originalSessionUser.getUserId(), aUserId)) {
				throw new IllegalStateException("Invalid user!");
			}

			sessionCoreService.login(
					originalSessionUser.getUserId(),
					originalSessionUser.getCurrentUserRole(),
					originalSessionUser.getCurrentMandant(),
					originalSessionUser.getCurrentLocale(),
					originalSessionUser.getCurrentTimeZone(),
					false);
		});

		BCiSessionUser newSessionUser = getSessionUser();
		return !newSessionUser.getUserContextMap().equals(originalSessionUser.getUserContextMap());

	}

	private void updateUserAndLogin(Consumer<BCcDataId> aLoginFunction) {

		BCcDataId userId = getTransactionalConcurrencyMediator().execute(() -> sessionCoreService.updateUserData(),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND, "User update");

		getTransactionalConcurrencyMediator().execute(
				() -> aLoginFunction.accept(userId),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"User login");

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void logout(BCnLogoutType aLogoutType) {
		sessionCoreService.logout();
		getEventLoggingScheduler().scheduleLogoutLogEvent(aLogoutType);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void changeUserContext(String aUserContextCode) {

		BCiSessionUser sessionUser = getSessionUser();

		if (sessionUser != null) {
			sessionUser.changeUserContext(aUserContextCode);
		}
	}

	@Override
	public boolean checkUserAuthorization(BCnMandant aMandant) {

		BCiSessionUser sessionUser = getSessionUser();

		Map<BCnMandant, BCiSessionUserContext> userContextMap = sessionUser.getUserContextMap();

		boolean userIsAuthorized = userContextMap.containsKey(aMandant);
		return userIsAuthorized;
	}

	@Override
	@Transactional(readOnly = true)
	public BCiUserSessionInfoOTO getUserSessionInfo() {
		BCiSessionUser sessionUser = getSessionUser();

		BCcDataId userId = sessionUser.getUserId();
		BCiSessionUserContext primaryUserContext = sessionUser.getPrimaryUserContext();

		BCnMandant primaryMandant = primaryUserContext.getMandant();
		BCnUserRole primaryUserRole = primaryUserContext.getUserRole();

		List<BCiUserLoginPossibilityOTO> userLoginPossibilityList = resolveUserLoginPossibilitiesList(userId);
		List<BCiUserLoginPossibilityOTO> availableUserLoginPossibilityList = new ArrayList<>();

		/* prepare available user login possibilities */
		for (BCiUserLoginPossibilityOTO userLoginPossibility : userLoginPossibilityList) {
			if (!primaryUserRole.equals(userLoginPossibility.getUserRole())) {
				availableUserLoginPossibilityList.add(userLoginPossibility);
			}
		}

		BCnPermissionLevel changeUserLoginPossibilityPermissionLevel = availableUserLoginPossibilityList.isEmpty()
				? BCnPermissionLevel.HIDDEN
				: BCnPermissionLevel.ENABLED;

		BCnPermissionLevel themeSwitchingPermissionLevel = applicationConfigurationProvider.isDevelopMode()
				? BCnPermissionLevel.ENABLED
				: BCnPermissionLevel.HIDDEN;

		BCnPermissionLevel dashboardViewingPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel promoteActionListViewingPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionListViewingPermissionLevel(
				sessionUser);

		BCnPermissionLevel promoteActionPlanningVersionListViewingPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionVersionListViewingPermissionLevel(
				sessionUser);

		BCnPermissionLevel promoteActionAnalysisViewingPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionAnalysisViewingPermissionLevel(
				sessionUser);

		BCnPermissionLevel baselineBudgetListViewingPermissionLevel = budgetSecurityResolver.resolveBaselineBudgetListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel budgetAnalysisListViewingPermissionLevel = budgetSecurityResolver.resolveBudgetAnalysisListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel planningDataViewingPermissionLevel = planningSecurityResolver.resolvePlanningDataViewingPermissionLevel(sessionUser);
		BCnPermissionLevel carListViewingPermissionLevel = carSecurityResolver.resolveCarListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel carModelListViewingPermissionLevel = adminSecurityResolver.resolveCarModelListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel carModelSetListViewingPermissionLevel = adminSecurityResolver.resolveCarModelSetListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel customerCategoryStructureListPermissionLevel = adminSecurityResolver.resolveCustomerCategoryStructureListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel planningParameterManagementViewingPermissionLevel = adminSecurityResolver.resolvePlanningParameterManagementViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel tocTextBlockListViewingPermissionLevel = adminSecurityResolver.resolveTocTextBlockListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel quartzJobListViewingPermissionLevel = quartzJobSecurityResolver.resolveQuartzJobListViewingPermissionLevel(
				sessionUser);

		BCiUserActionPermissionsOTO userActionPermissionsOTO = sessionTOHelper.fillUserActionPermissionsOTO(
				new BCcgdUserActionPermissionsOTO(),
				changeUserLoginPossibilityPermissionLevel,
				themeSwitchingPermissionLevel,
				dashboardViewingPermissionLevel,
				promoteActionListViewingPermissionLevel,
				promoteActionPlanningVersionListViewingPermissionLevel,
				promoteActionAnalysisViewingPermissionLevel,
				baselineBudgetListViewingPermissionLevel,
				budgetAnalysisListViewingPermissionLevel,
				planningDataViewingPermissionLevel,
				carListViewingPermissionLevel,
				carModelListViewingPermissionLevel,
				carModelSetListViewingPermissionLevel,
				customerCategoryStructureListPermissionLevel,
				planningParameterManagementViewingPermissionLevel,
				tocTextBlockListViewingPermissionLevel,
				quartzJobListViewingPermissionLevel);

		String userDisplayName = resolveUserDisplayName(sessionUser);
		BCnTheme theme = resolveTheme(sessionUser);

		BCiPortletInfoOTO[][] portletLayout = resolvePortletLayout(sessionUser);

		BCiUserSessionInfoOTO userSessionInfoOTO = sessionTOHelper.fillUserSessionInfoOTO(
				new BCcgdUserSessionInfoOTO(),
				userId,
				userDisplayName,
				primaryUserRole,
				primaryMandant,
				theme,
				portletLayout,
				sessionUser.getCurrentUserRole().equals(BCnUserRole.AUTHORIZED_USER),
				sessionUser.getCurrentLocale(),
				sessionUser.getCurrentFormattingLocale(),
				userActionPermissionsOTO);

		return userSessionInfoOTO;
	}

	@Override
	@Transactional(readOnly = true)
	public List<List<BCiPortletInfoOTO>> getPortletLayout() {
		List<List<BCiPortletInfoOTO>> portletLayout = Collections.emptyList();
		return portletLayout;
	}

	@Override
	@Transactional(readOnly = true)
	public String getCurrentUserDisplayName() {

		BCiSessionUser sessionUser = getSessionUser();
		if (sessionUser != null) {
			return resolveUserDisplayName(sessionUser);
		}
		else {
			return StringUtils.EMPTY;
		}
	}

	@Override
	@Transactional(readOnly = true)
	public BCcDataId getCurrentUserId() {

		BCiSessionUser sessionUser = getSessionUser();
		if (sessionUser != null) {
			return sessionUser.getUserId();
		}
		else {
			return null;
		}
	}

	/**
	 * Gets list of the user login possibilities
	 *
	 * @param aUserId the identifier of the user
	 * @return the list of user login possibilities
	 */
	private List<BCiUserLoginPossibilityOTO> resolveUserLoginPossibilitiesList(BCcDataId aUserId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO userEO = systemDAO.getUser(aUserId, LockMode.NONE);

		Collection<BCcUserRoleEO> userRoleCollection = userEO.getUserRoleCollection();

		List<BCiUserLoginPossibilityOTO> userLoginPossibilityList = userRoleCollection.stream()
				.filter(e -> e.getUserRoleDefinition().getUserRole().isSupported())
				.map(userRole -> sessionTOHelper.fillUserLoginPossibilityOTO(new BCcgdUserLoginPossibilityOTO(), userRole))
				.sorted(Comparator.comparing(BCiUserLoginPossibilityOTO::getUserRole).reversed()).collect(Collectors.toList());

		return userLoginPossibilityList;
	}

	/**
	 * Resolves the user display name
	 *
	 * @param aSessionUser the com.bcpraha.prj.sdbp.bl.facade.session user
	 * @return the user display name
	 */
	private String resolveUserDisplayName(BCiSessionUser aSessionUser) {
		String userDisplayName = aSessionUser.getUserDisplayName();

		BCiSessionUserContext primaryUserContext = aSessionUser.getPrimaryUserContext();
		userDisplayName = userDisplayName + " (" + BCsLocalizator.getText(primaryUserContext.getUserRole().getLocalizationKey()) + ")";

		return userDisplayName;
	}

	private BCnTheme resolveTheme(BCiSessionUser aSessionUser) {
		BCnMandant mandant = aSessionUser.getPrimaryUserContext().getMandant();
		BCnTheme theme = BCnTheme.findTheme(mandant);
		return theme == null ? BCnTheme.SEAT_CUPRA : theme;
	}

	/**
	 * Resolves layout of the portlets for the user
	 *
	 * @param aSessionUser Session user
	 * @return portlet layout
	 */
	private BCiPortletInfoOTO[][] resolvePortletLayout(BCiSessionUser aSessionUser) {

		BCnPermissionLevel publishedPromoteActionOverviewViewingPermissionLevel = promoteActionSecurityResolver.resolvePublishedPromoteActionOverviewViewingPermissionLevel(
				aSessionUser);
		BCnPermissionLevel promoteActionVersionOverviewViewingPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionVersionOverviewViewingPermissionLevel(
				aSessionUser);
		BCnPermissionLevel promoteActionStatisticsOverviewViewingPermissionLevel = promoteActionSecurityResolver.resolvePromoteActionStatisticsOverviewViewingPermissionLevel(
				aSessionUser);
		BCnPermissionLevel baselineBudgetOverviewViewingPermissionLevel = budgetSecurityResolver.resolveBaselineBudgetOverviewViewingPermissionLevel(
				aSessionUser);
		BCnPermissionLevel budgetAnalysisOverviewViewingPermissionLevel = budgetSecurityResolver.resolveBudgetAnalysisOverviewViewingPermissionLevel(
				aSessionUser);
		BCnPermissionLevel potentialVolumePlanOverviewViewingPermissionLevel = potentialVolumePlanningSecurityResolver.resolvePotentialVolumePlanOverviewViewingPermissionLevel(
				aSessionUser);

		List<BCnPortletType> portletTypeList = new ArrayList<>();

		if (BCnPermissionLevel.ENABLED.equals(publishedPromoteActionOverviewViewingPermissionLevel)) {
			portletTypeList.add(BCnPortletType.PUBLISHED_PROMOTE_ACTION);
		}

		if (BCnPermissionLevel.ENABLED.equals(promoteActionVersionOverviewViewingPermissionLevel)) {
			portletTypeList.add(BCnPortletType.PROMOTE_ACTION_VERSION);
		}

		if (BCnPermissionLevel.ENABLED.equals(baselineBudgetOverviewViewingPermissionLevel)) {
			portletTypeList.add(BCnPortletType.BASELINE_BUDGET);
		}

		if (BCnPermissionLevel.ENABLED.equals(budgetAnalysisOverviewViewingPermissionLevel)) {
			portletTypeList.add(BCnPortletType.BUDGET_ANALYSIS);
		}
		if (BCnPermissionLevel.ENABLED.equals(potentialVolumePlanOverviewViewingPermissionLevel)) {
			portletTypeList.add(BCnPortletType.POTENTIAL_VOLUME_PLAN);
		}

		if (BCnPermissionLevel.ENABLED.equals(promoteActionStatisticsOverviewViewingPermissionLevel)) {
			portletTypeList.add(BCnPortletType.PROMOTE_ACTION_STATISTICS);
		}

		List<List<BCiPortletInfoOTO>> portletColumnList = new ArrayList<>();

		final int portletColumnCount = 2;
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

}