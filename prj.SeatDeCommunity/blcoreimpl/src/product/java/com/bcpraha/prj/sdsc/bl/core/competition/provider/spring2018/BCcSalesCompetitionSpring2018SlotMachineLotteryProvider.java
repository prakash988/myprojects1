package com.bcpraha.prj.sdsc.bl.core.competition.provider.spring2018;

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
 * Title: {@link BCcSalesCompetitionSpring2018SlotMachineLotteryProvider}
 * </p>
 * <p>
 * Description: Sales competition "Spring 2018" slot machine lottery provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev: 1874 $
 * @date 28.8.2018 14:14:32
 */
@Component(BCcSalesCompetitionSpring2018SlotMachineLotteryProvider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionSpring2018SlotMachineLotteryProvider extends BCcSalesCompetitionSlotMachineLotteryProvider {

	public static final String BEAN_NAME = "salesCompetitionSpring2018SlotMachineLotteryProvider";
	public static final String LOTTERY_CODE = "SS2018_SML";

	private static final Set<String> EXTRA_DRAW_PRIZE_ACTION_CODE_SET = Stream.of(
			"SS2018_SML_EXTRA_DRAW_R",
			"SS2018_SML_EXTRA_DRAW_W").collect(
			Collectors.toSet());

	/**
	 * Constructs {@link BCcSalesCompetitionSpring2018SlotMachineLotteryProvider}
	 *
	 * @param aLotterySaleEvaluationGroupId Identifier of the lottery sale evaluation group
	 */
	public BCcSalesCompetitionSpring2018SlotMachineLotteryProvider(BCcDataId aLotterySaleEvaluationGroupId) {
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
