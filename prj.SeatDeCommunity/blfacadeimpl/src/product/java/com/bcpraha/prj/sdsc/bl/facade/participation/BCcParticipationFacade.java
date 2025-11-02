package com.bcpraha.prj.sdsc.bl.facade.participation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronizationAdapter;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.util.BCsConcurrencyUtils;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionGroupType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnUserGridViewType;
import com.bcpraha.prj.sdsc.bl.common.participation.BCnAgreementType;
import com.bcpraha.prj.sdsc.bl.common.salesman.BCnSalesmanStatus;
import com.bcpraha.prj.sdsc.bl.common.salesman.BCnSalesmanType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.bl.common.to.participation.BCiUserItemOTO;
import com.bcpraha.prj.sdsc.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiCompetitionProviders;
import com.bcpraha.prj.sdsc.bl.core.extsys.dwh.BCiExternalDwhProvider;
import com.bcpraha.prj.sdsc.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdsc.bl.core.participation.BCiParticipationSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.sales.BCiSaleRegistrationCoreService;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.core.system.BCiSystemCoreService;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdsc.bl.facade.community.member.BCiMemberTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.participation.report.BCiUserListReportService;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCcgdTocContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCcgdTocDealerAgreementOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCcgdTocUserAgreementOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCcgdTocUserSummaryOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCcgdUserBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCiSalesmanRegistrationITO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCiTocContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCiTocDealerAgreementOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCiTocUserAgreementITO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCiTocUserAgreementOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCiTocUserSummaryOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.participation.BCiUserBrowseViewOTO;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.community.member.BCiMemberDAO;
import com.bcpraha.prj.sdsc.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.sdsc.dal.dao.participation.BCiParticipationDAO;
import com.bcpraha.prj.sdsc.dal.dao.salesman.BCiSalesmanDAO;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdsc.dal.eo.community.member.BCcMemberEO;
import com.bcpraha.prj.sdsc.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.sdsc.dal.eo.participation.BCcAgreementEO;
import com.bcpraha.prj.sdsc.dal.eo.participation.BCcDealerAgreementEO;
import com.bcpraha.prj.sdsc.dal.eo.participation.BCcUserAgreementEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanStatusHistoryEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcExternalDwhUserEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcSystemMessageEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserSystemMessageEO;

/**
 * <p>
 * Title: {@link BCcParticipationFacade}
 * </p>
 * <p>
 * Description: Participation facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.01.2019 16:37
 */
@Service
public class BCcParticipationFacade extends BCcCommonFacade implements BCiParticipationFacade {

	private static final String AGREEMENT_ID_PARAM_NAME = "aAgreementId";
	private static final int BUFFER_SIZE = 100;

	@Autowired
	private BCiSystemCoreService systemCoreService;

	@Autowired
	private BCiExternalDwhProvider externalDwhProvider;

	@Autowired
	private BCiParticipationSecurityResolver participationSecurityResolver;

	@Autowired
	private BCcParticipationTOHelper participationTOHelper;

	@Autowired
	private BCiMemberTOResolver memberTOResolver;

	@Autowired
	private BCiCompetitionProviders competitionProviders;

	@Autowired
	private BCiParticipationTOResolver participationTOResolver;

	@Autowired
	private BCiUserListReportService userListReportService;

