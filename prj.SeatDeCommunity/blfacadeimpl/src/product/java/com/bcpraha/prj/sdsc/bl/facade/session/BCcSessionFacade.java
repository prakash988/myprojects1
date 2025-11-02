package com.bcpraha.prj.sdsc.bl.facade.session;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionGroupType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionType;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;
import com.bcpraha.prj.sdsc.bl.common.salesman.BCnSalesmanType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;
import com.bcpraha.prj.sdsc.bl.common.system.BCnMandant;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.core.common.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.common.admin.BCiQuartzJobSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.community.activity.BCiActivitySecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.community.forum.BCiForumSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.community.gallery.BCiGallerySecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.community.highlight.BCiHighlightSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.community.member.BCiMemberSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.community.search.BCiSearchSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.competition.BCiCompetitionSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.competition.BCiSlotMachineConfigurationSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.competition.BCiSpinningWheelConfigurationSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.competition.BCiTrophySecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.extsys.sso.BCiSeatdescSsoService;
import com.bcpraha.prj.sdsc.bl.core.extsys.sso.BCiSeatdescSsoUser;
import com.bcpraha.prj.sdsc.bl.core.participation.BCiParticipationSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.prize.BCiPrizeSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.sales.BCiSalesSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSession;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUserContext;
import com.bcpraha.prj.sdsc.bl.core.session.BCsSessionUtils;
import com.bcpraha.prj.sdsc.bl.core.system.BCiSystemSecurityResolver;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdsc.bl.facade.community.activity.BCcActivityTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.community.highlight.BCcHighlightTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.community.member.BCcDefaultMemberImageResolver;
import com.bcpraha.prj.sdsc.bl.facade.community.member.BCiMemberTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.competition.BCcCompetitionTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.prize.BCiPrizeTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.sales.BCiSalesTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCcgdCompetitionMenuItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCcgdWidgetConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiColumnConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiCompetitionMenuItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiLayoutConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.activity.BCcgdActivityContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.community.highlight.BCcgdHighlightContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.common.BCcgdCompetitionOverviewContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.common.BCiCompetitionOverviewContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.session.BCcgdMaintenanceInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.session.BCcgdUserActionPermissionsOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.session.BCcgdUserLoginPossibilityOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.session.BCcgdUserSessionInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.session.BCiMaintenanceInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.session.BCiPortletInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.session.BCiUserActionPermissionsOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.session.BCiUserLoginPossibilityOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.session.BCiUserSessionInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCiSystemMessageOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCiSystemNotificationOTO;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.community.highlight.BCiHighlightDAO;
import com.bcpraha.prj.sdsc.dal.dao.community.member.BCiMemberDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.BCiCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.salesman.BCiSalesmanDAO;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.highlight.BCcHighlightEO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionOverviewEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDistrictEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcExternalDwhUserEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcRegionEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserDistrictEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserRegionEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserRoleDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserRoleEO;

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
public class BCcSessionFacade extends BCcCommonFacade implements BCiSessionFacade {

	@Autowired
	private BCcSessionTOHelper sessionTOHelper;

	@Autowired
	private BCiSeatdescSsoService ssoService;

	@Autowired
	private BCiCompetitionSecurityResolver competitionSecurityResolver;

	@Autowired
	private BCiSlotMachineConfigurationSecurityResolver slotMachineConfigurationSecurityResolver;

	@Autowired
	private BCiSpinningWheelConfigurationSecurityResolver spinningWheelConfigurationSecurityResolver;

	@Autowired
	private BCiMemberSecurityResolver memberSecurityResolver;

	@Autowired
	private BCiActivitySecurityResolver activitySecurityResolver;

	@Autowired
	private BCiForumSecurityResolver forumSecurityResolver;

	@Autowired
	private BCiGallerySecurityResolver gallerySecurityResolver;

	@Autowired
	private BCiTrophySecurityResolver trophySecurityResolver;

	@Autowired
	private BCiParticipationSecurityResolver participationSecurityResolver;

	@Autowired
	private BCiSalesSecurityResolver salesSecurityResolver;

	@Autowired
	private BCiSearchSecurityResolver searchSecurityResolver;

	@Autowired
	private BCiHighlightSecurityResolver highlightSecurityResolver;

	@Autowired
	private BCiPrizeSecurityResolver prizeSecurityResolver;

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCiSystemSecurityResolver systemSecurityResolver;

	@Autowired
	private BCiQuartzJobSecurityResolver quartzJobSecurityResolver;

	@Autowired
	private BCiMemberTOResolver memberTOResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiPrizeTOResolver prizeTOResolver;

	@Autowired
	private BCiSalesTOResolver salesTOResolver;

	@Autowired
	@Qualifier("sdscSession")
	private BCiSession session;

	@Autowired
	private BCcDefaultMemberImageResolver defaultMemberImageResolver;

	@Autowired
	private BCcCompetitionTOHelper competitionTOHelper;

	@Autowired
	private BCcHighlightTOHelper highlightTOHelper;

