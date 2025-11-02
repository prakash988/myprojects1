package com.bcpraha.prj.sdsc.bl.core.competition.provider.club2017;

import java.util.Calendar;
import java.util.Date;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.BCcSalesCompetitionCommonLotteryNoWinnerDrawStrategy;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.slotmachine.BCcSalesCompetitionSlotMachineLotteryDefaultDrawStrategy;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.slotmachine.BCcSalesCompetitionSlotMachineLotteryProvider;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotterySaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionClub2017SlotMachineLotteryProvider}
 * </p>
 * <p>
 * Description: Sales competition "Club 2017" slot machine lottery provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev: 1874 $
 * @date 28.8.2017 14:14:32
 */
@Component(BCcSalesCompetitionClub2017SlotMachineLotteryProvider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionClub2017SlotMachineLotteryProvider extends BCcSalesCompetitionSlotMachineLotteryProvider {

	public static final String BEAN_NAME = "salesCompetitionClub2017SlotMachineLotteryProvider";
	public static final String LOTTERY_CODE = "C2017_SML";

	private Date coinsSupportStartDate;

	/**
	 * Constructs {@link BCcSalesCompetitionClub2017SlotMachineLotteryProvider}
	 *
	 * @param aLotterySaleEvaluationGroupId Identifier of the lottery sale evaluation group
	 */
	public BCcSalesCompetitionClub2017SlotMachineLotteryProvider(BCcDataId aLotterySaleEvaluationGroupId) {
		super(aLotterySaleEvaluationGroupId);
	}

	@Override
	protected String getDefaultLotteryDrawStrategyCode() {
		return BCcSalesCompetitionSlotMachineLotteryDefaultDrawStrategy.LOTTERY_DRAW_STRATEGY_CODE;
	}

	@Override
	protected boolean evaluateLotteryValidity(BCcSaleRegistrationEO aSaleRegistrationEO) {
		return true;
	}

	@Override
	protected Integer resolveCoins(BCcSaleRegistrationEO aSaleRegistrationEO, Integer aSaleRegistrationCoins) {

		Date sellingDate = aSaleRegistrationEO.getSellingDate();
		if (sellingDate.before(coinsSupportStartDate)) {
			return 0;
		}
		else {
			return 1;
		}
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

	@Override
	protected void initializeProvider(BCcLotterySaleEvaluationGroupEO aLotterySaleEvaluationGroupEO) {
		super.initializeProvider(aLotterySaleEvaluationGroupEO);

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(BCsCommonConsts.DEFAULT_TIME_ZONE, BCsCommonConsts.DEFAULT_LOCALE);
		calendar.set(2017, Calendar.MAY, 1);
		BCsDateTimeUtils.resolveStartOfDay(calendar);

		coinsSupportStartDate = calendar.getTime();
	}

}
