package com.bcpraha.prj.sdsc.bl.facade.competition;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionOverviewType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionType;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.core.competition.BCiCompetitionSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.competition.BCiTrophySecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiCompetitionProviders;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiSalesCompetitionProvider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiSalesmanCompetitionStatus;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCnCompetitionFeature;
import com.bcpraha.prj.sdsc.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdsc.bl.facade.system.BCcSystemTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.common.BCcgdCompetitionContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.common.BCcgdCompetitionOverviewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.common.BCiCompetitionContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.common.BCiCompetitionOverviewOTO;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.competition.BCiCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.BCiSalesCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.participation.BCiParticipationDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionOverviewEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesmanGroupDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.participation.BCcDealerAgreementEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;

/**
 * <p>
 * Title: {@link BCcCompetitionFacade}
 * </p>
 * <p>
 * Description: Competition facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.12.2018 13:37
 */
@Service
public class BCcCompetitionFacade extends BCcCommonFacade implements BCiCompetitionFacade {

	private static final String COMPETITION_ID_PARAM_NAME = "aCompetitionId";
	private static final String COMPETITION_OVERVIEW_ID_PARAM_NAME = "aCompetitionOverviewId";

	@Autowired
	private BCiCompetitionProviders competitionProviders;

	@Autowired
	private BCcSystemTOResolver systemTOResolver;

	@Autowired
	private BCcCompetitionTOHelper competitionTOHelper;

	@Autowired
	private BCiCompetitionSecurityResolver competitionSecurityResolver;

