package com.bcpraha.prj.psafs.bl.facade.session;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;

import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRoleGroup;
import com.bcpraha.prj.psafs.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.admin.BCiQuartzJobSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.bonus.BCiBonusSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.contact.BCiContactSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.dealer.BCiDealerSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.extsys.BCiExternalSystemSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.finance.BCiFinanceSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.sales.BCiSalesSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionCoreService;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUserContext;
import com.bcpraha.prj.psafs.bl.core.system.BCiSystemSecurityResolver;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.dealer.BCiDealerTOResolver;
import com.bcpraha.prj.psafs.bl.facade.system.BCcSystemTOHelper;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.dealer.BCiDealerInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCcgdPortletInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCcgdUserActionPermissionsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCcgdUserLoginDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCcgdUserLoginPossibilityOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCcgdUserSessionInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiPortletInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiUserActionPermissionsOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiUserLoginDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiUserLoginPossibilityOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiUserSessionInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCnPortletType;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCnTheme;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCcgdLanguageKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiLanguageKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSystemMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCigdLanguageKeyValueOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLanguageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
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
public class BCcSessionFacade extends BCcCommonFacade implements BCiSessionInternalFacade {

	@Autowired
	private BCcSessionTOHelper sessionTOHelper;

	@Autowired
	private BCcSystemTOHelper systemTOHelper;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiExternalSystemSecurityResolver externalSystemSecurityResolver;

	@Autowired
	private BCiDealerTOResolver dealerTOResolver;

	@Autowired
	private BCiDealerSecurityResolver dealerSecurityResolver;

	@Autowired
	private BCiCustomerSecurityResolver customerSecurityResolver;

	@Autowired
	private BCiContactSecurityResolver contactSecurityResolver;

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCiSystemSecurityResolver systemSecurityResolver;

	@Autowired
	private BCiProtocolSecurityResolver protocolSecurityResolver;

	@Autowired
	private BCiSalesSecurityResolver salesSecurityResolver;

	@Autowired
	private BCiFinanceSecurityResolver financeSecurityResolver;

	@Autowired
	private BCiQuartzJobSecurityResolver quartzJobSecurityResolver;

	@Autowired
	private BCiBonusSecurityResolver bonusSecurityResolver;

	@Autowired
	private BCiSessionCoreService sessionCoreService;

	@Override
	@Transactional(readOnly = true)
	public BCiUserLoginPossibilityOTO[] getUserLoginPossibilities(BCcDataId aMarketId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCcDataId userId = sessionUser.getUserId();

		List<BCiUserLoginPossibilityOTO> locUserLoginPossibilityList = resolveUserLoginPossibilitiesList(userId, aMarketId, null);

		return locUserLoginPossibilityList.toArray(new BCiUserLoginPossibilityOTO[0]);
	}

	@Override
	@Transactional(readOnly = true)
	public BCiUserLoginDataOTO getUserLoginData(BCcDataId aMarketId, BCcDataId aMandantId) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCiSessionUser sessionUser = getSessionUser();
		BCcDataId userId = sessionUser.getUserId();

		BCcUserEO userEO = systemDAO.getUser(userId, LockMode.NONE);
		List<BCiUserLoginPossibilityOTO> userLoginPossibilityList = resolveUserLoginPossibilitiesList(
				userEO.getUserId(),
				aMarketId,
				aMandantId);

		BCiUserLoginDataOTO loginDataOTO = sessionTOHelper.fillUserLoginDataOTO(
				new BCcgdUserLoginDataOTO(),
				userEO,
				userLoginPossibilityList);

