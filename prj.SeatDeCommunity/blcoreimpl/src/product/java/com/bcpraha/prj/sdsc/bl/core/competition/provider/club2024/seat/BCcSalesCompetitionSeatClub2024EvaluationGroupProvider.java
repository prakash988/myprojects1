package com.bcpraha.prj.sdsc.bl.core.competition.provider.club2024.seat;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarBrand;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.club2024.BCcSalesCompetitionCommonClub2024EvaluationGroupProvider;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.club2024.cupra.BCcSalesCompetitionCupraClub2024SpinningWheelLotteryProvider;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionSeatClub2024EvaluationGroupProvider}
 * </p>
 * <p>
 * Description: BCcSalesCompetitionSeatClub2024EvaluationGroupProvider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 18.01.2023 16:01
 */
public abstract class BCcSalesCompetitionSeatClub2024EvaluationGroupProvider extends
		BCcSalesCompetitionCommonClub2024EvaluationGroupProvider {

	/**
	 * Constructs {@link BCcSalesCompetitionSeatClub2024EvaluationGroupProvider}
	 *
	 * @param aSaleEvaluationGroupId the identifier of the sale evaluation group
	 */
	public BCcSalesCompetitionSeatClub2024EvaluationGroupProvider(BCcDataId aSaleEvaluationGroupId) {
		super(aSaleEvaluationGroupId);
	}

	@Override
	protected BCnCarBrand getCarBrand() {
		return BCnCarBrand.SEAT;
	}

	@Override
	protected void registerSalesCompetitionLotteryProviders() {
		super.registerSalesCompetitionLotteryProviders();

		registerSalesCompetitionLotteryProvider(
				BCcSalesCompetitionSeatClub2024SlotMachineLotteryProvider.LOTTERY_CODE,
				BCcSalesCompetitionSeatClub2024SlotMachineLotteryProvider.BEAN_NAME);

		registerSalesCompetitionLotteryProvider(
				BCcSalesCompetitionSeatClub2024SpinningWheelLotteryProvider.LOTTERY_CODE,
				BCcSalesCompetitionSeatClub2024SpinningWheelLotteryProvider.BEAN_NAME);
	}

}
