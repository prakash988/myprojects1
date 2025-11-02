package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.report;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang3.ArrayUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCnDateMeaning;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryDrawState;
import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiCompetitionProviders;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiSalesCompetitionProvider;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCcgdSlotMachineDailyOverviewReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCcgdSlotMachineDailyOverviewReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCcgdSlotMachineDrawReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCcgdSlotMachineDrawReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCcgdSlotMachinePrizeOverviewReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCcgdSlotMachinePrizeOverviewReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCcgdSlotMachineSalesmanReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCcgdSlotMachineSalesmanReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCiSlotMachineDailyOverviewReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCiSlotMachineDailyOverviewReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCiSlotMachineDrawReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCiSlotMachineDrawReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCiSlotMachinePrizeOverviewReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCiSlotMachinePrizeOverviewReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCiSlotMachineSalesmanReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCiSlotMachineSalesmanReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCigdSlotMachineSalesmanReportDataOTO;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiLotteryDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiSlotMachineDAO;
import com.bcpraha.prj.sdsc.dal.dao.participation.BCiParticipationDAO;
import com.bcpraha.prj.sdsc.dal.dao.sale.BCiSaleRegistrationDAO;
import com.bcpraha.prj.sdsc.dal.dao.salesman.BCiSalesmanDAO;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesmanGroupDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryDrawEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeCategoryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotterySaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;

/**
 * <p>
 * Title: {@link BCcSlotMachineReportTOResolver}
 * </p>
 * <p>
 * Description: Lottery Report TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.10.2017 11:34
 */
@Service
public class BCcSlotMachineReportTOResolver extends BCcCommonTOResolver implements BCiSlotMachineReportTOResolver {

	@Autowired
	private BCiCompetitionProviders competitionProviders;

	@Autowired
	private BCcSlotMachineReportTOHelper slotMachineReportTOHelper;

	@Override
	public BCiSlotMachineDrawReportDataOTO getSlotMachineDrawReportData(BCcDataId aSlotMachinePeriodId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();

		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(aSlotMachinePeriodId, LockMode.NONE);
		BCcLotteryPeriodEO lotteryPeriodEO = slotMachinePeriodEO.getLotteryPeriod();

		List<BCcLotteryDrawEO> lotteryDrawList = lotteryDAO.resolveLotteryDrawList(
				lotteryPeriodEO.getLotteryPeriodId(),
				null,
				null,
				null,
				new BCnLotteryDrawState[] { BCnLotteryDrawState.DRAWN },
				true,
				null,
				null);

		List<BCiSlotMachineDrawReportItemOTO> reportItemList = lotteryDrawList.stream()
				.map(e -> slotMachineReportTOHelper.fillSlotMachineDrawReportItemOTO(new BCcgdSlotMachineDrawReportItemOTO(), e))
				.collect(Collectors.toList());

		BCiSlotMachineDrawReportDataOTO slotMachineDrawReportDataOTO = slotMachineReportTOHelper.fillSlotMachineDrawReportDataOTO(
				new BCcgdSlotMachineDrawReportDataOTO(),
				slotMachinePeriodEO,
				reportItemList);

		return slotMachineDrawReportDataOTO;
	}

