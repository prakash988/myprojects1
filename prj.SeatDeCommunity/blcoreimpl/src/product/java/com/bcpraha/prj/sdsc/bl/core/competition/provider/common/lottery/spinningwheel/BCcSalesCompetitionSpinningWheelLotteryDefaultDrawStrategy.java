package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.spinningwheel;

import org.hibernate.LockMode;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.BCcSalesCompetitionCommonCoinBasedLotteryDefaultDrawStrategy;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.BCcSalesCompetitionLotteryDrawStrategy;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiSpinningWheelDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.spinningwheel.BCcSpinningWheelPeriodEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionSpinningWheelLotteryDefaultDrawStrategy}
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.07.2024 13:17
 */
@Component(BCcSalesCompetitionSpinningWheelLotteryDefaultDrawStrategy.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionSpinningWheelLotteryDefaultDrawStrategy extends
		BCcSalesCompetitionCommonCoinBasedLotteryDefaultDrawStrategy<BCcSpinningWheelPeriodEO> {

	public static final String BEAN_NAME = "salesCompetitionSpinningWheelLotteryDefaultDrawStrategy";
	public static final String LOTTERY_DRAW_STRATEGY_CODE = "SWL_DEFAULT";

	/**
	 * Constructs {@link BCcSalesCompetitionLotteryDrawStrategy}
	 *
	 * @param aLotterySaleEvaluationGroupId the identifier of the lottery
	 */
	public BCcSalesCompetitionSpinningWheelLotteryDefaultDrawStrategy(BCcDataId aLotterySaleEvaluationGroupId) {
		super(aLotterySaleEvaluationGroupId);
	}

	@Override
	protected BCcSpinningWheelPeriodEO resolveCoinBasedLotteryPeriod(BCcDataId aLotteryPeriodId) {
		BCiSpinningWheelDAO spinningWheelDAO = getDaoManager().getSpinningWheelDAO();
		BCcSpinningWheelPeriodEO spinningWheelPeriodEO = spinningWheelDAO.getSpinningWheelPeriod(aLotteryPeriodId, LockMode.NONE);
		return spinningWheelPeriodEO;
	}
}
