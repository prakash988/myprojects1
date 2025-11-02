package com.bcpraha.prj.sdsc.bl.core.lottery.slotmachine;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSlotMachinePeriodState;
import com.bcpraha.prj.sdsc.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.sdsc.bl.core.lottery.BCcLotteryHelper;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiLotteryDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiSlotMachineDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeCategoryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineBoxEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineButtonEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineImageEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineInfoEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachineOverviewEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePanelEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePrizeOverviewEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePuzzleEO;

/**
 * <p>
 * Title: {@link BCcSlotMachineCoreService}
 * </p>
 * <p>
 * Description: Slot machine core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.11.2017 16:04
 */
@Service
public class BCcSlotMachineCoreService extends BCcCommonCoreService implements BCiSlotMachineCoreService {

	@Autowired
	private BCcLotteryHelper lotteryHelper;

	@Override
	public BCcDataId copySlotMachinePeriod(
			BCcDataId aSlotMachinePeriodId, BCcDataId aLotteryId, String aLotteryPeriodName, Date aValidSince, Date aValidUntil) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		BCcLotteryEO lotteryEO = lotteryDAO.getLottery(aLotteryId, LockMode.PESSIMISTIC_WRITE);
		BCcSlotMachinePeriodEO sourceSlotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(aSlotMachinePeriodId, LockMode.NONE);

		BCcLotteryPeriodEO sourceLotteryPeriodEO = sourceSlotMachinePeriodEO.getLotteryPeriod();

		HashMap<BCcDataId, BCcLotteryPrizeCategoryEO> prizeCategoryCopyMap = new HashMap<>();

		BCcLotteryPeriodEO lotteryPeriodEO = lotteryHelper.copyLotteryPeriod(
				sourceLotteryPeriodEO,
				lotteryEO,
				aLotteryPeriodName,
				aValidSince,
				aValidUntil,
				prizeCategoryCopyMap);
		BCcSlotMachinePeriodEO slotMachinePeriodEO = copySlotMachinePeriod(sourceSlotMachinePeriodEO, lotteryPeriodEO, prizeCategoryCopyMap);

