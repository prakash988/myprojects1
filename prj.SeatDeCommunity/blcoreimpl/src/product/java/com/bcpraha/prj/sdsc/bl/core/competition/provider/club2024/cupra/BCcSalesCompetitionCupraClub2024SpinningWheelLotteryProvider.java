package com.bcpraha.prj.sdsc.bl.core.competition.provider.club2024.cupra;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.BCcSalesCompetitionCommonLotteryNoWinnerDrawStrategy;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.spinningwheel.BCcSalesCompetitionSpinningWheelLotteryDefaultDrawStrategy;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.spinningwheel.BCcSalesCompetitionSpinningWheelLotteryProvider;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionCupraClub2024SpinningWheelLotteryProvider}
 * </p>
 * <p>
 * Description: BCcSalesCompetitionCupraClub2024SlotMachineLotteryProvider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 18.01.2023 16:03
 */
@Component(BCcSalesCompetitionCupraClub2024SpinningWheelLotteryProvider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionCupraClub2024SpinningWheelLotteryProvider extends BCcSalesCompetitionSpinningWheelLotteryProvider {

	public static final String BEAN_NAME = "salesCompetitionCupraClub2024SpinningWheelLotteryProvider";
	public static final String LOTTERY_CODE = "CC2024_SWL";

	private static final Set<String> EXTRA_DRAW_PRIZE_ACTION_CODE_SET = Stream.of("CC2024_SWL_EXTRA_DRAW_R", "CC2024_SWL_EXTRA_DRAW_W").collect(
			Collectors.toSet());

	/**
	 * Constructs {@link BCcSalesCompetitionCupraClub2024SpinningWheelLotteryProvider}
	 *
	 * @param aLotterySaleEvaluationGroupId Identifier of the lottery sale evaluation group
	 */
	public BCcSalesCompetitionCupraClub2024SpinningWheelLotteryProvider(BCcDataId aLotterySaleEvaluationGroupId) {
		super(aLotterySaleEvaluationGroupId);
	}

	@Override
	protected String getDefaultLotteryDrawStrategyCode() {
		return BCcSalesCompetitionSpinningWheelLotteryDefaultDrawStrategy.LOTTERY_DRAW_STRATEGY_CODE;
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
				BCcSalesCompetitionSpinningWheelLotteryDefaultDrawStrategy.LOTTERY_DRAW_STRATEGY_CODE,
				BCcSalesCompetitionSpinningWheelLotteryDefaultDrawStrategy.BEAN_NAME);

		registerLotteryDrawStrategy(
				BCcSalesCompetitionCommonLotteryNoWinnerDrawStrategy.LOTTERY_DRAW_STRATEGY_CODE,
				BCcSalesCompetitionCommonLotteryNoWinnerDrawStrategy.BEAN_NAME);
	}
}
