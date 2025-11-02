package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.slotmachine;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryType;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.BCcSalesCompetitionCommonCoinBasedLotteryProvider;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiSlotMachineDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine.BCcSlotMachinePeriodEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionSlotMachineLotteryProvider}
 * </p>
 * <p>
 * Description: Sales competition slot machine lottery provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.10.2017 16:51
 */
public abstract class BCcSalesCompetitionSlotMachineLotteryProvider
		extends BCcSalesCompetitionCommonCoinBasedLotteryProvider<BCcSlotMachinePeriodEO> {

	/**
	 * Constructs (@link BCcSalesCompetitionCoinBasedLotteryProvider)
	 *
	 * @param aLotterySaleEvaluationGroupId Identifier of the lottery sale evaluation group
	 */
	public BCcSalesCompetitionSlotMachineLotteryProvider(BCcDataId aLotterySaleEvaluationGroupId) {
		super(aLotterySaleEvaluationGroupId);
	}

	@Override
	protected BCcSlotMachinePeriodEO resolveCoinBasedLotteryPeriod(BCcDataId aLotteryPeriodId) {
		BCiSlotMachineDAO slotMachineDAO = getDaoManager().getSlotMachineDAO();
		BCcSlotMachinePeriodEO slotMachinePeriodEO = slotMachineDAO.getSlotMachinePeriod(aLotteryPeriodId, LockMode.NONE);
		return slotMachinePeriodEO;
	}

	@Override
	protected void initialize() {
		super.initialize();

		if (!BCnLotteryType.SLOT_MACHINE.equals(getLotteryType())) {
			throw new IllegalStateException("Invalid lottery type!");
		}
	}
}
