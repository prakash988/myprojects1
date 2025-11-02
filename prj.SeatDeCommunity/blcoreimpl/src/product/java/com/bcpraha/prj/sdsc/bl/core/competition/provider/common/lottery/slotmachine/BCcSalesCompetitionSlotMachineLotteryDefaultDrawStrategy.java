package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.slotmachine;

import org.hibernate.LockMode;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.BCcSalesCompetitionCommonCoinBasedLotteryDefaultDrawStrategy;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.BCcSalesCompetitionLotteryDrawStrategy;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiSlotMachineDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePeriodEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionSlotMachineLotteryDefaultDrawStrategy}
 * </p>
 * <p>
 * Description: Sales competition slot machine lottery default draw strategy
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.10.2017 17:21
 */
@Component(BCcSalesCompetitionSlotMachineLotteryDefaultDrawStrategy.BEAN_NAME)
@Scope("prototype")
public class BCcSalesCompetitionSlotMachineLotteryDefaultDrawStrategy
		extends BCcSalesCompetitionCommonCoinBasedLotteryDefaultDrawStrategy<BCcSlotMachinePeriodEO> {

	public static final String BEAN_NAME = "salesCompetitionSlotMachineLotteryDefaultDrawStrategy";
	public static final String LOTTERY_DRAW_STRATEGY_CODE = "SML_DEFAULT";

	/**
	 * Constructs {@link BCcSalesCompetitionLotteryDrawStrategy}
	 *
	 * @param aLotterySaleEvaluationGroupId the identifier of the lottery
	 */
	public BCcSalesCompetitionSlotMachineLotteryDefaultDrawStrategy(BCcDataId aLotterySaleEvaluationGroupId) {
		super(aLotterySaleEvaluationGroupId);
	}

	@Override
	protected BCcSlotMachinePeriodEO resolveCoinBasedLotteryPeriod(BCcDataId aLotteryPeriodId) {
		BCiSlotMachineDAO slotMachineDAO = getDaoManager().getSlotMachineDAO();
		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(aLotteryPeriodId, LockMode.NONE);
		return slotMachinePeriodEO;
	}

}