	@Override
	public BCiSlotMachinePrizeOverviewReportDataOTO getSlotMachinePrizeOverviewReportData(BCcDataId aSlotMachinePeriodId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();

		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(aSlotMachinePeriodId, LockMode.NONE);
		BCcLotteryPeriodEO locLotteryPeriodEO = slotMachinePeriodEO.getLotteryPeriod();
		Collection<BCcLotteryPrizeCategoryEO> lotteryPrizeCategoryCollection = locLotteryPeriodEO.getLotteryPrizeCategoryCollection();

		Map<BCcDataId, Integer> wonLotteryPrizeCategoryCountMap = lotteryDAO.resolveLotteryPrizeCategoryCountMap(
				aSlotMachinePeriodId,
				null,
				null, new BCnLotteryDrawState[] {
						BCnLotteryDrawState.DRAWN
				},
				null,
				null, null);
		Map<BCcDataId, Integer> wonLotteryPrizeCountMap = lotteryDAO.resolveLotteryPrizeCountMap(
				aSlotMachinePeriodId,
				null,
				null,
				new BCnLotteryDrawState[] {
						BCnLotteryDrawState.DRAWN
				});

		List<BCiSlotMachinePrizeOverviewReportItemOTO> reportDataList = new ArrayList<>();
		for (BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO : lotteryPrizeCategoryCollection) {
			Integer wonLotteryPrizeCategoryCount = wonLotteryPrizeCategoryCountMap.get(lotteryPrizeCategoryEO.getLotteryPrizeCategoryId());

			Collection<BCcLotteryPrizeEO> lotteryPrizeCollection = lotteryPrizeCategoryEO.getLotteryPrizeCollection();
			for (BCcLotteryPrizeEO lotteryPrizeEO : lotteryPrizeCollection) {
				Integer wonLotteryPrizeCount = wonLotteryPrizeCountMap.get(lotteryPrizeEO.getLotteryPrizeId());

				reportDataList.add(slotMachineReportTOHelper.fillSlotMachinePrizeOverviewReportItemOTO(
						new BCcgdSlotMachinePrizeOverviewReportItemOTO(),
						lotteryPrizeEO,
						wonLotteryPrizeCategoryCount,
						wonLotteryPrizeCount));
			}
		}

		BCiSlotMachinePrizeOverviewReportDataOTO slotMachinePrizeOverviewReportDataOTO = slotMachineReportTOHelper.fillSlotMachinePrizeOverviewReportDataOTO(
				new BCcgdSlotMachinePrizeOverviewReportDataOTO(),
				slotMachinePeriodEO,
				reportDataList);

		return slotMachinePrizeOverviewReportDataOTO;
	}

	@Override
	public BCiSlotMachineDailyOverviewReportDataOTO getSlotMachineDailyOverviewReportData(
			BCiSessionUser aSessionUser,
			BCcDataId aSlotMachinePeriodId) {

		BCiDaoManager locDaoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = locDaoManager.getLotteryDAO();
		BCiSlotMachineDAO slotMachineDAO = locDaoManager.getSlotMachineDAO();

		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(aSlotMachinePeriodId, LockMode.NONE);
		BCcLotteryPeriodEO lotteryPeriodEO = slotMachinePeriodEO.getLotteryPeriod();

		BCcLotterySaleEvaluationGroupEO lotterySaleEvaluationGroupEO = lotteryPeriodEO.getLottery().getLotterySaleEvaluationGroupCollection().stream().findAny().orElseThrow(
				() -> new IllegalStateException(
						"No evaluation group for lottery"));
		BCiSalesCompetitionProvider provider = competitionProviders.getProvider(lotterySaleEvaluationGroupEO.getSaleEvaluationGroup().getSalesCompetitionId());

		int totalLotteryDrawCount = 0;
		int totalLotteryPrizeCount = 0;
		int totalFreePlayPrizeCount = 0;
		if (lotteryPeriodEO.getNoPrizeCount() != null) {
			totalLotteryDrawCount = totalLotteryDrawCount + lotteryPeriodEO.getNoPrizeCount();
		}

		Collection<BCcLotteryPrizeCategoryEO> lotteryPrizeCategoryCollection = lotteryPeriodEO.getLotteryPrizeCategoryCollection();
		for (BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO : lotteryPrizeCategoryCollection) {
			Integer prizeTotalCount = lotteryPrizeCategoryEO.getPrizeTotalCount();

			if (prizeTotalCount != null) {
				totalLotteryDrawCount = totalLotteryDrawCount + prizeTotalCount;
				totalLotteryPrizeCount = totalLotteryPrizeCount + prizeTotalCount;

				if (lotteryPrizeCategoryEO.isExtraDrawPrize()) {
					totalFreePlayPrizeCount = totalFreePlayPrizeCount + prizeTotalCount;
				}
			}

		}

		totalLotteryPrizeCount = totalLotteryPrizeCount - totalFreePlayPrizeCount;
		int remainingLotteryDrawCount = totalLotteryDrawCount;
		int remainingLotteryPrizeCount = totalLotteryPrizeCount;
		int remainingFreePlayPrizeCount = totalFreePlayPrizeCount;

		Date lotteryStartDate;
		Date lotteryEndDate = lotteryPeriodEO.getValidUntil();

		/* Resolve all lottery draws */
		List<BCcLotteryDrawEO> lotteryDrawList = lotteryDAO.resolveLotteryDrawList(
				lotteryPeriodEO.getLotteryPeriodId(),
				null,
				null,
				null,
				new BCnLotteryDrawState[] {
						BCnLotteryDrawState.DRAWN
				},
				true,
				null,
				null);

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());

