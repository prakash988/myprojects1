package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery;

import java.util.List;
import java.util.Map;

import javax.annotation.PostConstruct;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryDrawState;
import com.bcpraha.prj.sdsc.bl.common.salesman.BCnSalesmanType;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.BCiCompetitionScope;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiLotteryDAO;
import com.bcpraha.prj.sdsc.dal.dao.salesman.BCiSalesmanDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryDrawEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeCategoryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotterySaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionLotteryDrawStrategy}
 * </p>
 * <p>
 * Description: Sales competition lottery draw strategy
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 26. 5. 2014 15:05:30
 */
public abstract class BCcSalesCompetitionLotteryDrawStrategy implements BCiSalesCompetitionLotteryDrawStrategy {

	@Autowired
	private BCiDaoManager daoManager;

	private final BCcDataId lotterySaleEvaluationGroupId;
	private BCcDataId lotteryId;

	/**
	 * Constructs {@link BCcSalesCompetitionLotteryDrawStrategy}
	 *
	 * @param aLotterySaleEvaluationGroupId the identifier of the lottery
	 */
	public BCcSalesCompetitionLotteryDrawStrategy(BCcDataId aLotterySaleEvaluationGroupId) {
		super();
		lotterySaleEvaluationGroupId = aLotterySaleEvaluationGroupId;
	}

	/**
	 * Initializes sales competition lottery provider
	 */
	@PostConstruct
	protected void initialize() {
		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		BCcLotterySaleEvaluationGroupEO lotterySaleEvaluationGroupEO = lotteryDAO.getLotterySaleEvaluationGroup(
				lotterySaleEvaluationGroupId,
				LockMode.NONE);
		BCcLotteryEO lotteryEO = lotterySaleEvaluationGroupEO.getLottery();
		lotteryId = lotteryEO.getLotteryId();

		initializeStrategy(lotteryEO);
	}

	/**
	 * @return the identifier of the lottery sale evaluation group
	 */
	protected BCcDataId getLotterySaleEvaluationGroupId() {
		return lotterySaleEvaluationGroupId;
	}

	/**
	 * @return the identifier of the lottery
	 */
	protected BCcDataId getLotteryId() {
		return lotteryId;
	}

	@Override
	public final BCcDataId findNextFreeLotteryDraw(
			BCcDataId aLotteryPeriodId,
			BCiCompetitionScope aCompetitionScope,
			BCiSalesmanLotteryStatus aSalesmanLotteryStatus) {

		/* Initialization of supportive services */
		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();

		BCcSalesmanEO salesmanEO = salesmanDAO.getSalesman(aCompetitionScope.getSalesmanId(), LockMode.NONE);

		Map<BCcDataId, Integer> salesmanLotteryPrizeCategoryCountMap = lotteryDAO.resolveLotteryPrizeCategoryCountMap(
				aLotteryPeriodId,
				aCompetitionScope.getSalesmanIdSet(),
				null,
				new BCnLotteryDrawState[] {
						BCnLotteryDrawState.RESERVED, BCnLotteryDrawState.DRAWN
				},
				null,
				null,
				null);
		Map<BCcDataId, Integer> salesmanTypeLotteryPrizeCategoryCountMap = lotteryDAO.resolveLotteryPrizeCategoryCountMap(
				aLotteryPeriodId,
				null,
				salesmanEO.getSalesmanType(),
				new BCnLotteryDrawState[] {
						BCnLotteryDrawState.RESERVED, BCnLotteryDrawState.DRAWN
				},
				null,
				null,
				null);
		Integer salesmanLotteryNoPrizeCount = lotteryDAO.resolveLotteryNoPrizeCount(
				aLotteryPeriodId,
				aCompetitionScope.getSalesmanIdSet(),
				new BCnLotteryDrawState[] {
						BCnLotteryDrawState.RESERVED, BCnLotteryDrawState.DRAWN
				});

		int winners = 0;
		int noWinners = salesmanLotteryNoPrizeCount == null ? 0 : salesmanLotteryNoPrizeCount;
		for (Integer wonPrizeCount : salesmanLotteryPrizeCategoryCountMap.values()) {
			if (wonPrizeCount != null) {
				winners = winners + wonPrizeCount;
			}
		}

		/* Search for next free lottery draw record */
		int index = 0;

		List<BCcLotteryDrawEO> freeLotteryDrawList = lotteryDAO.resolveLotteryDrawList(
				aLotteryPeriodId,
				null,
				null,
				null,
				new BCnLotteryDrawState[] {
						BCnLotteryDrawState.FREE
				},
				false,
				index,
				20);
		while (!freeLotteryDrawList.isEmpty()) {
			for (BCcLotteryDrawEO freeLotteryDrawEO : freeLotteryDrawList) {

				BCcLotteryDrawEO lotteryDrawEO = findFreeLotteryDraw(
						aLotteryPeriodId,
						salesmanEO,
						aSalesmanLotteryStatus,
						winners,
						noWinners,
						salesmanLotteryPrizeCategoryCountMap,
						salesmanTypeLotteryPrizeCategoryCountMap, freeLotteryDrawEO);
				if (lotteryDrawEO != null) {
					return lotteryDrawEO.getLotteryDrawId();
				}

				index++;
			}

			freeLotteryDrawList = lotteryDAO.resolveLotteryDrawList(
					aLotteryPeriodId,
					null,
					null,
					null,
					new BCnLotteryDrawState[] { BCnLotteryDrawState.FREE },
					false,
					index,
					20);

		}

		return null;
	}