	@Autowired
	private BCiSaleRegistrationCoreService saleRegistrationCoreService;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PARTICIPATION_SECURITY_ACTION.VIEW_PARTICIPATION)
	public BCiViewConfigurationOTO modifyParticipationViewConfiguration(BCiViewConfigurationOTO aViewConfigurationOTO) {

		validateViewConfiguration(aViewConfigurationOTO, BCnViewType.PARTICIPATION);

		BCiSessionUser sessionUser = getSessionUser();

		BCiParticipationDAO participationDAO = getDaoManager().getParticipationDAO();
		BCcAgreementEO agreementEO = participationDAO.findLastAgreement(
				sessionUser.getCurrentDepartmentId(),
				BCnCompetitionGroupType.SALESMAN_COMPETITION,
				BCnAgreementType.USER);

		Map<BCnWidgetType, BCiWidgetContextDataOTO> contextMap = new HashMap<>();
		Map<BCnWidgetType, BCnPermissionLevel> permissionLevelMap = new HashMap<>();

		BCnPermissionLevel tocViewingPermissionLevel = participationSecurityResolver.resolveTocViewingPermissionLevel(sessionUser);
		BCiTocContextDataOTO tocContextDataOTO = participationTOHelper.fillTocContextDataOTO(new BCcgdTocContextDataOTO(), agreementEO);

		permissionLevelMap.put(BCnWidgetType.TOC, tocViewingPermissionLevel);
		contextMap.put(BCnWidgetType.TOC, tocContextDataOTO);

		BCnPermissionLevel tocUserAgreementViewingPermissionLevel = participationSecurityResolver.resolveTocUserAgreementViewingPermissionLevel(
				sessionUser);
		permissionLevelMap.put(BCnWidgetType.TOC_USER_AGREEMENT, tocUserAgreementViewingPermissionLevel);
		contextMap.put(BCnWidgetType.TOC_USER_AGREEMENT, null);

		BCnPermissionLevel tocUserSummaryViewingPermissionLevel = participationSecurityResolver.resolveTocUserSummaryViewingPermissionLevel(
				sessionUser);
		permissionLevelMap.put(BCnWidgetType.TOC_USER_SUMMARY, tocUserSummaryViewingPermissionLevel);
		contextMap.put(BCnWidgetType.TOC_USER_SUMMARY, null);

		modifyViewConfiguration(aViewConfigurationOTO, permissionLevelMap, contextMap);

		return aViewConfigurationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PARTICIPATION_SECURITY_ACTION.VIEW_TOC_USER_AGREEMENT)
	public BCiTocUserAgreementOTO getTocUserAgreement() {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();
		BCiParticipationDAO participationDAO = daoManager.getParticipationDAO();

		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
		BCcExternalDwhUserEO externalUserEO = systemDAO.findExternalUser(userEO.getPortalUserId());
		BCcSalesmanEO salesmanEO =
				sessionUser.getCurrentSalesmanId() != null ? salesmanDAO.getSalesman(sessionUser.getCurrentSalesmanId(), LockMode.NONE) : null;
		BCcAgreementEO agreementEO = participationDAO.findLastAgreement(
				sessionUser.getCurrentDepartmentId(),
				BCnCompetitionGroupType.SALESMAN_COMPETITION,
				BCnAgreementType.USER);
		BCcUserAgreementEO userAgreementEO =
				agreementEO != null ? participationDAO.findUserAgreement(agreementEO.getAgreementId(), userEO.getUserId()) : null;

		List<BCnSalesmanType> availableSalesmanTypeList = resolveAvailableSalesmanTypeList(sessionUser);

		BCnUserRole currentUserRole = sessionUser.getCurrentUserRole();

		BCnPermissionLevel seatSalesmanNumberFieldViewingPermissionLevel = currentUserRole.isSalesmanUserRole()
				? BCnPermissionLevel.ENABLED
				: BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel salesmanRegistrationPermissionLevel = participationSecurityResolver.resolveSalesmanRegistrationPermissionLevel(
				sessionUser);
		BCnPermissionLevel salesmanTypeModificationPermissionLevel;
		if (currentUserRole.isSalesmanUserRole()) {
			salesmanTypeModificationPermissionLevel = BCnPermissionLevel.ENABLED.equals(salesmanRegistrationPermissionLevel)
					? BCnPermissionLevel.ENABLED
					: BCnPermissionLevel.DISABLED;
		}
		else {
			salesmanTypeModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		}

		BCnPermissionLevel tocAcceptancePermissionLevel = participationSecurityResolver.resolveTocAcceptancePermissionLevel(sessionUser);
		BCnPermissionLevel tocRejectionPermissionLevel = participationSecurityResolver.resolveTocRejectionPermissionLevel(sessionUser);

		BCiTocUserAgreementOTO tocUserAgreementOTO = participationTOHelper.fillTocUserAgreementOTO(
				new BCcgdTocUserAgreementOTO(),
				userEO,
				externalUserEO,
				salesmanEO,
				agreementEO,
				userAgreementEO,
				availableSalesmanTypeList,
				seatSalesmanNumberFieldViewingPermissionLevel,
				salesmanTypeModificationPermissionLevel,
				salesmanRegistrationPermissionLevel,
				tocAcceptancePermissionLevel,
				tocRejectionPermissionLevel);

		return tocUserAgreementOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PARTICIPATION_SECURITY_ACTION.VIEW_TOC_USER_SUMMARY)
	public BCiTocUserSummaryOTO getTocUserSummary() {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();
		BCiParticipationDAO participationDAO = daoManager.getParticipationDAO();

		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
		BCcExternalDwhUserEO externalUserEO = systemDAO.findExternalUser(userEO.getPortalUserId());
		BCcSalesmanEO salesmanEO =
				sessionUser.getCurrentSalesmanId() != null ? salesmanDAO.getSalesman(sessionUser.getCurrentSalesmanId(), LockMode.NONE) : null;
		BCcAgreementEO agreementEO = participationDAO.findLastAgreement(
				sessionUser.getCurrentDepartmentId(),
				BCnCompetitionGroupType.SALESMAN_COMPETITION,
				BCnAgreementType.USER);
		BCcUserAgreementEO userAgreementEO =
				agreementEO != null ? participationDAO.findUserAgreement(agreementEO.getAgreementId(), userEO.getUserId()) : null;

		BCnUserRole currentUserRole = sessionUser.getCurrentUserRole();

		BCnPermissionLevel seatSalesmanNumberFieldViewingPermissionLevel = currentUserRole.isSalesmanUserRole()
				? BCnPermissionLevel.ENABLED
				: BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel salesmanTypeFieldViewingPermissionLevel = currentUserRole.isSalesmanUserRole()
				? BCnPermissionLevel.ENABLED
				: BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel saleCompetitionEmailModificationPermissionLevel = participationSecurityResolver.resolveSaleCompetitionEmailModificationPermissionLevel(
				sessionUser);
		BCnPermissionLevel tocRejectionPermissionLevel = participationSecurityResolver.resolveTocRejectionPermissionLevel(sessionUser);

		BCiTocUserSummaryOTO tocUserSummaryOTO = participationTOHelper.fillTocUserSummaryOTO(
				new BCcgdTocUserSummaryOTO(),
				userEO,
				externalUserEO,
				salesmanEO,
				userAgreementEO,
				seatSalesmanNumberFieldViewingPermissionLevel,
				salesmanTypeFieldViewingPermissionLevel,
				saleCompetitionEmailModificationPermissionLevel,
				tocRejectionPermissionLevel);

		return tocUserSummaryOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PARTICIPATION_SECURITY_ACTION.REGISTER_SALESMAN)
	public void registerSalesman(BCiSalesmanRegistrationITO aSalesmanRegistrationITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();
		BCiParticipationDAO participationDAO = daoManager.getParticipationDAO();
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();

		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.PESSIMISTIC_WRITE);

		/* Data validation */
		systemCoreService.validateUserEmail(
				userEO.getUserId(),
				aSalesmanRegistrationITO.getSaleCompetitionEmail(),
				BCnApplicationModule.SALESMAN,
				true);
		validateSalesmanType(sessionUser, aSalesmanRegistrationITO.getSalesmanType());

		/* Dealer data location */
		String dealerNumber = userEO.getDealerNumber();
		if (StringUtils.isEmpty(dealerNumber)) {
			throw new IllegalArgumentException("The dealer number cant be null for [" + userEO.getUserId() + "]!");
		}

		BCcDealerEO dealerEO = dealerDAO.findDealer(dealerNumber);

		if (dealerEO == null) {
			dealerEO = new BCcDealerEO();
			dealerEO.setDealerNumber(dealerNumber);

			dealerEO = dealerDAO.insertDealer(dealerEO);
			dealerDAO.flush();
		}

		externalDwhProvider.importDealerData(dealerEO.getDealerId(), null);

		/* Update user record */
		userEO.setSalesCompetitionEmail(aSalesmanRegistrationITO.getSaleCompetitionEmail());
		userEO.setChangeTimestamp(aSalesmanRegistrationITO.getChangeTimestamp());

		/* New salesman record */
		BCcSalesmanEO salesmanEO = new BCcSalesmanEO();
		salesmanEO.setUser(userEO);
		salesmanEO.setSalesmanType(aSalesmanRegistrationITO.getSalesmanType());
		salesmanEO.setDealer(dealerEO);
		salesmanEO.setSalesmanStatus(BCnSalesmanStatus.SILVER);

		salesmanEO = salesmanDAO.insertSalesman(salesmanEO);

		BCcUserAgreementEO userAgreementEO = participationDAO.findUserAgreement(aSalesmanRegistrationITO.getAgreementId(), userEO.getUserId());
		if (userAgreementEO == null) {
			insertUserAgreement(userEO, aSalesmanRegistrationITO.getAgreementId());
		}
		resolveMember(sessionUser, userEO);

		/* HPTASK simon.kohout 16.01.2019 11:08 move to core? */
		BCcSalesmanStatusHistoryEO salesmanStatusHistoryEO = new BCcSalesmanStatusHistoryEO();
		salesmanStatusHistoryEO.setSalesman(salesmanEO);
		salesmanStatusHistoryEO.setSalesmanStatus(salesmanEO.getSalesmanStatus());
		salesmanStatusHistoryEO.setSalesmanType(salesmanEO.getSalesmanType());
		salesmanStatusHistoryEO.setStatusChangeDate(BCsDateTimeUtils.createCurrentDate());

		salesmanDAO.insertSalesmanStatusHistory(salesmanStatusHistoryEO);

		competitionProviders.assignSalesmanToGroups(salesmanEO.getSalesmanId());
		competitionProviders.evaluateSalesmanTrophies(salesmanEO.getSalesmanId());
		competitionProviders.evaluateSalesmanLotteries(salesmanEO.getSalesmanId());
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PARTICIPATION_SECURITY_ACTION.ACCEPT_TOC)
	public void acceptTermOfConditions(BCiTocUserAgreementITO aUserAgreementITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.PESSIMISTIC_WRITE);

		/* Data validation */
		systemCoreService.validateUserEmail(
				userEO.getUserId(),
				aUserAgreementITO.getSaleCompetitionEmail(),
				BCnApplicationModule.SALESMAN,
				true);

		/* Update user data */
		userEO.setSalesCompetitionEmail(aUserAgreementITO.getSaleCompetitionEmail());
		userEO.setChangeTimestamp(aUserAgreementITO.getChangeTimestamp());

		insertUserAgreement(userEO, aUserAgreementITO.getAgreementId());
		resolveMember(sessionUser, userEO);
	}

	/**
	 * Inserts user agreement
	 *
	 * @param aUserEO User EO
	 * @param aAgreementId the identifier of the agreement
	 */
	private void insertUserAgreement(BCcUserEO aUserEO, BCcDataId aAgreementId) {
		/* Initialization of supportive services */
		BCiDaoManager daoManager = getDaoManager();
		BCiParticipationDAO participationDAO = daoManager.getParticipationDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcAgreementEO agreementEO = participationDAO.getAgreement(aAgreementId, LockMode.NONE);

		if (!BCnAgreementType.USER.equals(agreementEO.getAgreementType())) {
			throw new IllegalArgumentException("Invalid agreement type!");
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCcUserAgreementEO userAgreementEO = new BCcUserAgreementEO();
		userAgreementEO.setUser(aUserEO);
		userAgreementEO.setAgreement(agreementEO);
		userAgreementEO.setAcceptanceDate(currentDate);

		participationDAO.insertUserAgreement(userAgreementEO);

		/* If the agreement contains a message we will assign it as already read */
		BCcSystemMessageEO systemMessageEO = agreementEO.getSystemMessage();
		if (systemMessageEO != null) {

			BCcUserSystemMessageEO userSystemMessageEO = systemDAO.findUserSystemMessage(
					systemMessageEO.getSystemMessageId(),
					aUserEO.getUserId());

			if (userSystemMessageEO == null) {
				userSystemMessageEO = new BCcUserSystemMessageEO();
				userSystemMessageEO.setSystemMessage(systemMessageEO);
				userSystemMessageEO.setUser(aUserEO);
				userSystemMessageEO.setConfirmDate(currentDate);

				systemDAO.insertUserSystemMessage(userSystemMessageEO);
			}
		}
	}

	private void resolveMember(BCiSessionUser aSessionUser, BCcUserEO aUserEO) {

		BCiMemberDAO memberDAO = getDaoManager().getMemberDAO();
		BCcMemberEO memberEO = memberDAO.findMember(aUserEO.getUserId(), aSessionUser.getCurrentDepartmentId());
		if (memberEO == null) {
			memberTOResolver.createMember(aSessionUser, aUserEO);
		}
	}

	/**
	 * Validates salesman type
	 *
	 * @param aSessionUser Session user
	 * @param aNewSalesmanType New salesman type
	 */
	private void validateSalesmanType(BCiSessionUser aSessionUser, BCnSalesmanType aNewSalesmanType) {
		if (aNewSalesmanType == null) {
			throw new BCxInvalidDataException("Salesman type is required!");
		}

		List<BCnSalesmanType> salesmanTypeList = resolveAvailableSalesmanTypeList(aSessionUser);
		boolean validType = salesmanTypeList.stream().anyMatch(e -> BCsObjectUtils.objectsEqual(e, aNewSalesmanType));

		if (!validType) {
			throw new BCxInvalidDataException("Invalid salesman type [" + aNewSalesmanType + "]!");
		}
	}

	/**
	 * Resolve available salesman types
	 *
	 * @param aSessionUser session user
	 * @return available salesman types
	 */
	private List<BCnSalesmanType> resolveAvailableSalesmanTypeList(BCiSessionUser aSessionUser) {
		if (aSessionUser.getCurrentSalesmanId() != null) {
			BCiSalesmanDAO salesmanDAO = getDaoManager().getSalesmanDAO();
			BCcSalesmanEO salesmanEO = salesmanDAO.getSalesman(aSessionUser.getCurrentSalesmanId(), LockMode.NONE);

			return Collections.singletonList(salesmanEO.getSalesmanType());
		}
		else {

			BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
			BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
			List<BCnUserRole> userRoles = systemDAO.getExternalUserRoleList(userEO.getPortalUserId());

			List<BCnSalesmanType> availableSalesmanTypeList = new ArrayList<>(
					BCnSalesmanType.values().length);
			for (BCnUserRole locUserRole : userRoles) {
				if (BCnUserRole.PRIVATE_SALESMAN.equals(locUserRole)) {
					availableSalesmanTypeList.add(BCnSalesmanType.PRIVATE);
				}
				else if (BCnUserRole.BUSINESS_SALESMAN.equals(locUserRole)) {
					availableSalesmanTypeList.add(BCnSalesmanType.BUSINESS);
				}
			}
			return availableSalesmanTypeList;
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PARTICIPATION_SECURITY_ACTION.REJECT_TOC)
	public void rejectTermOfConditions() {

		BCiSessionUser sessionUser = getSessionUser();
		systemCoreService.modifyUserState(sessionUser, sessionUser.getUserId(), BCnUserState.WITHDRAWN);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PARTICIPATION_SECURITY_ACTION.MODIFY_SALE_COMPETITION_EMAIL)
	public void modifySalesCompetitionEmail(String aEmail, Long aChangeTimestamp) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcUserEO userEO = systemDAO.getUser(getSessionUser().getUserId(), LockMode.PESSIMISTIC_WRITE);

		/* Data validation */
		systemCoreService.validateUserEmail(
				userEO.getUserId(),
				aEmail,
				BCnApplicationModule.SALESMAN,
				true);

		/* Update user data */
		userEO.setSalesCompetitionEmail(aEmail);
		userEO.setChangeTimestamp(aChangeTimestamp);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PARTICIPATION_SECURITY_ACTION.VIEW_DEALER_PARTICIPATION)
	public BCiViewConfigurationOTO modifyDealerParticipationViewConfiguration(BCiViewConfigurationOTO aViewConfigurationOTO) {

		validateViewConfiguration(aViewConfigurationOTO, BCnViewType.DEALER_PARTICIPATION);

		BCiSessionUser sessionUser = getSessionUser();

		BCiParticipationDAO participationDAO = getDaoManager().getParticipationDAO();
		BCcAgreementEO agreementEO = participationDAO.findLastAgreement(
				sessionUser.getCurrentDepartmentId(),
				BCnCompetitionGroupType.SALESMAN_COMPETITION,
				BCnAgreementType.DEALER);

		Map<BCnWidgetType, BCiWidgetContextDataOTO> contextMap = new HashMap<>();
		Map<BCnWidgetType, BCnPermissionLevel> permissionLevelMap = new HashMap<>();

		BCnPermissionLevel tocViewingPermissionLevel = participationSecurityResolver.resolveTocViewingPermissionLevel(sessionUser);
		BCiTocContextDataOTO tocContextDataOTO = participationTOHelper.fillTocContextDataOTO(new BCcgdTocContextDataOTO(), agreementEO);

		permissionLevelMap.put(BCnWidgetType.TOC, tocViewingPermissionLevel);
		contextMap.put(BCnWidgetType.TOC, tocContextDataOTO);

		BCnPermissionLevel tocDealerAgreementViewingPermissionLevel = participationSecurityResolver.resolveTocDealerAgreementViewingPermissionLevel(
				sessionUser);
		permissionLevelMap.put(BCnWidgetType.TOC_DEALER_AGREEMENT, tocDealerAgreementViewingPermissionLevel);
		contextMap.put(BCnWidgetType.TOC_DEALER_AGREEMENT, null);

		modifyViewConfiguration(aViewConfigurationOTO, permissionLevelMap, contextMap);

		return aViewConfigurationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PARTICIPATION_SECURITY_ACTION.VIEW_TOC_DEALER_AGREEMENT)
	public BCiTocDealerAgreementOTO getTocDealerAgreement() {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();
		BCcDataId currentDealerId = sessionUser.getCurrentDealerId();

		BCiParticipationDAO participationDAO = daoManager.getParticipationDAO();

		BCcDealerEO dealerEO = dealerDAO.getDealer(currentDealerId, LockMode.NONE);

		BCcAgreementEO agreementEO = participationDAO.findLastAgreement(
				sessionUser.getCurrentDepartmentId(),
				BCnCompetitionGroupType.SALESMAN_COMPETITION,
				BCnAgreementType.DEALER);

		BCcDataId agreementId = agreementEO == null ? null : agreementEO.getAgreementId();

		BCcDealerAgreementEO dealerAgreementEO = agreementId != null
				? participationDAO.findDealerAgreement(agreementId, dealerEO.getDealerId())
				: null;

		BCnPermissionLevel tocDealerAcceptancePermissionLevel = participationSecurityResolver.resolveDealerTocAcceptancePermissionLevel(
				sessionUser, agreementId);
		BCnPermissionLevel tocDealerRejectionPermissionLevel = participationSecurityResolver.resolveDealerTocRejectionPermissionLevel(
				sessionUser, agreementId);

		BCiTocDealerAgreementOTO tocDealerAgreementOTO = participationTOHelper.fillTocDealerAgreementOTO(
				new BCcgdTocDealerAgreementOTO(),
				dealerEO,
				agreementEO,
				dealerAgreementEO,
				tocDealerAcceptancePermissionLevel,
				tocDealerRejectionPermissionLevel);

		return tocDealerAgreementOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PARTICIPATION_SECURITY_ACTION.ACCEPT_DEALER_TOC, paramName = AGREEMENT_ID_PARAM_NAME)
	public void acceptDealerTermOfConditions(BCcDataId aAgreementId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiParticipationDAO participationDAO = daoManager.getParticipationDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcAgreementEO agreementEO = participationDAO.getAgreement(aAgreementId, LockMode.NONE);

		BCcDataId currentDealerId = sessionUser.getCurrentDealerId();
		BCcDealerEO dealerEO = dealerDAO.getDealer(currentDealerId, LockMode.NONE);

		BCcUserEO currentUserEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCcDealerAgreementEO dealerAgreementEO = new BCcDealerAgreementEO();
		dealerAgreementEO.setAgreement(agreementEO);
		dealerAgreementEO.setDealer(dealerEO);
		dealerAgreementEO.setAcceptanceDate(currentDate);
		dealerAgreementEO.setAcceptedByUser(currentUserEO);
		dealerAgreementEO.setAcceptedByDealer(dealerEO);

		participationDAO.insertDealerAgreement(dealerAgreementEO);

		scheduleSalesmanCompetitionDataRecalculation(sessionUser, sessionUser.getCurrentDepartment(), currentDealerId);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PARTICIPATION_SECURITY_ACTION.REJECT_DEALER_TOC, paramName = AGREEMENT_ID_PARAM_NAME)
	public void rejectDealerTermOfConditions(BCcDataId aAgreementId) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiParticipationDAO participationDAO = daoManager.getParticipationDAO();

		BCcDataId currentDealerId = sessionUser.getCurrentDealerId();

		BCcDealerAgreementEO dealerAgreementEO = participationDAO.findDealerAgreement(aAgreementId, currentDealerId);
		participationDAO.deleteDealerAgreement(dealerAgreementEO);

		scheduleSalesmanCompetitionDataRecalculation(sessionUser, sessionUser.getCurrentDepartment(), currentDealerId);
	}

	private void scheduleSalesmanCompetitionDataRecalculation(BCiSessionUser aSessionUser, BCnDepartment aDepartment, BCcDataId aDealerId) {
		TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronizationAdapter() {
			@Override
			public void afterCommit() {
				getAsyncProcessExecutor().<Void>createAsyncProcessTask(processTask -> salesmanCompetitionDataRecalculation(
						aSessionUser,
						aSessionUser.getCurrentDepartment(),
						aDealerId));
			}
		});
	}

	private void salesmanCompetitionDataRecalculation(BCiSessionUser aSessionUser, BCnDepartment aDepartment, BCcDataId aDealerId) {
		BCiSalesmanDAO salesmanDAO = getDaoManager().getSalesmanDAO();

		BCsConcurrencyUtils.processedPagedBatch(
				(BCcDataId aLastId, Integer aRecordCount) -> salesmanDAO.getSalesmanIdList(
						aDealerId,
						null,
						aLastId,
						aRecordCount),
				aSalesmanIdList -> {
					aSalesmanIdList.forEach(e -> systemCoreService.updateSalesmanData(e));
					saleRegistrationCoreService.updateAllSaleRegistrations(aSessionUser, aDepartment, false, null, aSalesmanIdList);
					aSalesmanIdList.forEach(e -> {
						systemCoreService.updateSalesmanData(e);
						competitionProviders.evaluateSalesmanTrophies(e);
						competitionProviders.evaluateSalesmanLotteries(e);
					});
				},
				10000,
				BUFFER_SIZE,
				getTransactionalConcurrencyMediator(),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PARTICIPATION_SECURITY_ACTION.VIEW_USER_LIST)
	public BCiViewConfigurationOTO modifyUserListViewConfiguration(BCiViewConfigurationOTO aViewConfigurationOTO) {
		validateViewConfiguration(aViewConfigurationOTO, BCnViewType.USER_LIST);

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel userListPermissionLevel = participationSecurityResolver.resolveUserListViewingPermissionLevel(sessionUser);

		Map<BCnWidgetType, BCnPermissionLevel> permissionLevelMap = new HashMap<>();
		permissionLevelMap.put(BCnWidgetType.USER_LIST, userListPermissionLevel);

		modifyViewConfiguration(aViewConfigurationOTO, permissionLevelMap, null);

		return aViewConfigurationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PARTICIPATION_SECURITY_ACTION.VIEW_USER_LIST)
	public BCiUserBrowseViewOTO getUserBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiParticipationDAO participationDAO = getDaoManager().getParticipationDAO();

		List<BCiUserItemOTO> userItemList = participationDAO.getUserItemList(sessionUser.getCurrentDepartmentId(), aDataFilter);
		Long userCount = participationDAO.getUserCount(sessionUser.getCurrentDepartmentId(), aDataFilter);

		BCnPermissionLevel userListExportPermissionLevel = BCnPermissionLevel.ENABLED;

		BCiUserBrowseViewOTO userBrowseViewOTO = participationTOHelper.fillUserBrowseViewOTO(
				new BCcgdUserBrowseViewOTO(),
				userItemList,
				userCount,
				userListExportPermissionLevel);

		return userBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PARTICIPATION_SECURITY_ACTION.VIEW_USER_LIST)
	public BCiGridConfigurationOTO modifyUserGridConfiguration(
			BCnUserGridViewType aViewType, BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PARTICIPATION_SECURITY_ACTION.VIEW_USER_LIST)
	public String getUserBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> createUserBrowseExport(aFilter, processTask));
		return pId;
	}

	private BCcDataId createUserBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {
		BCiSessionUser sessionUser = getSessionUser();
		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> getDaoManager().getParticipationDAO().getUserItemList(
						sessionUser.getCurrentDepartmentId(),
						filter)));

		return exportDocId;
	}

	/* Reports */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PARTICIPATION_SECURITY_ACTION.GENERATE_USER_LIST_REPORT)
	public String getUserListReportAsyncProcess() {

		BCiSessionUser sessionUser = getSessionUser();

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> createUserListReport(sessionUser, processTask));

		return pId;
	}

	private BCcDataId createUserListReport(BCiSessionUser aSessionUser, BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId dataId = getDataReportExecutor().generateReport(
				userListReportService,
				aProcessTask,
				() -> participationTOResolver.resolveUserListReportData(aSessionUser));
		return dataId;
	}

}
