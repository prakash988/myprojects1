package com.bcpraha.prj.sdsc.bl.core.competition.provider.club2021;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.BCcSalesCompetitionCommonLotteryNoWinnerDrawStrategy;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.slotmachine.BCcSalesCompetitionSlotMachineLotteryDefaultDrawStrategy;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.slotmachine.BCcSalesCompetitionSlotMachineLotteryProvider;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionClub2021SlotMachineLotteryProvider}
 * </p>
 * <p>
 * Description: Sales competition "Club 2021" slot machine lottery provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 1/25/2022 10:21 AM
 */
@Component(BCcSalesCompetitionClub2021SlotMachineLotteryProvider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionClub2021SlotMachineLotteryProvider extends BCcSalesCompetitionSlotMachineLotteryProvider {

	public static final String BEAN_NAME = "salesCompetitionClub2021SlotMachineLotteryProvider";
	public static final String LOTTERY_CODE = "C2021_SML";

	private static final Set<String> EXTRA_DRAW_PRIZE_ACTION_CODE_SET = Stream.of("C2021_SML_EXTRA_DRAW_R", "C2021_SML_EXTRA_DRAW_W").collect(
			Collectors.toSet());

	/**
	 * Constructs {@link BCcSalesCompetitionClub2021SlotMachineLotteryProvider}
	 *
	 * @param aLotterySaleEvaluationGroupId Identifier of the lottery sale evaluation group
	 */
	public BCcSalesCompetitionClub2021SlotMachineLotteryProvider(BCcDataId aLotterySaleEvaluationGroupId) {
		super(aLotterySaleEvaluationGroupId);
	}

	@Override
	protected String getDefaultLotteryDrawStrategyCode() {
		return BCcSalesCompetitionSlotMachineLotteryDefaultDrawStrategy.LOTTERY_DRAW_STRATEGY_CODE;
	}

	@Override
	protected Set<String> getSupportedExtraDrawPrizeActionCodeSet() {
		return EXTRA_DRAW_PRIZE_ACTION_CODE_SET;
	}

	@Override
	protected boolean evaluateLotteryValidity(BCcSaleRegistrationEO aSaleRegistrationEO) {
		return true;
	}

	@Override
	protected Integer resolveCoins(BCcSaleRegistrationEO aSaleRegistrationEO, Integer aSaleRegistrationCoins) {
		return 1;
	}

	@Override
	protected void registerLotteryDrawStrategies() {
		super.registerLotteryDrawStrategies();

		registerLotteryDrawStrategy(
				BCcSalesCompetitionSlotMachineLotteryDefaultDrawStrategy.LOTTERY_DRAW_STRATEGY_CODE,
				BCcSalesCompetitionSlotMachineLotteryDefaultDrawStrategy.BEAN_NAME);

		registerLotteryDrawStrategy(
				BCcSalesCompetitionCommonLotteryNoWinnerDrawStrategy.LOTTERY_DRAW_STRATEGY_CODE,
				BCcSalesCompetitionCommonLotteryNoWinnerDrawStrategy.BEAN_NAME);
	}
}
