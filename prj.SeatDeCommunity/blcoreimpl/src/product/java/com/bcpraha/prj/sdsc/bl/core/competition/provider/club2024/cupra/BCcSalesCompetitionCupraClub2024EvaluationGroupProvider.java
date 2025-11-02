package com.bcpraha.prj.sdsc.bl.core.competition.provider.club2024.cupra;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarBrand;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.club2024.BCcSalesCompetitionCommonClub2024EvaluationGroupProvider;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionCupraClub2024EvaluationGroupProvider}
 * </p>
 * <p>
 * Description: BCcSalesCompetitionCupraClub2024EvaluationGroupProvider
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
public abstract class BCcSalesCompetitionCupraClub2024EvaluationGroupProvider
		extends BCcSalesCompetitionCommonClub2024EvaluationGroupProvider {

	/**
	 * Constructs {@link BCcSalesCompetitionCupraClub2024EvaluationGroupProvider}
	 *
	 * @param aSaleEvaluationGroupId the identifier of the sale evaluation group
	 */
	public BCcSalesCompetitionCupraClub2024EvaluationGroupProvider(BCcDataId aSaleEvaluationGroupId) {
		super(aSaleEvaluationGroupId);
	}

	@Override
	protected BCnCarBrand getCarBrand() {
		return BCnCarBrand.CUPRA;
	}

	@Override
	protected void registerSalesCompetitionLotteryProviders() {
		super.registerSalesCompetitionLotteryProviders();

		registerSalesCompetitionLotteryProvider(
				BCcSalesCompetitionCupraClub2024SlotMachineLotteryProvider.LOTTERY_CODE,
				BCcSalesCompetitionCupraClub2024SlotMachineLotteryProvider.BEAN_NAME);

		registerSalesCompetitionLotteryProvider(
				BCcSalesCompetitionCupraClub2024SpinningWheelLotteryProvider.LOTTERY_CODE,
				BCcSalesCompetitionCupraClub2024SpinningWheelLotteryProvider.BEAN_NAME);
	}

}
