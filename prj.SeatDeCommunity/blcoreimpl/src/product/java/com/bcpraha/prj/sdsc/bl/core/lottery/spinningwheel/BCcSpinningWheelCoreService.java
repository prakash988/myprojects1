package com.bcpraha.prj.sdsc.bl.core.lottery.spinningwheel;

import java.util.Date;
import java.util.HashMap;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSpinningWheelPeriodState;
import com.bcpraha.prj.sdsc.bl.core.common.BCcCommonCoreService;
import com.bcpraha.prj.sdsc.bl.core.lottery.BCcLotteryHelper;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiLotteryDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiSpinningWheelDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.spinningwheel.BCcSpinningWheelPeriodEO;

/**
 * <p>
 * Title: {@link BCcSpinningWheelCoreService}
 * </p>
 * <p>
 * Description: Spinning wheel core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author dagmar.kalabova
 * @date 24.07.2024 10:31
 */
@Service
public class BCcSpinningWheelCoreService extends BCcCommonCoreService implements BCiSpinningWheelCoreService {

	@Autowired
	private BCcLotteryHelper lotteryHelper;

	@Override
	public BCcDataId copySpinningWheelPeriod(
			BCcDataId aSpinningWheelPeriodId,
			BCcDataId aLotteryId,
			String aLotteryPeriodName,
			Date aValidSince,
			Date aValidUntil) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSpinningWheelDAO spinningWheelDAO = daoManager.getSpinningWheelDAO();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		BCcLotteryEO lotteryEO = lotteryDAO.getLottery(aLotteryId, LockMode.PESSIMISTIC_WRITE);
		BCcSpinningWheelPeriodEO sourceSpinningWheelPeriodEO = spinningWheelDAO.getSpinningWheelPeriod(aSpinningWheelPeriodId, LockMode.NONE);
		BCcLotteryPeriodEO sourceLotteryPeriodEO = sourceSpinningWheelPeriodEO.getLotteryPeriod();

		BCcLotteryPeriodEO lotteryPeriodEO = lotteryHelper.copyLotteryPeriod(
				sourceLotteryPeriodEO,
				lotteryEO,
				aLotteryPeriodName,
				aValidSince,
				aValidUntil,
				new HashMap<>());

		BCcSpinningWheelPeriodEO spinningWheelPeriodEO = copySpinningWheelPeriod(
				sourceSpinningWheelPeriodEO,
				lotteryPeriodEO);

		return spinningWheelPeriodEO.getLotteryPeriodId();
	}

	private BCcSpinningWheelPeriodEO copySpinningWheelPeriod(
			BCcSpinningWheelPeriodEO aSourceSpinningWheelPeriodEO,
			BCcLotteryPeriodEO aLotteryPeriodEO) {

		BCiSpinningWheelDAO spinningWheelDAO = getDaoManager().getSpinningWheelDAO();
		BCcSpinningWheelPeriodEO spinningWheelPeriodEO = new BCcSpinningWheelPeriodEO();

		BCnSpinningWheelPeriodState spinningWheelPeriodState = aSourceSpinningWheelPeriodEO.getSpinningWheelPeriodState();

		spinningWheelPeriodEO.setLotteryPeriod(aLotteryPeriodEO);
		spinningWheelPeriodEO.setSpinningWheelPeriodState(BCnSpinningWheelPeriodState.PUBLISHED.equals(spinningWheelPeriodState)
				? BCnSpinningWheelPeriodState.PREVIEW
				: spinningWheelPeriodState);
		spinningWheelPeriodEO.setSpinningWheelTheme(aSourceSpinningWheelPeriodEO.getSpinningWheelTheme());
		spinningWheelPeriodEO.setCoinsPerAttempt(aSourceSpinningWheelPeriodEO.getCoinsPerAttempt());
		spinningWheelPeriodEO.setExtraCoinsPerExtraAttempt(aSourceSpinningWheelPeriodEO.getExtraCoinsPerExtraAttempt());
		spinningWheelPeriodEO.setMinimalCoinsForWin(aSourceSpinningWheelPeriodEO.getMinimalCoinsForWin());
		spinningWheelPeriodEO.setMinimalNoWinningDraws(aSourceSpinningWheelPeriodEO.getMinimalNoWinningDraws());
		spinningWheelPeriodEO.setMaximalDrawsPerDay(aSourceSpinningWheelPeriodEO.getMaximalDrawsPerDay());
		spinningWheelPeriodEO.setMaximalWonPrizes(aSourceSpinningWheelPeriodEO.getMaximalWonPrizes());
		spinningWheelPeriodEO.setTopLine(aSourceSpinningWheelPeriodEO.getTopLine());
		spinningWheelPeriodEO.setTitle(aSourceSpinningWheelPeriodEO.getTitle());
		spinningWheelPeriodEO.setSubtitle(aSourceSpinningWheelPeriodEO.getSubtitle());
		spinningWheelPeriodEO.setDescription(aSourceSpinningWheelPeriodEO.getDescription());

		spinningWheelDAO.insertSpinningWheelPeriod(spinningWheelPeriodEO);

		return spinningWheelPeriodEO;
	}

	@Override
	public Integer resolvePrizeDefinitionYear(BCcDataId aLotteryId) {
		BCiLotteryDAO lotteryDAO = getDaoManager().getLotteryDAO();
		BCcLotteryEO lotteryEO = lotteryDAO.getLottery(aLotteryId, LockMode.NONE);

		Integer prizeDefinitionYear = lotteryHelper.resolvePrizeDefinitionYear(lotteryEO);
		return prizeDefinitionYear;
	}
}
