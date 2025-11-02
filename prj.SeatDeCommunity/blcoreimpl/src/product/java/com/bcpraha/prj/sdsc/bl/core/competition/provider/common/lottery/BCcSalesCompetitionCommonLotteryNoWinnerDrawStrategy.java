package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery;

import java.util.Map;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryDrawEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPrizeCategoryEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionCommonLotteryNoWinnerDrawStrategy}
 * </p>
 * <p>
 * Description: Sales competition slot machine lottery "no winner" draw strategy
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 28. 8. 2017 15:00:21
 */
@Component(BCcSalesCompetitionCommonLotteryNoWinnerDrawStrategy.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionCommonLotteryNoWinnerDrawStrategy extends BCcSalesCompetitionLotteryDrawStrategy {

	public static final String BEAN_NAME = "salesCompetitionCommonLotteryNoWinnerDrawStrategy";
	public static final String LOTTERY_DRAW_STRATEGY_CODE = "SML_NO_WINNER";

	/**
	 * Constructs {@link BCcSalesCompetitionCommonLotteryNoWinnerDrawStrategy}
	 *
	 * @param aLotterySaleEvaluationGroupId The identifier of the lottery sale evaluation group
	 */
	public BCcSalesCompetitionCommonLotteryNoWinnerDrawStrategy(BCcDataId aLotterySaleEvaluationGroupId) {
		super(aLotterySaleEvaluationGroupId);
	}

	@Override
	protected BCcLotteryDrawEO findFreeLotteryDraw(
			BCcDataId aLotteryPeriodId,
			BCcSalesmanEO aSalesmanEO,
			BCiSalesmanLotteryStatus aSalesmanLotteryStatus,
			int aWinnerCount,
			int aNoWinnerCount,
			Map<BCcDataId, Integer> aSalesmanLotteryPrizeCategoryCountMap,
			Map<BCcDataId, Integer> aSalesmanTypeLotteryPrizeCategoryCountMap,
			BCcLotteryDrawEO aFreeLotteryDrawEO) {

		BCcLotteryPrizeCategoryEO lotteryPrizeCategoryEO = aFreeLotteryDrawEO.getLotteryPrizeCategory();
		if (lotteryPrizeCategoryEO == null) {
			/* No winner */
			return aFreeLotteryDrawEO;
		}

		return null;
	}

	@Override
	protected void initializeStrategy(BCcLotteryEO aLotteryEO) {

	}

}