	@Autowired
	private BCiTrophySecurityResolver trophySecurityResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.COMPETITION_SECURITY_ACTION.VIEW_INTRODUCTION, paramName = COMPETITION_ID_PARAM_NAME)
	public BCiViewConfigurationOTO modifyCompetitionIntroductionViewConfiguration(
			BCcDataId aCompetitionId, BCiViewConfigurationOTO aViewConfigurationOTO) {

		validateViewConfiguration(aViewConfigurationOTO, BCnViewType.COMPETITION_INTRODUCTION);

		BCiCompetitionDAO competitionDAO = getDaoManager().getCompetitionDAO();
		BCcCompetitionEO competitionEO = competitionDAO.getCompetition(aCompetitionId, LockMode.NONE);

		BCiCompetitionContextDataOTO competitionContextDataOTO = competitionTOHelper.fillCompetitionContextDataOTO(
				new BCcgdCompetitionContextDataOTO(),
				competitionEO);

		Map<BCnWidgetType, BCiWidgetContextDataOTO> contextMap = new HashMap<>();
		contextMap.put(BCnWidgetType.COMPETITION_INTRODUCTION, competitionContextDataOTO);

		modifyViewConfiguration(aViewConfigurationOTO, null, contextMap);

		return aViewConfigurationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.COMPETITION_SECURITY_ACTION.VIEW_INFORMATION, paramName = COMPETITION_ID_PARAM_NAME)
	public BCiViewConfigurationOTO modifyCompetitionInformationViewConfiguration(
			BCcDataId aCompetitionId, BCiViewConfigurationOTO aViewConfigurationOTO) {

		validateViewConfiguration(aViewConfigurationOTO, BCnViewType.COMPETITION_INFORMATION);

		BCiCompetitionDAO competitionDAO = getDaoManager().getCompetitionDAO();
		BCcCompetitionEO competitionEO = competitionDAO.getCompetition(aCompetitionId, LockMode.NONE);

		BCiCompetitionContextDataOTO competitionContextDataOTO = competitionTOHelper.fillCompetitionContextDataOTO(
				new BCcgdCompetitionContextDataOTO(),
				competitionEO);

		Map<BCnWidgetType, BCiWidgetContextDataOTO> contextMap = new HashMap<>();
		contextMap.put(BCnWidgetType.COMPETITION_INFORMATION, competitionContextDataOTO);

		modifyViewConfiguration(aViewConfigurationOTO, null, contextMap);

		return aViewConfigurationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.COMPETITION_SECURITY_ACTION.VIEW_RULES, paramName = COMPETITION_ID_PARAM_NAME)
	public BCiViewConfigurationOTO modifyCompetitionRulesViewConfiguration(
			BCcDataId aCompetitionId, BCiViewConfigurationOTO aViewConfigurationOTO) {

		validateViewConfiguration(aViewConfigurationOTO, BCnViewType.COMPETITION_RULES);

		BCiCompetitionDAO competitionDAO = getDaoManager().getCompetitionDAO();
		BCcCompetitionEO competitionEO = competitionDAO.getCompetition(aCompetitionId, LockMode.NONE);

		BCiCompetitionContextDataOTO competitionContextDataOTO = competitionTOHelper.fillCompetitionContextDataOTO(
				new BCcgdCompetitionContextDataOTO(),
				competitionEO);

		Map<BCnWidgetType, BCiWidgetContextDataOTO> contextMap = new HashMap<>();
		contextMap.put(BCnWidgetType.COMPETITION_RULES, competitionContextDataOTO);

		modifyViewConfiguration(aViewConfigurationOTO, null, contextMap);

		return aViewConfigurationOTO;

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.COMPETITION_SECURITY_ACTION.VIEW_COMPETITION_OVERVIEW, paramName = COMPETITION_OVERVIEW_ID_PARAM_NAME)
	public BCiCompetitionOverviewOTO getCompetitionOverview(BCcDataId aCompetitionOverviewId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiCompetitionDAO competitionDAO = daoManager.getCompetitionDAO();
		BCiParticipationDAO participationDAO = daoManager.getParticipationDAO();

		BCcCompetitionOverviewEO competitionOverviewEO = competitionDAO.getCompetitionOverview(aCompetitionOverviewId, LockMode.NONE);

		BCcCompetitionEO competitionEO = competitionOverviewEO.getCompetition();

		BCcDataId competitionId = competitionEO.getCompetitionId();
		BCiSalesCompetitionProvider provider = competitionProviders.getProvider(competitionId);
		BCcSalesmanEO salesmanEO = systemTOResolver.resolveSalesman(sessionUser, false);

		boolean dealerAgreementWarning;
		BCiSalesmanCompetitionStatus salesmanCompetitionStatus;
		BCnPermissionLevel salesmanStatusViewingPermissionLevel;
		List<BCnCompetitionFeature> competitionFeatureList = provider.getCompetitionFeatureList();
		if (salesmanEO == null || competitionFeatureList.contains(BCnCompetitionFeature.SALESMAN_TEAM)
				|| competitionEO.getCompetitionType().equals(BCnCompetitionType.SALESMAN_TIP)) {
			dealerAgreementWarning = false;
			salesmanCompetitionStatus = null;
			salesmanStatusViewingPermissionLevel = BCnPermissionLevel.HIDDEN;
		}
		else {
			BCcDealerAgreementEO dealerAgreementEO = participationDAO.findDealerActiveAgreement(
					competitionEO.getDepartmentId(),
					competitionEO.getCompetitionType().getCompetitionGroupType(),
					salesmanEO.getDealerId());

			dealerAgreementWarning = dealerAgreementEO == null;

			BCcDataId salesmanId = salesmanEO.getSalesmanId();
			salesmanCompetitionStatus = provider.resolveSalesmanCompetitionStatus(salesmanId);
			salesmanStatusViewingPermissionLevel = dealerAgreementEO == null ? BCnPermissionLevel.HIDDEN : BCnPermissionLevel.ENABLED;
		}

		BCnPermissionLevel competitionViewingPermissionLevel;
		if (BCnCompetitionOverviewType.INTRODUCTION.equals(competitionOverviewEO.getCompetitionOverviewType())) {
			competitionViewingPermissionLevel = competitionSecurityResolver.resolveIntroductionViewingPermissionLevel(
					sessionUser,
					competitionId);
		}
		else if (BCnCompetitionOverviewType.INFORMATION.equals(competitionOverviewEO.getCompetitionOverviewType())) {
			competitionViewingPermissionLevel = competitionSecurityResolver.resolveInformationViewingPermissionLevel(
					sessionUser,
					competitionId);
		}
		else if (BCnCompetitionOverviewType.RULES.equals(competitionOverviewEO.getCompetitionOverviewType())) {
			competitionViewingPermissionLevel = competitionSecurityResolver.resolveRulesViewingPermissionLevel(sessionUser, competitionId);
		}
		else if (BCnCompetitionOverviewType.RANKING_LIST.equals(competitionOverviewEO.getCompetitionOverviewType())) {
			competitionViewingPermissionLevel = competitionSecurityResolver.resolveRankingListViewingPermissionLevel(
					sessionUser,
					competitionId);
		}
		else if (BCnCompetitionOverviewType.SALE_REGISTRATIONS.equals(competitionOverviewEO.getCompetitionOverviewType())) {
			competitionViewingPermissionLevel = competitionSecurityResolver.resolveSaleRegistrationListViewingPermissionLevel(
					sessionUser,
					competitionId,
					null);
		}
		else if (BCnCompetitionOverviewType.TROPHIES.equals(competitionOverviewEO.getCompetitionOverviewType())) {
			competitionViewingPermissionLevel = competitionSecurityResolver.resolveSalesmanTrophiesViewingPermissionLevel(
					sessionUser,
					competitionId,
					null);

			if (BCnPermissionLevel.ENABLED.equals(competitionViewingPermissionLevel)) {
				competitionViewingPermissionLevel = trophySecurityResolver.resolveTrophiesViewingPermissionLevel(sessionUser);
			}
		}
		else if (BCnCompetitionOverviewType.SLOT_MACHINE.equals(competitionOverviewEO.getCompetitionOverviewType())) {
			competitionViewingPermissionLevel = competitionSecurityResolver.resolveSlotMachineViewingPermissionLevel(
					sessionUser,
					competitionId,
					null);
		}
		else {
			throw new IllegalArgumentException(
					"Unknown BCnCompetitionOverviewType [" + competitionOverviewEO.getCompetitionOverviewType() + "]!");
		}

		BCiCompetitionOverviewOTO competitionOverviewOTO = competitionTOHelper.fillCompetitionOverviewOTO(
				new BCcgdCompetitionOverviewOTO(),
				competitionOverviewEO,
				dealerAgreementWarning,
				salesmanCompetitionStatus,
				competitionViewingPermissionLevel,
				salesmanStatusViewingPermissionLevel);

		return competitionOverviewOTO;
	}

	/* Support */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSalesmanList(String aSearchPattern) {

		List<BCiKeyValueOTO<BCcDataId, String>> salesmanList = systemTOResolver.getSalesmanList(aSearchPattern, true, null);

		return salesmanList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableSalesmanGroupDefinitionList(BCcDataId aCompetitionId) {

		BCiSalesCompetitionDAO salesCompetitionDAO = getDaoManager().getSalesCompetitionDAO();

		List<BCcSalesmanGroupDefinitionEO> salesmanGroupDefinitionList = salesCompetitionDAO.getSalesmanGroupDefinitionList(aCompetitionId);
		List<BCiKeyValueOTO<BCcDataId, String>> keyValueList = salesmanGroupDefinitionList.stream()
				.sorted(Comparator.comparing(BCcSalesmanGroupDefinitionEO::getSalesmanGroupName))
				.map(e -> competitionTOHelper.fillKeyValueOTO(new BCcgdKeyValueOTO<>(), e.getSalesmanGroupDefinitionId(), e.getSalesmanGroupName()))
				.collect(Collectors.toList());

		return keyValueList;
	}
}