		return slotMachinePeriodEO.getLotteryPeriodId();
	}

	private BCcSlotMachinePeriodEO copySlotMachinePeriod(
			BCcSlotMachinePeriodEO aSourceSlotMachinePeriodEO,
			BCcLotteryPeriodEO aLotteryPeriodEO,
			Map<BCcDataId, BCcLotteryPrizeCategoryEO> aPrizeCategoryCopyMap) {

		BCiSlotMachineDAO slotMachineDAO = getDaoManager().getSlotMachineDAO();
		BCcSlotMachinePeriodEO slotMachinePeriodEO = new BCcSlotMachinePeriodEO();

		BCnSlotMachinePeriodState slotMachinePeriodState = aSourceSlotMachinePeriodEO.getSlotMachinePeriodState();

		slotMachinePeriodEO.setLotteryPeriod(aLotteryPeriodEO);
		slotMachinePeriodEO.setSlotMachinePeriodState(BCnSlotMachinePeriodState.PUBLISHED.equals(slotMachinePeriodState)
				? BCnSlotMachinePeriodState.PREVIEW
				: slotMachinePeriodState);
		slotMachinePeriodEO.setSlotMachineMode(aSourceSlotMachinePeriodEO.getSlotMachineMode());
		slotMachinePeriodEO.setSlotMachineTheme(aSourceSlotMachinePeriodEO.getSlotMachineTheme());
		slotMachinePeriodEO.setCoinsPerAttempt(aSourceSlotMachinePeriodEO.getCoinsPerAttempt());
		slotMachinePeriodEO.setExtraCoinsPerExtraAttempt(aSourceSlotMachinePeriodEO.getExtraCoinsPerExtraAttempt());
		slotMachinePeriodEO.setMinimalCoinsForWin(aSourceSlotMachinePeriodEO.getMinimalCoinsForWin());
		slotMachinePeriodEO.setMinimalNoWinningDraws(aSourceSlotMachinePeriodEO.getMinimalNoWinningDraws());
		slotMachinePeriodEO.setMaximalDrawsPerDay(aSourceSlotMachinePeriodEO.getMaximalDrawsPerDay());
		slotMachinePeriodEO.setMaximalWonPrizes(aSourceSlotMachinePeriodEO.getMaximalWonPrizes());

		slotMachinePeriodEO = slotMachineDAO.insertSlotMachinePeriod(slotMachinePeriodEO);

		/* Slot machine info */

		BCcSlotMachineInfoEO sourceSlotMachineInfoEO = aSourceSlotMachinePeriodEO.getSlotMachineInfo();
		if (sourceSlotMachineInfoEO != null) {
			BCcSlotMachineInfoEO slotMachineInfoEO = new BCcSlotMachineInfoEO();

			slotMachineInfoEO.setTopLine(sourceSlotMachineInfoEO.getTopLine());
			slotMachineInfoEO.setTitle(sourceSlotMachineInfoEO.getTitle());
			slotMachineInfoEO.setDescription(sourceSlotMachineInfoEO.getDescription());
			slotMachineInfoEO.setCurrentPrizeLabel(sourceSlotMachineInfoEO.getCurrentPrizeLabel());
			slotMachineInfoEO.setCurrentPrizeText(sourceSlotMachineInfoEO.getCurrentPrizeText());
			slotMachineInfoEO.setWinningSlotMachineImageLabel(sourceSlotMachineInfoEO.getWinningSlotMachineImageLabel());
			slotMachineInfoEO.setWinningSlotMachineImage(lotteryHelper.copyImage(sourceSlotMachineInfoEO.getWinningSlotMachineImage()));
			slotMachineInfoEO.setCoinsPerAttemptLabel(sourceSlotMachineInfoEO.getCoinsPerAttemptLabel());
			slotMachineInfoEO.setAvailableCoinsLabel(sourceSlotMachineInfoEO.getAvailableCoinsLabel());
			slotMachineInfoEO.setAvailableExtraCoinsLabel(sourceSlotMachineInfoEO.getAvailableExtraCoinsLabel());
			slotMachineInfoEO.setStartButton(copySlotMachineButton(sourceSlotMachineInfoEO.getStartButton()));
			slotMachineInfoEO.setExtraStartButton(copySlotMachineButton(sourceSlotMachineInfoEO.getExtraStartButton()));
			slotMachineInfoEO.setStopButton(copySlotMachineButton(sourceSlotMachineInfoEO.getStopButton()));
			slotMachineInfoEO.setBackgroundColorCode(sourceSlotMachineInfoEO.getBackgroundColorCode());

			slotMachineInfoEO = slotMachineDAO.insertSlotMachineInfo(slotMachineInfoEO);
			slotMachinePeriodEO.setSlotMachineInfo(slotMachineInfoEO);
		}

		/* Slot machine panel */
		BCcSlotMachinePanelEO sourceSlotMachinePanelEO = aSourceSlotMachinePeriodEO.getSlotMachinePanel();
		if (sourceSlotMachinePanelEO != null) {
			BCcSlotMachinePanelEO slotMachinePanelEO = new BCcSlotMachinePanelEO();
			slotMachinePanelEO.setBackgroundImage(lotteryHelper.copyImage(sourceSlotMachinePanelEO.getBackgroundImage()));

			BCcSlotMachineBoxEO sourceSlotMachineBoxEO = sourceSlotMachinePanelEO.getSlotMachineBox();
			if (sourceSlotMachineBoxEO != null) {
				BCcSlotMachineBoxEO slotMachineBoxEO = new BCcSlotMachineBoxEO();

				slotMachineBoxEO.setX(sourceSlotMachineBoxEO.getX());
				slotMachineBoxEO.setY(sourceSlotMachineBoxEO.getY());
				slotMachineBoxEO.setBackgroundImage(lotteryHelper.copyImage(sourceSlotMachineBoxEO.getBackgroundImage()));
				slotMachineBoxEO.setStartDelay(sourceSlotMachineBoxEO.getStartDelay());
				slotMachineBoxEO.setLeverX(sourceSlotMachineBoxEO.getLeverX());
				slotMachineBoxEO.setLeverY(sourceSlotMachineBoxEO.getLeverY());
				slotMachineBoxEO.setLeverImage(lotteryHelper.copyImage(sourceSlotMachineBoxEO.getLeverImage()));
				slotMachineBoxEO.setLeverAnimation(lotteryHelper.copyImage(sourceSlotMachineBoxEO.getLeverAnimation()));

				slotMachineBoxEO = slotMachineDAO.insertSlotMachineBox(slotMachineBoxEO);
				slotMachinePanelEO.setSlotMachineBox(slotMachineBoxEO);

				for (BCcSlotMachineImageEO sourceSlotMachineImageEO : sourceSlotMachineBoxEO.getSlotMachineImageCollection()) {
					BCcSlotMachineImageEO slotMachineImageEO = new BCcSlotMachineImageEO();
					slotMachineImageEO.setSlotMachineBox(slotMachineBoxEO);

					BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = null;
					if (sourceSlotMachineImageEO.getLotteryPrizeCategory() != null) {
						lotteryPrizeCategoryEO = aPrizeCategoryCopyMap.remove(sourceSlotMachineImageEO.getLotteryPrizeCategory().getLotteryPrizeCategoryId());
					}

					slotMachineImageEO.setTitle(sourceSlotMachineImageEO.getTitle());
					slotMachineImageEO.setImage(lotteryHelper.copyImage(sourceSlotMachineImageEO.getImage()));
					slotMachineImageEO.setSortOrder(sourceSlotMachineImageEO.getSortOrder());
					slotMachineImageEO.setLotteryPrizeCategory(lotteryPrizeCategoryEO);

					slotMachineDAO.insertSlotMachineImage(slotMachineImageEO);
				}
			}

			slotMachinePanelEO = slotMachineDAO.insertSlotMachinePanel(slotMachinePanelEO);
			slotMachinePeriodEO.setSlotMachinePanel(slotMachinePanelEO);
		}

		/* Slot machine overview */
		BCcSlotMachineOverviewEO sourceSlotMachineOverviewEO = aSourceSlotMachinePeriodEO.getSlotMachineOverview();
		if (sourceSlotMachineOverviewEO != null) {
			BCcSlotMachineOverviewEO slotMachineOverviewEO = new BCcSlotMachineOverviewEO();

			slotMachineOverviewEO.setTitle(sourceSlotMachineOverviewEO.getTitle());
			slotMachineOverviewEO.setBackgroundImage(lotteryHelper.copyImage(sourceSlotMachineOverviewEO.getBackgroundImage()));
			slotMachineOverviewEO.setPuzzleActive(slotMachineOverviewEO.isPuzzleActive());

			slotMachineOverviewEO = slotMachineDAO.insertSlotMachineOverview(slotMachineOverviewEO);

			for (BCcSlotMachinePuzzleEO sourceSlotMachinePuzzleEO : sourceSlotMachineOverviewEO.getSlotMachinePuzzleCollection()) {
				BCcSlotMachinePuzzleEO slotMachinePuzzleEO = new BCcSlotMachinePuzzleEO();
				slotMachinePuzzleEO.setSlotMachineOverview(slotMachineOverviewEO);

				slotMachinePuzzleEO.setTitle(slotMachinePuzzleEO.getTitle());
				slotMachinePuzzleEO.setActiveSince(sourceSlotMachinePuzzleEO.getActiveSince());
				slotMachinePuzzleEO.setDefaultImage(lotteryHelper.copyImage(sourceSlotMachinePuzzleEO.getDefaultImage()));
				slotMachinePuzzleEO.setActiveImage(lotteryHelper.copyImage(sourceSlotMachinePuzzleEO.getActiveImage()));
				slotMachinePuzzleEO.setPuzzlePosition(sourceSlotMachinePuzzleEO.getPuzzlePosition());

				slotMachineDAO.insertSlotMachinePuzzle(slotMachinePuzzleEO);
			}

			slotMachinePeriodEO.setSlotMachineOverview(slotMachineOverviewEO);
		}

		/* Slot machine prize overview */
		slotMachinePeriodEO.setCurrentSlotMachinePrizeOverview(copySlotMachinePrizeOverview(aSourceSlotMachinePeriodEO.getCurrentSlotMachinePrizeOverview()));
		slotMachinePeriodEO.setWonSlotMachinePrizeOverview(copySlotMachinePrizeOverview(aSourceSlotMachinePeriodEO.getWonSlotMachinePrizeOverview()));
		slotMachinePeriodEO.setWonSlotMachinePrizeOverviewActive(aSourceSlotMachinePeriodEO.isWonSlotMachinePrizeOverviewActive());

		return slotMachinePeriodEO;

	}

	private BCcSlotMachineButtonEO copySlotMachineButton(BCcSlotMachineButtonEO aSourceSlotMachineButton) {

		if (aSourceSlotMachineButton == null) {
			return null;
		}

		BCiSlotMachineDAO slotMachineDAO = getDaoManager().getSlotMachineDAO();

		BCcSlotMachineButtonEO slotMachineButtonEO = new BCcSlotMachineButtonEO();

		slotMachineButtonEO.setX(aSourceSlotMachineButton.getX());
		slotMachineButtonEO.setY(aSourceSlotMachineButton.getY());
		slotMachineButtonEO.setEnabledButtonImage(lotteryHelper.copyImage(aSourceSlotMachineButton.getEnabledButtonImage()));
		slotMachineButtonEO.setDisabledButtonImage(lotteryHelper.copyImage(aSourceSlotMachineButton.getDisabledButtonImage()));
		slotMachineButtonEO.setPressedButtonImage(lotteryHelper.copyImage(aSourceSlotMachineButton.getPressedButtonImage()));

		slotMachineButtonEO = slotMachineDAO.insertSlotMachineButton(slotMachineButtonEO);

		return slotMachineButtonEO;
	}

	private BCcSlotMachinePrizeOverviewEO copySlotMachinePrizeOverview(BCcSlotMachinePrizeOverviewEO aSlotMachinePrizeOverviewEO) {

		if (aSlotMachinePrizeOverviewEO == null) {
			return null;
		}

		BCiSlotMachineDAO slotMachineDAO = getDaoManager().getSlotMachineDAO();

		BCcSlotMachinePrizeOverviewEO slotMachinePrizeOverviewEO = new BCcSlotMachinePrizeOverviewEO();
		slotMachinePrizeOverviewEO.setTitle(aSlotMachinePrizeOverviewEO.getTitle());
		slotMachinePrizeOverviewEO.setSubTitle(aSlotMachinePrizeOverviewEO.getSubTitle());
		slotMachinePrizeOverviewEO.setDescription(aSlotMachinePrizeOverviewEO.getDescription());
		slotMachinePrizeOverviewEO.setBackgroundImage(lotteryHelper.copyImage(aSlotMachinePrizeOverviewEO.getBackgroundImage()));

		slotMachinePrizeOverviewEO = slotMachineDAO.insertSlotMachinePrizeOverview(slotMachinePrizeOverviewEO);

		return slotMachinePrizeOverviewEO;
	}

	@Override
	public Integer resolvePrizeDefinitionYear(BCcDataId aLotteryId) {
		BCiLotteryDAO lotteryDAO = getDaoManager().getLotteryDAO();
		BCcLotteryEO lotteryEO = lotteryDAO.getLottery(aLotteryId, LockMode.NONE);

		Integer prizeDefinitionYear = lotteryHelper.resolvePrizeDefinitionYear(lotteryEO);
		return prizeDefinitionYear;
	}

}
