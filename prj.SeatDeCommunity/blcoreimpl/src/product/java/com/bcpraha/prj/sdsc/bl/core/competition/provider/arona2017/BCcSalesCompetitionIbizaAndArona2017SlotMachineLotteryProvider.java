package com.bcpraha.prj.sdsc.bl.core.competition.provider.arona2017;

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
 * Title: {@link BCcSalesCompetitionIbizaAndArona2017SlotMachineLotteryProvider}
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
@Component(BCcSalesCompetitionIbizaAndArona2017SlotMachineLotteryProvider.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionIbizaAndArona2017SlotMachineLotteryProvider extends BCcSalesCompetitionSlotMachineLotteryProvider {

	public static final String BEAN_NAME = "salesCompetitionIbizaAndArona2017SlotMachineLotteryProvider";
	public static final String LOTTERY_CODE = "SIA2017_SML";

	private Date aronaDoubleCoinsEndDate;

	/**
	 * Constructs {@link BCcSalesCompetitionIbizaAndArona2017SlotMachineLotteryProvider}
	 *
	 * @param aLotterySaleEvaluationGroupId Identifier of the lottery sale evaluation group
	 */
	public BCcSalesCompetitionIbizaAndArona2017SlotMachineLotteryProvider(BCcDataId aLotterySaleEvaluationGroupId) {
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
		String carModelCode = aSaleRegistrationEO.getCarModelCode();
		carModelCode = carModelCode.toUpperCase();
		if (carModelCode.startsWith("KJ7")) {
			Date sellingDate = aSaleRegistrationEO.getSellingDate();
			if (!sellingDate.after(aronaDoubleCoinsEndDate)) {
				return 2;
			}
		}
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

	@Override
	protected void initializeProvider(BCcLotterySaleEvaluationGroupEO aLotterySaleEvaluationGroupEO) {
		super.initializeProvider(aLotterySaleEvaluationGroupEO);

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(BCsCommonConsts.DEFAULT_TIME_ZONE, BCsCommonConsts.DEFAULT_LOCALE);
		calendar.set(2017, Calendar.NOVEMBER, 4);
		BCsDateTimeUtils.resolveEndOfDay(calendar);

		aronaDoubleCoinsEndDate = calendar.getTime();
	}

}