		Date lastDrawDate = null;
		Date lastGeneratedDrawDate = null;

		Set<BCcSalesmanEO> dailyPlayingSalesmanSet = new HashSet<>();
		int dailyLotteryDrawCount = 0;
		int dailyFreePlayPrizeCount = 0;
		int dailyNoWinnerCount = 0;
		int dailyUsedExtraLotteryCoinCount = 0;
		int totalLotteryDays = 0;
		int lotteryPastDays = 0;

		List<BCiSlotMachineDailyOverviewReportItemOTO> reportDataList = new ArrayList<>();

		for (BCcLotteryDrawEO lotteryDrawEO : lotteryDrawList) {
			Date drawDate = lotteryDrawEO.getDrawDate();
			drawDate = BCsDateTimeUtils.resolveEndOfDate(
					drawDate,
					BCnDateMeaning.YEAR_WITH_MONTH_AND_DAY,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());

			if (lastDrawDate == null) {
				lastDrawDate = drawDate;
				lotteryStartDate = drawDate;

				totalLotteryDays = resolveDayCount(aSessionUser, lotteryStartDate, lotteryEndDate, true, true);
				lotteryPastDays = 0;
			}

			if (!BCsObjectUtils.objectsEqual(lastDrawDate, drawDate)) {
				int playingSalesmanCount = dailyPlayingSalesmanSet.size();

				if (lastGeneratedDrawDate != null) {
					int missingPastDays = resolveDayCount(aSessionUser, lastGeneratedDrawDate, lastDrawDate, false, false);
					lotteryPastDays = lotteryPastDays + missingPastDays;
				}

				calendar.setTime(lastDrawDate);
				int dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
				if (dayOfWeek == Calendar.SUNDAY) {
					totalLotteryDays++;
				}
				lotteryPastDays++;

				Integer availableLotteryCoinsCount = provider.resolveAvailableLotteryCoinCount(
						lotterySaleEvaluationGroupEO.getLotterySaleEvaluationGroupId(),
						aSlotMachinePeriodId,
						lastDrawDate);

				BCiSlotMachineDailyOverviewReportItemOTO reportData = resolveSlotMachineDailyOverviewReportItem(
						aSessionUser,
						lastDrawDate,
						playingSalesmanCount,
						dailyLotteryDrawCount,
						dailyUsedExtraLotteryCoinCount,
						dailyFreePlayPrizeCount,
						dailyNoWinnerCount,
						totalLotteryDrawCount,
						remainingLotteryDrawCount,
						remainingFreePlayPrizeCount,
						remainingLotteryPrizeCount,
						BCsCommonUtils.coalesce(availableLotteryCoinsCount, 0),
						lotteryPastDays,
						totalLotteryDays - lotteryPastDays);
				reportDataList.add(reportData);

				dailyPlayingSalesmanSet.clear();
				dailyLotteryDrawCount = 0;
				dailyNoWinnerCount = 0;
				dailyFreePlayPrizeCount = 0;
				dailyUsedExtraLotteryCoinCount = 0;

				lastGeneratedDrawDate = lastDrawDate;
			}

			dailyPlayingSalesmanSet.add(lotteryDrawEO.getSalesman());
			dailyLotteryDrawCount++;
			remainingLotteryDrawCount--;
			if (lotteryDrawEO.isNoPrize()) {
				dailyNoWinnerCount++;
			}
			else {
				BCcLotteryPrizeEO lotteryPrizeEO = lotteryDrawEO.getLotteryPrize();
				BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = lotteryPrizeEO.getLotteryPrizeCategory();
				if (lotteryPrizeCategoryEO.isExtraDrawPrize()) {
					dailyFreePlayPrizeCount++;
					remainingFreePlayPrizeCount--;
				}
				else {
					remainingLotteryPrizeCount--;
				}
			}
			if (lotteryDrawEO.getUsedExtraCoins() > 0) {
				dailyUsedExtraLotteryCoinCount++;
			}

			lastDrawDate = drawDate;
		}

