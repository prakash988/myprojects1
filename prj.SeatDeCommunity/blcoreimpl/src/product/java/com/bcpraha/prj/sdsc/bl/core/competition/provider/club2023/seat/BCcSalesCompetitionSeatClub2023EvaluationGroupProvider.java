package com.bcpraha.prj.sdsc.bl.core.competition.provider.club2023.seat;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarBrand;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.club2023.BCcSalesCompetitionCommonClub2023EvaluationGroupProvider;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionSeatClub2023EvaluationGroupProvider}
 * </p>
 * <p>
 * Description: BCcSalesCompetitionSeatClub2023EvaluationGroupProvider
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
public abstract class BCcSalesCompetitionSeatClub2023EvaluationGroupProvider extends
		BCcSalesCompetitionCommonClub2023EvaluationGroupProvider {

	/**
	 * Constructs {@link BCcSalesCompetitionSeatClub2023EvaluationGroupProvider}
	 *
	 * @param aSaleEvaluationGroupId the identifier of the sale evaluation group
	 */
	public BCcSalesCompetitionSeatClub2023EvaluationGroupProvider(BCcDataId aSaleEvaluationGroupId) {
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
				BCcSalesCompetitionSeatClub2023SlotMachineLotteryProvider.LOTTERY_CODE,
				BCcSalesCompetitionSeatClub2023SlotMachineLotteryProvider.BEAN_NAME);
	}

}
