package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryDrawState;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryType;
import com.bcpraha.prj.sdsc.bl.core.competition.BCiCompetitionSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiCompetitionProviders;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiSalesCompetitionProvider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.BCiLotteryPrizeParameterValue;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.BCiSalesmanLotteryStatus;
import com.bcpraha.prj.sdsc.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.core.system.BCiApplicationLinkProvider;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdsc.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachineDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachineGameResultDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachineGameResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachineInfoPanelOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachineLayoutOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachineOverviewPanelOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachinePanelOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachinePrizeDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachinePrizeImageOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachinePrizeOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachinePrizeOverviewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachinePrizeOverviewPanelOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachinePrizeParameterDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachinePrizeParameterOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachinePrizeSelectionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCcgdSlotMachineViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineGameResultDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineGameResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineInfoPanelOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineLayoutOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineOverviewPanelOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePanelOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePrizeDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePrizeImageOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePrizeOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePrizeOverviewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePrizeOverviewPanelOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePrizeParameterDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePrizeParameterOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePrizeSelectionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachinePrizeSelectionITO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCiSlotMachineViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.BCigdSlotMachinePrizeParameterDataOTO;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.competition.BCiCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiLotteryDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiSlotMachineDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryDrawEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeCategoryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotterySaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineBoxEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineImageEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineInfoEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;

/**
 * <p>
 * Title: {@link BCcSlotMachineFacade}
 * </p>
 * <p>
 * Description: Slot machine facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 2. 8. 2017 12:06:14
 */
@Service
public class BCcSlotMachineFacade extends BCcCommonFacade implements BCiSlotMachineFacade {

	@Autowired
	private BCiCompetitionProviders competitionProviders;

	@Autowired
	private BCiCompetitionSecurityResolver competitionSecurityResolver;

	@Autowired
	private BCcSlotMachineTOHelper slotMachineTOHelper;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiApplicationLinkProvider applicationLinkProvider;