	@Autowired
	private BCcActivityTOHelper activityTOHelper;

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public BCcDataId authenticateUser(String aSsoSessionId, String aSsoTicketId) {

		if ((aSsoSessionId == null && aSsoTicketId == null) || (aSsoSessionId != null && aSsoTicketId != null)) {
			throw new IllegalArgumentException("Invalid sso identifier arguments!");
		}

		BCiSeatdescSsoUser ssoUser;
		if (aSsoTicketId != null) {
			ssoUser = ssoService.resolveUserByTicketId(aSsoTicketId);
		}
		else {
			ssoUser = ssoService.resolveUser(aSsoSessionId);
		}

		if (!ssoUser.isSeatUser()) {
			throw new BCxLocalizableException(BCsLocalizator.getText(BCrgSDSCBundle.SESSION_FACADE_INVALIDAUTHENTICATION));
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();

		BCcUserEO userEO = systemDAO.findUser(ssoUser.getPortalUserId(), null, false);
		boolean newUser = false;
		if (userEO == null) {
			userEO = new BCcUserEO();
			userEO.setPortalUserId(ssoUser.getPortalUserId());
			userEO.setState(BCnUserState.ACTIVE);
			userEO.setStateChangedAt(BCsDateTimeUtils.createCurrentDate());

			newUser = true;
		}

		userEO.setLoginName(ssoUser.getLoginName());
		userEO.setFirstName(ssoUser.getFirstName());
		userEO.setLastName(ssoUser.getLastName());
		userEO.setDealerNumber(ssoUser.getDealerCode());

		if (newUser) {
			userEO = systemDAO.insertUser(userEO);
		}

		if (!userEO.isActive()) {
			String msg = BCsLocalizator.getText(BCrgSDSCBundle.SESSION_EXCEPTION_USERISNOTACTIVE);
			throw new BCxLocalizableException(msg);
		}

		// USER ROLES
		Set<BCnUserRole> userRoleSet = new HashSet<>(Arrays.asList(ssoUser.getUserRoles()));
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

		//USER REGIONS
		String[] regionCodes = ssoUser.getRegionCodes();
		Set<String> regionCodeSet = new HashSet<>(Arrays.asList(regionCodes == null ? new String[0] : regionCodes));
		List<BCcUserRegionEO> userRegionCollection = new ArrayList<>(userEO.getUserRegionCollection());
		for (BCcUserRegionEO userRegionEO : userRegionCollection) {
			if (!regionCodeSet.remove(userRegionEO.getRegion().getRegionCode())) {
				systemDAO.deleteUserRegion(userRegionEO);
			}
		}

		for (String regionCode : regionCodeSet) {
			BCcRegionEO regionEO = systemDAO.findRegion(regionCode);
			if (regionEO == null) {
				getLog().warn("BCcRegionEO with regionCode [" + regionCode + "] doesn't exist!");
				continue;
			}
			BCcUserRegionEO userRegionEO = new BCcUserRegionEO();
			userRegionEO.setUser(userEO);
			userRegionEO.setRegion(regionEO);
			systemDAO.insertUserRegion(userRegionEO);
		}

		//USER DISTRICTS
		String[] districtCodes = ssoUser.getDistrictCodes();
		Set<String> districtCodeSet = new HashSet<>(Arrays.asList(districtCodes == null ? new String[0] : districtCodes));
		List<BCcUserDistrictEO> userDistrictCollection = new ArrayList<>(userEO.getUserDistrictCollection());
		for (BCcUserDistrictEO userDistrictEO : userDistrictCollection) {
			if (!districtCodeSet.remove(userDistrictEO.getDistrict().getDistrictCode())) {
				systemDAO.deleteUserDistrict(userDistrictEO);
			}
		}

		for (String districtCode : districtCodeSet) {
			BCcDistrictEO districtEO = systemDAO.findDistrict(districtCode);
			if (districtEO == null) {
				getLog().warn("BCcDistrictEO with districtCode [" + districtCode + "] doesn't exist!");
				continue;
			}
			BCcUserDistrictEO userDistrictEO = new BCcUserDistrictEO();
			userDistrictEO.setUser(userEO);
			userDistrictEO.setDistrict(districtEO);
			systemDAO.insertUserDistrict(userDistrictEO);
		}

		BCcSalesmanEO salesmanEO = salesmanDAO.findSalesman(userEO.getUserId());
		if (salesmanEO != null) {
			BCcExternalDwhUserEO externalUserEO = systemDAO.findExternalUser(userEO.getPortalUserId());
			if (externalUserEO != null) {
				salesmanEO.setExternalSalesmanNumber(externalUserEO.getSalesmanNumber());
			}
		}

		return userEO.getUserId();
	}

	@Override
	@Transactional(readOnly = true)
	public List<BCiUserLoginPossibilityOTO> getUserLoginPossibilities(
			BCcDataId aUserId,
			BCnDepartment aDepartment,
			BCnApplicationModule aApplicationModule,
			BCnMandant aMandant) {

		List<BCiUserLoginPossibilityOTO> locUserLoginPossibilityList = resolveUserLoginPossibilitiesList(
				aUserId,
				aDepartment,
				aApplicationModule);
		return locUserLoginPossibilityList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void login(
			BCcDataId aUserId,
			BCnUserRole aUserRole,
			BCnDepartment aDepartment,
			BCnMandant aMandant,
			BCnApplicationModule aModule,
			Locale aUserLocale,
			TimeZone aUserTimeZone,
			boolean aForceLogout) {

		session.login(aUserId, aUserRole, aDepartment, aMandant, null, aModule, aUserLocale, aUserTimeZone, aForceLogout);

		BCiSessionUser sessionUser = session.getSessionUser();

		if (BCnApplicationModule.COMMUNITY.equals(aModule)) {

			BCiDaoManager daoManager = getDaoManager();
			BCiMemberDAO memberDAO = daoManager.getMemberDAO();
			BCnPermissionLevel memberCreationPermissionLevel = memberSecurityResolver.resolveMemberCreationPermissionLevel(sessionUser);

			if (BCnPermissionLevel.ENABLED.equals(memberCreationPermissionLevel)) {
				BCiSystemDAO systemDAO = daoManager.getSystemDAO();

				BCcUserEO userEO = systemDAO.getUser(aUserId, LockMode.NONE);
				memberTOResolver.createMember(sessionUser, userEO);
			}
			else {
				BCcMemberEO memberEO = memberDAO.findMember(aUserId, sessionUser.getCurrentDepartmentId());
				if (memberEO != null) {
					BCcUserEO userEO = memberEO.getUser();

					String memberName = resolveMemberName(userEO);
					memberEO.setMemberName(memberName);
				}
			}
		}
		/* put session copy to inheritable thread-local context */
		BCsSessionUtils.putSessionCopy2MDC(session);
	}

	/**
	 * Resolves the member name for the user data
	 *
	 * @param aUserEO the user EO
	 * @return the member name
	 */
	private String resolveMemberName(BCcUserEO aUserEO) {
		String memberName = BCsCommonUtils.resolveDisplayName(
				aUserEO.getFirstName(),
				aUserEO.getLastName(),
				BCnUserState.WITHDRAWN.equals(aUserEO.getState()),
				false);
		if (memberName == null) {
			memberName = aUserEO.getLoginName();
		}

		return memberName;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void reloadLoggedUser() {

		BCiSessionUser sessionUser = getSessionUser();

		session.login(
				sessionUser.getUserId(),
				sessionUser.getCurrentUserRole(),
				sessionUser.getCurrentDepartment(),
				sessionUser.getCurrentMandant(),
				sessionUser.getCurrentEmulatedSalesmanId(),
				sessionUser.getCurrentApplicationModule(),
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
	@Transactional(rollbackFor = Throwable.class)
	public void changeUserContext(BCnDepartment aDepartment, BCnApplicationModule aApplicationModule) {
		BCiSessionUser sessionUser = session.getSessionUser();

		if (sessionUser.isLogged()) {
			session.updateUserActivity();
			sessionUser.changeUserContext(aDepartment, aApplicationModule);
		}

		/* put session copy to inheritable thread-local context */
		BCsSessionUtils.putSessionCopy2MDC(session);
	}

	@Override
	public String getUserContext() {
		BCiSessionUser sessionUser = session.getSessionUser();

		if (sessionUser.isLogged()) {
			String contextCode = sessionUser.getCurrentUserContextCode();
			return contextCode;
		}
		else {
			return null;
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void changeEmulatedSalesmanContext(BCcDataId aSalesmanId) {

		BCiSessionUser sessionUser = session.getSessionUser();

		if (sessionUser.isLogged()) {
			BCnPermissionLevel salesmanContextSelectionViewingPermissionLevel = systemSecurityResolver.resolveSalesmanContextSelectionViewingPermissionLevel(
					sessionUser);
			if (!BCnPermissionLevel.ENABLED.equals(salesmanContextSelectionViewingPermissionLevel)) {
				throw new AccessDeniedException("User cant changed salesman context!");
			}

			session.updateUserActivity();
			session.changeEmulatedSalesmanContext(aSalesmanId);
		}

		/* put session copy to inheritable thread-local context */
		BCsSessionUtils.putSessionCopy2MDC(session);
	}

	@Override
	public final boolean checkUserAuthorization(BCnDepartment aDepartment, BCnApplicationModule aApplicationModule) {

		BCiSessionUser sessionUser = this.session.getSessionUser();
		boolean userIsAuthorized = sessionUser.checkUserContextAuthorization(aDepartment, aApplicationModule);

		return userIsAuthorized;
	}

	@Override
	@Transactional(readOnly = true)
	public BCiUserSessionInfoOTO getUserSessionInfo() {
		BCiSessionUser sessionUser = session.getSessionUser();

		BCcDataId userId = sessionUser.getUserId();
		BCcDataId dealerId = null;
		BCiSessionUserContext primaryUserContext = sessionUser.getPrimaryUserContext();

		BCnDepartment primaryDepartment = primaryUserContext.getDepartment();
		BCnUserRole primaryUserRole = primaryUserContext.getUserRole();
		BCnApplicationModule primaryModule = primaryUserContext.getModule();

		List<BCiUserLoginPossibilityOTO> userLoginPossibilityList = resolveUserLoginPossibilitiesList(userId, primaryDepartment, primaryModule);
		List<BCiUserLoginPossibilityOTO> availableUserLoginPossibilityList = new ArrayList<>();

		/* prepare available user login possibilities */
		for (BCiUserLoginPossibilityOTO locUserLoginPossibility : userLoginPossibilityList) {
			if (!primaryUserRole.equals(locUserLoginPossibility.getUserRole())) {
				availableUserLoginPossibilityList.add(locUserLoginPossibility);
			}
		}

		BCnPermissionLevel changeUserLoginPossibilityPermissionLevel;
		if (!availableUserLoginPossibilityList.isEmpty()) {
			changeUserLoginPossibilityPermissionLevel = BCnPermissionLevel.ENABLED;
		}
		else {
			changeUserLoginPossibilityPermissionLevel = BCnPermissionLevel.HIDDEN;
			if (primaryUserRole.isDealerUserRole()) {
				dealerId = sessionUser.getCurrentDealerId();
			}
		}

		BCnPermissionLevel currentMemberViewingPermissionLevel = memberSecurityResolver.resolveMemberViewingPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel memberListViewingPermissionLevel = memberSecurityResolver.resolveMemberListViewingPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel forumListViewingPermissionLevel = forumSecurityResolver.resolveForumListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel galleryListViewingPermissionLevel = gallerySecurityResolver.resolveGalleryListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel trophiesViewingPermissionLevel = trophySecurityResolver.resolveTrophiesViewingPermissionLevel(sessionUser);
		BCnPermissionLevel salesRatingViewingPermissionLevel = salesSecurityResolver.resolveSalesRatingViewingPermissionLevel(sessionUser);
		BCnPermissionLevel saleRegistrationListViewingPermissionLevel = salesSecurityResolver.resolveSaleRegistrationListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel participationViewingPermissionLevel = participationSecurityResolver.resolveParticipationViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel dealerParticipationViewingPermissionLevel = participationSecurityResolver.resolveDealerParticipationViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel salesmanPrizeViewingPermissionLevel = prizeSecurityResolver.resolveSalesmanPrizeViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel prizeListViewingPermissionLevel = prizeSecurityResolver.resolvePrizeListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel administrationConsoleViewingPermissionLevel = adminSecurityResolver.resolveAdministrationConsoleViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel forumTopicArticleReportGenerationPermissionLevel = adminSecurityResolver.resolveForumTopicArticleReportGenerationPermissionLevel(
				sessionUser);
		BCnPermissionLevel userListReportGenerationPermissionLevel = participationSecurityResolver.resolveUserListReportGenerationPermissionLevel(
				sessionUser);
		BCnPermissionLevel userListViewingPermissionLevel = participationSecurityResolver.resolveUserListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel userAccountGroupListViewingPermissionLevel = adminSecurityResolver.resolveUserAccountGroupListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel communityNotificationMailingListViewingPermissionLevel = adminSecurityResolver.
				resolveCommunityNotificationMailingListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel highlightListViewingPermissionLevel = highlightSecurityResolver.resolveHighlightListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel quartzJobListViewingPermissionLevel = quartzJobSecurityResolver.resolveQuartzJobListViewingPermissionLevel(
				sessionUser);

		BCiUserActionPermissionsOTO userActionPermissionsOTO = sessionTOHelper.fillUserActionPermissionsOTO(
				new BCcgdUserActionPermissionsOTO(),
				changeUserLoginPossibilityPermissionLevel,
				currentMemberViewingPermissionLevel,
				memberListViewingPermissionLevel,
				forumListViewingPermissionLevel,
				galleryListViewingPermissionLevel,
				trophiesViewingPermissionLevel,
				salesRatingViewingPermissionLevel,
				saleRegistrationListViewingPermissionLevel,
				participationViewingPermissionLevel,
				dealerParticipationViewingPermissionLevel,
				salesmanPrizeViewingPermissionLevel,
				prizeListViewingPermissionLevel,
				administrationConsoleViewingPermissionLevel,
				forumTopicArticleReportGenerationPermissionLevel,
				userListReportGenerationPermissionLevel,
				userListViewingPermissionLevel,
				userAccountGroupListViewingPermissionLevel,
				communityNotificationMailingListViewingPermissionLevel,
				highlightListViewingPermissionLevel,
				quartzJobListViewingPermissionLevel);

		String userDisplayName = resolveUserDisplayName(sessionUser);

		BCiDaoManager daoManager = getDaoManager();
		BCiMemberDAO memberDAO = daoManager.getMemberDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMemberEO memberEO = memberDAO.findMember(userId, primaryUserContext.getDepartmentId());

		BCcDataId memberImageId;
		String memberName;
		if (memberEO != null) {
			memberName = memberEO.getMemberName();
			memberImageId = memberEO.getImage() != null
					? memberEO.getImage().getImageId()
					: defaultMemberImageResolver.resolveDefaultMemberImageId(memberEO);
		}
		else {
			BCcUserEO userEO = systemDAO.getUser(userId, LockMode.NONE);
			memberName = sessionUser.getUserDisplayName();
			memberImageId = defaultMemberImageResolver.resolveDefaultMemberImageId(userEO);
		}

		BCiMaintenanceInfoOTO maintenanceInfoOTO = resolveMaintenanceInfo(sessionUser);

		BCiSystemMessageOTO systemMessageOTO = systemTOResolver.resolveSystemMessage(sessionUser);
		List<BCiSystemNotificationOTO> systemNotificationList = resolveSystemNotificationList(sessionUser);
		List<BCiCompetitionMenuItemOTO> competitionMenuList = resolveCompetitionMenuList(sessionUser);

		BCiUserSessionInfoOTO userSessionInfoOTO = sessionTOHelper.fillUserSessionInfoOTO(
				new BCcgdUserSessionInfoOTO(),
				userId,
				dealerId,
				userDisplayName,
				memberName,
				memberImageId,
				primaryUserRole,
				primaryDepartment,
				primaryModule,
				maintenanceInfoOTO,
				systemMessageOTO,
				systemNotificationList,
				competitionMenuList,
				userActionPermissionsOTO);

		return userSessionInfoOTO;
	}

	private List<BCiSystemNotificationOTO> resolveSystemNotificationList(BCiSessionUser aSessionUser) {

		List<BCiSystemNotificationOTO> systemNotificationList = new ArrayList<>();

		prizeTOResolver.appendPrizeNotification(aSessionUser, systemNotificationList);
		salesTOResolver.appendInvalidSaleRegistrationNotification(aSessionUser, systemNotificationList);

		return systemNotificationList;
	}

	private List<BCiCompetitionMenuItemOTO> resolveCompetitionMenuList(BCiSessionUser aSessionUser) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCompetitionDAO competitionDAO = daoManager.getCompetitionDAO();

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		List<BCcCompetitionEO> competitionList = competitionDAO.getCompetitionList(
				aSessionUser.getCurrentDepartmentId(),
				null,
				null,
				null,
				null,
				null,
				currentDate,
				currentDate,
				null,
				BCnCompetitionGroupType.SALESMAN_COMPETITION,
				null,
				null,
				null);

		List<BCiCompetitionMenuItemOTO> menuItemList = competitionList.stream()
				.filter(e -> {
					BCnPermissionLevel competitionViewingPermissionLevel = competitionSecurityResolver.resolveCompetitionViewingPermissionLevel(
							aSessionUser,
							e.getCompetitionId());
					return BCnPermissionLevel.ENABLED.equals(competitionViewingPermissionLevel);
				})
				.sorted(Comparator.comparing(BCcCompetitionEO::getSortOrder))
				.map(e -> {

					BCnPermissionLevel introductionViewingPermissionLevel = competitionSecurityResolver.resolveIntroductionViewingPermissionLevel(
							aSessionUser,
							e.getCompetitionId());
					BCnPermissionLevel informationViewingPermissionLevel = competitionSecurityResolver.resolveInformationViewingPermissionLevel(
							aSessionUser,
							e.getCompetitionId());
					BCnPermissionLevel rulesViewingPermissionLevel = competitionSecurityResolver.resolveRulesViewingPermissionLevel(
							aSessionUser,
							e.getCompetitionId());
					BCnPermissionLevel rankingListViewingPermissionLevel = competitionSecurityResolver.resolveRankingListViewingPermissionLevel(
							aSessionUser,
							e.getCompetitionId());
					BCnPermissionLevel salesRatingViewingPermissionLevel = competitionSecurityResolver.resolveSalesRatingViewingPermissionLevel(
							aSessionUser,
							e.getCompetitionId());
					BCnPermissionLevel saleRegistrationListViewingPermissionLevel = competitionSecurityResolver.resolveSaleRegistrationListViewingPermissionLevel(
							aSessionUser,
							e.getCompetitionId(), null);
					BCnPermissionLevel slotMachineViewingPermissionLevel = competitionSecurityResolver.resolveSlotMachineViewingPermissionLevel(
							aSessionUser,
							e.getCompetitionId(),
							null);
					BCnPermissionLevel slotMachineConfigurationViewingPermissionLevel = slotMachineConfigurationSecurityResolver.resolveSlotMachineConfigurationViewingPermissionLevel(
							aSessionUser,
							e.getCompetitionId());
					BCnPermissionLevel spinningWheelViewingPermissionLevel = competitionSecurityResolver.resolveSpinningWheelViewingPermissionLevel(
							aSessionUser,
							e.getCompetitionId(),
							null);
					BCnPermissionLevel spinningWheelConfigurationViewingPermissionLevel = spinningWheelConfigurationSecurityResolver.resolveSpinningWheelConfigurationViewingPermissionLevel(
							aSessionUser,
							e.getCompetitionId());
					BCnPermissionLevel salesmanRankingListReportGenerationPermissionLevel = competitionSecurityResolver.resolveSalesmanRankingListReportGenerationPermissionLevel(
							aSessionUser,
							e.getCompetitionId());
					BCnPermissionLevel invalidSaleRegistrationReportGenerationPermissionLevel = competitionSecurityResolver.resolveInvalidSaleRegistrationReportGenerationPermissionLevel(
							aSessionUser,
							e.getCompetitionId());

					BCiCompetitionMenuItemOTO competitionMenuItemOTO = sessionTOHelper.fillCompetitionMenuItemOTO(
							new BCcgdCompetitionMenuItemOTO(),
							e,
							introductionViewingPermissionLevel,
							informationViewingPermissionLevel,
							rulesViewingPermissionLevel,
							rankingListViewingPermissionLevel,
							salesRatingViewingPermissionLevel,
							saleRegistrationListViewingPermissionLevel,
							slotMachineViewingPermissionLevel,
							slotMachineConfigurationViewingPermissionLevel,
							salesmanRankingListReportGenerationPermissionLevel,
							invalidSaleRegistrationReportGenerationPermissionLevel,
							spinningWheelViewingPermissionLevel,
							spinningWheelConfigurationViewingPermissionLevel);

					return competitionMenuItemOTO;
				}).collect(Collectors.toList());

		return menuItemList;
	}

	private BCiMaintenanceInfoOTO resolveMaintenanceInfo(BCiSessionUser aSessionUser) {

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		BCnDepartment currentDepartment = aSessionUser.getCurrentDepartment();

		if (BCnDepartment.AFTER_SALES.equals(currentDepartment)) {
			if (BCsCommonConsts.IS_AFTER_SALES_DISABLED_FOR_REGULAR_USERS && !BCnUserRole.ADMINISTRATOR.equals(currentUserRole)) {
				BCiMaintenanceInfoOTO maintenanceInfoOTO = sessionTOHelper.fillMaintenanceInfoOTO(
						new BCcgdMaintenanceInfoOTO(),
						true,
						null);
				return maintenanceInfoOTO;
			}
		}
		else if ((currentUserRole.isSalesmanUserRole() || currentUserRole.isDealerUserRole())
				&& BCsCommonConsts.IS_APPLICATION_DISABLED_FOR_SALESMAN) {
			Long maintenanceDurationInMilliseconds = null;
			try {
				SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm");
				Date maintenanceEndDate = dateFormat.parse(BCsCommonConsts.MAINTENANCE_END_DATE);

				Date currentDate = BCsDateTimeUtils.createCurrentDate();
				maintenanceDurationInMilliseconds = maintenanceEndDate.getTime() - currentDate.getTime();
				maintenanceDurationInMilliseconds = maintenanceDurationInMilliseconds < 0L ? null : maintenanceDurationInMilliseconds;
			}
			catch (ParseException exception) {
				getLog().error("Failed to load maintenance end date", exception);
			}

			BCiMaintenanceInfoOTO maintenanceInfoOTO = sessionTOHelper.fillMaintenanceInfoOTO(
					new BCcgdMaintenanceInfoOTO(),
					true,
					maintenanceDurationInMilliseconds);

			return maintenanceInfoOTO;
		}

		return null;
	}

	@Override
	@Transactional(readOnly = true)
	public List<List<BCiPortletInfoOTO>> getPortletLayout() {
		List<List<BCiPortletInfoOTO>> portletLayout = Collections.emptyList();
		return portletLayout;
	}

	@Override
	@Transactional(readOnly = true)
	public BCiViewConfigurationOTO modifyHomeViewConfiguration(BCiViewConfigurationOTO aViewConfigurationOTO) {

		validateViewConfiguration(aViewConfigurationOTO, BCnViewType.HOME);

		BCiSessionUser sessionUser = getSessionUser();

		Map<BCnWidgetType, BCnPermissionLevel> widgetPermissionLevelMap = new HashMap<>();
		Map<BCnWidgetType, BCiWidgetContextDataOTO> widgetContextDataMap = new HashMap<>();

		BCnPermissionLevel viewSearchResultPermissionLevel = searchSecurityResolver.resolveSearchResultViewingPermissionLevel(sessionUser);
		BCnPermissionLevel activityListViewingPermissionLevel = activitySecurityResolver.resolveActivityListViewingPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel loggedInMemberListViewingPermissionLevel = memberSecurityResolver.resolveLoggedInMemberListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel newMemberListViewingPermissionLevel = memberSecurityResolver.resolveNewMemberListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel tocNotificationViewingPermissionLevel = participationSecurityResolver.resolveTocNotificationViewingPermissionLevel(
				sessionUser);

		widgetPermissionLevelMap.put(BCnWidgetType.SEARCH, viewSearchResultPermissionLevel);
		widgetContextDataMap.put(BCnWidgetType.SEARCH, null);

		widgetPermissionLevelMap.put(BCnWidgetType.ACTIVITY_LIST, activityListViewingPermissionLevel);
		widgetContextDataMap.put(
				BCnWidgetType.ACTIVITY_LIST,
				activityTOHelper.fillActivityContextDataOTO(new BCcgdActivityContextDataOTO(), null));

		widgetPermissionLevelMap.put(BCnWidgetType.LOGGED_IN_MEMBER_LIST, loggedInMemberListViewingPermissionLevel);
		widgetContextDataMap.put(BCnWidgetType.LOGGED_IN_MEMBER_LIST, null);

		widgetPermissionLevelMap.put(BCnWidgetType.NEW_MEMBER_LIST, newMemberListViewingPermissionLevel);
		widgetContextDataMap.put(BCnWidgetType.NEW_MEMBER_LIST, null);

		widgetPermissionLevelMap.put(BCnWidgetType.TOC_NOTIFICATION, tocNotificationViewingPermissionLevel);
		widgetContextDataMap.put(BCnWidgetType.TOC_NOTIFICATION, null);

		systemTOResolver.resolveSalesmanContextSelectionWidgetConfiguration(sessionUser, null, widgetPermissionLevelMap, widgetContextDataMap);
		modifyViewConfiguration(aViewConfigurationOTO, widgetPermissionLevelMap, widgetContextDataMap);

		resolveHighlightWidgetConfiguration(sessionUser, aViewConfigurationOTO);
		resolveCompetitionOverviewWidgetConfiguration(sessionUser, aViewConfigurationOTO);

		return aViewConfigurationOTO;
	}

	private void resolveCompetitionOverviewWidgetConfiguration(BCiSessionUser aSessionUser, BCiViewConfigurationOTO aViewConfigurationOTO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCompetitionDAO competitionDAO = daoManager.getCompetitionDAO();

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		List<BCcCompetitionOverviewEO> competitionShortcutList = competitionDAO.getCompetitionOverviewList(
				aSessionUser.getCurrentDepartmentId(),
				null,
				currentDate,
				currentDate,
				null,
				BCnCompetitionGroupType.SALESMAN_COMPETITION,
				null);

		List<BCiCompetitionOverviewContextDataOTO> clubCompetitionOverviewContextList = new ArrayList<>();
		List<BCiCompetitionOverviewContextDataOTO> competitionOverviewContextList = new ArrayList<>();

		competitionShortcutList.stream().sorted(Comparator.comparing((BCcCompetitionOverviewEO e) -> e.getCompetition().getSortOrder()).reversed())
				.filter(e -> {
					BCnPermissionLevel competitionViewingPermissionLevel = competitionSecurityResolver.resolveCompetitionOverviewViewingPermissionLevel(
							aSessionUser,
							e.getCompetitionOverviewId());

					return BCnPermissionLevel.ENABLED.equals(competitionViewingPermissionLevel);
				})
				.forEach(e -> {

					BCiCompetitionOverviewContextDataOTO competitionOverviewContextDataOTO = competitionTOHelper.fillCompetitionOverviewContextDataOTO(
							new BCcgdCompetitionOverviewContextDataOTO(),
							e);

					if (BCnCompetitionType.SALESMAN_CLUB.equals(e.getCompetition().getCompetitionType())) {
						clubCompetitionOverviewContextList.add(competitionOverviewContextDataOTO);
					}
					else {
						competitionOverviewContextList.add(competitionOverviewContextDataOTO);
					}
				});

		List<BCiLayoutConfigurationOTO> layoutConfigurationList = aViewConfigurationOTO.getLayoutConfigurationList();
		for (BCiLayoutConfigurationOTO layoutConfigurationOTO : layoutConfigurationList) {
			List<BCiColumnConfigurationOTO> columnConfigurationList = layoutConfigurationOTO.getColumnConfigurationList();

			if (columnConfigurationList.size() == 1) {
				appendCompetitionWidgets(columnConfigurationList.get(0), competitionOverviewContextList);
				appendCompetitionWidgets(columnConfigurationList.get(0), clubCompetitionOverviewContextList);
			}
			else if (columnConfigurationList.size() == 2) {
				BCiColumnConfigurationOTO columnConfigurationOTO = columnConfigurationList.stream().filter(e -> !e.isFlex())
						.min(Comparator.comparing(BCiColumnConfigurationOTO::getColSpan))
						.orElseThrow(() -> new IllegalArgumentException("Invalid view configuration!"));

				appendCompetitionWidgets(columnConfigurationOTO, competitionOverviewContextList);
				appendCompetitionWidgets(columnConfigurationOTO, clubCompetitionOverviewContextList);
			}
			else if (columnConfigurationList.size() > 2) {
				appendCompetitionWidgets(columnConfigurationList.get(0), competitionOverviewContextList);
				appendCompetitionWidgets(columnConfigurationList.get(columnConfigurationList.size() - 1), clubCompetitionOverviewContextList);
			}

		}
	}

	private void appendCompetitionWidgets(
			BCiColumnConfigurationOTO aColumnConfigurationOTO,
			List<BCiCompetitionOverviewContextDataOTO> aCompetitionOverviewContextDataList) {

		for (BCiCompetitionOverviewContextDataOTO competitionOverviewContextDataOTO : aCompetitionOverviewContextDataList) {
			aColumnConfigurationOTO.getWidgetConfigurationList().add(
					0,
					sessionTOHelper.fillWidgetConfigurationOTO(
							new BCcgdWidgetConfigurationOTO(),
							BCnWidgetType.COMPETITION_OVERVIEW,
							competitionOverviewContextDataOTO));
		}
	}

	private void resolveHighlightWidgetConfiguration(BCiSessionUser aSessionUser, BCiViewConfigurationOTO aViewConfigurationOTO) {

		BCiHighlightDAO highlightDAO = getDaoManager().getHighlightDAO();
		List<BCcHighlightEO> highlightList = highlightDAO.getHighlightList(aSessionUser.getCurrentDepartmentId(), true);

		highlightList.stream()
				.filter(e -> BCnPermissionLevel.ENABLED.equals(highlightSecurityResolver.resolveHighlightViewingPermissionLevel(
						aSessionUser,
						e.getHighlightId())))
				.sorted(Comparator.comparing(BCcHighlightEO::getSortOrder).reversed().thenComparing(BCcHighlightEO::getChangedAt))
				.map(e -> highlightTOHelper.fillHighlightContextDataOTO(new BCcgdHighlightContextDataOTO(), e))
				.forEach(e -> {
					for (BCiLayoutConfigurationOTO layoutConfigurationOTO : aViewConfigurationOTO.getLayoutConfigurationList()) {
						List<BCiColumnConfigurationOTO> columnConfigurationList = layoutConfigurationOTO.getColumnConfigurationList();
						if (columnConfigurationList.size() > 0) {
							BCiColumnConfigurationOTO columnConfigurationOTO = columnConfigurationList.get(0);
							columnConfigurationOTO.getWidgetConfigurationList().add(
									0,
									sessionTOHelper.fillWidgetConfigurationOTO(
											new BCcgdWidgetConfigurationOTO(),
											BCnWidgetType.HIGHLIGHT,
											e));
						}
					}
				});
	}

	@Override
	@Transactional(readOnly = true)
	public String getCurrentUserDisplayName() {

		BCiSessionUser sessionUser = session.getSessionUser();
		if (sessionUser.isLogged()) {
			String userDisplayName = resolveUserDisplayName(sessionUser);
			return userDisplayName;
		}
		else {
			return StringUtils.EMPTY;
		}
	}

	@Override
	@Transactional(readOnly = true)
	public BCcDataId getCurrentUserId() {

		BCiSessionUser sessionUser = session.getSessionUser();
		if (sessionUser.isLogged()) {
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
	 * @param aDepartment the department
	 * @param aApplicationModule the application module
	 * @return the list of the user login possibilities
	 */
	private List<BCiUserLoginPossibilityOTO> resolveUserLoginPossibilitiesList(
			BCcDataId aUserId,
			BCnDepartment aDepartment,
			BCnApplicationModule aApplicationModule) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO userEO = systemDAO.getUser(aUserId, LockMode.NONE);

		if (!userEO.isActive()) {
			return Collections.emptyList();
		}

		Collection<BCcUserRoleEO> userRoleCollection = userEO.getUserRoleCollection();

		Map<BCnUserRoleEquivalentGroupType, List<BCcUserRoleEO>> userRoleEquivalentGroupTypeMap = userRoleCollection.stream()
				.sorted(Comparator.comparing(e -> e.getUserRoleDefinition().getUserRole()))
				.filter(item -> item.getUserRoleDefinition().getUserRole().isDepartmentSupported(aDepartment))
				.filter(item -> item.getUserRoleDefinition().getUserRole().isAvailableUserRole())
				.collect(Collectors.groupingBy(e -> resolveUserRoleEquivalentGroupType(
						aDepartment,
						aApplicationModule,
						e.getUserRoleDefinition().getUserRole())));

		List<BCiUserLoginPossibilityOTO> userLoginPossibilityList = userRoleEquivalentGroupTypeMap.entrySet().stream()
				.flatMap(e -> {
					List<BCcUserRoleEO> userRoleList = filterEquivalentUserRoles(e.getKey(), e.getValue());
					return userRoleList.stream();
				}).map(userRole -> sessionTOHelper.fillUserLoginPossibilityOTO(new BCcgdUserLoginPossibilityOTO(), userRole, aDepartment))
				.sorted(Comparator.comparing(BCiUserLoginPossibilityOTO::getUserRole).reversed())
				.collect(Collectors.toList());

		return userLoginPossibilityList;
	}

	private BCnUserRoleEquivalentGroupType resolveUserRoleEquivalentGroupType(
			BCnDepartment aDepartment, BCnApplicationModule aApplicationModule,
			BCnUserRole aUserRole) {

		BCnUserRoleEquivalentGroupType userRoleEquivalentGroupType;
		if (BCnDepartment.NEW_CARS.equals(aDepartment) && BCnApplicationModule.COMMUNITY.equals(aApplicationModule)) {
			userRoleEquivalentGroupType = BCnUserRoleEquivalentGroupType.NEW_CAR_COMMUNITY.isPartOfEquivalentGroup(aUserRole)
					? BCnUserRoleEquivalentGroupType.NEW_CAR_COMMUNITY
					: BCnUserRoleEquivalentGroupType.NONE;
		}
		else if (BCnApplicationModule.SALESMAN.equals(aApplicationModule)) {
			userRoleEquivalentGroupType = Stream.of(
							BCnUserRoleEquivalentGroupType.SLOT_MACHINE_ADMIN_MANAGEMENT,
							BCnUserRoleEquivalentGroupType.SLOT_MACHINE_ADMIN_READ_ONLY,
							BCnUserRoleEquivalentGroupType.SLOT_MACHINE_SALESMAN)
					.filter(e -> e.isPartOfEquivalentGroup(aUserRole)).findFirst()
					.orElse(BCnUserRoleEquivalentGroupType.NONE);
		}
		else {
			return BCnUserRoleEquivalentGroupType.NONE;
		}

		return userRoleEquivalentGroupType;
	}

	private List<BCcUserRoleEO> filterEquivalentUserRoles(
			BCnUserRoleEquivalentGroupType aUserRoleEquivalentGroupType,
			List<BCcUserRoleEO> aUserRoleList) {

		if (BCnUserRoleEquivalentGroupType.NONE.equals(aUserRoleEquivalentGroupType)) {
			return aUserRoleList;
		}

		if (aUserRoleList == null || aUserRoleList.isEmpty()) {
			return Collections.emptyList();
		}

		BCcUserRoleEO userRoleEO = aUserRoleList.get(0);
		if (aUserRoleList.size() == 1 || !userRoleEO.getUserRoleDefinition().getUserRole().isSalesmanUserRole()) {
			return List.of(userRoleEO);
		}

		BCiSalesmanDAO salesmanDAO = getDaoManager().getSalesmanDAO();
		BCcUserEO userEO = userRoleEO.getUser();

		BCcSalesmanEO salesmanEO = salesmanDAO.findSalesman(userEO.getUserId());
		if (salesmanEO == null) {
			return List.of(userRoleEO);
		}

		userRoleEO = aUserRoleList.stream()
				.filter(e -> {
					BCnUserRole userRole = e.getUserRoleDefinition().getUserRole();
					if (!userRole.isSalesmanUserRole()) {
						return false;
					}

					BCnSalesmanType salesmanType = salesmanEO.getSalesmanType();
					return (BCnSalesmanType.BUSINESS.equals(salesmanType) && BCnUserRole.BUSINESS_SALESMAN.equals(userRole))
							|| (BCnSalesmanType.PRIVATE.equals(salesmanType) && BCnUserRole.PRIVATE_SALESMAN.equals(userRole))
							|| (BCnSalesmanType.USED_CARS.equals(salesmanType) && BCnUserRole.USED_CARS_SALESMAN.equals(userRole));

				}).findFirst()
				.orElse(userRoleEO);

		return List.of(userRoleEO);
	}

	/**
	 * Resolves the user display name
	 *
	 * @param aSessionUser the session user
	 * @return the user display name
	 */
	private String resolveUserDisplayName(BCiSessionUser aSessionUser) {
		String userDisplayName = aSessionUser.getUserDisplayName();

		BCiSessionUserContext primaryUserContext = aSessionUser.getPrimaryUserContext();
		userDisplayName = userDisplayName + " (" + BCsLocalizator.getText(primaryUserContext.getUserRole().getLocalizationKey()) + ")";

		return userDisplayName;
	}

}