		if (!lotteryDrawList.isEmpty()) {
			int playingSalesmanCount = dailyPlayingSalesmanSet.size();

			if (lastGeneratedDrawDate != null) {
				int missingPastDays = resolveDayCount(aSessionUser, lastGeneratedDrawDate, lastDrawDate, false, false);
				lotteryPastDays = lotteryPastDays + missingPastDays;
			}

			calendar.setTime(lastDrawDate);
			int locDayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
			if (locDayOfWeek == Calendar.SUNDAY) {
				totalLotteryDays++;
			}
			lotteryPastDays++;

			Integer availableLotteryCoinsCount = provider.resolveAvailableLotteryCoinCount(
					lotterySaleEvaluationGroupEO.getLotterySaleEvaluationGroupId(),
					aSlotMachinePeriodId,
					lastDrawDate);

			BCiSlotMachineDailyOverviewReportItemOTO reportData = resolveSlotMachineDailyOverviewReportItem(
					aSessionUser,
					lastDrawDate,
					playingSalesmanCount,
					dailyLotteryDrawCount,
					dailyUsedExtraLotteryCoinCount,
					dailyFreePlayPrizeCount,
					dailyNoWinnerCount,
					totalLotteryDrawCount,
					remainingLotteryDrawCount,
					remainingFreePlayPrizeCount,
					remainingLotteryPrizeCount,
					BCsCommonUtils.coalesce(availableLotteryCoinsCount, 0),
					lotteryPastDays,
					totalLotteryDays - lotteryPastDays);
			reportDataList.add(reportData);
		}

		BCiSlotMachineDailyOverviewReportDataOTO slotMachineDailyOverviewReportDataOTO = slotMachineReportTOHelper.fillSlotMachineDailyOverviewReportDataOTO(
				new BCcgdSlotMachineDailyOverviewReportDataOTO(),
				slotMachinePeriodEO,
				reportDataList);