	private final Random random = new Random();

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public String getSlotMachineUrl(BCcDataId aCompetitionId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCcDataId salesmanId = systemTOResolver.resolveSalesmanId(sessionUser, false);

		BCnPermissionLevel slotMachineViewingPermissionLevel = competitionSecurityResolver.resolveSlotMachineViewingPermissionLevel(
				sessionUser,
				aCompetitionId,
				salesmanId);

		if (!BCnPermissionLevel.ENABLED.equals(slotMachineViewingPermissionLevel)) {
			throw new AccessDeniedException("User can not access slot machine view!");
		}

		BCiCompetitionDAO competitionDAO = getDaoManager().getCompetitionDAO();
		BCcCompetitionEO competitionEO = competitionDAO.getCompetition(aCompetitionId, LockMode.NONE);

		String slotMachineLink = applicationLinkProvider.createSlotMachineLink(
				aCompetitionId,
				salesmanId,
				competitionEO.getDepartment().getDepartment());

		return slotMachineLink;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiSlotMachineViewOTO getSlotMachineView(BCcDataId aCompetitionId, BCcDataId aSalesmanId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCnPermissionLevel slotMachineViewingPermissionLevel = competitionSecurityResolver.resolveSlotMachineViewingPermissionLevel(
				sessionUser,
				aCompetitionId,
				aSalesmanId);

		if (!BCnPermissionLevel.ENABLED.equals(slotMachineViewingPermissionLevel)) {
			throw new AccessDeniedException("User can not access slot machine view!");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();
		BCiSalesCompetitionProvider competitionProvider = competitionProviders.getProvider(aCompetitionId);

		BCcDataId salesmanId = resolveSalesmanId(sessionUser, aSalesmanId);

		BCcDataId lotterySaleEvaluationGroupId = competitionProvider.resolveSalesmanLotterySaleEvaluationGroupId(
				salesmanId,
				BCnLotteryType.SLOT_MACHINE);
		BCcDataId lotteryPeriodId = competitionProvider.resolveCurrentLotteryPeriodId(lotterySaleEvaluationGroupId, null);

		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(lotteryPeriodId, LockMode.NONE);
		BCcSlotMachineInfoEO slotMachineInfoEO = slotMachinePeriodEO.getSlotMachineInfo();

		BCiSlotMachineInfoPanelOTO slotMachineInfoPanelOTO = slotMachineTOHelper.fillSlotMachineInfoPanelOTO(
				new BCcgdSlotMachineInfoPanelOTO(),
				slotMachineInfoEO);
		BCiSlotMachinePanelOTO slotMachinePanelOTO = slotMachineTOHelper.fillSlotMachinePanelOTO(
				new BCcgdSlotMachinePanelOTO(),
				slotMachinePeriodEO.getSlotMachinePanel());
		BCiSlotMachineOverviewPanelOTO slotMachineOverviewPanelOTO = slotMachineTOHelper.fillSlotMachineOverviewPanelOTO(
				new BCcgdSlotMachineOverviewPanelOTO(),
				slotMachinePeriodEO.getSlotMachineOverview(),
				BCsDateTimeUtils.createCurrentDate());

		BCiSlotMachinePrizeOverviewPanelOTO slotMachinePrizeOverviewPanelOTO = resolveSlotMachinePrizeOverviewPanel(
				competitionProvider,
				slotMachinePeriodEO,
				lotterySaleEvaluationGroupId,
				salesmanId);

		BCiSlotMachineLayoutOTO slotMachineLayoutOTO = slotMachineTOHelper.fillSlotMachineLayoutOTO(
				new BCcgdSlotMachineLayoutOTO(),
				slotMachinePeriodEO,
				slotMachineInfoPanelOTO,
				slotMachinePanelOTO,
				slotMachineOverviewPanelOTO,
				slotMachinePrizeOverviewPanelOTO);

		BCiSalesmanLotteryStatus salesmanLotteryStatus = salesmanId != null ? competitionProvider.resolveSalesmanLotteryStatus(
				salesmanId,
				lotterySaleEvaluationGroupId,
				lotteryPeriodId) : null;

		BCiSlotMachineDataOTO slotMachineDataOTO = resolveSlotMachineData(
				sessionUser,
				lotterySaleEvaluationGroupId,
				slotMachinePeriodEO,
				salesmanLotteryStatus);

		BCiSlotMachineViewOTO slotMachineViewOTO = slotMachineTOHelper.fillSlotMachineViewOTO(
				new BCcgdSlotMachineViewOTO(), lotterySaleEvaluationGroupId,
				lotteryPeriodId,
				slotMachineLayoutOTO,
				slotMachineDataOTO);

		return slotMachineViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiSlotMachinePrizeDataOTO getSlotMachinePrizeData(
			BCcDataId aLotterySaleEvaluationGroupId,
			BCcDataId aLotteryPeriodId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		BCcLotterySaleEvaluationGroupEO lotterySaleEvaluationGroupEO = lotteryDAO.getLotterySaleEvaluationGroup(
				aLotterySaleEvaluationGroupId,
				LockMode.NONE);
		BCcDataId competitionId = lotterySaleEvaluationGroupEO.getSaleEvaluationGroup().getSalesCompetitionId();

		BCnPermissionLevel slotMachineViewingPermissionLevel = competitionSecurityResolver.resolveSlotMachineViewingPermissionLevel(
				sessionUser,
				competitionId,
				null);

		if (!BCnPermissionLevel.ENABLED.equals(slotMachineViewingPermissionLevel)) {
			throw new AccessDeniedException("User can not access slot machine prize data!");
		}
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();

		BCiSalesCompetitionProvider competitionProvider = competitionProviders.getProvider(competitionId);
		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(aLotteryPeriodId, LockMode.NONE);

		BCcDataId salesmanId = resolveSalesmanId(sessionUser, null);

		BCiSalesmanLotteryStatus salesmanLotteryStatus = competitionProvider.resolveSalesmanLotteryStatus(
				salesmanId,
				aLotterySaleEvaluationGroupId,
				aLotteryPeriodId);

		BCiSlotMachineDataOTO slotMachineDataOTO = resolveSlotMachineData(
				sessionUser,
				aLotterySaleEvaluationGroupId,
				slotMachinePeriodEO,
				salesmanLotteryStatus);

		BCiSlotMachinePrizeOverviewPanelOTO slotMachinePrizeOverviewPanelOTO = resolveSlotMachinePrizeOverviewPanel(
				competitionProvider,
				slotMachinePeriodEO,
				aLotterySaleEvaluationGroupId,
				salesmanId);

		BCiSlotMachinePrizeDataOTO slotMachinePrizeDataOTO = slotMachineTOHelper.fillSlotMachinePrizeDataOTO(
				new BCcgdSlotMachinePrizeDataOTO(),
				slotMachineDataOTO,
				slotMachinePrizeOverviewPanelOTO);

		return slotMachinePrizeDataOTO;
	}

	/**
	 * Resolves the prize overview panel for the slot machine period
	 *
	 * @param aCompetitionProvider competition provider
	 * @param aSlotMachinePeriodEO the slot machine period
	 * @param aLotterySaleEvaluationGroupId lottery sale evaluaion group id
	 * @param aSalesmanId identifier of the salesman
	 * @return the prize overview panel
	 */
	private BCiSlotMachinePrizeOverviewPanelOTO resolveSlotMachinePrizeOverviewPanel(
			BCiSalesCompetitionProvider aCompetitionProvider,
			BCcSlotMachinePeriodEO aSlotMachinePeriodEO,
			BCcDataId aLotterySaleEvaluationGroupId,
			BCcDataId aSalesmanId) {

		Set<BCcDataId> wonPrizeCategoryIdSet = aSalesmanId != null ? aCompetitionProvider.resolveSalesmanWonPrizeCategoryIdSet(
				aSalesmanId,
				aLotterySaleEvaluationGroupId,
				aSlotMachinePeriodEO.getLotteryPeriodId()) : Collections.emptySet();

		BCcLotteryPeriodEO lotteryPeriodEO = aSlotMachinePeriodEO.getLotteryPeriod();
		List<BCiSlotMachinePrizeImageOTO> prizeComponentList = lotteryPeriodEO.getLotteryPrizeCategoryCollection()
				.stream()
				.map(e -> {
					boolean isPrizeWon = wonPrizeCategoryIdSet.contains(e.getLotteryPrizeCategoryId());
					return slotMachineTOHelper.fillSlotMachinePrizeComponentSkinOTO(
							new BCcgdSlotMachinePrizeImageOTO(),
							e,
							isPrizeWon);
				}).collect(Collectors.toList());

		BCiSlotMachinePrizeOverviewOTO slotMachinePrizeOverviewOTO = slotMachineTOHelper.fillSlotMachinePrizeOverviewOTO(
				new BCcgdSlotMachinePrizeOverviewOTO(),
				aSlotMachinePeriodEO.getCurrentSlotMachinePrizeOverview(),
				aSlotMachinePeriodEO,
				prizeComponentList);

		/* HPTASK simon.kohout 28.08.2017 16:30 add won overview */
		List<BCiSlotMachinePrizeOverviewOTO> slotMachinePrizeOverviewList = new ArrayList<>();
		slotMachinePrizeOverviewList.add(slotMachinePrizeOverviewOTO);

		BCiSlotMachinePrizeOverviewPanelOTO slotMachinePrizeOverviewPanelOTO = slotMachineTOHelper.fillSlotMachinePrizeOverviewPanelOTO(
				new BCcgdSlotMachinePrizeOverviewPanelOTO(),
				slotMachinePrizeOverviewList);
		return slotMachinePrizeOverviewPanelOTO;
	}

	/**
	 * Resolves the slot machine data
	 *
	 * @param aSessionUser the session user
	 * @param aLotterySaleEvaluationGroupId the identifier of the lottery sale evaluation group
	 * @param aSlotMachinePeriodEO the slot machine period
	 * @param aSalesmanLotteryStatus the salesman lottery status
	 * @return the slot machine data
	 */
	private BCiSlotMachineDataOTO resolveSlotMachineData(
			BCiSessionUser aSessionUser,
			BCcDataId aLotterySaleEvaluationGroupId,
			BCcSlotMachinePeriodEO aSlotMachinePeriodEO,
			BCiSalesmanLotteryStatus aSalesmanLotteryStatus) {

		BCnPermissionLevel slotMachinePlayPermissionLevel = competitionSecurityResolver.resolveSlotMachinePlayingPermissionLevel(
				aSessionUser,
				aLotterySaleEvaluationGroupId,
				aSlotMachinePeriodEO.getLotteryPeriodId(),
				false);
		BCnPermissionLevel slotMachineExtraPlayPermissionLevel = competitionSecurityResolver.resolveSlotMachinePlayingPermissionLevel(
				aSessionUser,
				aLotterySaleEvaluationGroupId,
				aSlotMachinePeriodEO.getLotteryPeriodId(),
				true);

		BCiSlotMachineDataOTO slotMachineDataOTO = slotMachineTOHelper.fillSlotMachineDataOTO(
				new BCcgdSlotMachineDataOTO(),
				aSlotMachinePeriodEO,
				aSalesmanLotteryStatus,
				slotMachinePlayPermissionLevel,
				slotMachineExtraPlayPermissionLevel);

		return slotMachineDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiSlotMachineGameResultOTO playSlotMachine(
			BCcDataId aLotterySaleEvaluationGroupId,
			BCcDataId aLotteryPeriodId,
			boolean aUseExtraCoins) {

		BCiSessionUser sessionUser = getSessionUser();
		BCnPermissionLevel slotMachinePlayingPermissionLevel = competitionSecurityResolver.resolveSlotMachinePlayingPermissionLevel(
				sessionUser,
				aLotterySaleEvaluationGroupId,
				aLotteryPeriodId,
				aUseExtraCoins);

		if (!BCnPermissionLevel.ENABLED.equals(slotMachinePlayingPermissionLevel)) {
			throw new AccessDeniedException("User can not play slot machine!");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		BCcLotterySaleEvaluationGroupEO lotterySaleEvaluationGroupEO = lotteryDAO.getLotterySaleEvaluationGroup(
				aLotterySaleEvaluationGroupId,
				LockMode.NONE);
		BCcDataId competitionId = lotterySaleEvaluationGroupEO.getSaleEvaluationGroup().getSalesCompetitionId();
		BCiSalesCompetitionProvider competitionProvider = competitionProviders.getProvider(competitionId);

		BCcDataId lotteryPeriodId = competitionProvider.resolveCurrentLotteryPeriodId(aLotterySaleEvaluationGroupId, null);
		BCcDataId salesmanId = resolveSalesmanId(sessionUser, null);

		BCcDataId lotteryDrawId = competitionProvider.drawSalesmanLottery(
				salesmanId,
				aLotterySaleEvaluationGroupId,
				lotteryPeriodId,
				aUseExtraCoins);

		BCcLotteryDrawEO lotteryDrawEO = lotteryDAO.getLotteryDraw(lotteryDrawId, LockMode.NONE);

		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = lotteryDrawEO.getLotteryPrizeCategory();
		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(lotteryPeriodId, LockMode.NONE);
		BCcSlotMachineBoxEO slotMachineBoxEO = slotMachinePeriodEO.getSlotMachinePanel().getSlotMachineBox();
		List<BCcSlotMachineImageEO> slotMachineImageList = slotMachineBoxEO.getSlotMachineImageCollection().stream()
				.sorted(Comparator.comparing(BCcSlotMachineImageEO::getSortOrder))
				.collect(Collectors.toList());

		BCiSlotMachineGameResultDataOTO slotMachineGameResultDataOTO;
		if (lotteryPrizeCategoryEO != null) {

			Optional<BCcSlotMachineImageEO> optionalSlotMachineImage = slotMachineImageList.stream()
					.filter(e -> BCsObjectUtils.objectsEqual(lotteryPrizeCategoryEO, e.getLotteryPrizeCategory()))
					.findFirst();

			if (optionalSlotMachineImage.isEmpty()) {
				throw new IllegalStateException(
						"There is not define any image for won prize category![" + lotteryPrizeCategoryEO.getLotteryPrizeCategoryId() + "] !");
			}
			BCcSlotMachineImageEO slotMachineImageEO = optionalSlotMachineImage.get();
			int imageIndex = slotMachineImageList.indexOf(slotMachineImageEO);

			slotMachineGameResultDataOTO = slotMachineTOHelper.fillSlotMachineGameResultDataOTO(
					new BCcgdSlotMachineGameResultDataOTO(),
					true,
					lotteryDrawId,
					imageIndex,
					imageIndex,
					imageIndex);
		}
		else {
			int imageListSize = slotMachineImageList.size();

			if (imageListSize <= 1) {
				throw new IllegalStateException("It is not possible to generate not winning combination!");
			}

			int firstDrumResult = generateRandomDrumResult(random, null, null, imageListSize);
			int secondDrumResult = generateRandomDrumResult(
					random,
					slotMachineImageList.get(firstDrumResult).getLotteryPrizeCategory() == null ? null : firstDrumResult,
					null,
					imageListSize);
			int thirdDrumResult = generateRandomDrumResult(
					random,
					null,
					firstDrumResult == secondDrumResult ? firstDrumResult : null,
					imageListSize);

			slotMachineGameResultDataOTO = slotMachineTOHelper.fillSlotMachineGameResultDataOTO(
					new BCcgdSlotMachineGameResultDataOTO(),
					false,
					lotteryDrawId,
					firstDrumResult,
					secondDrumResult,
					thirdDrumResult);
		}

		BCiSalesmanLotteryStatus salesmanLotteryStatus = competitionProvider.resolveSalesmanLotteryStatus(
				salesmanId,
				aLotterySaleEvaluationGroupId,
				lotteryPeriodId);

		BCiSlotMachineDataOTO slotMachineDataOTO = resolveSlotMachineData(
				sessionUser,
				aLotterySaleEvaluationGroupId,
				slotMachinePeriodEO,
				salesmanLotteryStatus);

		BCiSlotMachineGameResultOTO slotMachineGameResultOTO = slotMachineTOHelper.fillSlotMachineGameResultOTO(
				new BCcgdSlotMachineGameResultOTO(),
				slotMachineGameResultDataOTO,
				slotMachineDataOTO);

		return slotMachineGameResultOTO;
	}

	private int generateRandomDrumResult(Random aRandom, Integer aPreferredResult, Integer aForbiddenResult, Integer aMax) {

		if (aPreferredResult != null) {
			double rand = aRandom.nextDouble();
			if (rand < .7) {
				return aPreferredResult;
			}
		}

		int result = aRandom.nextInt(aMax);

		if (aForbiddenResult != null && BCsObjectUtils.objectsEqual(result, aForbiddenResult)) {
			result = result > 0 ? --result : ++result;
		}
		return result;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiSlotMachinePrizeSelectionDataOTO getPrizeSelectionData(BCcDataId aLotteryDrawId) {
		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel permissionLevel = competitionSecurityResolver.resolveSlotMachinePrizeSelectionPermissionLevel(
				sessionUser,
				aLotteryDrawId,
				null);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User can not select prize!");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		BCcLotteryDrawEO lotteryDrawEO = lotteryDAO.getLotteryDraw(aLotteryDrawId, LockMode.NONE);

		BCcDataId assignedLotteryPrizeId = BCnLotteryDrawState.DRAWN.equals(lotteryDrawEO.getDrawState()) ? lotteryDrawEO.getLotteryPrizeId()
				: null;

		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = lotteryDrawEO.getLotteryPrizeCategory();
		Collection<BCcLotteryPrizeEO> lotteryPrizeCollection = lotteryPrizeCategoryEO.getLotteryPrizeCollection();
		List<BCiSlotMachinePrizeOTO> slotMachinePrizeList = lotteryPrizeCollection.stream()
				.map(e -> {
					BCnPermissionLevel prizeSelectionPermissionLevel = competitionSecurityResolver.resolveSlotMachinePrizeSelectionPermissionLevel(
							sessionUser,
							aLotteryDrawId,
							e.getLotteryPrizeId());
					return slotMachineTOHelper.fillSlotMachinePrizeOTO(
							new BCcgdSlotMachinePrizeOTO(),
							e,
							lotteryPrizeCollection.size() == 1 || BCsObjectUtils.objectsEqual(e.getLotteryPrizeId(), assignedLotteryPrizeId),
							prizeSelectionPermissionLevel);
				})
				.collect(Collectors.toList());

		BCiSlotMachinePrizeSelectionDataOTO slotMachinePrizeSelectionDataOTO = slotMachineTOHelper.fillSlotMachinePrizeSelectionDataOTO(
				new BCcgdSlotMachinePrizeSelectionDataOTO(),
				lotteryPrizeCategoryEO,
				slotMachinePrizeList);

		return slotMachinePrizeSelectionDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiSlotMachinePrizeParameterDataOTO getPrizeParameterData(
			BCcDataId aLotteryDrawId,
			BCcDataId aLotteryPrizeId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel permissionLevel = competitionSecurityResolver.resolveSlotMachinePrizeSelectionPermissionLevel(
				sessionUser,
				aLotteryDrawId,
				aLotteryPrizeId);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User can not select prize!");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		BCcLotteryPrizeEO lotteryPrizeEO = lotteryDAO.getLotteryPrize(aLotteryPrizeId, LockMode.NONE);

		List<BCiSlotMachinePrizeParameterOTO> slotMachinePrizeParameterList = lotteryPrizeEO.getLotteryPrizeParameterDefinitionCollection().stream()
				.map(e -> slotMachineTOHelper.fillSlotMachinePrizeParameterOTO(
						new BCcgdSlotMachinePrizeParameterOTO(),
						e)).collect(Collectors.toList());

		BCigdSlotMachinePrizeParameterDataOTO slotMachinePrizeParameterDataOTO = new BCcgdSlotMachinePrizeParameterDataOTO();
		slotMachinePrizeParameterDataOTO.setPrizeParameterList(slotMachinePrizeParameterList);

		return slotMachinePrizeParameterDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public void selectSlotMachinePrize(BCiSlotMachinePrizeSelectionITO aSlotMachinePrizeSelectionITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel slotMachinePrizeSelectionPermissionLevel = competitionSecurityResolver.resolveSlotMachinePrizeSelectionPermissionLevel(
				sessionUser,
				aSlotMachinePrizeSelectionITO.getLotteryDrawId(),
				aSlotMachinePrizeSelectionITO.getLotteryPrizeId());

		if (!BCnPermissionLevel.ENABLED.equals(slotMachinePrizeSelectionPermissionLevel)) {
			throw new AccessDeniedException("User can not select prize!");
		}

		BCiLotteryDAO lotteryDAO = getDaoManager().getLotteryDAO();

		BCcLotteryDrawEO lotteryDrawEO = lotteryDAO.getLotteryDraw(
				aSlotMachinePrizeSelectionITO.getLotteryDrawId(),
				LockMode.PESSIMISTIC_WRITE);

		BCcLotteryPrizeEO lotteryPrizeEO = lotteryDAO.getLotteryPrize(aSlotMachinePrizeSelectionITO.getLotteryPrizeId(), LockMode.NONE);

		if (BCnLotteryDrawState.DRAWN.equals(lotteryDrawEO.getDrawState())) {
			if (!BCsObjectUtils.objectsEqual(lotteryPrizeEO, lotteryDrawEO.getLotteryPrize())) {
				throw new IllegalStateException(
						"There have been already assigned different prize[" + lotteryDrawEO.getLotteryPrizeId() + "] to this draw ["
								+ lotteryDrawEO.getLotteryDrawId() + "] !");
			}
			return;
		}

		List<BCiLotteryPrizeParameterValue> prizeParameterValueList = aSlotMachinePrizeSelectionITO.getPrizeParameterList().stream()
				.map(e -> new BCcSlotMachinePrizeParameterValue(
						e.getSlotMachinePrizeParameterId(),
						e.getPrizeParameterDefinitionOptionId(),
						e.getValue()))
				.collect(Collectors.toList());

		BCcDataId salesmanId = resolveSalesmanId(sessionUser, null);
		BCcDataId competitionId = null;

		Collection<BCcLotterySaleEvaluationGroupEO> lotterySaleEvaluationGroupCollection = lotteryDrawEO.getLotteryPeriod().getLottery().getLotterySaleEvaluationGroupCollection();
		for (BCcLotterySaleEvaluationGroupEO lotterySaleEvaluationGroupEO : lotterySaleEvaluationGroupCollection) {
			BCcDataId salesCompetitionId = lotterySaleEvaluationGroupEO.getSaleEvaluationGroup().getSalesCompetitionId();
			if (competitionId != null && !BCsObjectUtils.objectsEqual(competitionId, salesCompetitionId)) {
				throw new IllegalStateException("There exist more competitions for lottery [" + lotterySaleEvaluationGroupEO.getLotteryId() + "]");
			}
			competitionId = salesCompetitionId;
		}

		BCiSalesCompetitionProvider competitionProvider = competitionProviders.getProvider(competitionId);
		BCcDataId lotterySaleEvaluationGroupId = competitionProvider.resolveSalesmanLotterySaleEvaluationGroupId(
				salesmanId,
				BCnLotteryType.SLOT_MACHINE);
		competitionProvider.updateSalesmanLotteryPrize(
				salesmanId,
				lotterySaleEvaluationGroupId,
				lotteryDrawEO.getLotteryDrawId(),
				lotteryPrizeEO.getLotteryPrizeId(),
				prizeParameterValueList);
	}

	private BCcDataId resolveSalesmanId(BCiSessionUser aSessionUser, BCcDataId aSalesmanId) {
		BCcDataId salesmanId = aSalesmanId;
		if (salesmanId == null) {
			salesmanId = aSessionUser.getUserId();
		}
		BCcSalesmanEO salesmanEO = getDaoManager().getSalesmanDAO().findSalesman(salesmanId);

		return salesmanEO != null ? salesmanEO.getSalesmanId() : null;
	}

	private static final class BCcSlotMachinePrizeParameterValue implements BCiLotteryPrizeParameterValue {

		private final BCcDataId lotteryPrizeParameterDefinitionId;
		private final BCcDataId lotteryPrizeParameterDefinitionOptionId;
		private final String value;

		/**
		 * @param aLotteryPrizeParameterDefinitionId lottery prize parameter definition id
		 * @param aLotteryPrizeParameterDefinitionOptionId lottery prize parameter definition option id
		 * @param aValue value
		 */
		private BCcSlotMachinePrizeParameterValue(
				BCcDataId aLotteryPrizeParameterDefinitionId,
				BCcDataId aLotteryPrizeParameterDefinitionOptionId, String aValue) {

			lotteryPrizeParameterDefinitionId = aLotteryPrizeParameterDefinitionId;
			lotteryPrizeParameterDefinitionOptionId = aLotteryPrizeParameterDefinitionOptionId;
			value = aValue;
		}

		@Override
		public BCcDataId getLotteryPrizeParameterDefinitionId() {
			return lotteryPrizeParameterDefinitionId;
		}

		@Override
		public BCcDataId getLotteryPrizeParameterDefinitionOptionId() {
			return lotteryPrizeParameterDefinitionOptionId;
		}

		@Override
		public String getValue() {
			return value;
		}
	}

}
