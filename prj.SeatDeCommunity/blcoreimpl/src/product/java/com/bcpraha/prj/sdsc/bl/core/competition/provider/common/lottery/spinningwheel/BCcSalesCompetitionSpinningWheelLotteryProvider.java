package com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.spinningwheel;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryType;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.common.lottery.BCcSalesCompetitionCommonCoinBasedLotteryProvider;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiSpinningWheelDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.spinningwheel.BCcSpinningWheelPeriodEO;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionSpinningWheelLotteryProvider}
 * </p>
 * <p>
 * Description: Spinning wheel lottery provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.07.2024 12:58
 */
public abstract class BCcSalesCompetitionSpinningWheelLotteryProvider
		extends BCcSalesCompetitionCommonCoinBasedLotteryProvider<BCcSpinningWheelPeriodEO> {
	/**
	 * Constructs (@link BCcSalesCompetitionCoinBasedLotteryProvider)
	 *
	 * @param aLotterySaleEvaluationGroupId Identifier of the lottery sale evaluation group
	 */
	public BCcSalesCompetitionSpinningWheelLotteryProvider(BCcDataId aLotterySaleEvaluationGroupId) {
		super(aLotterySaleEvaluationGroupId);
	}

	@Override
	protected BCcSpinningWheelPeriodEO resolveCoinBasedLotteryPeriod(BCcDataId aLotteryPeriodId) {
		BCiSpinningWheelDAO spinningWheelDAO = getDaoManager().getSpinningWheelDAO();
		BCcSpinningWheelPeriodEO spinningWheelPeriodEO = spinningWheelDAO.getSpinningWheelPeriod(aLotteryPeriodId, LockMode.NONE);
		return spinningWheelPeriodEO;
	}

	@Override
	protected void initialize() {
		super.initialize();

		if (!BCnLotteryType.SPINNING_WHEEL.equals(getLotteryType())) {
			throw new IllegalStateException("Invalid lottery type!");
		}
	}

}