		return slotMachineDailyOverviewReportDataOTO;
	}

	/**
	 * Resolves duration in days
	 *
	 * @param aStartDate Start date
	 * @param aEndDate End date
	 * @return duration in days
	 */
	private int resolveDayCount(
			BCiSessionUser aSessionUser,
			Date aStartDate,
			Date aEndDate,
			boolean aIncludeStartDate,
			boolean aIncludeEndDate) {

		Date startDate = BCsDateTimeUtils.resolveStartOfDate(
				aStartDate,
				BCnDateMeaning.YEAR_WITH_MONTH_AND_DAY,
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());
		if (!aIncludeStartDate) {
			startDate = BCsDateTimeUtils.add(startDate, BCsDateTimeUtils.MILLISECONDS_PER_DAY);
		}
		Date endDate = BCsDateTimeUtils.resolveEndOfDate(
				aEndDate,
				BCnDateMeaning.YEAR_WITH_MONTH_AND_DAY,
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());
		if (!aIncludeEndDate) {
			endDate = BCsDateTimeUtils.add(endDate, -BCsDateTimeUtils.MILLISECONDS_PER_DAY);
		}

		int days = 0;
		Date date = startDate;

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());

		while (date.before(endDate)) {
			calendar.setTime(date);
			int dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
			if (dayOfWeek != Calendar.SUNDAY) {
				days++;
			}

			date = BCsDateTimeUtils.add(date, BCsDateTimeUtils.MILLISECONDS_PER_DAY);
		}

		return days;
	}

	private BCiSlotMachineDailyOverviewReportItemOTO resolveSlotMachineDailyOverviewReportItem(
			BCiSessionUser aSessionUser,
			Date aDate,
			int aPlayingSalesmanCount,
			int aLotteryDrawCount,
			int aUsedExtraLotteryCoinCount,
			int aFreePlayCount,
			int aNoWinnerCount,
			int aTotalLotteryDrawCount,
			int aRemainingLotteryDrawCount,
			int aRemainingFreePlayCount,
			int aRemainingLotteryPrizeCount,
			int aRemainingCoinCount,
			int aDayCount,
			int aRemainingDayCount) {

		/* Initialization of supportive services */
		BCiDaoManager daoManager = getDaoManager();
		BCiSaleRegistrationDAO saleRegistrationDAO = daoManager.getSaleRegistrationDAO();
		BCiParticipationDAO participationDAO = daoManager.getParticipationDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		Date startDate = BCsDateTimeUtils.resolveStartOfDate(
				aDate,
				BCnDateMeaning.YEAR_WITH_MONTH_AND_DAY,
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());
		Date endDate = BCsDateTimeUtils.resolveEndOfDate(
				aDate,
				BCnDateMeaning.YEAR_WITH_MONTH_AND_DAY,
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());

		Long salesmanWithAcceptedAgreementCount = participationDAO.getLastAcceptedAgreementUserCount(
				aSessionUser.getCurrentDepartmentId(),
				true,
				null,
				null,
				endDate,
				null,
				null);

		Long saleRegistrationCount = saleRegistrationDAO.getSaleRegistrationCount(
				aSessionUser.getCurrentDepartmentId(),
				null,
				null,
				startDate,
				endDate,
				null,
				null,
				false,
				null,
				null,
				null,
				null,
				null,
				null);
		Long salesmanSaleRegistrationCount = saleRegistrationDAO.getSaleRegistrationSalesmanCount(
				aSessionUser.getCurrentDepartmentId(),
				null,
				null,
				startDate,
				endDate,
				null,
				null,
				false);

		Long loggedSalesmanCount = systemDAO.getLoggedUserCount(
				aSessionUser.getCurrentDepartmentId(),
				BCnApplicationModule.SALESMAN,
				startDate,
				endDate,
				true);

		BCiSlotMachineDailyOverviewReportItemOTO slotMachineDailyOverviewReportItemOTO = slotMachineReportTOHelper.fillSlotMachineDailyOverviewReportItemOTO(
				new BCcgdSlotMachineDailyOverviewReportItemOTO(),
				aDate,
				salesmanWithAcceptedAgreementCount,
				loggedSalesmanCount,
				salesmanSaleRegistrationCount,
				saleRegistrationCount,
				aPlayingSalesmanCount,
				aTotalLotteryDrawCount,
				aLotteryDrawCount,
				aLotteryDrawCount - aUsedExtraLotteryCoinCount,
				aUsedExtraLotteryCoinCount,
				aFreePlayCount,
				aLotteryDrawCount - aNoWinnerCount - aFreePlayCount,
				aNoWinnerCount,
				aRemainingLotteryDrawCount,
				aRemainingFreePlayCount,
				aRemainingLotteryPrizeCount,
				aRemainingCoinCount,
				aDayCount,
				aRemainingDayCount);

		return slotMachineDailyOverviewReportItemOTO;
	}

	@Override
	public BCiSlotMachineSalesmanReportDataOTO getSlotMachineSalesmanReportData(
			BCiSessionUser aSessionUser, BCcDataId aSlotMachinePeriodId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiLotteryDAO lotteryDAO = daoManager.getLotteryDAO();
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();
		BCiSlotMachineDAO slotMachineDAO = daoManager.getSlotMachineDAO();

		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(aSlotMachinePeriodId, LockMode.NONE);
		BCcLotteryPeriodEO lotteryPeriodEO = slotMachinePeriodEO.getLotteryPeriod();
		BCcLotteryEO lotteryEO = lotteryPeriodEO.getLottery();

		BCcLotterySaleEvaluationGroupEO lotterySaleEvaluationGroupEO = lotteryEO.getLotterySaleEvaluationGroupCollection().stream().findAny().orElseThrow(
				() -> new IllegalStateException(
						"No evaluation group for lottery"));
		BCiSalesCompetitionProvider provider = competitionProviders.getProvider(lotterySaleEvaluationGroupEO.getSaleEvaluationGroup().getSalesCompetitionId());

		Set<BCcDataId> salesmanGroupDefinitionIdSet = lotteryEO.getLotterySaleEvaluationGroupCollection().stream()
				.flatMap(e -> e.getSaleEvaluationGroup().getSalesmanGroupDefinitionCollection().stream().map(BCcSalesmanGroupDefinitionEO::getSalesmanGroupDefinitionId))
				.collect(Collectors.toSet());

		Set<BCcDataId> notAvailableLotterySalesmanIdSet = provider.resolveCurrentlyNotAvailableLotterySalesmanIdSet(
				lotterySaleEvaluationGroupEO.getLotterySaleEvaluationGroupId(),
				aSlotMachinePeriodId,
				BCsDateTimeUtils.createCurrentDate());

		List<BCcSalesmanEO> salesmanList = salesmanDAO.getSalesmanList(
				null,
				ArrayUtils.toArray(BCnUserState.ACTIVE),
				null,
				null,
				salesmanGroupDefinitionIdSet);
		Map<BCcDataId, Integer> usedCoinCountMap = lotteryDAO.resolveSalesmanUsedCoinCountMap(lotteryEO.getLotteryId());
		Map<BCcDataId, Integer> lotteryEvaluationCoinCountMap = lotteryDAO.resolveSalesmanLotteryEvaluationCoinCountMap(lotteryEO.getLotteryId());

		List<BCiSlotMachineSalesmanReportItemOTO> reportItemList = salesmanList.stream().map(e -> {

			BCcDataId salesmanId = e.getSalesmanId();

			Integer coinCount = lotteryEvaluationCoinCountMap.getOrDefault(salesmanId, 0);
			Integer usedCoinCount = usedCoinCountMap.getOrDefault(salesmanId, 0);

			boolean isAvailableSalesman = !notAvailableLotterySalesmanIdSet.contains(salesmanId);

			Integer availableCoinCount = isAvailableSalesman ? BCsCommonUtils.subtractIntegers(coinCount, usedCoinCount) : 0;

			return slotMachineReportTOHelper.fillSlotMachineSalesmanReportItemOTO(
					new BCcgdSlotMachineSalesmanReportItemOTO(),
					e,
					coinCount,
					usedCoinCount,
					availableCoinCount);

		}).collect(Collectors.toList());

		BCigdSlotMachineSalesmanReportDataOTO slotMachineSalesmanReportDataOTO = slotMachineReportTOHelper.fillSlotMachineSalesmanReportDataOTO(
				new BCcgdSlotMachineSalesmanReportDataOTO(),
				slotMachinePeriodEO,
				reportItemList);

		return slotMachineSalesmanReportDataOTO;
	}
}
