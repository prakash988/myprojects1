package com.bcpraha.prj.sdsc.bl.facade.lottery.slotmachine.report;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryPrizeParameterType;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCiSlotMachineDailyOverviewReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCiSlotMachineDailyOverviewReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCiSlotMachineDrawReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCiSlotMachineDrawReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCiSlotMachinePrizeOverviewReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCiSlotMachineSalesmanReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCiSlotMachineSalesmanReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCigdSlotMachineCommonReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCigdSlotMachineDailyOverviewReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCigdSlotMachineDailyOverviewReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCigdSlotMachineDrawReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCigdSlotMachineDrawReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCigdSlotMachinePrizeOverviewReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCigdSlotMachinePrizeOverviewReportItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCigdSlotMachineSalesmanReportDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.report.BCigdSlotMachineSalesmanReportItemOTO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryDrawEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeCategoryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeParameterDefinitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeParameterDefinitionOptionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcSlotMachineReportTOHelper}
 * </p>
 * <p>
 * Description: Lottery report helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.10.2017 11:38
 */
@Service
public class BCcSlotMachineReportTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiSlotMachineDrawReportItemOTO}
	 *
	 * @param aSlotMachineDrawReportItemOTO TO to fill
	 * @param aLotteryDrawEO lottery draw
	 * @return Filled TO
	 */
	public BCigdSlotMachineDrawReportItemOTO fillSlotMachineDrawReportItemOTO(
			BCigdSlotMachineDrawReportItemOTO aSlotMachineDrawReportItemOTO,
			BCcLotteryDrawEO aLotteryDrawEO) {

		BCcSalesmanEO salesmanEO = aLotteryDrawEO.getSalesman();
		BCcUserEO userEO = salesmanEO.getUser();
		BCcDealerEO dealerEO = salesmanEO.getDealer();
		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = aLotteryDrawEO.getLotteryPrizeCategory();
		BCcLotteryPrizeEO lotteryPrizeEO = aLotteryDrawEO.getLotteryPrize();
		String prizeParams = aLotteryDrawEO.getLotteryPrizeParameterValueCollection().stream()
				.map(e -> {
					BCcLotteryPrizeParameterDefinitionEO lotteryPrizeParameterDefinitionEO = e.getLotteryPrizeParameterDefinition();
					BCnLotteryPrizeParameterType parameterType = lotteryPrizeParameterDefinitionEO.getParameterType();

					String value;
					if (BCnLotteryPrizeParameterType.EDIT.equals(parameterType)) {
						value = e.getValue();
					}
					else if (BCnLotteryPrizeParameterType.OPTION.equals(parameterType)) {
						BCcLotteryPrizeParameterDefinitionOptionEO lotteryPrizeParameterDefinitionOptionEO = e.getLotteryPrizeParameterDefinitionOption();
						value = lotteryPrizeParameterDefinitionOptionEO.getValue();
					}
					else {
						throw new IllegalStateException("Unsupported prize parameter type [" + parameterType + "]");
					}

					return lotteryPrizeParameterDefinitionEO.getParameterName() + ":" + value;
				}).collect(Collectors.joining(";"));

		aSlotMachineDrawReportItemOTO.setFirstName(userEO.getFirstName());
		aSlotMachineDrawReportItemOTO.setLastName(userEO.getLastName());
		aSlotMachineDrawReportItemOTO.setUserPortalId(userEO.getPortalUserId().toString());
		aSlotMachineDrawReportItemOTO.setDealerNumber(dealerEO.getDealerNumber());
		aSlotMachineDrawReportItemOTO.setDealerName(dealerEO.getDealerName());
		aSlotMachineDrawReportItemOTO.setStreet(dealerEO.getStreet());
		aSlotMachineDrawReportItemOTO.setCity(dealerEO.getCity());
		aSlotMachineDrawReportItemOTO.setZip(dealerEO.getZip());
		aSlotMachineDrawReportItemOTO.setDrawDate(aLotteryDrawEO.getDrawDate());
		aSlotMachineDrawReportItemOTO.setPrizeCategoryName(getValueOrNull(
				lotteryPrizeCategoryEO,
				BCcLotteryPrizeCategoryEO::getPrizeCategoryName));
		aSlotMachineDrawReportItemOTO.setPrizeName(getValueOrNull(
				lotteryPrizeEO,
				BCcLotteryPrizeEO::getPrizeName));
		aSlotMachineDrawReportItemOTO.setPrizeComment(getValueOrNull(
				aLotteryDrawEO,
				BCcLotteryDrawEO::getLotteryPrizeComment));
		aSlotMachineDrawReportItemOTO.setPrizeParameter(prizeParams);

		return aSlotMachineDrawReportItemOTO;
	}

	/**
	 * Fills {@link BCiSlotMachineDrawReportDataOTO}
	 *
	 * @param aSlotMachineDrawReportDataOTO TO to fill
	 * @param aSlotMachinePeriodEO slot machine period EO
	 * @param aReportItemList report item list
	 * @return Filled TO
	 */
	public BCigdSlotMachineDrawReportDataOTO fillSlotMachineDrawReportDataOTO(
			BCigdSlotMachineDrawReportDataOTO aSlotMachineDrawReportDataOTO,
			BCcSlotMachinePeriodEO aSlotMachinePeriodEO,
			List<BCiSlotMachineDrawReportItemOTO> aReportItemList) {

		fillSlotMachineCommonReportDataOTO(aSlotMachineDrawReportDataOTO, aSlotMachinePeriodEO, aReportItemList);

		return aSlotMachineDrawReportDataOTO;
	}

	/**
	 * Fills {@link BCiSlotMachinePrizeOverviewReportItemOTO}
	 *
	 * @param aSlotMachinePrizeOverviewReportItemOTO TO to fill
	 * @param aLotteryPrizeEO prize EO
	 * @param aWonLotteryPrizeCategoryCount won prize category count
	 * @param aWonLotteryPrizeCount won prize count
	 * @return Filled TO
	 */
	public BCigdSlotMachinePrizeOverviewReportItemOTO fillSlotMachinePrizeOverviewReportItemOTO(
			BCigdSlotMachinePrizeOverviewReportItemOTO aSlotMachinePrizeOverviewReportItemOTO,
			BCcLotteryPrizeEO aLotteryPrizeEO,
			Integer aWonLotteryPrizeCategoryCount,
			Integer aWonLotteryPrizeCount) {

		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = aLotteryPrizeEO.getLotteryPrizeCategory();
		Integer prizeTotalCount = lotteryPrizeCategoryEO.getPrizeTotalCount();
		Integer prizeCount = aLotteryPrizeEO.getPrizeCount();

		int locAvailablePrizeCategoryCount = BCsCommonUtils.subtractIntegers(prizeTotalCount, aWonLotteryPrizeCategoryCount);
		int availablePrizeCount;
		if (prizeCount != null) {
			availablePrizeCount = BCsCommonUtils.subtractIntegers(prizeCount, aWonLotteryPrizeCount);
		}
		else {
			availablePrizeCount = locAvailablePrizeCategoryCount;
		}
		if (availablePrizeCount > locAvailablePrizeCategoryCount) {
			availablePrizeCount = locAvailablePrizeCategoryCount;
		}

		aSlotMachinePrizeOverviewReportItemOTO.setPrizeCategoryName(lotteryPrizeCategoryEO.getPrizeCategoryName());
		aSlotMachinePrizeOverviewReportItemOTO.setPrizeTotalCount(lotteryPrizeCategoryEO.getPrizeTotalCount());
		aSlotMachinePrizeOverviewReportItemOTO.setWonLotteryPrizeCategoryCount(aWonLotteryPrizeCategoryCount);
		aSlotMachinePrizeOverviewReportItemOTO.setPrizeName(aLotteryPrizeEO.getPrizeName());
		aSlotMachinePrizeOverviewReportItemOTO.setPrizeCount(prizeCount);
		aSlotMachinePrizeOverviewReportItemOTO.setWonLotteryPrizeCount(aWonLotteryPrizeCount);
		aSlotMachinePrizeOverviewReportItemOTO.setAvailablePrizeCount(availablePrizeCount);

		return aSlotMachinePrizeOverviewReportItemOTO;
	}

	/**
	 * Fills {@link BCigdSlotMachinePrizeOverviewReportDataOTO}
	 *
	 * @param aSlotMachineDrawReportDataOTO TO to fill
	 * @param aSlotMachinePeriodEO slot machine period EO
	 * @param aReportItemList report item list
	 * @return Filled TO
	 */
	public BCigdSlotMachinePrizeOverviewReportDataOTO fillSlotMachinePrizeOverviewReportDataOTO(
			BCigdSlotMachinePrizeOverviewReportDataOTO aSlotMachineDrawReportDataOTO,
			BCcSlotMachinePeriodEO aSlotMachinePeriodEO,
			List<BCiSlotMachinePrizeOverviewReportItemOTO> aReportItemList) {

		fillSlotMachineCommonReportDataOTO(aSlotMachineDrawReportDataOTO, aSlotMachinePeriodEO, aReportItemList);

		return aSlotMachineDrawReportDataOTO;
	}

	/**
	 * Fills {@link BCiSlotMachineDailyOverviewReportItemOTO}
	 *
	 * @param aSlotMachineDailyOverviewReportItemOTO TO to fill
	 * @param aDate date
	 * @param aSalesmanWithAcceptedAgreementCount report data value
	 * @param aLoggedSalesmanCount report data value
	 * @param aSalesmanWithRegisteredCarsCount report data value
	 * @param aRegisteredCarCount report data value
	 * @param aPlayingSalesmanCount report data value
	 * @param aTotalLotteryDrawCount report data value
	 * @param aLotteryDrawCount report data value
	 * @param aUsedLotteryCoinCount report data value
	 * @param aUsedExtraLotteryCoinCount report data value
	 * @param aFreePlayLotteryDrawCount report data value
	 * @param aWinnerLotteryDrawCount report data value
	 * @param aNoWinnerLotteryDrawCount report data value
	 * @param aRemainingLotteryDrawCount report data value
	 * @param aRemainingFreePlayCount report data value
	 * @param aRemainingLotteryPrizeCount report data value
	 * @param aRemainingCoinCount remaining coin count
	 * @param aDayCount report data value
	 * @param aRemainingDayCount report data value
	 * @return Filled TO
	 */
	public BCigdSlotMachineDailyOverviewReportItemOTO fillSlotMachineDailyOverviewReportItemOTO(
			BCigdSlotMachineDailyOverviewReportItemOTO aSlotMachineDailyOverviewReportItemOTO,
			Date aDate,
			Long aSalesmanWithAcceptedAgreementCount,
			Long aLoggedSalesmanCount,
			Long aSalesmanWithRegisteredCarsCount,
			Long aRegisteredCarCount,
			Integer aPlayingSalesmanCount,
			Integer aTotalLotteryDrawCount,
			Integer aLotteryDrawCount,
			Integer aUsedLotteryCoinCount,
			Integer aUsedExtraLotteryCoinCount,
			Integer aFreePlayLotteryDrawCount,
			Integer aWinnerLotteryDrawCount,
			Integer aNoWinnerLotteryDrawCount,
			Integer aRemainingLotteryDrawCount,
			Integer aRemainingFreePlayCount,
			Integer aRemainingLotteryPrizeCount,
			Integer aRemainingCoinCount,
			Integer aDayCount,
			Integer aRemainingDayCount) {

		Integer averageLotteryDrawsPerDay = BCsCommonUtils.subtractIntegers(aTotalLotteryDrawCount, aRemainingLotteryDrawCount) / aDayCount;
		Integer lotteryDrawsPerDayDelta = BCsCommonUtils.subtractIntegers(aLotteryDrawCount, averageLotteryDrawsPerDay);
		Integer averageRemainingLotteryDrawsPerDay = aRemainingDayCount == 0 ? 0 : aRemainingLotteryDrawCount / aRemainingDayCount;
		Integer remainingLotteryDrawsPerDayDelta = aRemainingLotteryDrawCount - (aRemainingDayCount * averageLotteryDrawsPerDay);

		aSlotMachineDailyOverviewReportItemOTO.setDate(aDate);
		aSlotMachineDailyOverviewReportItemOTO.setSalesmanWithAcceptedAgreementCount(BCsCommonUtils.coalesce(
				aSalesmanWithAcceptedAgreementCount,
				0L).intValue());
		aSlotMachineDailyOverviewReportItemOTO.setLoggedSalesmanCount(BCsCommonUtils.coalesce(aLoggedSalesmanCount, 0L).intValue());
		aSlotMachineDailyOverviewReportItemOTO.setSalesmanWithRegisteredCarsCount(BCsCommonUtils.coalesce(
				aSalesmanWithRegisteredCarsCount,
				0L).intValue());
		aSlotMachineDailyOverviewReportItemOTO.setRegisteredCarCount(BCsCommonUtils.coalesce(aRegisteredCarCount, 0L).intValue());
		aSlotMachineDailyOverviewReportItemOTO.setPlayingSalesmanCount(aPlayingSalesmanCount);
		aSlotMachineDailyOverviewReportItemOTO.setLotteryDrawCount(aLotteryDrawCount);
		aSlotMachineDailyOverviewReportItemOTO.setUsedLotteryCoinCount(aUsedLotteryCoinCount);
		aSlotMachineDailyOverviewReportItemOTO.setUsedExtraLotteryCoinCount(aUsedExtraLotteryCoinCount);
		aSlotMachineDailyOverviewReportItemOTO.setFreePlayLotteryDrawCount(aFreePlayLotteryDrawCount);
		aSlotMachineDailyOverviewReportItemOTO.setWinnerLotteryDrawCount(aWinnerLotteryDrawCount);
		aSlotMachineDailyOverviewReportItemOTO.setNoWinnerLotteryDrawCount(aNoWinnerLotteryDrawCount);
		aSlotMachineDailyOverviewReportItemOTO.setRemainingLotteryDrawCount(aRemainingLotteryDrawCount);
		aSlotMachineDailyOverviewReportItemOTO.setRemainingFreePlayCount(aRemainingFreePlayCount);
		aSlotMachineDailyOverviewReportItemOTO.setRemainingLotteryPrizeCount(aRemainingLotteryPrizeCount);
		aSlotMachineDailyOverviewReportItemOTO.setDayCount(aDayCount);
		aSlotMachineDailyOverviewReportItemOTO.setAverageLotteryDrawsPerDay(averageLotteryDrawsPerDay);
		aSlotMachineDailyOverviewReportItemOTO.setLotteryDrawsPerDayDelta(lotteryDrawsPerDayDelta);
		aSlotMachineDailyOverviewReportItemOTO.setRemainingCoinCount(aRemainingCoinCount);
		aSlotMachineDailyOverviewReportItemOTO.setRemainingDayCount(aRemainingDayCount);
		aSlotMachineDailyOverviewReportItemOTO.setAverageRemainingLotteryDrawsPerDay(averageRemainingLotteryDrawsPerDay);
		aSlotMachineDailyOverviewReportItemOTO.setRemainingLotteryDrawsDelta(remainingLotteryDrawsPerDayDelta);

		return aSlotMachineDailyOverviewReportItemOTO;
	}

	/**
	 * Fills {@link BCiSlotMachineDailyOverviewReportDataOTO}
	 *
	 * @param aSlotMachineDailyOverviewReportDataOTO TO to fill
	 * @param aSlotMachinePeriodEO slot machine period EO
	 * @param aReportItemList report item list
	 * @return Filled TO
	 */
	public BCigdSlotMachineDailyOverviewReportDataOTO fillSlotMachineDailyOverviewReportDataOTO(
			BCigdSlotMachineDailyOverviewReportDataOTO aSlotMachineDailyOverviewReportDataOTO,
			BCcSlotMachinePeriodEO aSlotMachinePeriodEO,
			List<BCiSlotMachineDailyOverviewReportItemOTO> aReportItemList) {

		fillSlotMachineCommonReportDataOTO(aSlotMachineDailyOverviewReportDataOTO, aSlotMachinePeriodEO, aReportItemList);

		return aSlotMachineDailyOverviewReportDataOTO;
	}

	/**
	 * Fills {@link BCiSlotMachineSalesmanReportItemOTO}
	 *
	 * @param aSlotMachineSalesmanReportItemOTO TO to fill
	 * @param aSalesmanEO salesman EO
	 * @param aCoinCount coin count
	 * @param aUsedCoinCount used coin count
	 * @param aAvailableCoinCount available coin count
	 * @return Filled TO
	 */
	public BCigdSlotMachineSalesmanReportItemOTO fillSlotMachineSalesmanReportItemOTO(
			BCigdSlotMachineSalesmanReportItemOTO aSlotMachineSalesmanReportItemOTO,
			BCcSalesmanEO aSalesmanEO,
			Integer aCoinCount,
			Integer aUsedCoinCount,
			Integer aAvailableCoinCount) {

		BCcUserEO userEO = aSalesmanEO.getUser();
		BCcDealerEO dealerEO = aSalesmanEO.getDealer();

		aSlotMachineSalesmanReportItemOTO.setPortalUserId(userEO.getPortalUserId());
		aSlotMachineSalesmanReportItemOTO.setFirstName(userEO.getFirstName());
		aSlotMachineSalesmanReportItemOTO.setLastName(userEO.getLastName());
		aSlotMachineSalesmanReportItemOTO.setEmail(userEO.getSalesCompetitionEmail());

		aSlotMachineSalesmanReportItemOTO.setDealerNumber(dealerEO == null ? null : dealerEO.getDealerNumber());
		aSlotMachineSalesmanReportItemOTO.setDealerName(dealerEO == null ? null : dealerEO.getDealerName());
		aSlotMachineSalesmanReportItemOTO.setStreet(dealerEO == null ? null : dealerEO.getStreet());
		aSlotMachineSalesmanReportItemOTO.setCity(dealerEO == null ? null : dealerEO.getCity());
		aSlotMachineSalesmanReportItemOTO.setZip(dealerEO == null ? null : dealerEO.getZip());

		aSlotMachineSalesmanReportItemOTO.setLotteryCoinCount(aCoinCount);
		aSlotMachineSalesmanReportItemOTO.setUsedLotteryCoinCount(aUsedCoinCount);
		aSlotMachineSalesmanReportItemOTO.setAvailableLotteryCoinCount(aAvailableCoinCount);

		return aSlotMachineSalesmanReportItemOTO;
	}

	/**
	 * Fills {@link BCiSlotMachineSalesmanReportDataOTO}
	 *
	 * @param aSlotMachineSalesmanReportDataOTO TO to fill
	 * @param aSlotMachinePeriodEO slot machine period EO
	 * @param aSlotMachineSalesmanReportItemList report item list
	 * @return filled TO
	 */
	public BCigdSlotMachineSalesmanReportDataOTO fillSlotMachineSalesmanReportDataOTO(
			BCigdSlotMachineSalesmanReportDataOTO aSlotMachineSalesmanReportDataOTO,
			BCcSlotMachinePeriodEO aSlotMachinePeriodEO,
			List<BCiSlotMachineSalesmanReportItemOTO> aSlotMachineSalesmanReportItemList) {

		fillSlotMachineCommonReportDataOTO(
				aSlotMachineSalesmanReportDataOTO,
				aSlotMachinePeriodEO,
				aSlotMachineSalesmanReportItemList);

		return aSlotMachineSalesmanReportDataOTO;
	}

	/**
	 * Fills {@link BCigdSlotMachineCommonReportDataOTO}
	 *
	 * @param <T> the type of the report item data
	 * @param aSlotMachinePrizeCommonReportDataOTO TO to fill
	 * @param aSlotMachinePeriodEO slot machine period EO
	 * @param aReportItemList report item list
	 * @return Filled TO
	 */
	public <T extends BCiOutputDataObject> BCigdSlotMachineCommonReportDataOTO<T> fillSlotMachineCommonReportDataOTO(
			BCigdSlotMachineCommonReportDataOTO<T> aSlotMachinePrizeCommonReportDataOTO,
			BCcSlotMachinePeriodEO aSlotMachinePeriodEO,
			List<T> aReportItemList) {

		BCcSalesCompetitionEO competitionEO = aSlotMachinePeriodEO.getLotteryPeriod().getLottery().getLotterySaleEvaluationGroupCollection().stream()
				.findFirst()
				.map(e -> e.getSaleEvaluationGroup().getSalesCompetition())
				.orElseThrow(() -> new IllegalStateException("Invalid slot machine period"));

		aSlotMachinePrizeCommonReportDataOTO.setCompetitionName(competitionEO.getCompetitionName());
		aSlotMachinePrizeCommonReportDataOTO.setSlotMachinePeriodName(aSlotMachinePeriodEO.getLotteryPeriod().getLotteryPeriodName());
		aSlotMachinePrizeCommonReportDataOTO.setReportItemList(aReportItemList);

		return aSlotMachinePrizeCommonReportDataOTO;
	}

}