	/**
	 * Finds free lottery draw
	 *
	 * @param aLotteryPeriodId Identifier of the lottery period
	 * @param aSalesmanEO Identifier of the salesman
	 * @param aSalesmanLotteryStatus salesman lottery status
	 * @param aWinnerCount Number of winners
	 * @param aNoWinnerCount Number of no-winners
	 * @param aSalesmanLotteryPrizeCategoryCountMap Map with already won prize categories
	 * @param aSalesmanTypeLotteryPrizeCategoryCountMap Map with already won prize categories by current salesman type
	 * @param aFreeLotteryDrawEO Tested free lottery draw
	 * @return <code>true</code> if the lottery draw can be used; otherwise <code>false</code>
	 */
	protected abstract BCcLotteryDrawEO findFreeLotteryDraw(
			BCcDataId aLotteryPeriodId,
			BCcSalesmanEO aSalesmanEO,
			BCiSalesmanLotteryStatus aSalesmanLotteryStatus, int aWinnerCount,
			int aNoWinnerCount,
			Map<BCcDataId, Integer> aSalesmanLotteryPrizeCategoryCountMap,
			Map<BCcDataId, Integer> aSalesmanTypeLotteryPrizeCategoryCountMap,
			BCcLotteryDrawEO aFreeLotteryDrawEO);

	@Override
	public Integer resolveMaxWonPrizeCountForSalesmanType(
			BCcDataId aLotteryPrizeCategoryId, BCnSalesmanType aSalesmanType) {

		BCiLotteryDAO lotteryDAO = getDaoManager().getLotteryDAO();
		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = lotteryDAO.getLotteryPrizeCategory(aLotteryPrizeCategoryId, LockMode.NONE);

		return resolveMaxWonPrizeCountForSalesmanType(lotteryPrizeCategoryEO, aSalesmanType);

	}

	/**
	 * Resolves max won prize count for salesman type
	 *
	 * @param aLotteryPrizeCategoryEO prize category EO
	 * @param aSalesmanType salesman type
	 * @return max won prize count
	 */
	protected Integer resolveMaxWonPrizeCountForSalesmanType(
			BCcLotteryPrizeCategoryEO aLotteryPrizeCategoryEO,
			BCnSalesmanType aSalesmanType) {

		if (aSalesmanType == BCnSalesmanType.BUSINESS) {
			return aLotteryPrizeCategoryEO.getBusinessSalesmanPrizeTotalCount();
		}

		return aLotteryPrizeCategoryEO.getPrizeTotalCount();
	}

	/**
	 * Initializes the strategy
	 *
	 * @param aLotteryEO Lottery EO
	 */
	protected abstract void initializeStrategy(BCcLotteryEO aLotteryEO);

	/**
	 * Gets DAO manager
	 *
	 * @return DAO manager
	 */
	protected final BCiDaoManager getDaoManager() {
		return daoManager;
	}

}