		return loginDataOTO;
	}

	@Override
	public void login(BCcDataId aMarketId, BCcDataId aMandantId, BCcDataId aDealerId) {

		updateUserAndLogin(userId -> {
			BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
			BCcUserEO userEO = systemDAO.getUser(userId, LockMode.NONE);

			List<BCcUserRoleEO> userRoleList = userEO.getUserRoleCollection().stream()
					.filter(e -> e.getMarket().isLoginEnabled())
					.filter(e -> aMarketId == null || aMarketId.equals(e.getMarketId()))
					.filter(e -> aMandantId == null || e.getMandantId() == null || aMandantId.equals(e.getMandantId()))
					.filter(e -> aDealerId == null || e.getDealer() == null || aDealerId.equals(e.getDealer().getDealerId()))
					.sorted(Comparator.comparing(e -> e.getUserRoleDefinition().getUserRole()))
					.collect(Collectors.toList());
			String corruptedUserRoles = userEO.getExternalCorruptedUserRoles();
			String invalidUserRoles = userEO.getExternalInvalidUserRoles();

			if (userRoleList.size() == 1 && StringUtils.isEmpty(corruptedUserRoles) && StringUtils.isEmpty(invalidUserRoles)) {
				BCcUserRoleEO userRoleEO = userRoleList.get(0);

				sessionCoreService.login(
						userId,
						userRoleEO.getUserRoleDefinition().getUserRole(),
						userRoleEO.getMarketId(),
						userRoleEO.getMandant() != null ? userRoleEO.getMandant().getMandant() : null,
						userRoleEO.getDealer() != null ? userRoleEO.getDealer().getDealerId() : null,
						null,
						BCsCommonConsts.DEFAULT_TIME_ZONE,
						false);
			}
			else {
				BCcMarketEO marketEO = systemDAO.getInternationalMarket();
				sessionCoreService.login(
						userId,
						BCnUserRole.AUTHORIZED_USER,
						marketEO.getMarketId(),
						null,
						null,
						null,
						BCsCommonConsts.DEFAULT_TIME_ZONE,
						false);
			}
		});
	}

	private void updateUserAndLogin(Consumer<BCcDataId> aLoginFunction) {

		BCcDataId userId = getTransactionalOptimisticConcurrencyMediator().execute(() -> sessionCoreService.updateUserData(),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND, "User update");

		getTransactionalConcurrencyMediator().execute(
				() -> aLoginFunction.accept(userId),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"User login");

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void login(
			String aUsername,
			BCnUserRole aUserRole,
			String aMarketCode,
			BCnMandant aMandant,
			TimeZone aUserTimeZone) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcUserEO userEO = systemDAO.findUserByUsername(aUsername, true);

		BCcMarketEO marketEO = systemDAO.getMarket(aMarketCode);

		if (userEO == null) {
			throw new BCxDataNotFoundException("User [" + aUsername + "] was not found!");
		}
		sessionCoreService.login(userEO.getUserId(), aUserRole, marketEO.getMarketId(), aMandant, null, null, aUserTimeZone, true);
	}

	@Override
	public void login(BCnUserRole aUserRole, String aMarketCode, BCnMandant aMandant) {

		updateUserAndLogin(aUserId -> {
			BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
			BCcMarketEO marketEO = systemDAO.getMarket(aMarketCode);
			TimeZone timeZone = TimeZone.getTimeZone(marketEO.getTimeZone());

			sessionCoreService.login(aUserId, aUserRole, marketEO.getMarketId(), aMandant, null, null, timeZone, false);
		});
	}

	@Override
	public void updateLoggedUser(
			BCnUserRole aUserRole,
			BCcDataId aMarketId,
			BCnMandant aMandant,
			BCcDataId aDealerId,
			TimeZone aUserTimeZone,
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

			sessionCoreService.login(
					sessionUser.getUserId(),
					aUserRole,
					aMarketId,
					aMandant,
					aDealerId,
					null,
					aUserTimeZone,
					aForceLogout);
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
					originalSessionUser.getCurrentMarketId(),
					originalSessionUser.getCurrentMandant(),
					originalSessionUser.getCurrentDealerId(),
					originalSessionUser.getCurrentCustomerId(),
					originalSessionUser.getCurrentTimeZone(),
					false);
		});

		/* HPTASK simon.kohout 01.10.2020 12:30 is this enough?  */
		BCiSessionUser newSessionUser = getSessionUser();
		return !newSessionUser.getCurrentMarketMandantRestrictionMap().equals(originalSessionUser.getCurrentMarketMandantRestrictionMap());

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	public void logout() {
		sessionCoreService.logout();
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
	public boolean checkUserAuthorization(@NotNull BCcDataId aMarketId) {

		BCiSessionUser sessionUser = getSessionUser();

		Map<BCcDataId, BCiSessionUserContext> userContextMap = sessionUser.getUserContextMap();

		boolean userIsAuthorized = userContextMap.containsKey(aMarketId);
		return userIsAuthorized;
	}

	@Override
	@Transactional(readOnly = true)
	public BCiUserSessionInfoOTO getUserSessionInfo() {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcDataId userId = sessionUser.getUserId();
		BCnUserRole currentUserRole = sessionUser.getCurrentUserRole();
		BCiSessionUserContext primaryUserContext = sessionUser.getPrimaryUserContext();

		BCnUserRole primaryUserRole = primaryUserContext.getUserRole();
		BCcDataId marketId = primaryUserContext.getMarketId();
		BCnMandant primaryMandant = primaryUserContext.getMandant();
		BCcDataId primaryDealerId = primaryUserContext.getDealerId();

		String userDisplayName = resolveUserDisplayName(sessionUser);

		BCcMarketEO marketEO = systemDAO.getMarket(marketId);

		List<BCiUserLoginPossibilityOTO> userLoginPossibilityList = resolveUserLoginPossibilitiesList(userId, null, null);
		List<BCiUserLoginPossibilityOTO> availableUserLoginPossibilityList = new ArrayList<>();

		/* prepare available user login possibilities */
		for (BCiUserLoginPossibilityOTO userLoginPossibilityOTO : userLoginPossibilityList) {
			if (!(BCsObjectUtils.objectsEqual(marketId, userLoginPossibilityOTO.getMarketId())
					&& BCsObjectUtils.objectsEqual(primaryMandant, userLoginPossibilityOTO.getMandant())
					&& (userLoginPossibilityOTO.getDealerId() == null || BCsObjectUtils.objectsEqual(
					primaryDealerId,
					userLoginPossibilityOTO.getDealerId()))
					&& primaryUserRole.equals(userLoginPossibilityOTO.getUserRole()))) {
				availableUserLoginPossibilityList.add(userLoginPossibilityOTO);
			}
		}

		BCiUserLoginPossibilityOTO[] availableUserLoginPossibilities =
				availableUserLoginPossibilityList.toArray(new BCiUserLoginPossibilityOTO[0]);

		BCnPermissionLevel changeUserLoginPossibilityPermission;

		if (availableUserLoginPossibilities.length > 0) {
			changeUserLoginPossibilityPermission = BCnPermissionLevel.ENABLED;
		}
		else {
			changeUserLoginPossibilityPermission = BCnPermissionLevel.HIDDEN;
		}

		BCiSystemMessageOTO systemMessageOTO = systemTOResolver.resolveSystemMessage(sessionUser);

		BCnPermissionLevel viewHomeDashboardPermissionLevel = BCnUserRole.NATIONAL_READ_ONLY_LIMITED_SCOPE.equals(currentUserRole)
				? BCnPermissionLevel.HIDDEN
				: BCnPermissionLevel.ENABLED;
		BCnPermissionLevel viewCustomerListPermissionLevel = customerSecurityResolver.resolveCustomerListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel viewProtocolListPermissionLevel = protocolSecurityResolver.resolveProtocolListViewingPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel viewProtocolRequestListPermissionLevel = protocolSecurityResolver.resolveProtocolRequestListViewingPermissionLevel(
				sessionUser,
				null,
				null);
		BCnPermissionLevel bonusListViewingPermissionLevel = bonusSecurityResolver.resolveBonusListViewingPermissionLevel(sessionUser, null);
		BCnPermissionLevel viewBonusPaymentListPermissionLevel = bonusSecurityResolver.resolveBonusPaymentListViewingPermissionLevel(
				sessionUser,
				null,
				null,
				null);
		BCnPermissionLevel viewContactListPermissionLevel = contactSecurityResolver.resolveContactListViewingPermissionLevel(
				sessionUser,
				null,
				null);
		BCnPermissionLevel viewDealerListPermissionLevel = dealerSecurityResolver.resolveDealerListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel viewMarketSystemConfigurationListPermissionLevel = adminSecurityResolver.resolveMarketSystemConfigurationListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewMarketMandantSystemConfigurationListPermissionLevel = adminSecurityResolver.resolveMarketMandantSystemConfigurationListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewExternalSystemConfigurationListPermissionLevel = adminSecurityResolver.resolveExternalSystemConfigurationListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewUserListPermissionLevel = adminSecurityResolver.resolveUserListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel viewEmailTemplateConfigurationListPermissionLevel = adminSecurityResolver.resolveEmailTemplateConfigurationListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewEmailNotificationConfigurationPermissionLevel = adminSecurityResolver.resolveEmailNotificationConfigurationListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewKamDistrictListPermissionLevel = adminSecurityResolver.resolveKamDistrictListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel viewDealerSalesAreaListPermissionLevel = adminSecurityResolver.resolveSalesAreaListViewingPermissionLevel(
				sessionUser,
				BCnSalesAreaType.DEALER);
		BCnPermissionLevel viewZoneManagerSalesAreaListPermissionLevel = adminSecurityResolver.resolveSalesAreaListViewingPermissionLevel(
				sessionUser,
				BCnSalesAreaType.ZONE_MANAGER);
		BCnPermissionLevel viewF2mLeaserSalesAreaListPermissionLevel = adminSecurityResolver.resolveSalesAreaListViewingPermissionLevel(
				sessionUser,
				BCnSalesAreaType.F2M);
		BCnPermissionLevel viewBenefitListPermissionLevel = adminSecurityResolver.resolveBenefitListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel viewCarSegmentConfigurationListPermissionLevel =
				adminSecurityResolver.resolveCarSegmentConfigurationListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel viewCustomerInterestListPermissionLevel = adminSecurityResolver.resolveCustomerInterestListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewCustomerBranchListPermissionLevel = adminSecurityResolver.resolveCustomerBranchListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewCustomerOriginListPermissionLevel = adminSecurityResolver.resolveCustomerOriginListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewPaymentTermLeadTimeListPermissionLevel = adminSecurityResolver.resolvePaymentTermLeadTimeListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewPaymentTermLeadTimeTypeListPermissionLevel = adminSecurityResolver.resolvePaymentTermLeadTimeTypeListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewPaymentTermApprovalTypePermissionLevel = adminSecurityResolver.resolvePaymentTermApprovalTypeViewingPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel viewCarModelSetListPermissionLevel = adminSecurityResolver.resolveCarModelSetListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel viewCarModelListPermissionLevel = adminSecurityResolver.resolveCarModelListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel viewCapReferenceListPermissionLevel = adminSecurityResolver.resolveCapReferenceListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel viewCarBrandConfigurationListPermissionLevel = adminSecurityResolver.resolveCarBrandConfigurationListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel centralAccountViewListPermissionLevel = adminSecurityResolver.resolveCentralAccountListViewingPermissionLevel(
				sessionUser);

		BCnPermissionLevel viewPromoCodeGroupListPermissionLevel = protocolSecurityResolver.resolvePromoCodeGroupListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewPromoCodeListPermissionLevel = protocolSecurityResolver.resolvePromoCodeListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel viewSubSubChannelListPermissionLevel = protocolSecurityResolver.resolveSubSubChannelListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewProtocolAccountingDefinitionListPermissionLevel = protocolSecurityResolver.resolveProtocolAccountingDefinitionListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewProtocolTypeListPermissionLevel = protocolSecurityResolver.resolveProtocolTypeListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewProtocolBaseConditionListPermissionLevel =
				protocolSecurityResolver.resolveProtocolBaseConditionListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel viewProtocolMassOperationListPermissionLevel =
				protocolSecurityResolver.resolveProtocolMassOperationListViewingPermissionLevel(sessionUser, null);
		BCnPermissionLevel viewScoringGroupListPermissionLevel = protocolSecurityResolver.resolveScoringGroupListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewScoringKpiValueListPermissionLevel = protocolSecurityResolver.resolveScoringKpiValueListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewProtocolDiscountAuthorizationDataPermissionLevel = protocolSecurityResolver.resolveProtocolAuthorizationDataViewingPermissionLevel(
				sessionUser, BCnProtocolAuthorizationType.DISCOUNT);
		BCnPermissionLevel viewProtocolMarginAuthorizationDataPermissionLevel = protocolSecurityResolver.resolveProtocolAuthorizationDataViewingPermissionLevel(
				sessionUser, BCnProtocolAuthorizationType.MARGIN);
		BCnPermissionLevel viewProtocolSolicitationAnalysisDataPermissionLevel = protocolSecurityResolver.resolveProtocolSolicitationAnalysisDataViewingPermissionLevel(
				sessionUser, null);

		BCnPermissionLevel viewSalesAnalysisListPermissionLevel = salesSecurityResolver.resolveSalesAnalysisListViewingPermissionLevel(
				sessionUser);

		BCnPermissionLevel viewFinancialApprovalListPermissionLevel = financeSecurityResolver.resolveFinancialApprovalListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewFinancialApprovalTypeListPermissionLevel = financeSecurityResolver.resolveFinancialApprovalTypeListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewFinancialApprovalAuthorizationRuleListPermissionLevel = financeSecurityResolver.resolveFinancialApprovalAuthorizationRuleListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewFinancialApprovalDocumentTypeListPermissionLevel = adminSecurityResolver.resolveFinancialApprovalDocumentTypeListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewFinancialApprovalRequestTypeListPermissionLevel = adminSecurityResolver.resolveFinancialApprovalRequestTypeListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewFinancialApprovalUserListPermissionLevel = adminSecurityResolver.resolveFinancialApprovalUserListExportPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewFinancialApprovalEmailNotificationListPermissionLevel = adminSecurityResolver.resolveFinancialApprovalEmailNotificationListViewingPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewFinancialApprovalTooltipListPermissionLevel = adminSecurityResolver.resolveFinancialApprovalTooltipListViewingPermissionLevel(
				sessionUser);

		BCnPermissionLevel customerPaymentTermApprovalListViewingPermissionLevel = customerSecurityResolver.resolveCustomerPaymentTermApprovalListViewingPermissionLevel(
				sessionUser,
				null);

		BCnPermissionLevel viewCustomerUserNotesPermissionLevel = BCnUserRoleGroup.CUSTOMER.equals(currentUserRole.getUserRoleGroup())
				? BCnPermissionLevel.ENABLED
				: BCnPermissionLevel.HIDDEN;

		BCnPermissionLevel scheduleExternalSystemDataExportPermissionLevel =
				externalSystemSecurityResolver.resolveExternalSystemDataExportSchedulingPermissionLevel(sessionUser);
		BCnPermissionLevel scheduleExternalFadDataExportPermissionLevel = externalSystemSecurityResolver.resolveExternalFadInitDataExportSchedulingPermissionLevel(
				sessionUser);
		BCnPermissionLevel exportC1stInitDataPermissionLevel = externalSystemSecurityResolver.resolveExternalC1stInitDataExportingPermissionLevel(
				sessionUser);
		BCnPermissionLevel viewExternalSystemLogListPermissionLevel =
				externalSystemSecurityResolver.resolveExternalSystemLogListViewingPermissionLevel(sessionUser);
		BCnPermissionLevel externalFadDataImportingPermissionLevel = externalSystemSecurityResolver.resolveExternalFadDataImportingPermissionLevel(
				sessionUser);
		BCnPermissionLevel fixOverlappingProtocolsPermissionLevel = protocolSecurityResolver.resolveOverlappingProtocolsFixingPermissionLevel(
				sessionUser);
		BCnPermissionLevel externalSystemProtocolDataExportBulkSchedulingPermissionLevel = protocolSecurityResolver.resolveExternalSystemProtocolDataExportBulkSchedulingPermissionLevel(
				sessionUser);
		BCnPermissionLevel protocolCommercialPolicyDataExportingPermissionLevel = adminSecurityResolver.resolveProtocolCommercialPolicyDataExportingPermissionLevel(
				sessionUser);
		BCnPermissionLevel protocolCommercialPolicyDataImportingPermissionLevel = adminSecurityResolver.resolveProtocolCommercialPolicyDataImportingPermissionLevel(
				sessionUser);
		BCnPermissionLevel customerSubsidiaryGlobalDataImportingPermissionLevel = customerSecurityResolver.resolveCustomerSubsidiaryGlobalDataImportingPermissionLevel(
				sessionUser);

		BCnPermissionLevel generateUserLoginStatisticsReportPermissionLevel =
				adminSecurityResolver.resolveUserLoginStatisticsReportGenerationPermissionLevel(sessionUser);

		BCnPermissionLevel quartzJobListViewingPermissionLevel = quartzJobSecurityResolver.resolveQuartzJobListViewingPermissionLevel(
				sessionUser);

		BCnPermissionLevel changeUserRolePermissionLevel = changeUserLoginPossibilityPermission;
		BCnPermissionLevel changeUserPasswordPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel changeUserLanguagePermissionLevel = systemSecurityResolver.resolveUserLanguageChangingPermissionLevel(sessionUser);
		BCnPermissionLevel generateKamSalesAreaReportPermissionLevel = systemSecurityResolver.resolveKamSalesAreaReportGenerationPermissionLevel(
				sessionUser);
		BCnPermissionLevel securityActionListViewingPermissionLevel = systemSecurityResolver.resolveSecurityActionListViewingPermissionLevel(
				sessionUser);

		BCiUserActionPermissionsOTO userActionPermissionsOTO = sessionTOHelper.fillUserActionPermissionsOTO(
				new BCcgdUserActionPermissionsOTO(),
				viewHomeDashboardPermissionLevel,
				viewCustomerListPermissionLevel,
				viewProtocolListPermissionLevel,
				viewProtocolRequestListPermissionLevel,
				bonusListViewingPermissionLevel,
				viewBonusPaymentListPermissionLevel,
				viewContactListPermissionLevel,
				viewDealerListPermissionLevel,
				viewMarketSystemConfigurationListPermissionLevel,
				viewMarketMandantSystemConfigurationListPermissionLevel,
				viewExternalSystemConfigurationListPermissionLevel,
				viewUserListPermissionLevel,
				viewEmailNotificationConfigurationPermissionLevel,
				viewEmailTemplateConfigurationListPermissionLevel,
				viewKamDistrictListPermissionLevel,
				viewDealerSalesAreaListPermissionLevel,
				viewZoneManagerSalesAreaListPermissionLevel,
				viewF2mLeaserSalesAreaListPermissionLevel,
				viewBenefitListPermissionLevel,
				viewCarBrandConfigurationListPermissionLevel,
				viewCarSegmentConfigurationListPermissionLevel,
				viewCustomerInterestListPermissionLevel,
				viewCustomerBranchListPermissionLevel,
				viewCustomerOriginListPermissionLevel,
				viewPaymentTermLeadTimeListPermissionLevel,
				viewPaymentTermLeadTimeTypeListPermissionLevel,
				viewPaymentTermApprovalTypePermissionLevel,
				viewCarModelSetListPermissionLevel,
				viewCarModelListPermissionLevel,
				viewCapReferenceListPermissionLevel,
				centralAccountViewListPermissionLevel,
				viewPromoCodeGroupListPermissionLevel,
				viewPromoCodeListPermissionLevel,
				viewSubSubChannelListPermissionLevel,
				viewProtocolAccountingDefinitionListPermissionLevel,
				viewProtocolTypeListPermissionLevel,
				viewProtocolBaseConditionListPermissionLevel,
				viewProtocolMassOperationListPermissionLevel,
				viewScoringKpiValueListPermissionLevel,
				viewScoringGroupListPermissionLevel,
				viewProtocolDiscountAuthorizationDataPermissionLevel,
				viewProtocolMarginAuthorizationDataPermissionLevel,
				viewProtocolSolicitationAnalysisDataPermissionLevel,
				viewSalesAnalysisListPermissionLevel,
				viewFinancialApprovalListPermissionLevel,
				viewFinancialApprovalTypeListPermissionLevel,
				viewFinancialApprovalAuthorizationRuleListPermissionLevel,
				viewFinancialApprovalDocumentTypeListPermissionLevel,
				viewFinancialApprovalRequestTypeListPermissionLevel,
				viewFinancialApprovalUserListPermissionLevel,
				viewFinancialApprovalEmailNotificationListPermissionLevel,
				viewFinancialApprovalTooltipListPermissionLevel,
				customerPaymentTermApprovalListViewingPermissionLevel,
				viewCustomerUserNotesPermissionLevel,
				changeUserRolePermissionLevel,
				changeUserPasswordPermissionLevel,
				changeUserLanguagePermissionLevel,
				generateKamSalesAreaReportPermissionLevel,
				securityActionListViewingPermissionLevel,
				scheduleExternalSystemDataExportPermissionLevel,
				scheduleExternalFadDataExportPermissionLevel,
				exportC1stInitDataPermissionLevel,
				viewExternalSystemLogListPermissionLevel,
				externalFadDataImportingPermissionLevel,
				fixOverlappingProtocolsPermissionLevel,
				externalSystemProtocolDataExportBulkSchedulingPermissionLevel,
				protocolCommercialPolicyDataExportingPermissionLevel,
				protocolCommercialPolicyDataImportingPermissionLevel,
				customerSubsidiaryGlobalDataImportingPermissionLevel,
				generateUserLoginStatisticsReportPermissionLevel,
				quartzJobListViewingPermissionLevel);

		BCiPortletInfoOTO[][] portletLayout = resolvePortletLayout(sessionUser);
		BCiLanguageKeyValueOTO languageOTO = resolveLanguageOTO(sessionUser);

		BCcDataId currentDealerId = sessionUser.getCurrentDealerId();
		BCiDealerInfoOTO dealerInfoOTO = null;
		if (currentDealerId != null) {
			BCcDealerEO dealerEO = dealerDAO.getDealer(currentDealerId, LockMode.NONE);
			dealerInfoOTO = dealerTOResolver.getDealerInfo(sessionUser, dealerEO);
		}

		BCiUserSessionInfoOTO locUserSessionInfoOTO = sessionTOHelper.fillUserSessionInfoOTO(
				new BCcgdUserSessionInfoOTO(),
				userId,
				userDisplayName,
				primaryUserRole,
				sessionUser.isCurrentConsentToPersonalDataProcessingGiven(),
				resolveTheme(sessionUser),
				/* HPTASK simon.kohout 26.08.2020 15:46 necessary for PL - can be removed when theme does not use mandant... */
				marketEO.getMarketName(),
				primaryMandant == null ? BCnMandant.PEUGEOT : null,
				dealerInfoOTO,
				sessionUser.getCurrentUserRole().equals(BCnUserRole.AUTHORIZED_USER),
				availableUserLoginPossibilities,
				portletLayout,
				systemMessageOTO,
				languageOTO,
				sessionUser.getCurrentLocale(),
				sessionUser.getCurrentFormattingLocale(),
				sessionUser.getCurrentTimeZone(),
				changeUserLoginPossibilityPermission,
				userActionPermissionsOTO);

		return locUserSessionInfoOTO;
	}

	private BCiLanguageKeyValueOTO resolveLanguageOTO(BCiSessionUser aSessionUser) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		Locale locale = aSessionUser.getCurrentLocale();
		String language = locale.getLanguage();
		if (language == null) {
			return null;
		}

		BCcLanguageEO languageEO = systemDAO.findLanguageByIso2Code(language);
		if (languageEO == null) {
			return null;
		}

		BCigdLanguageKeyValueOTO keyValueOTO = systemTOHelper.fillLanguageKeyValueOTO(new BCcgdLanguageKeyValueOTO(), languageEO);
		return keyValueOTO;
	}

	private BCnTheme resolveTheme(BCiSessionUser aSessionUser) {
		BCnMandant mandant = aSessionUser.getPrimaryUserContext().getMandant();
		BCnTheme theme = BCnTheme.findTheme(mandant);
		return theme == null ? BCnTheme.PSA : theme;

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

	private String resolveUserDisplayName(BCiSessionUser aSessionUser) {

		String userDisplayName = aSessionUser.getUserDisplayName();
		String userIdent = aSessionUser.getUserIdent();

		String displayName = StringUtils.isEmpty(userDisplayName) ? userIdent : userDisplayName + " (" + userIdent + ")";
		return displayName;
	}

	/**
	 * Gets list of the user login possibilities
	 *
	 * @param aUserId the identifier of the user
	 * @param aMarketId the identifier of the market
	 * @param aMandantId the identifier of the mandant
	 * @return the list of user login possibilities
	 */
	private List<BCiUserLoginPossibilityOTO> resolveUserLoginPossibilitiesList(
			BCcDataId aUserId,
			BCcDataId aMarketId,
			BCcDataId aMandantId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO userEO = systemDAO.getUser(aUserId, LockMode.NONE);

		return userEO.getUserRoleCollection().stream()
				.filter(e -> e.getMarket().isLoginEnabled())
				.filter(e -> aMarketId == null || aMarketId.equals(e.getMarketId()))
				.filter(e -> aMandantId == null || e.getMandantId() == null || aMandantId.equals(e.getMandantId()))
				.sorted(Comparator.comparing((Function<BCcUserRoleEO, String>) e -> e.getMarket().getMarketName())
						.thenComparing(e -> e.getUserRoleDefinition().getUserRole()))
				.map(e -> sessionTOHelper.fillUserLoginPossibilityOTO(
						new BCcgdUserLoginPossibilityOTO(),
						e))
				.collect(Collectors.toList());
	}

	/**
	 * Resolves layout of the portlets for the user
	 *
	 * @param aSessionUser Session user
	 * @return portlet layout
	 */
	private BCiPortletInfoOTO[][] resolvePortletLayout(BCiSessionUser aSessionUser) {

		final int portletColumnCount = 2;

		BCnPermissionLevel customerOverviewViewingPermissionLevel = customerSecurityResolver.resolveCustomerOverviewViewingPermissionLevel(
				aSessionUser);
		BCnPermissionLevel protocolOverviewViewingPermissionLevel = protocolSecurityResolver.resolveProtocolOverviewViewingPermissionLevel(
				aSessionUser);
		BCnPermissionLevel protocolRequestOverviewViewingPermissionLevel =
				protocolSecurityResolver.resolveProtocolRequestOverviewViewingPermissionLevel(aSessionUser);
		BCnPermissionLevel protocolRequestResponsibilityOverviewViewingPermissionLevel =
				protocolSecurityResolver.resolveProtocolRequestResponsibilityOverviewViewingPermissionLevel(aSessionUser);
		BCnPermissionLevel financialApprovalOverviewViewingPermissionLevel = financeSecurityResolver.resolveFinancialApprovalOverviewViewingPermissionLevel(
				aSessionUser);

		List<BCnPortletType> portletTypeList = new ArrayList<>();

		if (BCnPermissionLevel.ENABLED.equals(customerOverviewViewingPermissionLevel)) {
			portletTypeList.add(BCnPortletType.CUSTOMERS);
		}
		if (BCnPermissionLevel.ENABLED.equals(protocolOverviewViewingPermissionLevel)) {
			portletTypeList.add(BCnPortletType.PROTOCOLS);
		}
		if (BCnPermissionLevel.ENABLED.equals(protocolRequestOverviewViewingPermissionLevel)) {
			portletTypeList.add(BCnPortletType.PROTOCOL_REQUESTS);
		}
		if (BCnPermissionLevel.ENABLED.equals(protocolRequestResponsibilityOverviewViewingPermissionLevel)) {
			portletTypeList.add(BCnPortletType.PROTOCOL_REQUEST_RESPONSIBILITY);
		}
		if (BCnPermissionLevel.ENABLED.equals(financialApprovalOverviewViewingPermissionLevel)) {
			portletTypeList.add(BCnPortletType.FINANCIAL_APPROVALS);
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
